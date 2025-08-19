package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14M9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14M9 {
    public InterfaceC983050ba0 LIZ;
    public final Keva LIZIZ;
    public final HashSet<String> LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public boolean LJFF;

    public C14M9() {
        Keva repo = Keva.getRepo("hangout_pin_top_repo");
        this.LIZIZ = repo;
        this.LIZJ = new HashSet<>();
        String str = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(Calendar.getInstance().getTime());
        String str2 = "";
        int i = 0;
        if (repo.contains("hangout_consume_date_key") && Intrinsics.areEqual(repo.getString("hangout_consume_date_key", ""), str)) {
            i = repo.getInt("hangout_consume_cnt_key", 0);
        } else {
            repo.erase("hangout_consume_cnt_key");
            repo.erase("hangout_consume_date_key");
        }
        this.LJ = i;
        if (C20291714Lg.LIZJ) {
            if (C20291714Lg.LIZIZ) {
                str2 = "hangout_pin_top_panel_without_bubble";
            } else if (C20291714Lg.LIZ) {
                str2 = "hangout_pin_top_card";
            }
            InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
            if (pinTopAbility != null) {
                pinTopAbility.ym(str2, "homepage_hangout", new InterfaceC1006720cCB() { // from class: X.14MF
                    @Override // X.InterfaceC1006720cCB
                    public final void LIZ(PzPinTopTask pzPinTopTask, PinTopFailedReason reason, String str3) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        C14M9 c14m9 = this.LIZ;
                        c14m9.LIZ = null;
                        c14m9.LJFF = false;
                        if (pzPinTopTask == null || reason != PinTopFailedReason.SUCCESS || !Intrinsics.areEqual("homepage_hangout", pzPinTopTask.LJIIIIZZ("tab_id"))) {
                            return;
                        }
                        C14M9 c14m92 = this.LIZ;
                        if (c14m92.LIZIZ.contains("hangout_refused_key")) {
                            if (c14m92.LIZIZ.getLong("hangout_refused_key", -1L) < Calendar.getInstance().getTimeInMillis()) {
                                c14m92.LIZIZ.erase("hangout_refused_key");
                            } else {
                                return;
                            }
                        }
                        C14M9 c14m93 = this.LIZ;
                        c14m93.LJFF = true;
                        c14m93.LIZ = pzPinTopTask;
                    }
                });
            }
        }
    }

    public final void LIZ(String str) {
        if (str != null && str.length() != 0) {
            this.LIZJ.add(str);
        }
    }
}
