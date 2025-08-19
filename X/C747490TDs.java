package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747490TDs {
    public final PublishSettingName LIZ;
    public final DisplayPosition LIZIZ;
    public final Integer LIZJ;
    public final C747500TDt LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747490TDs)) {
            return false;
        }
        C747490TDs c747490TDs = (C747490TDs) obj;
        return this.LIZ == c747490TDs.LIZ && this.LIZIZ == c747490TDs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c747490TDs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c747490TDs.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingItemPerformanceMobData(name=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(", performanceMobData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C747490TDs(PublishSettingName name, DisplayPosition position, Integer num, C747500TDt performanceMobData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(performanceMobData, "performanceMobData");
        this.LIZ = name;
        this.LIZIZ = position;
        this.LIZJ = num;
        this.LIZLLL = performanceMobData;
    }
}
