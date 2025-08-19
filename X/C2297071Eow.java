package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import kotlin.ranges.IntRange;

/* renamed from: X.1Eow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297071Eow {
    public int LIZIZ;
    public RectF LIZLLL;
    public RectF LJ;
    public IntRange LJFF;
    public float LJI;
    public float LJII;
    public final DouIMTextView LJIIIIZZ;
    public final LinkedList<AbstractC2297081Eox> LIZ = new LinkedList<>();
    public float LIZJ = 0.0f;
    public boolean LJIIIZ = false;

    public final String toString() {
        String strRelease;
        LinkedList<AbstractC2297081Eox> linkedList = this.LIZ;
        if (linkedList != null && !linkedList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" range: [");
            sb.append(this.LIZ.get(0).LIZ);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.LIZ.getLast().LIZ);
            sb.append("]");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "range is null";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{lineIndex: ");
        sb2.append(this.LIZIZ);
        sb2.append(strRelease);
        sb2.append("}");
        return StringBuilderCache.release(sb2);
    }

    public C2297071Eow(DouIMTextView douIMTextView) {
        this.LJIIIIZZ = douIMTextView;
    }
}
