package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753320vcN extends C1708580uSD {
    public final boolean b;
    public final AnnouncementInfo c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1753320vcN)) {
            return false;
        }
        C1753320vcN c1753320vcN = (C1753320vcN) obj;
        return this.b == c1753320vcN.b && Intrinsics.areEqual(this.c, c1753320vcN.c);
    }

    public final int hashCode() {
        int i = (this.b ? 1231 : 1237) * 31;
        AnnouncementInfo announcementInfo = this.c;
        return i + (announcementInfo == null ? 0 : announcementInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnouncementState(show=");
        sb.append(this.b);
        sb.append(", configInfo=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1753320vcN() {
        this(null, false);
    }

    public C1753320vcN(AnnouncementInfo announcementInfo, boolean z) {
        super(z);
        this.b = z;
        this.c = announcementInfo;
    }

    public static C1753320vcN LIZIZ(C1753320vcN c1753320vcN, boolean z, AnnouncementInfo announcementInfo, int i) {
        if ((i & 1) != 0) {
            z = c1753320vcN.b;
        }
        if ((i & 2) != 0) {
            announcementInfo = c1753320vcN.c;
        }
        c1753320vcN.getClass();
        return new C1753320vcN(announcementInfo, z);
    }
}
