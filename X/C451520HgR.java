package X;

import android.view.View;
import com.bytedance.notification.activity.BannerActivity;
import java.lang.ref.WeakReference;

/* renamed from: X.0HgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451520HgR {
    public static volatile C451520HgR LJI;
    public WeakReference<BannerActivity> LIZ;
    public WeakReference<View> LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;

    public static C451520HgR LIZ() {
        if (LJI == null) {
            synchronized (C451520HgR.class) {
                if (LJI == null) {
                    LJI = new C451520HgR();
                }
            }
        }
        return LJI;
    }
}
