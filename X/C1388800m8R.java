package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388800m8R extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "x.studioDownloadEffectSource";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    public final void LIZ(XBridgeMethod.Callback callback, String str) {
        onFailure(callback, 0, str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
            return;
        }
        final C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
        if (c0gu1 == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "IEffectPlatform not found", null, 8, null);
            return;
        }
        final DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
        if (dynamicRecordContext == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "DynamicRecordContext not found", null, 8, null);
        } else {
            final String string = params.getString("effectID");
            c0gu1.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(string), false, null, new IFetchEffectListListener() { // from class: X.0m8Q
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    this.LIZ(callback, String.valueOf(exceptionResult));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> list2 = list;
                    if (list2 != null) {
                        dynamicRecordContext.g.LIZJ(list2.get(0), list2.get(0).getEffectId());
                        List<String> children = list2.get(0).getChildren();
                        if (children != null) {
                            C0GU1 c0gu12 = c0gu1;
                            final C1388800m8R c1388800m8R = this;
                            final XBridgeMethod.Callback callback2 = callback;
                            final String str = string;
                            final DynamicRecordContext dynamicRecordContext2 = dynamicRecordContext;
                            c0gu12.LIZJ(children, true, null, new IFetchEffectListListener() { // from class: X.0m8P
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                                public final void onFail(ExceptionResult exceptionResult) {
                                    c1388800m8R.LIZ(callback2, String.valueOf(exceptionResult));
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(List<Effect> list3) {
                                    List<Effect> list4 = list3;
                                    if (list4 != null) {
                                        C1388800m8R c1388800m8R2 = c1388800m8R;
                                        XBridgeMethod.Callback callback3 = callback2;
                                        String str2 = str;
                                        DynamicRecordContext dynamicRecordContext3 = dynamicRecordContext2;
                                        for (Effect effect : list4) {
                                            dynamicRecordContext3.g.LIZJ(effect, effect.getEffectId());
                                        }
                                        c1388800m8R2.getClass();
                                        c1388800m8R2.onSuccess(callback3, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("progress", 100), TuplesKt.to("objectID", str2), TuplesKt.to("result", 1)), "progress");
                                        return;
                                    }
                                    c1388800m8R.LIZ(callback2, "fetchEffects-2 return null");
                                }
                            });
                            return;
                        }
                        this.LIZ(callback, "fetchEffects-1 children is null");
                        return;
                    }
                    this.LIZ(callback, "fetchEffects-1 return null");
                }
            });
        }
    }
}
