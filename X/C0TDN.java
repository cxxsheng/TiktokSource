package X;

import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDN {
    public final SettingGroup LIZ;
    public final List<C0TE5> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TDN) {
            return CheckNpe.checkEqual(((C0TDN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdvanceSettingsPanel$SettingGroupDataHolder:%s,%s", LIZ());
    }

    public C0TDN(SettingGroup group, List<C0TE5> settings) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ = group;
        this.LIZIZ = settings;
    }
}
