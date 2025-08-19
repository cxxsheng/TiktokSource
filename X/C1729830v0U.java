package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelItemBadge;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.PlayPanelMatchParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729830v0U {
    public final int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public List<PlayPanelMatchParam> LJFF;
    public String LJI;
    public List<PlayPanelMatchParam> LJII;
    public final String LJIIIIZZ;
    public AbstractC1722200uoB LJIIIZ;
    public Float LJIIJ;
    public boolean LJIIJJI;
    public FeaturePanelItemBadge LJIIL;
    public boolean LJIILIIL;

    public C1729830v0U() {
        this(0);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channelType=");
        sb.append(this.LIZ);
        sb.append(", key='");
        sb.append(this.LIZIZ);
        sb.append("', text='");
        sb.append(this.LJ);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public C1729830v0U(int i) {
        this.LIZ = i;
        this.LIZIZ = "";
        this.LJ = "";
        this.LJI = "";
        this.LJIIIIZZ = "";
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1729830v0U)) {
            return false;
        }
        C1729830v0U other = (C1729830v0U) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(this.LJ, other.LJ) || !Intrinsics.areEqual(this.LIZJ, other.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, other.LIZLLL) || !Intrinsics.areEqual(this.LJIIIIZZ, other.LJIIIIZZ) || !Intrinsics.areEqual(this.LJI, other.LJI)) {
            return false;
        }
        return true;
    }
}
