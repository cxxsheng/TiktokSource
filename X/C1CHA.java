package X;

import android.content.ComponentName;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CHA, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CHA {
    public final ComponentName LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    public abstract void LIZ(Intent intent);

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public C1CHA(ComponentName componentName) {
        this.LIZ = componentName;
    }

    public final void LIZIZ(int i) {
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            this.LIZJ = i;
        } else {
            if (this.LIZJ == i) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Given job ID ");
            sb.append(i);
            sb.append(" is different than previous ");
            sb.append(this.LIZJ);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
