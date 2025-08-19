package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003050c6G {
    public static final /* synthetic */ int LJI = 0;
    public NearbyTabPopupMenuItemType LIZ;
    public String LIZIZ;
    public NearbyFeedStyle LIZJ;
    public NearbyCities.CityBean LIZLLL;
    public NearbyTabPopupMenuStyle LJ;
    public boolean LJFF;

    public C1003050c6G() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTabPopupMenuItemBean(type=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", feedStyle=");
        sb.append(this.LIZJ);
        sb.append(", cityBean=");
        sb.append(this.LIZLLL);
        sb.append(", darkStyle=");
        sb.append(this.LJ);
        sb.append(", needAnimation=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode3 + iHashCode) * 31;
        NearbyFeedStyle nearbyFeedStyle = this.LIZJ;
        if (nearbyFeedStyle != null) {
            iHashCode2 = nearbyFeedStyle.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        NearbyCities.CityBean cityBean = this.LIZLLL;
        if (cityBean != null) {
            iHashCode4 = cityBean.hashCode();
        }
        return ((i2 + iHashCode4) * 31) + this.LJ.hashCode();
    }

    public C1003050c6G(int i) {
        NearbyTabPopupMenuItemType type = NearbyTabPopupMenuItemType.COMM_CITY_BTN;
        NearbyTabPopupMenuStyle darkStyle = NearbyTabPopupMenuStyle.DARK;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
        this.LIZ = type;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = darkStyle;
        this.LJFF = false;
    }

    public final boolean equals(Object obj) {
        NearbyCities.CityBean cityBean;
        if (!(obj instanceof C1003050c6G)) {
            return false;
        }
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = this.LIZ;
        C1003050c6G c1003050c6G = (C1003050c6G) obj;
        if (nearbyTabPopupMenuItemType != c1003050c6G.LIZ || this.LJ != c1003050c6G.LJ) {
            return false;
        }
        int i = C1003080c6J.LIZ[nearbyTabPopupMenuItemType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                NearbyCities.CityBean cityBean2 = this.LIZLLL;
                if (cityBean2 == null || (cityBean = c1003050c6G.LIZLLL) == null) {
                    return false;
                }
                String name = cityBean2.getName();
                if (TextUtils.isEmpty(name)) {
                    name = cityBean2.currentPositionName;
                }
                String name2 = cityBean.getName();
                if (TextUtils.isEmpty(name2)) {
                    name2 = cityBean.currentPositionName;
                }
                return Intrinsics.areEqual(name, name2);
            }
            if (this.LIZJ != c1003050c6G.LIZJ) {
                return false;
            }
            return true;
        }
        return Intrinsics.areEqual(this.LIZIZ, c1003050c6G.LIZIZ);
    }
}
