package X;

import android.net.Uri;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.knadapt.InputStreamByteRead;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0L3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540870L3a extends XCoreBridgeMethod implements StatefulMethod {
    public boolean a;
    public final String b = "x.studioFetchPanelInfo";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    public final void LIZ(XBridgeMethod.Callback callback, String str) {
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 0);
            linkedHashMap.put("msg", str);
            callback.invoke(linkedHashMap);
        }
    }

    public final void LIZIZ(XBridgeMethod.Callback callback, String str, String str2) {
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("code", 1);
            linkedHashMap.put("msg", str);
            linkedHashMap.put("data", JsonExtKt.toMap(new JSONObject(str2)));
            callback.invoke(linkedHashMap);
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            LIZ(callback, "ContextProviderFactory not found");
            return;
        }
        final C0GU1 c0gu1 = (C0GU1) contextProviderFactory.provideInstance(C0GU1.class);
        if (c0gu1 == null) {
            LIZ(callback, "IEffectPlatform not found");
            return;
        }
        final C1389930mAG c1389930mAG = (C1389930mAG) contextProviderFactory.provideInstance(C1389930mAG.class);
        if (c1389930mAG == null) {
            LIZ(callback, "EffectNetworkWrapper not found");
            return;
        }
        final String string = params.getString("panel");
        this.a = false;
        c0gu1.LJJIFFI(string, new ICheckChannelListener() { // from class: X.0mAF
            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
                String string2;
                C540870L3a c540870L3a = this.LIZ;
                XBridgeMethod.Callback callback2 = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkUpdate failed: ");
                if (exceptionResult != null) {
                    string2 = exceptionResult.toString();
                } else {
                    string2 = null;
                }
                sb.append(string2);
                c540870L3a.LIZ(callback2, StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                EffectManager effectManager;
                EffectPlatform effectPlatform;
                EffectConfig effectConfig;
                InterfaceC2315181Fd3 interfaceC2315181Fd3;
                C2315491FdY c2315491FdYQueryToStream;
                final C540870L3a c540870L3a = this.LIZ;
                final String str = string;
                final XBridgeMethod.Callback callback2 = callback;
                C0GU1 c0gu12 = c0gu1;
                final C1389930mAG c1389930mAG2 = c1389930mAG;
                c540870L3a.getClass();
                if (!z && (effectManager = c0gu12.getEffectManager()) != null && (effectPlatform = effectManager.getEffectPlatform()) != null && (effectConfig = effectPlatform.LIZ) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(effectConfig.LJJIII)) != null && (c2315491FdYQueryToStream = interfaceC2315181Fd3.queryToStream(C2317171FgG.LJIIJ(effectConfig.LJFF, str))) != null) {
                    c540870L3a.LIZIZ(callback2, "success", FileManager.LJII(FileManager.LIZ, c2315491FdYQueryToStream));
                    return;
                }
                InterfaceC1389940mAH interfaceC1389940mAH = new InterfaceC1389940mAH() { // from class: X.0mAI
                    @Override // X.InterfaceC1389940mAH
                    public final InputStream LIZ(EffectRequest request, InputStream inputStream) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
                        Uri uri = Uri.parse(request.getUrl());
                        String path = uri.getPath();
                        boolean z2 = false;
                        if (path != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "effect/api/v3/effects", false, 2, (Object) null)) {
                            z2 = true;
                        }
                        if (z2 && Intrinsics.areEqual(uri.getQueryParameter("panel"), str)) {
                            String strLIZ = C2315881FeB.LIZ(new InputStreamByteRead(inputStream));
                            try {
                                JSONObject jSONObject = new JSONObject(strLIZ);
                                int i = JSONObjectProtectorUtils.getInt(jSONObject, "status_code");
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "message");
                                if (i == 0) {
                                    C540870L3a c540870L3a2 = c540870L3a;
                                    XBridgeMethod.Callback callback3 = callback2;
                                    Intrinsics.checkNotNull(string2);
                                    String string3 = JSONObjectProtectorUtils.getString(jSONObject, "data");
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    c540870L3a2.LIZIZ(callback3, string2, string3);
                                } else {
                                    C540870L3a c540870L3a3 = c540870L3a;
                                    XBridgeMethod.Callback callback4 = callback2;
                                    Intrinsics.checkNotNull(string2);
                                    c540870L3a3.LIZ(callback4, string2);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.dy.eco1.br.FetchEffectPanelBridge$fetchEffectPanel$2", "h", "java/lang/Exception", ProfileManager.VERSION);
                                c540870L3a.LIZ(callback2, e.toString());
                            }
                            C1389930mAG c1389930mAG3 = c1389930mAG2;
                            c1389930mAG3.getClass();
                            ((ArrayList) c1389930mAG3.LIZLLL).remove(this);
                            byte[] bytes = strLIZ.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            return new ByteArrayInputStream(bytes);
                        }
                        return inputStream;
                    }
                };
                c1389930mAG2.getClass();
                ((ArrayList) c1389930mAG2.LIZLLL).add(interfaceC1389940mAH);
                c0gu12.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0L3b
                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final /* bridge */ /* synthetic */ void onSuccess(EffectChannelResponse effectChannelResponse) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                    public final void onFail(ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        C540870L3a c540870L3a2 = c540870L3a;
                        XBridgeMethod.Callback callback3 = callback2;
                        String string2 = e.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        c540870L3a2.LIZ(callback3, string2);
                    }
                }, str, false, false);
            }
        });
    }
}
