package X;

import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import com.bytedance.jarvis.experiencemap.deprecated.usersense.touch.ShadowScroll;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0XLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC851530XLw<T extends ViewGroup> {
    public final RenamedArrayMap a;
    public long b = -1;
    public long c = -1;
    public long d = -1;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZLLL();

    private String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.c);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public AbstractC851530XLw(T t2) {
        if (t2 != null) {
            RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            this.a = renamedArrayMap;
            renamedArrayMap.put("id", String.valueOf(t2.getId()));
            renamedArrayMap.put("vName", t2.getClass().getName());
        }
    }

    public final void LJ(int i) {
        if (C1261570ipE.LIZIZ() && C1261510ip8.LIZIZ) {
            LIZ();
            if (i == 1) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.b > 0 || this.c > 0 || this.d > 0) {
                    ShadowScroll shadowScrollLIZ = ShadowScroll.LIZ();
                    String strLIZJ = LIZJ();
                    RenamedArrayMap renamedArrayMap = this.a;
                    shadowScrollLIZ.getClass();
                    C1261570ipE.LJ(C1282220jMX.LJJIIJZLJL, jCurrentTimeMillis, strLIZJ, renamedArrayMap);
                    this.b = -1L;
                    this.c = -1L;
                    this.d = -1L;
                }
                this.b = jCurrentTimeMillis;
                return;
            }
            LIZLLL();
            if (i == 2) {
                this.c = System.currentTimeMillis();
                return;
            }
            LIZIZ();
            if (i != 0) {
                return;
            }
            this.d = System.currentTimeMillis();
            ShadowScroll shadowScrollLIZ2 = ShadowScroll.LIZ();
            String strLIZJ2 = LIZJ();
            long j = this.d;
            RenamedArrayMap renamedArrayMap2 = this.a;
            shadowScrollLIZ2.getClass();
            C1261570ipE.LJ(C1282220jMX.LJJIIJZLJL, j, strLIZJ2, renamedArrayMap2);
            this.b = -1L;
            this.c = -1L;
            this.d = -1L;
        }
    }
}
