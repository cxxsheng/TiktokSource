package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEA {
    public final PublishSettingName LIZ;
    public final DisplayPosition LIZIZ;
    public final Integer LIZJ;
    public final C747530TDw LIZLLL;
    public final C0TEB LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TEA)) {
            return false;
        }
        C0TEA c0tea = (C0TEA) obj;
        return this.LIZ == c0tea.LIZ && this.LIZIZ == c0tea.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0tea.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tea.LIZLLL) && Intrinsics.areEqual(this.LJ, c0tea.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingItemUseMobData(name=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(", actionMobData=");
        sb.append(this.LIZLLL);
        sb.append(", useMobData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TEA(PublishSettingName name, DisplayPosition position, Integer num, C747530TDw actionMobData, C0TEB useMobData) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(actionMobData, "actionMobData");
        Intrinsics.checkNotNullParameter(useMobData, "useMobData");
        this.LIZ = name;
        this.LIZIZ = position;
        this.LIZJ = num;
        this.LIZLLL = actionMobData;
        this.LJ = useMobData;
    }
}
