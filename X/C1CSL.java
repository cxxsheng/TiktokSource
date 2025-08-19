package X;

import android.animation.TimeInterpolator;
import android.view.Choreographer;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1CSL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CSL implements Choreographer.FrameCallback {
    public float e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public ArrayList<C1CSN> j;
    public long a = 300;
    public long b = 16;
    public long c = -1;
    public boolean d = true;
    public TimeInterpolator k = new DecelerateInterpolator();

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.c < 0) {
            this.c = jCurrentTimeMillis;
        }
        long jMax = Math.max(jCurrentTimeMillis, this.c);
        if (!this.d) {
            float fMin = Math.min(Math.max((jMax - this.c) / this.a, 0.0f), 1.0f);
            float interpolation = this.k.getInterpolation(fMin);
            this.e = interpolation;
            this.h = (int) (this.f + ((this.g - r6) * interpolation));
            ArrayList<C1CSN> arrayList = this.j;
            if (arrayList != null && this.i) {
                Iterator<C1CSN> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(this);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animateBasedOnTime: mValue = ");
            sb.append(this.h);
            sb.append(", mCurrentFraction = ");
            sb.append(this.e);
            sb.append(", fraction = ");
            sb.append(fMin);
            Log.d("RTViewPagerFake", StringBuilderCache.release(sb));
            if (fMin >= 1.0f || this.h == this.g) {
                this.c = -1L;
                this.d = true;
                boolean z = this.i;
                this.i = false;
                ArrayList<C1CSN> arrayList2 = this.j;
                if (arrayList2 != null && z) {
                    Iterator<C1CSN> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onScrollEnd();
                    }
                    return;
                }
                return;
            }
        }
        if (this.b > 16) {
            Choreographer.getInstance().postFrameCallbackDelayed(this, this.b);
        } else {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public final void LIZ(int i, int i2, int i3) {
        if (this.d) {
            Choreographer.getInstance().postFrameCallback(this);
        }
        this.f = i;
        this.g = i2;
        this.a = i3;
        this.d = false;
        this.c = System.currentTimeMillis();
        boolean z = this.i;
        this.i = true;
        ArrayList<C1CSN> arrayList = this.j;
        if (arrayList != null && !z) {
            Iterator<C1CSN> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onScrollStart();
            }
        }
    }
}
