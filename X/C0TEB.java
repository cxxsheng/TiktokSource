package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEB {
    public final SettingUseDataMonitor.SettingUseMode LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TEB)) {
            return false;
        }
        C0TEB c0teb = (C0TEB) obj;
        return this.LIZ == c0teb.LIZ && Intrinsics.areEqual(this.LIZIZ, c0teb.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingUseMobData(useMode=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TEB(SettingUseDataMonitor.SettingUseMode useMode, String str) {
        Intrinsics.checkNotNullParameter(useMode, "useMode");
        this.LIZ = useMode;
        this.LIZIZ = str;
    }
}
