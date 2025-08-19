package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBgColorHelper;
import java.lang.ref.WeakReference;

/* renamed from: X.0gdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177310gdK {
    public ViewGroup LIZ;
    public View LIZIZ;
    public ViewGroup LIZJ;
    public ViewGroup LIZLLL;
    public EditText LJ;
    public View LJFF;
    public TextView LJI;
    public ViewGroup LJII;
    public ViewGroup LJIIIIZZ;
    public DmtTabLayout LJIIIZ;
    public ImageView LJIIJ;
    public ImageView LJIIJJI;
    public ImageButton LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;
    public View LJIILL;
    public C1179550ggw LJIILLIIL;
    public ViewGroup LJIIZILJ;
    public Activity LJIJ;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public Drawable LJJIIZ;
    public Drawable LJJIIZI;
    public Drawable LJJIJ;
    public Drawable LJJIJIIJI;
    public Drawable LJJIJIIJIL;
    public Drawable LJJIJIL;
    public Drawable LJJIJL;
    public Drawable LJJIJLIJ;
    public int LJJIL;
    public int LJJIZ;
    public ScrollBgColorHelper LJJJ;
    public C1176820gcX LJJJI;
    public C1176590gcA LJJJIL;
    public C1176620gcD LJJJJ;
    public C1176440gbv LJJJJI;
    public C1177270gdG LJJJJIZL;
    public C1177340gdN LJJJJJ;
    public C1177320gdL LJJJJJL;
    public C1177330gdM LJJJJL;
    public C1177300gdJ LJJJJLI;
    public final C1185720gqt LJIJI = new C1185720gqt();
    public String LJJJJLL = "";

    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    public final void LIZ(int i) {
        PropertyManager propertyManager;
        FragmentActivity fragmentActivity;
        C1176820gcX c1176820gcX = this.LJJJI;
        if (c1176820gcX != null) {
            c1176820gcX.LIZIZ = Integer.valueOf(i);
        }
        ScrollBgColorHelper scrollBgColorHelper = this.LJJJ;
        if (scrollBgColorHelper != null && (propertyManager = scrollBgColorHelper.h) != null) {
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJI});
            propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJL});
            WeakReference<FragmentActivity> weakReference = propertyManager.a;
            if (weakReference != null) {
                fragmentActivity = weakReference.get();
            } else {
                fragmentActivity = null;
            }
            if (!C0Z8X.LIZ(fragmentActivity)) {
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJIL});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJ});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJI});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJIZL});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJJ});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJJL});
                propertyManager.Yk1(true, new InterfaceC1177720gdz[]{this.LJJJJLI});
            }
        }
    }
}
