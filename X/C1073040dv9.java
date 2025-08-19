package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073040dv9 {
    public final String LIZ;
    public final TabLandGuideTriggerEventType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1073040dv9)) {
            return false;
        }
        C1073040dv9 c1073040dv9 = (C1073040dv9) obj;
        return Intrinsics.areEqual(this.LIZ, c1073040dv9.LIZ) && this.LIZIZ == c1073040dv9.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TabLandGuideTriggerEventType tabLandGuideTriggerEventType = this.LIZIZ;
        return iHashCode + (tabLandGuideTriggerEventType != null ? tabLandGuideTriggerEventType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideVideoConsumeActionEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1073040dv9(String str, TabLandGuideTriggerEventType tabLandGuideTriggerEventType) {
        this.LIZ = str;
        this.LIZIZ = tabLandGuideTriggerEventType;
    }
}
