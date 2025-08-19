package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985240bdX implements InterfaceC983900bbN {
    public final int LIZ;
    public final InterfaceC973680bKt LIZIZ;
    public final C2Feed LIZJ;
    public int LJ;
    public final C985270bda LJI;
    public InterfaceC985130bdM LJII;
    public int LIZLLL = -1;
    public final CopyOnWriteArrayList<InterfaceC985390bdm> LJFF = new CopyOnWriteArrayList<>();

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0121  */
    @Override // X.InterfaceC983900bbN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C985290bdc LIZ() {
        /*
            Method dump skipped, instructions count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985240bdX.LIZ():X.0bdc");
    }

    @Override // X.InterfaceC983900bbN
    public final int LIZJ(String releaseType) {
        Object recycledViewPool;
        int iLIZIZ;
        Object obj;
        Object obj2;
        NearbyPageType pageType;
        NearbyPageType pageType2;
        NearbyPageType pageType3;
        NearbyPageType pageType4;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(releaseType, "releaseType");
        Iterator<InterfaceC985390bdm> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2Feed c2Feed = this.LIZJ;
        String string = null;
        if (c2Feed != null && (recyclerView = c2Feed.getRecyclerView()) != null) {
            recycledViewPool = recyclerView.getRecycledViewPool();
        } else {
            recycledViewPool = null;
        }
        if (recycledViewPool instanceof InterfaceC985370bdk) {
            iLIZIZ = ((InterfaceC985370bdk) recycledViewPool).LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release cost = ");
        sb.append(jCurrentTimeMillis2);
        CrashlyticsWrapper.log("NearbyC2FeedMemory", StringBuilderCache.release(sb));
        C985360bdj c985360bdj = new C985360bdj();
        InterfaceC973680bKt interfaceC973680bKt = this.LIZIZ;
        String str = ProfileManager.VERSION;
        String str2 = "0";
        if (interfaceC973680bKt == null || (pageType4 = interfaceC973680bKt.getPageType()) == null || !C975920bOV.LIZ(pageType4)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        InterfaceC973680bKt interfaceC973680bKt2 = this.LIZIZ;
        if (interfaceC973680bKt2 == null || (pageType3 = interfaceC973680bKt2.getPageType()) == null || !C975920bOV.LIZ(pageType3) || !NearbyC2MultiTabOptExperiment.LIZLLL()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        InterfaceC973680bKt interfaceC973680bKt3 = this.LIZIZ;
        if (interfaceC973680bKt3 != null && (pageType2 = interfaceC973680bKt3.getPageType()) != null) {
            if (!C975920bOV.LIZ(pageType2) || !NearbyC2MultiTabOptExperiment.LIZJ().LJI()) {
                str = "0";
            }
            str2 = str;
        }
        Pair[] pairArr = new Pair[9];
        InterfaceC973680bKt interfaceC973680bKt4 = this.LIZIZ;
        if (interfaceC973680bKt4 != null && (pageType = interfaceC973680bKt4.getPageType()) != null) {
            string = Integer.valueOf(pageType.getServerCode()).toString();
        }
        pairArr[0] = TuplesKt.to("page_type", string);
        pairArr[1] = TuplesKt.to("release_type", releaseType);
        pairArr[2] = TuplesKt.to("release_count", String.valueOf(iLIZIZ));
        pairArr[3] = TuplesKt.to("release_cost", String.valueOf(jCurrentTimeMillis2));
        pairArr[4] = TuplesKt.to("lynx_count", String.valueOf(iLIZIZ));
        pairArr[5] = TuplesKt.to("tab_id", String.valueOf(this.LIZ));
        pairArr[6] = TuplesKt.to("is_multi_tab", obj);
        pairArr[7] = TuplesKt.to("is_share_recycled_pool", obj2);
        pairArr[8] = TuplesKt.to("is_share_prerender_pool", str2);
        c985360bdj.LIZLLL(MapsKt__MapsKt.mutableMapOf(pairArr), NearbyMonitorParameterType.CATEGORY);
        c985360bdj.report();
        Iterator<InterfaceC985390bdm> it2 = this.LJFF.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(releaseType);
        }
        this.LJ += iLIZIZ;
        this.LIZLLL = iLIZIZ;
        return iLIZIZ;
    }

    public C985240bdX(int i, InterfaceC973680bKt interfaceC973680bKt, C2Feed c2Feed) {
        NearbyPageType pageType;
        this.LIZ = i;
        this.LIZIZ = interfaceC973680bKt;
        this.LIZJ = c2Feed;
        if (interfaceC973680bKt != null) {
            pageType = interfaceC973680bKt.getPageType();
        } else {
            pageType = null;
        }
        if (NearbyC2FeedMemoryUploadExp.LIZ(pageType) || NearbyC2FeedMemoryDetailUploadExp.LIZ(pageType)) {
            this.LJI = new C985270bda(interfaceC973680bKt, c2Feed);
        }
    }
}
