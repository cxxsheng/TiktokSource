package androidx.transition;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes7.dex */
public class Scene {
    public final int LIZ = -1;
    public final ViewGroup LIZIZ;
    public final View LIZJ;

    public final void LIZ() {
        if (this.LIZ > 0 || this.LIZJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
            if (this.LIZ > 0) {
                LayoutInflater.from(null).inflate(this.LIZ, this.LIZIZ);
            } else {
                this.LIZIZ.addView(this.LIZJ);
            }
        }
        this.LIZIZ.setTag(R.id._05n_res_0x7f0ab073, this);
    }

    public Scene(ViewGroup viewGroup, View view) {
        this.LIZIZ = viewGroup;
        this.LIZJ = view;
    }
}
