package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.common.TEDefine$TEPublicFilter;

/* renamed from: X.0vpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761760vpz extends AbstractC1761770vq0 {
    public final String LIZIZ = "";

    public C1761760vpz() {
        this.LIZ = TEDefine$TEPublicFilter.VideoAnimation;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVideoAnimationFilter{res='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", startTime=");
        sb.append(0L);
        sb.append(", endTime=");
        sb.append(0L);
        sb.append(", useNewAnim=");
        sb.append(false);
        sb.append(", mAnimIn=");
        sb.append((Object) null);
        sb.append(", mAnimOut=");
        sb.append((Object) null);
        sb.append(", mAnimCombo=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
