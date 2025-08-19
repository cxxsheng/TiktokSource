package X;

import Y.AObjectS101S1100000_28;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;

/* renamed from: X.0l4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1347900l4T extends AbstractC1321470kNq<String> {
    public final /* synthetic */ C1347880l4R a;

    public C1347900l4T(C1347880l4R c1347880l4R) {
        this.a = c1347880l4R;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(String str) {
        String str2 = str;
        if (!this.a.q && !C20037113Li.LIZIZ().LJIIIZ) {
            if (NunkiOptAB.LIZ()) {
                NunkiKt.LIZJ("enable_music_widget_anim_degrade", new AObjectS101S1100000_28(this, str2, 1));
            } else {
                C1233220i5V.LIZ("enable_music_widget_anim_degrade", new AObjectS101S1100000_28(this, str2, 2));
            }
        }
    }
}
