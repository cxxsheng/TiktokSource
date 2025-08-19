package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabFeedLynxHolderReleaseExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985230bdW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(int i, int i2) {
        if (i >= 0) {
            return i2 >= 0 ? i - i2 : i;
        }
        return -1;
    }

    @JvmStatic
    public static final int LJ(int i, int i2) {
        if (i >= 0) {
            return i2 >= 0 ? i + i2 : i;
        }
        if (i2 >= 0) {
            return i2;
        }
        return -1;
    }

    @JvmStatic
    public static final Map<String, String> LJFF(C985290bdc memoryInfo) {
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("feed_holder_create_count", String.valueOf(memoryInfo.LIZ)), TuplesKt.to("feed_bind_count", String.valueOf(memoryInfo.LIZIZ)), TuplesKt.to("feed_data_count", String.valueOf(memoryInfo.LIZJ)), TuplesKt.to("diamond_card_count", String.valueOf(memoryInfo.LIZLLL)), TuplesKt.to("diamond_cards", GsonUtil.toJson(memoryInfo.LJ)), TuplesKt.to("feed_lynx_bind_count", String.valueOf(memoryInfo.LJFF)), TuplesKt.to("feed_lynx_create_count", String.valueOf(memoryInfo.LJI)), TuplesKt.to("feed_lynx_release_count", String.valueOf(memoryInfo.LJII)), TuplesKt.to("feed_lynx_show_count", String.valueOf(memoryInfo.LJIIIIZZ)), TuplesKt.to("feed_lynx_cached_count", String.valueOf(memoryInfo.LJIIIZ)), TuplesKt.to("feed_lynx_recycled_pool_count", String.valueOf(memoryInfo.LJIIJ)), TuplesKt.to("feed_lynx_prerender_pool_count", String.valueOf(memoryInfo.LJIIJJI)), TuplesKt.to("feed_lynx_preload_pool_count", String.valueOf(memoryInfo.LJIIL)));
    }

    @JvmStatic
    public static final boolean LIZJ(NearbyPageType nearbyPageType, boolean z) {
        if (z) {
            if (!NearbyC2MultiTabFeedLynxHolderReleaseExp.LIZ(nearbyPageType) && !NearbyC2FeedMemoryUploadExp.LIZ(nearbyPageType) && !NearbyC2FeedMemoryDetailUploadExp.LIZ(nearbyPageType)) {
                return false;
            }
            return true;
        }
        if (!NearbyC2FeedLynxHolderReleaseExp.LIZ(nearbyPageType) && !NearbyC2FeedMemoryUploadExp.LIZ(nearbyPageType)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final Map<String, String> LIZ(InterfaceC973680bKt nearbyC2Context, InterfaceC980900bWX interfaceC980900bWX) {
        Object obj;
        boolean z;
        boolean z2;
        List<InterfaceC983900bbN> listHa;
        Object obj2;
        String string;
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        boolean zLIZ = C975920bOV.LIZ(nearbyC2Context.getPageType());
        String str = ProfileManager.VERSION;
        if (!zLIZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (C975920bOV.LIZ(nearbyC2Context.getPageType()) && NearbyC2MultiTabOptExperiment.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (C975920bOV.LIZ(nearbyC2Context.getPageType()) && NearbyC2MultiTabOptExperiment.LIZJ().LJI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (interfaceC980900bWX != null) {
            listHa = interfaceC980900bWX.ha();
        } else {
            listHa = null;
        }
        C985290bdc c985290bdcLIZLLL = LIZLLL(nearbyC2Context, listHa, z, z2);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("page_type", String.valueOf(nearbyC2Context.getPageType().getServerCode()));
        pairArr[1] = TuplesKt.to("is_multi_tab", obj);
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_share_recycled_pool", obj2);
        if (!z2) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_share_prerender_pool", str);
        if (interfaceC980900bWX == null || (string = Integer.valueOf(interfaceC980900bWX.J6()).toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        pairArr[4] = TuplesKt.to("multi_tab_load_count", string);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(LJFF(c985290bdcLIZLLL));
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, X.0bdc] */
    @JvmStatic
    public static final C985290bdc LIZLLL(InterfaceC973680bKt nearbyC2Context, List<? extends InterfaceC983900bbN> list, boolean z, boolean z2) {
        InterfaceC983710bb4 interfaceC983710bb4LIZJ;
        List<String> listCG;
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ?? LIZ2 = ((InterfaceC983900bbN) it.next()).LIZ();
                T t2 = objectRef.element;
                if (t2 == 0) {
                    objectRef.element = LIZ2;
                } else {
                    C985290bdc to = (C985290bdc) t2;
                    Intrinsics.checkNotNullParameter(to, "to");
                    T c985290bdc = to;
                    if (LIZ2 != 0) {
                        int iLJ = to.LJIIJ;
                        if (!z) {
                            iLJ = LJ(iLJ, LIZ2.LJIIJ);
                        }
                        int iLJ2 = to.LJIIJJI;
                        if (!z2) {
                            iLJ2 = LJ(iLJ2, LIZ2.LJIIJJI);
                        }
                        c985290bdc = new C985290bdc(LJ(to.LIZ, LIZ2.LIZ), LJ(to.LIZIZ, LIZ2.LIZIZ), LJ(to.LIZJ, LIZ2.LIZJ), to.LIZLLL, to.LJ, LJ(to.LJFF, LIZ2.LJFF), LJ(to.LJI, LIZ2.LJI), LJ(to.LJII, LIZ2.LJII), LJ(to.LJIIIIZZ, LIZ2.LJIIIIZZ), LJ(to.LJIIIZ, LIZ2.LJIIIZ), iLJ, iLJ2, to.LJIIL);
                    }
                    objectRef.element = c985290bdc;
                }
            }
        }
        if (C975920bOV.LIZ(nearbyC2Context.getPageType()) && (interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(nearbyC2Context)) != null && (listCG = interfaceC983710bb4LIZJ.cG()) != null) {
            C985290bdc c985290bdc2 = (C985290bdc) objectRef.element;
            if (c985290bdc2 != null) {
                c985290bdc2.LIZLLL = listCG.size();
            }
            C985290bdc c985290bdc3 = (C985290bdc) objectRef.element;
            if (c985290bdc3 != null) {
                c985290bdc3.LJ = (String[]) listCG.toArray(new String[0]);
            }
        }
        C985290bdc c985290bdc4 = (C985290bdc) objectRef.element;
        if (c985290bdc4 == null) {
            return new C985290bdc(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191);
        }
        return c985290bdc4;
    }
}
