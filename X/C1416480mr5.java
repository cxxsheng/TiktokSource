package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.verify.monitor.RealNameFullMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416480mr5 {
    public static C1416510mr8 LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new C1416510mr8(new InterfaceC1416520mr9() { // from class: X.0mr6
                            @Override // X.InterfaceC1416520mr9
                            public final void LIZ(C1415610mpg c1415610mpg) {
                                C1416500mr7 c1416500mr7;
                                if ((c1415610mpg instanceof C1416500mr7) && (c1416500mr7 = (C1416500mr7) c1415610mpg) != null) {
                                    ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).verifyForStartLiveFromTakePage(c1416500mr7.LIZIZ, c1416500mr7.LIZJ, c1416500mr7.LIZLLL, c1416500mr7.LJ, c1416500mr7.LJFF, c1416500mr7.LJI);
                                }
                            }
                        });
                    }
                    return new C1416510mr8(new InterfaceC1416520mr9() { // from class: X.0mr3
                        @Override // X.InterfaceC1416520mr9
                        public final void LIZ(C1415610mpg c1415610mpg) {
                            if (!(c1415610mpg instanceof C1416450mr2)) {
                                ALogger.i("[LiveVerifyFullTracer]", "ByteCertFaceNewStrategy CertFaceParamNew is null!");
                                return;
                            }
                            C1416450mr2 c1416450mr2 = (C1416450mr2) c1415610mpg;
                            if (!(c1416450mr2.LIZ instanceof Activity)) {
                                ALogger.i("[LiveVerifyFullTracer]", "ByteCertFaceNewStrategy context is null!");
                                return;
                            }
                            final InterfaceC1416530mrA interfaceC1416530mrA = c1416450mr2.LIZIZ;
                            if (interfaceC1416530mrA == null) {
                                return;
                            }
                            IHostVerify iHostVerify = (IHostVerify) ServiceManager.getService(IHostVerify.class);
                            if (iHostVerify == null) {
                                interfaceC1416530mrA.LIZ(new C1417240msJ(null, -1, "", "", new JSONObject()));
                                return;
                            }
                            iHostVerify.doFaceLive(c1416450mr2.LIZ, c1416450mr2.LIZJ, c1416450mr2.LJFF, c1416450mr2.LJ, c1416450mr2.LIZLLL, new InterfaceC1416530mrA() { // from class: X.0mr4
                                @Override // X.InterfaceC1416530mrA
                                public final void LIZ(C1417240msJ c1417240msJ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("ByteCertFaceNewStrategy errorCode = ");
                                    sb.append(c1417240msJ.LIZIZ);
                                    sb.append(", errorMsg = ");
                                    String str = c1417240msJ.LIZJ;
                                    if (str == null) {
                                        str = "";
                                    }
                                    sb.append(str);
                                    ALogger.i("[LiveVerifyFullTracer]", StringBuilderCache.release(sb));
                                    interfaceC1416530mrA.LIZ(c1417240msJ);
                                }
                            });
                        }
                    });
                }
                return new C1416510mr8(new InterfaceC1416520mr9() { // from class: X.0mrO
                    @Override // X.InterfaceC1416520mr9
                    public final void LIZ(C1415610mpg c1415610mpg) {
                        final InterfaceC1416730mrU interfaceC1416730mrU;
                        if (!(c1415610mpg instanceof C1416680mrP)) {
                            return;
                        }
                        C1416680mrP c1416680mrP = (C1416680mrP) c1415610mpg;
                        if (!(c1416680mrP.LIZ instanceof Activity) || (interfaceC1416730mrU = c1416680mrP.LJ) == null) {
                            return;
                        }
                        IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ServiceManager.getService(IHostOCRApiProxy.class);
                        if (ServiceManager.getService(IHostContext.class) == null) {
                            interfaceC1416730mrU.LIZ(null, -1, new JSONObject(), false);
                        } else {
                            if (iHostOCRApiProxy == null) {
                                interfaceC1416730mrU.LIZ(null, -1, new JSONObject(), false);
                                return;
                            }
                            Context context = c1416680mrP.LIZ;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            iHostOCRApiProxy.startBytedCert((Activity) context, c1416680mrP.LJFF, new InterfaceC1416750mrW() { // from class: X.0mrT
                                /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
                                /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
                                /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
                                @Override // X.InterfaceC1416750mrW
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onH5Close(org.json.JSONObject r9) {
                                    /*
                                        r8 = this;
                                        r6 = -1
                                        r7 = 0
                                        if (r9 == 0) goto L41
                                        java.lang.String r0 = "error_code"
                                        int r0 = r9.optInt(r0, r6)
                                        java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                                        java.lang.String r0 = "ext_data"
                                        org.json.JSONObject r4 = r9.optJSONObject(r0)
                                        if (r4 == 0) goto L43
                                        java.lang.String r0 = "state"
                                        org.json.JSONObject r1 = r4.optJSONObject(r0)
                                        if (r1 == 0) goto L43
                                        java.lang.String r0 = "living_detect_state"
                                        int r0 = r1.optInt(r0)
                                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    L28:
                                        r3 = 0
                                        if (r0 == 0) goto L45
                                        int r0 = r0.intValue()
                                        r2 = 1
                                        if (r0 != r2) goto L45
                                        X.0mrU r1 = r1
                                        if (r4 != 0) goto L3b
                                        org.json.JSONObject r4 = new org.json.JSONObject
                                        r4.<init>()
                                    L3b:
                                        java.lang.String r0 = "成功"
                                        r1.LIZ(r0, r3, r4, r2)
                                        return
                                    L41:
                                        r5 = r7
                                        r4 = r7
                                    L43:
                                        r0 = r7
                                        goto L28
                                    L45:
                                        if (r9 == 0) goto L4d
                                        java.lang.String r0 = "error_msg"
                                        java.lang.String r7 = r9.optString(r0)
                                    L4d:
                                        X.0mrU r0 = r1
                                        if (r5 == 0) goto L55
                                        int r6 = r5.intValue()
                                    L55:
                                        if (r7 != 0) goto L59
                                        java.lang.String r7 = "取消"
                                    L59:
                                        if (r4 != 0) goto L60
                                        org.json.JSONObject r4 = new org.json.JSONObject
                                        r4.<init>()
                                    L60:
                                        r0.LIZ(r7, r6, r4, r3)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1416720mrT.onH5Close(org.json.JSONObject):void");
                                }
                            });
                        }
                    }
                });
            }
            return new C1416510mr8(new C1415940mqD());
        }
        return new C1416510mr8(new InterfaceC1416520mr9() { // from class: X.0mrC
            @Override // X.InterfaceC1416520mr9
            public final void LIZ(final C1415610mpg c1415610mpg) {
                C1416570mrE c1416570mrE;
                InterfaceC1416620mrJ interfaceC1416620mrJ;
                if (!(c1415610mpg instanceof C1416570mrE) || (interfaceC1416620mrJ = (c1416570mrE = (C1416570mrE) c1415610mpg).LJI) == null) {
                    return;
                }
                IHostOCRApiProxy iHostOCRApiProxy = (IHostOCRApiProxy) ServiceManager.getService(IHostOCRApiProxy.class);
                IService service = ServiceManager.getService(IUserService.class);
                IService service2 = ServiceManager.getService(IHostContext.class);
                if (iHostOCRApiProxy != null && service != null && service2 != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put(Scene.SCENE_SERVICE, c1416570mrE.LIZIZ);
                    map.put("mode", c1416570mrE.LIZLLL);
                    map.put("ticket", c1416570mrE.LIZJ);
                    iHostOCRApiProxy.doOCRDetect(c1416570mrE.LIZ, c1416570mrE.LJ, c1416570mrE.LJFF, map, new InterfaceC1416620mrJ() { // from class: X.0mrD
                        @Override // X.InterfaceC1416620mrJ
                        public final void onDetectOCRFinish(int i2, int i3, String str, JSONObject jSONObject) throws JSONException {
                            C1416570mrE c1416570mrE2 = (C1416570mrE) c1415610mpg;
                            String str2 = c1416570mrE2.LIZIZ;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("errCode", i2);
                            jSONObject2.put("server", i3);
                            jSONObject2.put("server", i3);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("imageType", c1416570mrE2.LJ);
                            jSONObject3.put("compress", c1416570mrE2.LJFF);
                            jSONObject3.put(Scene.SCENE_SERVICE, c1416570mrE2.LIZIZ);
                            jSONObject3.put("mode", c1416570mrE2.LIZLLL);
                            RealNameFullMonitor.LJ(i2, "ttlive_cert_ziyan_ocr", str2, RealNameFullMonitor.LIZ(jSONObject3, jSONObject2));
                            ((C1416570mrE) c1415610mpg).LJI.onDetectOCRFinish(i2, i3, str, jSONObject);
                        }
                    });
                    return;
                }
                interfaceC1416620mrJ.onDetectOCRFinish(-10000, -10000, "error_ocr_system", null);
            }
        });
    }
}
