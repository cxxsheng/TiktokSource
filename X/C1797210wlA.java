package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import java.util.ArrayList;

/* renamed from: X.0wlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797210wlA {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public int LJ = ReenterGuideHelper.DEFAULT_COUNT;
    public int LJII = -1;
    public final ArrayList<String> LJFF = new ArrayList<>();
    public int LJI = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{image: ");
        sb.append(this.LIZ);
        sb.append(",count: ");
        sb.append(this.LJ);
        sb.append(",title: ");
        sb.append(this.LIZIZ);
        sb.append(",buttonColor: ");
        sb.append(this.LIZJ);
        sb.append(",buttonText: ");
        sb.append(this.LIZLLL);
        sb.append("blackList: ");
        sb.append(this.LJFF.toString());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
