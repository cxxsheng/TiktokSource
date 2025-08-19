package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basic.ui.CustomTabLayout;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983450bae {
    public final int LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public final MutableLiveData<Integer> LJFF;
    public final MutableLiveData<Boolean> LJI;
    public boolean LJII;
    public final NearbyPageType LJIIIIZZ;
    public boolean LJIIIZ;
    public final AppBarLayout LJIIJ;
    public final MutableLiveData<NearbyC2FeedData<NearbyC2CardData>> LJIIJJI;
    public final MutableLiveData<C973470bKY> LJIIL;
    public final List<NearbyC2CardData> LJIILIIL;
    public final InterfaceC983120ba7 LJIILJJIL;
    public FeedTabInfo LJIILL;
    public int LJIILLIIL;
    public final CustomTabLayout LJIIZILJ;
    public final MutableLiveData<C1690660tzJ> LJIJ;
    public final MutableLiveData<C1690660tzJ> LJIJI;

    public C983450bae() {
        throw null;
    }

    public final boolean LIZ() {
        C970840bGJ c970840bGJ = GrouponFeedUsingSaasExperiment.LIZ;
        if (GrouponFeedUsingSaasExperiment.LIZ(this.LJIIIIZZ)) {
            if (this.LJII || this.LJIIL.getValue() == null) {
                return true;
            }
            return false;
        }
        if (this.LJII || this.LJIIJJI.getValue() == null) {
            return true;
        }
        return false;
    }

    public C983450bae(int i, String tabName, boolean z, boolean z2, NearbyPageType nearbyPageType, boolean z3, AppBarLayout appBarLayout, InterfaceC983120ba7 interfaceC983120ba7, CustomTabLayout customTabLayout, int i2) {
        MutableLiveData<Integer> selectTabId;
        MutableLiveData<Boolean> isVisibleToUser;
        MutableLiveData<NearbyC2FeedData<NearbyC2CardData>> feedData;
        MutableLiveData<C973470bKY> saasData;
        ArrayList dataList;
        NearbyPageType pageType = nearbyPageType;
        boolean z4 = z2;
        AppBarLayout appBarLayout2 = appBarLayout;
        boolean z5 = z3;
        CustomTabLayout customTabLayout2 = customTabLayout;
        InterfaceC983120ba7 interfaceC983120ba72 = interfaceC983120ba7;
        boolean z6 = (i2 & 4) != 0 ? false : z;
        if ((i2 & 32) != 0) {
            selectTabId = new MutableLiveData<>();
        } else {
            selectTabId = null;
        }
        if ((i2 & 64) != 0) {
            isVisibleToUser = new MutableLiveData<>();
        } else {
            isVisibleToUser = null;
        }
        z4 = (i2 & 128) != 0 ? true : z4;
        pageType = (i2 & 256) != 0 ? NearbyPageType.TAB_GROUP_BUY : pageType;
        z5 = (i2 & 512) != 0 ? false : z5;
        appBarLayout2 = (i2 & 1024) != 0 ? null : appBarLayout2;
        if ((i2 & 2048) != 0) {
            feedData = new MutableLiveData<>();
        } else {
            feedData = null;
        }
        if ((i2 & 4096) != 0) {
            saasData = new MutableLiveData<>();
        } else {
            saasData = null;
        }
        if ((i2 & 8192) != 0) {
            dataList = new ArrayList();
        } else {
            dataList = null;
        }
        interfaceC983120ba72 = (i2 & 16384) != 0 ? null : interfaceC983120ba72;
        customTabLayout2 = (i2 & 131072) != 0 ? null : customTabLayout2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(selectTabId, "selectTabId");
        Intrinsics.checkNotNullParameter(isVisibleToUser, "isVisibleToUser");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(feedData, "feedData");
        Intrinsics.checkNotNullParameter(saasData, "saasData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = i;
        this.LIZIZ = tabName;
        this.LIZJ = z6;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = selectTabId;
        this.LJI = isVisibleToUser;
        this.LJII = z4;
        this.LJIIIIZZ = pageType;
        this.LJIIIZ = z5;
        this.LJIIJ = appBarLayout2;
        this.LJIIJJI = feedData;
        this.LJIIL = saasData;
        this.LJIILIIL = dataList;
        this.LJIILJJIL = interfaceC983120ba72;
        this.LJIILL = null;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = customTabLayout2;
        this.LJIJ = new MutableLiveData<>();
        this.LJIJI = new MutableLiveData<>();
    }
}
