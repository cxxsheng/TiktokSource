package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.1HgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368291HgW {
    public static final C2368291HgW LJIJJ = new C2368291HgW();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public boolean LJII;
    public WeakReference<View> LJIIJ;
    public String LJIIJJI;
    public String LJIIIIZZ = "none";
    public String LJIIIZ = "default";
    public int LJIIL = -1;
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;
    public int LJIILL = -1;
    public int LJIILLIIL = -1;
    public int LJIIZILJ = -1;
    public long LJIJ = -1;
    public long LJIJI = -1;

    public final void LIZJ() {
        if (this.LJIJ < 0) {
            this.LJIJ = System.currentTimeMillis();
        }
    }

    public final String LIZ() {
        View view;
        Context context;
        WeakReference<View> weakReference = this.LJIIJ;
        if (weakReference == null || (view = weakReference.get()) == null || (context = view.getContext()) == null) {
            return null;
        }
        return context.getClass().getSimpleName();
    }

    public final String LIZIZ() {
        if (this.LIZ == null) {
            if (!TextUtils.isEmpty(this.LIZIZ)) {
                this.LIZ = this.LIZIZ;
            } else if (!TextUtils.isEmpty(this.LIZJ)) {
                this.LIZ = this.LIZJ;
            } else if (!TextUtils.isEmpty(this.LIZLLL)) {
                this.LIZ = this.LIZLLL;
            } else if (!TextUtils.isEmpty(this.LJFF)) {
                this.LIZ = this.LJFF;
            } else if (!TextUtils.isEmpty(this.LJ)) {
                this.LIZ = this.LJ;
            } else if (!TextUtils.isEmpty(LIZ())) {
                this.LIZ = LIZ();
            } else {
                this.LIZ = this.LJIIJJI;
            }
        }
        return this.LIZ;
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieErrorInfo: asset_name:");
        sb.append(this.LIZIZ);
        sb.append(" raw_res:");
        sb.append(this.LIZJ);
        sb.append(" url:");
        sb.append(this.LIZLLL);
        sb.append(" nm:");
        sb.append(this.LJ);
        sb.append(" async_draw:");
        sb.append(this.LJII);
        sb.append(" view_class_name:");
        sb.append(this.LJIIJJI);
        sb.append(" context:");
        sb.append(LIZ());
        sb.append(" image_asset_folder:");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
