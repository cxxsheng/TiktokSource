package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.tab.HotTabColorType;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTD {
    public final String LIZ;
    public final String LIZIZ;
    public final Pair<String, String> LIZJ;
    public final Pair<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0BTD)) {
            return false;
        }
        C0BTD c0btd = (C0BTD) obj;
        return Intrinsics.areEqual(this.LIZ, c0btd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0btd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0btd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0btd.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabStruct(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabTitle=");
        sb.append(this.LIZIZ);
        sb.append(", selectedIcon=");
        sb.append(this.LIZJ);
        sb.append(", unselectedIcon=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ(boolean z, HotTabColorType colorType) {
        String second;
        String first;
        Intrinsics.checkNotNullParameter(colorType, "colorType");
        if (z) {
            if (TiktokSkinHelper.isNightMode()) {
                first = this.LIZJ.getSecond();
            } else {
                first = this.LIZJ.getFirst();
            }
            return first;
        }
        if (colorType == HotTabColorType.LIGHT) {
            second = this.LIZLLL.getFirst();
        } else {
            second = this.LIZLLL.getSecond();
        }
        return second;
    }

    public C0BTD(String str, String str2, Pair<String, String> selectedIcon, Pair<String, String> unselectedIcon) {
        Intrinsics.checkNotNullParameter(selectedIcon, "selectedIcon");
        Intrinsics.checkNotNullParameter(unselectedIcon, "unselectedIcon");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = selectedIcon;
        this.LIZLLL = unselectedIcon;
    }
}
