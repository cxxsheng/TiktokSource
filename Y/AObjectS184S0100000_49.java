package Y;

import X.AbstractC2271651Dp2;
import X.AnonymousClass1032;
import X.C1621630sBy;
import X.C1E3D;
import X.C1E3I;
import X.C1EIG;
import X.C1EMX;
import X.C1EN4;
import X.C1ENR;
import X.C1ENT;
import X.C1ENU;
import X.C21629519e6;
import X.C2219641BnL;
import X.C2219701BnR;
import X.C2271611Doy;
import X.C2271621Doz;
import X.C2271711Dp8;
import X.C2271741DpB;
import X.C2271821DpJ;
import X.C2284231EMg;
import X.C2284381EMv;
import X.C2284391EMw;
import X.C2284441ENb;
import X.C2284491ENg;
import X.C2287341EYf;
import X.C2319331Fjk;
import X.C2359291HGy;
import X.C308460BwH;
import X.C782360Ufn;
import X.InterfaceC1121400fB9;
import X.InterfaceC1657860t8P;
import X.InterfaceC2283991ELi;
import X.InterfaceC2284041ELn;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightProgressBar;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.drawer.LiveDrawerDialog;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.mira.Mira;
import com.bytedance.morpheus.mira.download.PreDownloadManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.visionsearch.model.data.Status;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class AObjectS184S0100000_49 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$16(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((LiveDrawerDialog) aObjectS184S0100000_49.l0).lambda$onActivityCreated$0((KVData) obj);
    }

    public static final void onChanged$32(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        C2284491ENg.LJJJI((C2284491ENg) aObjectS184S0100000_49.l0, (PagedList) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
        }
    }

    public AObjectS184S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$11(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        C1EIG c1eig = (C1EIG) obj;
        ((InterfaceC1121400fB9) aObjectS184S0100000_49.l0).po(c1eig.LIZJ, c1eig.LIZ, c1eig.LIZIZ);
    }

    public static final void onChanged$17(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C1ENT) aObjectS184S0100000_49.l0).LLLLLIL((PagedList) obj);
    }

    public static final void onChanged$2(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((PlatformMessageHelper) aObjectS184S0100000_49.l0).resume();
        }
    }

    public static final void onChanged$24(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).d.postValue(obj);
    }

    public static final void onChanged$25(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).e.postValue(obj);
    }

    public static final void onChanged$26(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).f.postValue(obj);
    }

    public static final void onChanged$27(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).j.postValue(obj);
    }

    public static final void onChanged$28(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).g.postValue(obj);
    }

    public static final void onChanged$29(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).h.postValue(obj);
    }

    public static final void onChanged$30(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        ((C2284441ENb) aObjectS184S0100000_49.l0).i.setValue(obj);
    }

    public static final void onChanged$0(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        if (((Number) ((Pair) obj).getSecond()).intValue() > 4) {
            final C2319331Fjk c2319331Fjk = (C2319331Fjk) aObjectS184S0100000_49.l0;
            c2319331Fjk.LIZIZ.execute(new Runnable() { // from class: X.1Fjc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2319331Fjk c2319331Fjk2 = c2319331Fjk;
                    if (c2319331Fjk2.LJII && !c2319331Fjk2.LJFF) {
                        Iterator<String> it = c2319331Fjk2.LJ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            if (!Mira.LIZIZ(it.next())) {
                            }
                        }
                        C2319721FkN.LJI("AutoPluginManagerV2 recover close, prepare finished", true);
                        C2319331Fjk c2319331Fjk3 = c2319331Fjk;
                        c2319331Fjk3.getClass();
                        AndroidSchedulers.mainThread().scheduleDirect(new RunnableC2319261Fjd(c2319331Fjk3));
                        if (!PluginPreDownloadBeforeHostOptV2.LIZ().LIZLLL()) {
                            return;
                        }
                        PreDownloadManager.getInstance().tryPreDownloadPlugins();
                        return;
                    }
                    if (C2320111Fl0.LJ().LJIIIIZZ && c2319331Fjk.LJII) {
                        boolean z = c2319331Fjk.LIZLLL;
                        c2319331Fjk.LIZLLL = false;
                        if (z) {
                            C2319721FkN.LJI("AutoPluginManagerV2 recover prepare", true);
                            c2319331Fjk.LIZ();
                            return;
                        } else {
                            C2319721FkN.LJI("AutoPluginManagerV2 don't need recover prepare", true);
                            return;
                        }
                    }
                    C2319721FkN.LJI("AutoPluginManagerV2 recover fetch", true);
                    C2319491Fk0.LIZIZ(false, false);
                }
            });
        }
    }

    public static final void onChanged$18(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        C1ENT c1ent = (C1ENT) aObjectS184S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        c1ent.getClass();
        if (networkStat != null) {
            c1ent.LLLLLLZZ(networkStat.mStatus);
        }
    }

    public static final void onChanged$20(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        boolean zBooleanValue;
        C1ENT c1ent = (C1ENT) aObjectS184S0100000_49.l0;
        Boolean bool = (Boolean) obj;
        c1ent.getClass();
        if (bool != null && c1ent.f4795m != (zBooleanValue = bool.booleanValue())) {
            c1ent.f4795m = zBooleanValue;
            c1ent.notifyDataSetChanged();
        }
    }

    public static final void onChanged$22(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        NetworkStat networkStat = (NetworkStat) obj;
        if (networkStat != null) {
            C1ENT c1ent = (C1ENT) aObjectS184S0100000_49.l0;
            c1ent.j = networkStat.mStatus;
            c1ent.LLLLLLZZ(c1ent.i);
        }
    }

    public static final void onChanged$34(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        List listEmptyList = (List) obj;
        C1E3D c1e3d = ((C1E3I) aObjectS184S0100000_49.l0).c;
        if (c1e3d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productsAdapter");
            c1e3d = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c1e3d.submitList(listEmptyList);
    }

    public static final void onChanged$5(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            InterfaceC2284041ELn interfaceC2284041ELn = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).x;
            if (interfaceC2284041ELn != null) {
                interfaceC2284041ELn.NS();
                return;
            }
            return;
        }
        InterfaceC2284041ELn interfaceC2284041ELn2 = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).x;
        if (interfaceC2284041ELn2 == null) {
            return;
        }
        interfaceC2284041ELn2.EN();
    }

    public AObjectS184S0100000_49(C1ENT c1ent, int i) {
        this.$t = i;
        switch (i) {
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case 21:
                this.l0 = c1ent;
                break;
            default:
                this.l0 = c1ent;
                break;
        }
    }

    public static final void onChanged$10(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        if (!Intrinsics.areEqual(obj, ((RealRoomController) aObjectS184S0100000_49.l0).f6852m.LIZ.getValue().getValue())) {
            ((RealRoomController) aObjectS184S0100000_49.l0).f6852m.LIZ.getValue().setValue(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$19(Y.AObjectS184S0100000_49 r2, java.lang.Object r3) {
        /*
            java.lang.Object r2 = r2.l0
            X.1ENT r2 = (X.C1ENT) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            if (r3 == 0) goto L20
            r2.getClass()
            boolean r0 = r3.booleanValue()
            if (r0 != 0) goto L20
            r1 = 1
        L12:
            boolean r0 = r2.l
            if (r0 == r1) goto L22
            boolean r0 = r2.f4795m
            if (r0 != 0) goto L22
            r2.l = r1
            r2.notifyDataSetChanged()
            return
        L20:
            r1 = 0
            goto L12
        L22:
            r2.l = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS184S0100000_49.onChanged$19(Y.AObjectS184S0100000_49, java.lang.Object):void");
    }

    public static final void onChanged$21(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        C1ENT c1ent = (C1ENT) aObjectS184S0100000_49.l0;
        Integer num = (Integer) obj;
        c1ent.getClass();
        if (num != null && num.intValue() >= 0 && num.intValue() < c1ent.getItemCount()) {
            c1ent.notifyItemChanged(num.intValue());
        }
    }

    public static final void onChanged$23(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        NetworkStat networkStat = (NetworkStat) obj;
        if (networkStat != null) {
            if (networkStat.isLoading()) {
                ((C1ENU) aObjectS184S0100000_49.l0).b.setVisibility(0);
            } else {
                ((C1ENU) aObjectS184S0100000_49.l0).b.setVisibility(8);
            }
        }
    }

    public static final void onChanged$33(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        C2284491ENg c2284491ENg = (C2284491ENg) aObjectS184S0100000_49.l0;
        NetworkStat networkStat = (NetworkStat) obj;
        if (c2284491ENg.f != null) {
            if (networkStat.isFailed()) {
                c2284491ENg.f.onError(networkStat.throwable);
                c2284491ENg.f = null;
            } else {
                if (!networkStat.isSuccess()) {
                    return;
                }
                c2284491ENg.f.onSuccess(Integer.valueOf(c2284491ENg.size()));
                c2284491ENg.f = null;
            }
        }
    }

    public static final void onChanged$9(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        if (!Intrinsics.areEqual(obj, ((RealRoomController) aObjectS184S0100000_49.l0).f6852m.LIZ.getValue().getValue())) {
            ((RealRoomController) aObjectS184S0100000_49.l0).f6852m.LIZ.getValue().setValue(obj);
        }
    }

    public static final void onChanged$31(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        boolean z;
        NetworkStat networkStat = (NetworkStat) obj;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = ((C1EMX) aObjectS184S0100000_49.l0).j;
        NetworkStat.Status status = null;
        if (doubleBallSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            doubleBallSwipeRefreshLayout = null;
        }
        if (networkStat != null && networkStat.isLoading()) {
            z = true;
        } else {
            z = false;
        }
        doubleBallSwipeRefreshLayout.setRefreshing(z);
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = ((C1EMX) aObjectS184S0100000_49.l0).j;
        if (doubleBallSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("swipeRefresh");
            doubleBallSwipeRefreshLayout2 = null;
        }
        if (doubleBallSwipeRefreshLayout2.c) {
            ((ArrayList) ((C1EMX) aObjectS184S0100000_49.l0).q).clear();
        }
        if (networkStat != null) {
            status = networkStat.mStatus;
        }
        if (status != NetworkStat.Status.RUNNING) {
            ((C1EMX) aObjectS184S0100000_49.l0).getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS184S0100000_49 r7, java.lang.Object r8) {
        /*
            com.bytedance.android.livesdk.feed.repository.BaseFeedRepository$ApiDataStatus r0 = com.bytedance.android.livesdk.feed.repository.BaseFeedRepository.ApiDataStatus.SUCCESS
            if (r8 != r0) goto L5a
            java.lang.Object r2 = r7.l0
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r2 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r2
            X.1ELk r1 = r2.w
            if (r1 == 0) goto L6a
            X.1ELj r0 = r1.b
            if (r0 == 0) goto L6a
            long r3 = r0.LIZ
        L12:
            r6 = 0
            if (r1 == 0) goto L66
            X.1ELj r0 = r1.b
            if (r0 == 0) goto L66
            int r5 = r0.LIZJ
        L1b:
            X.1ELj r0 = r1.b
            if (r0 == 0) goto L21
            int r6 = r0.LIZIZ
        L21:
            X.1EMe r0 = r2.u
            long r1 = r0.LJFF()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L5a
            if (r5 <= 0) goto L5a
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r0 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r0
            X.0BHa r0 = r0.f6434m
            int r0 = r0.getItemCount()
            if (r0 <= r5) goto L5a
            android.os.Handler r3 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ()
            X.1ELl r2 = new X.1ELl
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r0 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r0
            r2.<init>()
            r0 = 50
            r3.postDelayed(r2, r0)
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r0 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r0
            X.1ELk r1 = r0.w
            if (r1 == 0) goto L5a
            X.1ELj r0 = new X.1ELj
            r0.<init>()
            r1.b = r0
        L5a:
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment r0 = (com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment) r0
            X.1ELn r0 = r0.x
            if (r0 == 0) goto L65
            r0.EN()
        L65:
            return
        L66:
            r5 = 0
            if (r1 == 0) goto L21
            goto L1b
        L6a:
            r3 = -1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS184S0100000_49.onChanged$4(Y.AObjectS184S0100000_49, java.lang.Object):void");
    }

    public static final void onChanged$6(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        RecyclerView recyclerView;
        Integer num = (Integer) obj;
        if (num != null && (recyclerView = ((C1ENR) aObjectS184S0100000_49.l0).LIZIZ) != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            }
            if (((C1ENR) aObjectS184S0100000_49.l0).LIZJ.gl1()) {
                RecyclerView recyclerView2 = ((C1ENR) aObjectS184S0100000_49.l0).LIZIZ;
                int iIntValue = num.intValue();
                if (iIntValue >= 0) {
                    RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
                    if (layoutManager2 instanceof LinearLayoutManager) {
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(iIntValue, 0);
                        return;
                    } else {
                        if (!(layoutManager2 instanceof StaggeredGridLayoutManager)) {
                            return;
                        }
                        ((StaggeredGridLayoutManager) layoutManager2).scrollToPositionWithOffset(iIntValue, 0);
                        return;
                    }
                }
                return;
            }
            ((C1ENR) aObjectS184S0100000_49.l0).LIZIZ.scrollToPosition(num.intValue());
        }
    }

    public static final void onChanged$8(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        BaseFeedRepository.ApiDataStatus apiDataStatus = (BaseFeedRepository.ApiDataStatus) obj;
        if (apiDataStatus != null) {
            int i = C2284391EMw.LIZ[apiDataStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (((C2284231EMg) aObjectS184S0100000_49.l0).LJ > 0) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        C2284231EMg c2284231EMg = (C2284231EMg) aObjectS184S0100000_49.l0;
                        long j = jElapsedRealtime - c2284231EMg.LJ;
                        String drawerPage = c2284231EMg.LIZJ;
                        String enterFromMerge = c2284231EMg.LIZ;
                        String enterMethod = c2284231EMg.LIZIZ;
                        Intrinsics.checkNotNullParameter(drawerPage, "drawerPage");
                        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                        HashMap map = new HashMap();
                        map.put("drawer_page", drawerPage);
                        map.put("enter_from_merge", enterFromMerge);
                        map.put("enter_method", enterMethod);
                        map.put("duration", String.valueOf(j));
                        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_pull_down_load_duration", map, new Object[0]);
                    }
                    ((C2284231EMg) aObjectS184S0100000_49.l0).LJ = 0L;
                    return;
                }
                return;
            }
            ((C2284231EMg) aObjectS184S0100000_49.l0).LJ = SystemClock.elapsedRealtime();
        }
    }

    public static final void onChanged$1(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        int asInt;
        JsonElement jsonElement;
        KVData kVData = (KVData) obj;
        if (Intrinsics.areEqual(kVData.getKey(), "data_multi_fight_profit_egg")) {
            JsonObject jsonObject = (JsonObject) kVData.getData();
            if (jsonObject != null && (jsonElement = jsonObject.get("status")) != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = 0;
            }
            TeamFightPKProgressLayout teamFightPKProgressLayout = ((C308460BwH) aObjectS184S0100000_49.l0).h;
            if (asInt == 6) {
                if (!teamFightPKProgressLayout.h) {
                    teamFightPKProgressLayout.h = true;
                    int i = TeamFightProgressBar.s;
                    int i2 = (int) (i * 2.5d);
                    teamFightPKProgressLayout.b = i2;
                    LayoutParamExtensionsKt.LJIILL(teamFightPKProgressLayout.B, i2);
                    LayoutParamExtensionsKt.LJIIJ(teamFightPKProgressLayout.B, i);
                    LayoutParamExtensionsKt.LJIIJ(teamFightPKProgressLayout.y, i);
                    teamFightPKProgressLayout.y.setEnlarge(true);
                    teamFightPKProgressLayout.LJII(teamFightPKProgressLayout.d, teamFightPKProgressLayout.e, true);
                    teamFightPKProgressLayout.LIZ(teamFightPKProgressLayout.y.getProgress());
                    return;
                }
                return;
            }
            if (!teamFightPKProgressLayout.h) {
                return;
            }
            teamFightPKProgressLayout.h = false;
            teamFightPKProgressLayout.i = false;
            UtilityKotlinExtentionsKt.LJIJI(teamFightPKProgressLayout.z);
            UtilityKotlinExtentionsKt.LJIJI(teamFightPKProgressLayout.n);
            UtilityKotlinExtentionsKt.LJIJI(teamFightPKProgressLayout.q);
            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070da1);
            teamFightPKProgressLayout.b = iLJIIIIZZ;
            LayoutParamExtensionsKt.LJIILL(teamFightPKProgressLayout.B, iLJIIIIZZ);
            HSImageView hSImageView = teamFightPKProgressLayout.B;
            int i3 = TeamFightProgressBar.r;
            LayoutParamExtensionsKt.LJIIJ(hSImageView, i3);
            LayoutParamExtensionsKt.LJIIJ(teamFightPKProgressLayout.y, i3);
            teamFightPKProgressLayout.y.setEnlarge(false);
            teamFightPKProgressLayout.LJII(teamFightPKProgressLayout.d, teamFightPKProgressLayout.e, true);
            teamFightPKProgressLayout.y.LIZIZ(0);
            teamFightPKProgressLayout.y.LIZJ(0);
            teamFightPKProgressLayout.LIZ(teamFightPKProgressLayout.y.getProgress());
        }
    }

    public static final void onChanged$12(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        FeedPlayCompletedParam feedPlayCompletedParam = (FeedPlayCompletedParam) obj;
        C2287341EYf c2287341EYf = (C2287341EYf) aObjectS184S0100000_49.l0;
        Intrinsics.checkNotNull(feedPlayCompletedParam);
        Boolean boolEnable = c2287341EYf.LJI.enable();
        if (boolEnable != null) {
            if (!boolEnable.booleanValue()) {
                return;
            }
        } else if (!TextUtils.equals(c2287341EYf.LJFF, "recent_update")) {
            return;
        }
        if (c2287341EYf.LIZ.getScrollState() != 0 || c2287341EYf.LIZLLL.isSharePanelShowing(true) || c2287341EYf.LIZLLL.isCommentPanelShowing(true) || c2287341EYf.LIZLLL.isLongPressLayerShowing(true) || c2287341EYf.LIZLLL.isLoginPanelShowing(true) || c2287341EYf.LIZLLL.isDownloadedVideoShareDialogShowing(true) || c2287341EYf.LIZLLL.isCommentKeyBoardShowing(true) || c2287341EYf.LJII) {
            return;
        }
        Aweme awemeLJJL = c2287341EYf.LJ.LJJL(c2287341EYf.LIZ.getCurrentItem());
        if (C21629519e6.LJJLIIIJLJLI(awemeLJJL)) {
            IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
            Fragment fragment = c2287341EYf.LIZIZ;
            InterfaceC1657860t8P interfaceC1657860t8PLJIIL = familiarStoryService.LJIIL(fragment, fragment, c2287341EYf.LJFF);
            if (interfaceC1657860t8PLJIIL.Vq(awemeLJJL) != interfaceC1657860t8PLJIIL.o90(awemeLJJL) - 1) {
                return;
            }
        }
        if (feedPlayCompletedParam.LJIIJJI() || c2287341EYf.LJ.getCount() - 1 <= c2287341EYf.LIZ.getCurrentItem()) {
            return;
        }
        c2287341EYf.LIZ.setCanTouch(false);
        c2287341EYf.LIZ.setDisableScroll(true);
        C782360Ufn c782360Ufn = c2287341EYf.LJIIIIZZ;
        if (c782360Ufn != null) {
            c782360Ufn.b = true;
        }
        VerticalViewPager verticalViewPager = c2287341EYf.LIZ;
        verticalViewPager.LJJIL(verticalViewPager.getCurrentItem() + 1, true);
    }

    public static final void onChanged$3(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        NetworkStat.Status status;
        DrawerFeedPreviewHelper drawerFeedPreviewHelper;
        RecyclerView recyclerView;
        InterfaceC2283991ELi interfaceC2283991ELi;
        boolean z;
        NetworkStat networkStat = (NetworkStat) obj;
        LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0;
        if (liveDrawerFeedCategoryFragment.z) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = liveDrawerFeedCategoryFragment.j;
            if (doubleBallSwipeRefreshLayout != null) {
                if (networkStat != null && networkStat.isLoading()) {
                    z = true;
                } else {
                    z = false;
                }
                doubleBallSwipeRefreshLayout.setRefreshing(z);
            }
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment2 = (LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0;
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = liveDrawerFeedCategoryFragment2.j;
            if (doubleBallSwipeRefreshLayout2 != null && doubleBallSwipeRefreshLayout2.c) {
                ((ArrayList) liveDrawerFeedCategoryFragment2.H).clear();
            } else {
                liveDrawerFeedCategoryFragment2.z = false;
            }
        } else if (networkStat != null && networkStat.isLoading()) {
            DouyinLoadingLayout douyinLoadingLayout = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).k;
            if (douyinLoadingLayout != null) {
                douyinLoadingLayout.setVisibility(0);
            }
            DouyinLoadingLayout douyinLoadingLayout2 = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).k;
            if (douyinLoadingLayout2 != null) {
                douyinLoadingLayout2.LIZIZ();
            }
        } else {
            DouyinLoadingLayout douyinLoadingLayout3 = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).k;
            if (douyinLoadingLayout3 != null) {
                douyinLoadingLayout3.setVisibility(8);
            }
            DouyinLoadingLayout douyinLoadingLayout4 = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).k;
            if (douyinLoadingLayout4 != null) {
                douyinLoadingLayout4.LIZJ();
            }
        }
        ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).getClass();
        if (networkStat != null) {
            status = networkStat.mStatus;
        } else {
            status = null;
        }
        if (status != NetworkStat.Status.RUNNING && (interfaceC2283991ELi = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).v) != null) {
            interfaceC2283991ELi.LJJLIIIIJ();
        }
        if (networkStat != null && networkStat.isSuccess() && (recyclerView = (drawerFeedPreviewHelper = ((LiveDrawerFeedCategoryFragment) aObjectS184S0100000_49.l0).n).LIZIZ) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new C1EN4(drawerFeedPreviewHelper), 300L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0123, code lost:
    
        if (X.C1077610e2W.LIZ() != 3) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$13(Y.AObjectS184S0100000_49 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS184S0100000_49.onChanged$13(Y.AObjectS184S0100000_49, java.lang.Object):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (X.C2269641Dln.LIZ() != 2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$14(Y.AObjectS184S0100000_49 r19, java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS184S0100000_49.onChanged$14(Y.AObjectS184S0100000_49, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v63, types: [android.view.View] */
    public static final void onChanged$15(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        int i;
        C2219701BnR c2219701BnR;
        C2271711Dp8 c2271711Dp8;
        C2219701BnR c2219701BnR2;
        C2219701BnR c2219701BnR3;
        C2271711Dp8 c2271711Dp82;
        boolean z;
        C2219701BnR c2219701BnR4;
        Status status;
        C2271621Doz c2271621Doz = (C2271621Doz) obj;
        ImageView imageView = null;
        if (c2271621Doz != null && (status = c2271621Doz.LIZIZ) != null) {
            i = C2271611Doy.LIZ[status.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Object obj2 = c2271621Doz.LIZ;
                    Intrinsics.checkNotNull(obj2);
                    AnonymousClass1032 anonymousClass1032 = (AnonymousClass1032) obj2;
                    ((C2271741DpB) aObjectS184S0100000_49.l0).getClass();
                    C2271711Dp8 c2271711Dp83 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
                    if (c2271711Dp83 != null && (c2219701BnR4 = c2271711Dp83.d) != null) {
                        C2219641BnL c2219641BnL = c2219701BnR4.a;
                        if (c2219641BnL.b == 0) {
                            c2219641BnL.LIZIZ();
                        }
                    }
                    List<? extends AbstractC2271651Dp2> list = anonymousClass1032.LIZ;
                    if (list != null && (c2271711Dp82 = ((C2271741DpB) aObjectS184S0100000_49.l0).e) != null && !list.isEmpty()) {
                        int size = c2271711Dp82.c.size();
                        if (size == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c2271711Dp82.c.addAll(list);
                        if (z) {
                            c2271711Dp82.notifyDataSetChanged();
                        } else {
                            c2271711Dp82.notifyItemRangeInserted(size, list.size());
                        }
                    }
                    if ((anonymousClass1032.LIZ != null && (!r0.isEmpty())) || (c2271711Dp8 = ((C2271741DpB) aObjectS184S0100000_49.l0).e) == null || c2271711Dp8.c.size() != 0) {
                        ?? r0 = ((C2271741DpB) aObjectS184S0100000_49.l0).k;
                        if (r0 == 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
                        } else {
                            imageView = r0;
                        }
                        imageView.setVisibility(8);
                        C2271711Dp8 c2271711Dp84 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
                        if (c2271711Dp84 != null) {
                            c2271711Dp84.e = 0;
                            C2219701BnR c2219701BnR5 = c2271711Dp84.d;
                            if (c2219701BnR5 != null) {
                                c2219701BnR5.h2(true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C2271711Dp8 c2271711Dp85 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
                    if (c2271711Dp85 != null && (c2219701BnR3 = c2271711Dp85.d) != null) {
                        c2219701BnR3.h2(false);
                    }
                    C2271741DpB c2271741DpB = (C2271741DpB) aObjectS184S0100000_49.l0;
                    C2271711Dp8 c2271711Dp86 = c2271741DpB.e;
                    if (c2271711Dp86 != null && (c2219701BnR2 = c2271711Dp86.d) != null) {
                        c2219701BnR2.h2(false);
                    }
                    ImageView imageView2 = c2271741DpB.n;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mHintImg");
                    } else {
                        imageView = imageView2;
                    }
                    C2271821DpJ.LIZ().LJ();
                    imageView.setImageResource(0);
                    ((TextView) c2271741DpB._$_findCachedViewById(R.id._3o8_res_0x7f0ac0bf)).setText("选框内找不到东西");
                    ((TextView) c2271741DpB._$_findCachedViewById(R.id._3pr_res_0x7f0ac0d7)).setText("看看推荐或其他地方试试");
                    c2271741DpB.wV();
                    return;
                }
                return;
            }
            ((ArrayList) ((C2271741DpB) aObjectS184S0100000_49.l0).w).clear();
            ((C2271741DpB) aObjectS184S0100000_49.l0).getClass();
            C2271711Dp8 c2271711Dp87 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
            if (c2271711Dp87 == null || c2271711Dp87.c.size() != 0) {
                return;
            }
            C2271711Dp8 c2271711Dp88 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
            if (c2271711Dp88 != null && (c2219701BnR = c2271711Dp88.d) != null) {
                C2219641BnL c2219641BnL2 = c2219701BnR.a;
                if (c2219641BnL2.b == 0) {
                    c2219641BnL2.LIZIZ();
                }
            }
            C2271741DpB c2271741DpB2 = (C2271741DpB) aObjectS184S0100000_49.l0;
            ImageView imageView3 = c2271741DpB2.n;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHintImg");
            } else {
                imageView = imageView3;
            }
            C2271821DpJ.LIZ().LIZJ();
            imageView.setImageResource(R.drawable.__res_0x7f084aaf);
            ((TextView) c2271741DpB2._$_findCachedViewById(R.id._3o8_res_0x7f0ac0bf)).setText("网络连接错误");
            ((TextView) c2271741DpB2._$_findCachedViewById(R.id._3pr_res_0x7f0ac0d7)).setText("请检查网络连接后重试");
            View view = c2271741DpB2.l;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, c2271741DpB2.x);
            }
            c2271741DpB2.wV();
            return;
        }
        View view2 = ((C2271741DpB) aObjectS184S0100000_49.l0).l;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = ((C2271741DpB) aObjectS184S0100000_49.l0).l;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        ((C2271741DpB) aObjectS184S0100000_49.l0).getClass();
        C2271711Dp8 c2271711Dp89 = ((C2271741DpB) aObjectS184S0100000_49.l0).e;
        if (c2271711Dp89 == null || c2271711Dp89.c.size() != 0) {
            return;
        }
        ?? r02 = ((C2271741DpB) aObjectS184S0100000_49.l0).k;
        if (r02 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingView");
        } else {
            imageView = r02;
        }
        imageView.setVisibility(0);
    }

    public static final void onChanged$7(AObjectS184S0100000_49 aObjectS184S0100000_49, Object obj) {
        String str;
        BaseFeedRepository.ApiDataStatus apiDataStatus = (BaseFeedRepository.ApiDataStatus) obj;
        if (apiDataStatus != null) {
            int i = C2284381EMv.LIZ[apiDataStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C2284231EMg c2284231EMg = (C2284231EMg) aObjectS184S0100000_49.l0;
                    if (c2284231EMg.LIZLLL > 0) {
                        String str2 = "click";
                        if (!c2284231EMg.LJI) {
                            int i2 = C2284231EMg.LJIIJJI;
                            if (i2 == 4) {
                                if (C2284231EMg.LJIIL > 0) {
                                    long jElapsedRealtime = SystemClock.elapsedRealtime() - C2284231EMg.LJIIL;
                                    C2284231EMg c2284231EMg2 = (C2284231EMg) aObjectS184S0100000_49.l0;
                                    String drawerPage = c2284231EMg2.LIZJ;
                                    String enterFromMerge = c2284231EMg2.LIZ;
                                    String enterMethod = c2284231EMg2.LIZIZ;
                                    String actionType = C2284231EMg.LJIILJJIL;
                                    Intrinsics.checkNotNullParameter(drawerPage, "drawerPage");
                                    Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
                                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                                    Intrinsics.checkNotNullParameter(actionType, "actionType");
                                    HashMap map = new HashMap();
                                    map.put("drawer_page", drawerPage);
                                    map.put("enter_from_merge", enterFromMerge);
                                    map.put("enter_method", enterMethod);
                                    map.put("duration", String.valueOf(jElapsedRealtime));
                                    map.put("action_type", actionType);
                                    C2359291HGy.LIZLLL().sendLog("livesdk_drawer_first_cover_load_duration", map, new Object[0]);
                                    C2284231EMg.LJIILIIL = C2284231EMg.LJIIL;
                                    C2284231EMg.LJIIL = 0L;
                                }
                            } else if ((i2 == 5 || i2 == 6) && C2284231EMg.LJIILL > 0) {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - C2284231EMg.LJIILL;
                                C2284231EMg c2284231EMg3 = (C2284231EMg) aObjectS184S0100000_49.l0;
                                String drawerPage2 = c2284231EMg3.LIZJ;
                                String enterFromMerge2 = c2284231EMg3.LIZ;
                                String enterMethod2 = c2284231EMg3.LIZIZ;
                                if (C2284231EMg.LJIIJJI == 5) {
                                    str = "click";
                                } else {
                                    str = "draw";
                                }
                                Intrinsics.checkNotNullParameter(drawerPage2, "drawerPage");
                                Intrinsics.checkNotNullParameter(enterFromMerge2, "enterFromMerge");
                                Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
                                HashMap map2 = new HashMap();
                                map2.put("drawer_page", drawerPage2);
                                map2.put("enter_from_merge", enterFromMerge2);
                                map2.put("enter_method", enterMethod2);
                                map2.put("duration", String.valueOf(jElapsedRealtime2));
                                map2.put("action_type", str);
                                C2359291HGy.LIZLLL().sendLog("livesdk_drawer_tab_change_load_duration", map2, new Object[0]);
                            }
                        }
                        C2284231EMg c2284231EMg4 = (C2284231EMg) aObjectS184S0100000_49.l0;
                        int i3 = c2284231EMg4.LJII;
                        if (i3 == 3 || i3 == 1) {
                            if (c2284231EMg4.LIZLLL > 0) {
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                C2284231EMg c2284231EMg5 = (C2284231EMg) aObjectS184S0100000_49.l0;
                                long j = jElapsedRealtime3 - c2284231EMg5.LIZLLL;
                                String drawerPage3 = c2284231EMg5.LIZJ;
                                String enterFromMerge3 = c2284231EMg5.LIZ;
                                String enterMethod3 = c2284231EMg5.LIZIZ;
                                if (c2284231EMg5.LJII != 3) {
                                    str2 = "pull";
                                }
                                Intrinsics.checkNotNullParameter(drawerPage3, "drawerPage");
                                Intrinsics.checkNotNullParameter(enterFromMerge3, "enterFromMerge");
                                Intrinsics.checkNotNullParameter(enterMethod3, "enterMethod");
                                HashMap map3 = new HashMap();
                                map3.put("drawer_page", drawerPage3);
                                map3.put("enter_from_merge", enterFromMerge3);
                                map3.put("enter_method", enterMethod3);
                                map3.put("duration", String.valueOf(j));
                                map3.put("action_type", str2);
                                C2359291HGy.LIZLLL().sendLog("livesdk_drawer_tab_load_duration", map3, new Object[0]);
                            }
                            ((C2284231EMg) aObjectS184S0100000_49.l0).LIZLLL = 0L;
                        }
                        C2284231EMg c2284231EMg6 = (C2284231EMg) aObjectS184S0100000_49.l0;
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        C2284231EMg c2284231EMg7 = (C2284231EMg) aObjectS184S0100000_49.l0;
                        c2284231EMg6.LJIIIZ = jElapsedRealtime4 - c2284231EMg7.LIZLLL;
                        c2284231EMg7.LJIIJ = SystemClock.elapsedRealtime();
                    }
                    ((C2284231EMg) aObjectS184S0100000_49.l0).LJI = true;
                    return;
                }
                return;
            }
            ((C2284231EMg) aObjectS184S0100000_49.l0).LIZLLL = SystemClock.elapsedRealtime();
            C2284231EMg c2284231EMg8 = (C2284231EMg) aObjectS184S0100000_49.l0;
            long j2 = c2284231EMg8.LIZLLL;
            c2284231EMg8.LJIIIIZZ = j2 - C2284231EMg.LJIIL;
            long j3 = C2284231EMg.LJIILL;
            if (j3 <= 0) {
                return;
            }
            c2284231EMg8.LJIIIIZZ = j2 - j3;
        }
    }
}
