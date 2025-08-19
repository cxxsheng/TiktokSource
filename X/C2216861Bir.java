package X;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.WindowManager;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.util.ReaderLog;

/* renamed from: X.1Bir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216861Bir {
    public final FramePager LIZ;
    public int LIZIZ;
    public float LJ;
    public ValueAnimator LJFF;
    public int LJI;
    public int LIZJ = 3;
    public long LIZLLL = SystemClock.elapsedRealtime();
    public long LJII = -1;

    public C2216861Bir(FramePager framePager) {
        this.LIZ = framePager;
        int refreshRate = (int) ((WindowManager) framePager.getContext().getApplicationContext().getSystemService("window")).getDefaultDisplay().getRefreshRate();
        this.LJI = refreshRate;
        ReaderLog.i("屏幕刷新率为: %dHz", Integer.valueOf(refreshRate));
    }
}
