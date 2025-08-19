package X;

import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797950VBu {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public C793560Uxr LJFF;
    public C793560Uxr LJI;
    public C2119608Bz LJII;
    public C797960VBv LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL = "";
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public C793650Uy0 LJIILL;

    public final void LIZLLL() {
        C793560Uxr c793560Uxr;
        C793560Uxr c793560Uxr2;
        if (this.LIZJ && (c793560Uxr2 = this.LJI) != null) {
            c793560Uxr2.LIZ = System.currentTimeMillis() - this.LIZ;
        }
        if (this.LIZLLL && (c793560Uxr = this.LJFF) != null) {
            c793560Uxr.LIZ = System.currentTimeMillis() - this.LIZIZ;
        }
    }

    public final void LJ() {
        C793560Uxr c793560Uxr;
        C793560Uxr c793560Uxr2;
        if (this.LIZJ && (c793560Uxr2 = this.LJI) != null) {
            c793560Uxr2.LIZIZ = (System.currentTimeMillis() - this.LIZ) - c793560Uxr2.LIZ;
        }
        if (this.LIZLLL && (c793560Uxr = this.LJFF) != null) {
            c793560Uxr.LIZIZ = (System.currentTimeMillis() - this.LIZIZ) - c793560Uxr.LIZ;
        }
    }

    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIILL = null;
        this.LJIILJJIL = false;
        this.LIZJ = false;
        this.LJ = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = jCurrentTimeMillis;
        this.LJI = new C793560Uxr(0);
        this.LJFF = new C793560Uxr(0);
        this.LJII = new C2119608Bz(0);
        this.LJIIIIZZ = new C797960VBv(0);
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJ = AccountProxyService.userService().isLogin();
    }

    public final void LJI(String loginType) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        if (this.LIZJ) {
            this.LJIIIZ = loginType;
        }
    }

    public final void LIZ(Map<String, String> loginSuccessParams) {
        Intrinsics.checkNotNullParameter(loginSuccessParams, "loginSuccessParams");
        if (this.LIZJ) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJ(new HashMap(loginSuccessParams));
            this.LJIILL = c793650Uy0;
        }
    }

    public final void LIZJ(String errorCode) {
        String str;
        StringBuilder sb;
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (this.LIZJ) {
            C2119608Bz c2119608Bz = this.LJII;
            if (c2119608Bz != null) {
                c2119608Bz.LIZ = System.currentTimeMillis() - this.LIZ;
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(errorCode) && !Intrinsics.areEqual(errorCode, "0")) {
                C2119608Bz c2119608Bz2 = this.LJII;
                if (c2119608Bz2 != null && (sb2 = c2119608Bz2.LIZIZ) != null && sb2.length() > 0) {
                    str = Constants.ACCEPT_TIME_SEPARATOR_SP;
                } else {
                    str = "";
                }
                C2119608Bz c2119608Bz3 = this.LJII;
                if (c2119608Bz3 != null && (sb = c2119608Bz3.LIZIZ) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(errorCode);
                    sb.append(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    public final void LJFF(String eventName, boolean z) {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        long j5;
        String string;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        int i2;
        long j12;
        String str;
        StringBuilder sb;
        Long lValueOf;
        long j13;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZJ) {
            return;
        }
        C793560Uxr c793560Uxr = this.LJI;
        if (c793560Uxr != null) {
            C2119608Bz c2119608Bz = this.LJII;
            if (c2119608Bz != null) {
                lValueOf = Long.valueOf(c2119608Bz.LIZ);
            } else {
                lValueOf = null;
            }
            C797960VBv c797960VBv = this.LJIIIIZZ;
            if (c797960VBv != null && c797960VBv.LIZJ > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C797960VBv c797960VBv2 = this.LJIIIIZZ;
                if (c797960VBv2 != null) {
                    j13 = c797960VBv2.LIZJ;
                } else {
                    j13 = 0;
                }
                c793560Uxr.LIZJ = jCurrentTimeMillis - j13;
            } else if (c793560Uxr.LJ == 0 && lValueOf != null) {
                c793560Uxr.LIZJ = (System.currentTimeMillis() - this.LIZ) - lValueOf.longValue();
            } else {
                c793560Uxr.LIZJ = ((System.currentTimeMillis() - this.LIZ) - c793560Uxr.LIZIZ) - c793560Uxr.LIZ;
            }
        }
        C793650Uy0 c793650Uy0 = this.LJIILL;
        if (c793650Uy0 == null) {
            c793650Uy0 = new C793650Uy0();
        }
        c793650Uy0.LIZIZ(System.currentTimeMillis() - this.LIZ, "total_duration");
        c793650Uy0.LIZJ(Boolean.valueOf(this.LJ), "is_login");
        c793650Uy0.LIZLLL("login_type", this.LJIIIZ);
        C793560Uxr c793560Uxr2 = this.LJI;
        if (c793560Uxr2 != null) {
            j = c793560Uxr2.LIZ;
        } else {
            j = 0;
        }
        c793650Uy0.LIZIZ(j, "begin_to_login_request_duration");
        C793560Uxr c793560Uxr3 = this.LJI;
        if (c793560Uxr3 != null) {
            j2 = c793560Uxr3.LIZIZ;
        } else {
            j2 = 0;
        }
        c793650Uy0.LIZIZ(j2, "login_request_to_response_duration");
        C793560Uxr c793560Uxr4 = this.LJI;
        if (c793560Uxr4 != null) {
            j3 = c793560Uxr4.LIZLLL;
        } else {
            j3 = 0;
        }
        c793650Uy0.LIZIZ(j3, "login_save_cookie_duration");
        C793560Uxr c793560Uxr5 = this.LJI;
        if (c793560Uxr5 != null) {
            j4 = c793560Uxr5.LIZJ;
        } else {
            j4 = 0;
        }
        c793650Uy0.LIZIZ(j4, "login_response_to_success_duration");
        C793560Uxr c793560Uxr6 = this.LJI;
        int i3 = -1;
        if (c793560Uxr6 != null) {
            i = c793560Uxr6.LJ;
        } else {
            i = -1;
        }
        c793650Uy0.LIZ(i, "no_verification_required");
        C2119608Bz c2119608Bz2 = this.LJII;
        if (c2119608Bz2 != null) {
            j5 = c2119608Bz2.LIZ;
        } else {
            j5 = 0;
        }
        c793650Uy0.LIZIZ(j5, "begin_to_secondary_processing_begin_duration");
        C2119608Bz c2119608Bz3 = this.LJII;
        if (c2119608Bz3 == null || (sb = c2119608Bz3.LIZIZ) == null || (string = sb.toString()) == null) {
            string = "";
        }
        c793650Uy0.LIZLLL("error_code", string);
        c793650Uy0.LIZLLL("web_view_version", TTWebSdk.getLoadSoVersionCode());
        C797970VBw.LIZ();
        c793650Uy0.LIZ(C797970VBw.LIZIZ, "boot_cnt");
        C797960VBv c797960VBv3 = this.LJIIIIZZ;
        if (c797960VBv3 != null && c797960VBv3.LIZJ > 0) {
            if (c797960VBv3 != null) {
                j6 = c797960VBv3.LIZLLL;
            } else {
                j6 = 0;
            }
            c793650Uy0.LIZIZ(j6, "complex_login_request_to_response_duration");
            C797960VBv c797960VBv4 = this.LJIIIIZZ;
            if (c797960VBv4 != null) {
                j7 = c797960VBv4.LIZ;
            } else {
                j7 = 0;
            }
            c793650Uy0.LIZIZ(j7, "share_auth_total_duration");
            C797960VBv c797960VBv5 = this.LJIIIIZZ;
            if (c797960VBv5 != null) {
                j8 = c797960VBv5.LIZIZ;
            } else {
                j8 = 0;
            }
            c793650Uy0.LIZIZ(j8, "share_login_request_to_response_duration");
            C797960VBv c797960VBv6 = this.LJIIIIZZ;
            if (c797960VBv6 != null) {
                j9 = c797960VBv6.LJFF;
            } else {
                j9 = 0;
            }
            c793650Uy0.LIZIZ(j9, "client_jump_to_share_server_duration");
            C797960VBv c797960VBv7 = this.LJIIIIZZ;
            if (c797960VBv7 != null) {
                j10 = c797960VBv7.LJ;
            } else {
                j10 = 0;
            }
            c793650Uy0.LIZIZ(j10, "get_token_request_to_response_duration");
            C797960VBv c797960VBv8 = this.LJIIIIZZ;
            if (c797960VBv8 != null) {
                j11 = c797960VBv8.LJI;
            } else {
                j11 = 0;
            }
            c793650Uy0.LIZIZ(j11, "share_server_jump_to_client_duration");
            C797960VBv c797960VBv9 = this.LJIIIIZZ;
            if (c797960VBv9 != null) {
                i2 = c797960VBv9.LJIIIIZZ;
            } else {
                i2 = -1;
            }
            c793650Uy0.LIZ(i2, "share_server_is_cold_launch");
            C797960VBv c797960VBv10 = this.LJIIIIZZ;
            if (c797960VBv10 != null) {
                j12 = c797960VBv10.LJII;
            } else {
                j12 = 0;
            }
            c793650Uy0.LIZIZ(j12, "sdk_init_to_get_token_request_duration");
            C797960VBv c797960VBv11 = this.LJIIIIZZ;
            if (c797960VBv11 != null) {
                i3 = c797960VBv11.LJIIIZ;
            }
            c793650Uy0.LIZ(i3, "share_server_appid");
            C797960VBv c797960VBv12 = this.LJIIIIZZ;
            if (c797960VBv12 != null) {
                str = c797960VBv12.LJIIJ;
            } else {
                str = null;
            }
            c793650Uy0.LIZLLL("share_server_version", str);
        }
        if (Intrinsics.areEqual(this.LJIIIZ, "carrier_one_key")) {
            c793650Uy0.LIZJ(Boolean.valueOf(this.LJIIJ), "carrier_data_is_cache");
            c793650Uy0.LIZJ(Boolean.valueOf(this.LJIIJJI), "carrier_token_is_cache");
            c793650Uy0.LIZJ(Boolean.valueOf(this.LJIILIIL), "carrier_token_cache_is_prefetching");
            c793650Uy0.LIZLLL("carrier_token_cache_source", this.LJIIL);
        }
        if (Intrinsics.areEqual(this.LJIIIZ, "local_mobile")) {
            c793650Uy0.LIZJ(Boolean.valueOf(this.LJIILJJIL), "validate_token_is_cache");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginSuccessMonitorV2", "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginSuccessMonitorV2", "reportLoginSuccessDuration", "(Ljava/lang/String;Z)V", "0");
        AccountLog.LIZJ(eventName, c793650Uy0.LIZ.toString());
        if (z) {
            this.LIZ = 0L;
            this.LJI = null;
            this.LJII = null;
            this.LJIIIIZZ = null;
            this.LJIIIZ = null;
            this.LJIILL = null;
            this.LJIILJJIL = false;
            this.LIZJ = false;
            this.LJ = false;
        }
    }
}
