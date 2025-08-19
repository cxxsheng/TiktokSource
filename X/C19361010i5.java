package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.monitorV3.PandaProfileMonitorReporter$report$1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* renamed from: X.10i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19361010i5 implements InterfaceC1023030ccU {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C1023040ccV LIZ;
    public C1023060ccX LIZIZ;
    public C1023060ccX LIZJ;
    public final JSONObject LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;

    @Override // X.InterfaceC1023030ccU
    public final void LIZ() {
        Intrinsics.checkNotNullParameter(this, "monitorV3");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PandaProfileMonitorReporter$report$1(this, null), 3, null);
    }

    public final void LIZIZ(int i) {
        C1023060ccX c1023060ccX;
        if (this.LJ != i) {
            return;
        }
        int i2 = this.LJI + 1;
        this.LJI = i2;
        if (i2 >= this.LJFF && (c1023060ccX = this.LIZJ) != null) {
            c1023060ccX.LIZ(null, "tab_image_load_finish");
            c1023060ccX.LIZJ();
        }
    }

    public final void LJI(boolean z) {
        int i;
        JSONObject jSONObject = this.LIZLLL;
        if (z) {
            i = 2;
        } else {
            i = 3;
        }
        C0LPC.LIZ("column_count", Integer.valueOf(i), jSONObject);
        this.LJII = z;
    }

    public final void LJ(Exception exc) {
        JSONObject jSONObject = this.LIZLLL;
        C10RI.LIZ.getClass();
        C0LPC.LIZ("header_error_code", Integer.valueOf(C10RI.LJI(exc)), jSONObject);
        C0LPC.LIZ("header_error_msg", C10RI.LJII(exc), this.LIZLLL);
        C1023060ccX c1023060ccX = this.LIZIZ;
        if (c1023060ccX == null) {
            return;
        }
        c1023060ccX.LIZ(null, "header_load_user_failed");
        c1023060ccX.LIZJ();
    }

    public final void LJIIIIZZ(boolean z) {
        if (z) {
            this.LIZ.LIZ(null, "event_start_get_cache_user");
            return;
        }
        if (this.LIZIZ == null) {
            C1023060ccX c1023060ccXLIZLLL = this.LIZ.LIZLLL("pipeline_user_request");
            this.LIZIZ = c1023060ccXLIZLLL;
            if (c1023060ccXLIZLLL != null) {
                c1023060ccXLIZLLL.LIZIZ();
                c1023060ccXLIZLLL.LIZ(null, "header_request_user");
            }
            if (this.LIZIZ != null && this.LIZJ != null) {
                C1023040ccV c1023040ccV = this.LIZ;
                if (c1023040ccV.LIZIZ <= 0) {
                    c1023040ccV.LJ = true;
                }
            }
        }
    }

    public final void LIZJ(C19361310i8 c19361310i8) {
        if (c19361310i8 == null) {
            return;
        }
        if (c19361310i8.LIZJ) {
            this.LIZ.LIZ(null, "event_load_post_tab_failed");
            return;
        }
        if (this.LJ == c19361310i8.LIZ) {
            JSONObject jSONObject = this.LIZLLL;
            C10RI c10ri = C10RI.LIZ;
            Exception exc = c19361310i8.LIZLLL;
            c10ri.getClass();
            C0LPC.LIZ("tab_error_code", Integer.valueOf(C10RI.LJI(exc)), jSONObject);
            C0LPC.LIZ("tab_error_msg", C10RI.LJII(c19361310i8.LIZLLL), this.LIZLLL);
            C1023060ccX c1023060ccX = this.LIZJ;
            if (c1023060ccX != null) {
                c1023060ccX.LIZ(c19361310i8, "tab_load_tab_failed");
                c1023060ccX.LIZJ();
            }
        }
    }

    public final void LIZLLL(C19361310i8 c19361310i8) {
        int i;
        C1023060ccX c1023060ccX;
        if (c19361310i8 == null) {
            return;
        }
        if (c19361310i8.LIZJ) {
            this.LIZ.LIZ(null, "event_load_post_tab_success");
            return;
        }
        if (this.LJ == c19361310i8.LIZ) {
            C1023060ccX c1023060ccX2 = this.LIZJ;
            if (c1023060ccX2 != null) {
                c1023060ccX2.LIZ(c19361310i8, "tab_load_tab_success");
            }
            int i2 = c19361310i8.LJ;
            if (c19361310i8.LIZ == 0 && this.LJII) {
                i = 2;
            } else {
                i = 6;
            }
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, i);
            this.LJFF = iCoerceAtMost;
            C0LPC.LIZ("image_count", Integer.valueOf(iCoerceAtMost), this.LIZLLL);
            if (this.LJFF == 0 && (c1023060ccX = this.LIZJ) != null) {
                c1023060ccX.LIZJ();
            }
        }
    }

    public final void LJII(C19361310i8 c19361310i8) {
        if (c19361310i8 == null) {
            return;
        }
        if (c19361310i8.LIZJ) {
            this.LIZ.LIZ(null, "event_start_post_tab_my");
            return;
        }
        if (this.LJ == c19361310i8.LIZ) {
            if (this.LIZJ == null) {
                C1023060ccX c1023060ccXLIZLLL = this.LIZ.LIZLLL("pipeline_tab_request");
                this.LIZJ = c1023060ccXLIZLLL;
                if (this.LIZIZ != null && c1023060ccXLIZLLL != null) {
                    C1023040ccV c1023040ccV = this.LIZ;
                    if (c1023040ccV.LIZIZ <= 0) {
                        c1023040ccV.LJ = true;
                    }
                }
            }
            C1023060ccX c1023060ccX = this.LIZJ;
            if (c1023060ccX != null) {
                c1023060ccX.LIZIZ();
                c1023060ccX.LIZ(null, "tab_start_request_tab");
            }
        }
    }

    public C19361010i5(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1023040ccV c1023040ccV = new C1023040ccV(scene);
        c1023040ccV.LJFF = this;
        this.LIZ = c1023040ccV;
        JSONObject jSONObject = new JSONObject();
        this.LIZLLL = jSONObject;
        C0LPC.LIZ("is_self", Integer.valueOf(z ? 1 : 0), jSONObject);
    }

    public final void LJFF(int i, boolean z) {
        if (this.LIZJ == null) {
            this.LJ = i;
            C0LPC.LIZ("landing_tab", Integer.valueOf(i), this.LIZLLL);
        } else if (this.LJ != i) {
            C0LPC.LIZ("actual_landing_tab", Integer.valueOf(i), this.LIZLLL);
        }
        if (z) {
            this.LIZ.LIZ(null, "event_load_cache_user_finished");
            return;
        }
        C1023060ccX c1023060ccX = this.LIZIZ;
        if (c1023060ccX == null) {
            return;
        }
        c1023060ccX.LIZ(null, "header_load_user_success");
    }
}
