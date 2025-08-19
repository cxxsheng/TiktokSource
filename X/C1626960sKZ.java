package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626960sKZ extends C1626930sKW {
    public boolean w;

    @Override // X.C1626930sKW
    public final void LJJIZ() {
        super.LJJIZ();
        InterfaceC1614920s19 interfaceC1614920s19 = this.l;
        if (interfaceC1614920s19 != null) {
            interfaceC1614920s19.registerMethod("loadShortTouch", new BaseStatefulMethod.Provider() { // from class: X.0sKp
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AbstractC287280B7r<JsonObject, Object>(this.a) { // from class: X.0sKl
                        public final C1626960sKZ a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void onTerminate() {
                        }

                        {
                            Intrinsics.checkNotNullParameter(commonIconModel, "commonIconModel");
                            this.a = commonIconModel;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object params, CallContext context) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            C1626960sKZ c1626960sKZ = this.a;
                            if (!c1626960sKZ.w) {
                                c1626960sKZ.w = true;
                                c1626960sKZ.LJII(0);
                            }
                            finishWithSuccess();
                        }
                    };
                }
            });
        }
        if (C632380OkT.LIZ.getValue().booleanValue()) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_short_touch_jsb_registe", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("time_millisecond", String.valueOf(System.currentTimeMillis()))), Room.class, C274780Aj3.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadShortTouch ");
            sb.append(this.j.LJFF.LIZ);
            sb.append(" time_millisecond = ");
            sb.append(System.currentTimeMillis());
            ALogger.i("DynamicCommonIconModel", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1626930sKW, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final /* bridge */ /* synthetic */ InterfaceC1627490sLQ LJIIIIZZ(Object obj) {
        return LJJIJIL(((Number) obj).intValue());
    }

    @Override // X.C1626930sKW
    public final C05WW LJJIJIL(int i) {
        if (this.n == null) {
            this.n = LJJIJIIJI();
        }
        if (i == 0) {
            return this.n;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1626960sKZ(ShortTouchArea info, DataCenter dataCenter) {
        super(info, dataCenter, 1);
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.C1626930sKW
    public final void LJJIJLIJ(int i, String url, String fallbackUrl, C1626940sKX callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LJJIJLIJ(i, url, fallbackUrl, callback);
        if (C632380OkT.LIZ.getValue().booleanValue()) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_short_touch_start_load", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("time_millisecond", String.valueOf(System.currentTimeMillis()))), Room.class, C274780Aj3.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadShortTouch ");
            sb.append(this.j.LJFF.LIZ);
            sb.append(" time_millisecond = ");
            sb.append(System.currentTimeMillis());
            ALogger.i("DynamicCommonIconModel", StringBuilderCache.release(sb));
        }
    }
}
