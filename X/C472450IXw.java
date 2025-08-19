package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472450IXw {
    public final GroupConfig LIZ = BdpTask.Companion.produceGroup();
    public final String LIZIZ = "draw_change";
    public long LIZJ;
    public float LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerScene:");
        sb.append(this.LIZIZ);
        sb.append(",changeTimeStamp:");
        sb.append(this.LIZJ);
        sb.append(", changeMultiplier:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }
}
