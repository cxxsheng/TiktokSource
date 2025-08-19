package X;

import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitSwitchTabPref;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NfB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603620NfB {
    public final C603350Nek LIZ;

    public final C603250Nea LIZIZ() {
        return this.LIZ.uH();
    }

    public final TabkitSwitchTabPref LIZ() {
        C603290Nee c603290Nee = LIZIZ().D;
        if (c603290Nee != null) {
            return c603290Nee.LIZJ(this.LIZ.wV());
        }
        return null;
    }

    public C603620NfB(C603350Nek tabFragment) {
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.LIZ = tabFragment;
    }

    public final void LIZJ(String key, Long l) {
        TabkitFirstFramePref tabkitFirstFramePref;
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZ.j) {
            C603290Nee c603290Nee = LIZIZ().D;
            if (c603290Nee != null && (tabkitFirstFramePref = c603290Nee.LIZIZ) != null) {
                tabkitFirstFramePref.recordTime(key, l);
                return;
            }
            return;
        }
        TabkitSwitchTabPref tabkitSwitchTabPrefLIZ = LIZ();
        if (tabkitSwitchTabPrefLIZ == null) {
            return;
        }
        tabkitSwitchTabPrefLIZ.recordTime(key, l);
    }
}
