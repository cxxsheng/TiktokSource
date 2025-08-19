package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.0LDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543700LDx {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public ArrayList<C543660LDt> LIZLLL;
    public ArrayList<C543620LDp> LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleObject{title='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append("shortTitle=");
        sb.append(this.LIZJ);
        sb.append(", hashtagTitleMarkers=");
        sb.append(this.LIZLLL);
        sb.append(", mentionTitleMarkers=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C543670LDu c543670LDu) {
        if (!c543670LDu.LIZ()) {
            return;
        }
        if (c543670LDu instanceof C543660LDt) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new ArrayList<>();
            }
            this.LIZLLL.add(c543670LDu);
        } else if (c543670LDu instanceof C543620LDp) {
            if (this.LJ == null) {
                this.LJ = new ArrayList<>();
            }
            this.LJ.add(c543670LDu);
        }
    }
}
