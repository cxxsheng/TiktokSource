package X;

import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TE5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TE5 {
    public final int LIZ;
    public final BasePublishSettingItem<?> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TE5) {
            return CheckNpe.checkEqual(((C0TE5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdvanceSettingsPanel$SettingItemDataHolder:%s,%s", LIZ());
    }

    public C0TE5(int i, BasePublishSettingItem<?> setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.LIZ = i;
        this.LIZIZ = setting;
    }
}
