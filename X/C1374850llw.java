package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;

/* renamed from: X.0llw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374850llw {
    public Object LIZ;
    public Drawable LIZIZ;
    public CharSequence LIZJ;
    public View LJ;
    public TabLayout LJI;
    public C2235331CUe LJII;
    public int LIZLLL = -1;
    public boolean LJFF = true;

    public final void LIZJ() {
        C2235331CUe c2235331CUe = this.LJII;
        if (c2235331CUe != null) {
            c2235331CUe.LIZ();
        }
    }

    public final void LIZIZ() {
        TabLayout tabLayout = this.LJI;
        if (tabLayout != null) {
            tabLayout.selectTab(this);
            return;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    public final boolean LIZ() {
        TabLayout tabLayout = this.LJI;
        if (tabLayout != null) {
            if ((this.LJFF || this.LIZLLL != -1) && tabLayout.getSelectedTabPosition() == this.LIZLLL) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }
}
