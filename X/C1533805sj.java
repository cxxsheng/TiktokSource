package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1533805sj {
    public boolean LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public float LJ;

    public C1533805sj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = 20;
        this.LIZIZ = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && !this.LIZJ && this.LIZ) {
                    if (Math.abs(this.LJ - motionEvent.getX()) < Math.abs(motionEvent.getY() - this.LIZLLL) && Math.abs(motionEvent.getY() - this.LIZLLL) > this.LIZIZ) {
                        z = true;
                    }
                    this.LIZJ = z;
                    return;
                }
                return;
            }
            if (!this.LIZJ || !this.LIZ) {
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            this.LIZ = false;
            return;
        }
        this.LJ = motionEvent.getX();
        this.LIZLLL = motionEvent.getY();
        this.LIZJ = false;
        this.LIZ = C1713006gX.LIZLLL().LJ().isRecording();
    }
}
