package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* renamed from: X.0vcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753310vcM {
    public final AnnouncementInfo LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1753310vcM)) {
            return false;
        }
        C1753310vcM c1753310vcM = (C1753310vcM) obj;
        return Intrinsics.areEqual(this.LIZ, c1753310vcM.LIZ) && this.LIZIZ == c1753310vcM.LIZIZ;
    }

    public final int hashCode() {
        AnnouncementInfo announcementInfo = this.LIZ;
        return ((announcementInfo == null ? 0 : announcementInfo.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnounceMobFlag(config=");
        sb.append(this.LIZ);
        sb.append(", hasMobbed=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1753310vcM() {
        this(null, false);
    }

    public C1753310vcM(AnnouncementInfo announcementInfo, boolean z) {
        this.LIZ = announcementInfo;
        this.LIZIZ = z;
    }
}
