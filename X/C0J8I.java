package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.contextservice.host.HostService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener;
import com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J8I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J8I implements InterfaceC484200Is3 {
    public final BdpAppContext LIZ;
    public C0J8M LIZIZ;
    public boolean LIZJ;
    public final HostService LIZLLL;
    public final HostInfoService LJ;
    public final PlatformService LJFF;
    public final C0J8H LJI;

    @Override // X.InterfaceC484200Is3
    public final void LIZ() {
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0J8H] */
    public C0J8I(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZLLL = (HostService) appContext.getService(HostService.class);
        this.LJ = (HostInfoService) appContext.getService(HostInfoService.class);
        this.LJFF = (PlatformService) appContext.getService(PlatformService.class);
        this.LJI = new PlatformLoginListener() { // from class: X.0J8H
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener
            public final void onLoginFail(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoginFail, errMsg = ");
                sb.append(str);
                BdpLogger.i("UcLoginCtrl", StringBuilderCache.release(sb));
                C0J8M c0j8m = this.LIZ.LIZIZ;
                if (c0j8m != null) {
                    if (str == null) {
                        str = "";
                    }
                    c0j8m.onLoginFail(str);
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.platform.PlatformLoginListener
            public final void onLoginSuccess(String session, JSONObject jSONObject) {
                final String strOptString;
                final String strOptString2;
                final Boolean boolValueOf;
                final String strOptString3;
                Intrinsics.checkNotNullParameter(session, "session");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoginSuccess, result = ");
                sb.append(jSONObject);
                BdpLogger.i("UcLoginCtrl", StringBuilderCache.release(sb));
                final String strOptString4 = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("code");
                    strOptString2 = jSONObject.optString("anonymousCode");
                    boolValueOf = Boolean.valueOf(jSONObject.optBoolean("isLogin"));
                    strOptString3 = jSONObject.optString("cloudCode");
                    strOptString4 = jSONObject.optString("cloudAnonymousCode");
                } else {
                    strOptString = null;
                    strOptString2 = null;
                    boolValueOf = null;
                    strOptString3 = null;
                }
                if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                    final C0J8I c0j8i = this.LIZ;
                    if (c0j8i.LIZJ) {
                        BdpAppContext appContext2 = c0j8i.LIZ;
                        C0JNG c0jng = new C0JNG() { // from class: X.0J8J
                            @Override // X.C0JNG
                            public final void LIZ(C0JND error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                C0J8M c0j8m = c0j8i.LIZIZ;
                                if (c0j8m != null) {
                                    c0j8m.onLoginSuccess(strOptString, strOptString2, strOptString3, strOptString4, boolValueOf);
                                }
                            }

                            @Override // X.C0JNG
                            public final void LIZIZ(String sid) {
                                Intrinsics.checkNotNullParameter(sid, "sid");
                                C0J8M c0j8m = c0j8i.LIZIZ;
                                if (c0j8m != null) {
                                    c0j8m.onLoginSuccess(strOptString, strOptString2, strOptString3, strOptString4, boolValueOf);
                                }
                            }
                        };
                        Intrinsics.checkNotNullParameter(appContext2, "appContext");
                        C0JNA.LIZ(appContext2, strOptString3, strOptString4, c0jng);
                        return;
                    }
                    return;
                }
                C0J8M c0j8m = this.LIZ.LIZIZ;
                if (c0j8m == null) {
                    return;
                }
                c0j8m.onLoginSuccess(strOptString, strOptString2, strOptString3, strOptString4, boolValueOf);
            }
        };
    }
}
