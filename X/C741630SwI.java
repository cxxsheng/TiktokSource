package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.vesdk.VEEditor;
import java.util.Locale;

/* renamed from: X.0SwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741630SwI implements InterfaceC741640SwJ {
    public VEEditor.VEState LIZ;
    public final /* synthetic */ C2182511ANa LIZIZ;

    public C741630SwI(C2182511ANa c2182511ANa) {
        this.LIZIZ = c2182511ANa;
    }

    public final void LIZ(int i, int i2, int i3) {
        C715290Ruu c715290RuuLIZLLL;
        C2182511ANa c2182511ANa;
        FragmentActivity fragmentActivity;
        C2182511ANa c2182511ANa2 = this.LIZIZ;
        if (c2182511ANa2.LJJIFFI == null) {
            return;
        }
        if (c2182511ANa2.LIZ.shareToDailySupportStreamEdit() && (fragmentActivity = (c2182511ANa = this.LIZIZ).LJJIJIL) != null && c2182511ANa.LIZ.canvasVideoData != null && !NetworkUtils.isNetworkAvailable(fragmentActivity) && !C542480L9f.LIZ.get(this.LIZIZ.LIZ.canvasVideoData.firstPath()).LJ) {
            if (i3 == 2 && this.LIZ == VEEditor.VEState.STARTED) {
                this.LIZIZ.LJIIJ();
                this.LIZ = null;
            }
            FragmentActivity fragmentActivity2 = this.LIZIZ.LJJIJIL;
            CreativeStyleToastFactory.LIZJ(fragmentActivity2, fragmentActivity2.getString(R.string.__res_0x7f1186b7));
            C1G59.LIZJ(C1776250wDM.LIZIZ, "storyOptimize stream edit skip seek when no network");
            return;
        }
        if (i2 == 1) {
            long j = i;
            long jLIZ = this.LIZIZ.LJJII.LIZ(j);
            if (i3 == 1) {
                this.LIZ = this.LIZIZ.LJJIFFI.getState();
                c715290RuuLIZLLL = C715290Ruu.LIZIZ(jLIZ);
            } else if (i3 == 3) {
                c715290RuuLIZLLL = C715290Ruu.LIZIZ(jLIZ);
            } else if (i3 == 2) {
                c715290RuuLIZLLL = C715290Ruu.LIZLLL(jLIZ);
            } else {
                throw new AssertionError();
            }
            this.LIZIZ.LIZLLL.setValue(c715290RuuLIZLLL);
            C1G59.LIZJ(C1776250wDM.LIZIZ, String.format(Locale.getDefault(), "se-effect VEEffectSeekLayout->onSeek: type: %d, action: %d, time: %d, seekTo: %d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i), Long.valueOf(jLIZ)));
            C2182511ANa c2182511ANa3 = this.LIZIZ;
            C1ANW c1anw = c2182511ANa3.LJJJI;
            c1anw.LIZIZ = jLIZ;
            c1anw.LIZJ = j;
            if (i3 == 2 && this.LIZ == VEEditor.VEState.STARTED) {
                c2182511ANa3.LJIIJ();
                this.LIZ = null;
            }
        }
    }
}
