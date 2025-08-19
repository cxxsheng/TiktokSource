package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelPreloadView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftExtraPreloader;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.giftlist.GiftListPanelRepository;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftPanelMonitorService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650010svk implements C07VH, InterfaceC1650000svj {
    public final InterfaceC1642330sjM a;
    public final GiftListPanelRepository b;
    public final C1645850sp2 c;
    public final C1647180srB d;
    public final SendGiftRelationService e;
    public final C1650670swo f;
    public final C1649930svc g;
    public final GiftExtraPreloader h;
    public final C1650690swq i;
    public final IRoom j;

    @Override // X.InterfaceC1650000svj
    public final IBaseUser LIZ() {
        IBaseUser iBaseUserLJIIIIZZ = this.d.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ == null) {
            return this.c.LIZIZ();
        }
        return iBaseUserLJIIIIZZ;
    }

    @Override // X.InterfaceC1650000svj
    public final boolean LIZIZ() {
        return this.e.LIZLLL(this.j.getAnchorId());
    }

    @Override // X.InterfaceC1650000svj
    public final C1643700slZ LIZJ() {
        GiftListPanelRepository giftListPanelRepository = this.b;
        C1647180srB c1647180srB = this.d;
        IBaseUser iBaseUserLJIIIIZZ = c1647180srB.LJIIIIZZ();
        if (iBaseUserLJIIIIZZ == null) {
            iBaseUserLJIIIIZZ = this.c.LIZIZ();
        }
        return giftListPanelRepository.Wh1(c1647180srB.LJII(iBaseUserLJIIIIZZ));
    }

    @Override // X.C07VH
    public final void onStart() {
        HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
        GiftPreloadManager.LIZJ(this.i);
        GiftPreloadManager.LIZJ(this.f);
        GiftPreloadManager.LIZJ(this.g);
        GiftPreloadManager.LIZJ(this.h);
    }

    @Override // X.C07VH
    public final void onStop() {
        HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = GiftPreloadManager.LIZ;
        GiftPreloadManager.LIZLLL(this.i);
        GiftPreloadManager.LIZLLL(this.f);
        GiftPreloadManager.LIZLLL(this.g);
        GiftPreloadManager.LIZLLL(this.h);
        GiftPreloadManager.LIZIZ.clear();
        Collection<InterfaceC1650740swv<?>> collectionValues = GiftPreloadManager.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC1650740swv) it.next()).clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0swq] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0swo] */
    public C1650010svk(final Context context, GiftExtraRepo giftExtraRepo, InterfaceC1642330sjM roomDataService, GiftListPanelRepository listPanelRepository, C1645850sp2 recommendReceiverService, C1647180srB selectReceiverService, SendGiftRelationService sendGiftRelationService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(listPanelRepository, "listPanelRepository");
        Intrinsics.checkNotNullParameter(recommendReceiverService, "recommendReceiverService");
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        Intrinsics.checkNotNullParameter(sendGiftRelationService, "sendGiftRelationService");
        this.a = roomDataService;
        this.b = listPanelRepository;
        this.c = recommendReceiverService;
        this.d = selectReceiverService;
        this.e = sendGiftRelationService;
        this.f = new InterfaceC1650740swv<View>(context, this) { // from class: X.0swo
            public final InterfaceC1650000svj LIZ;
            public final C1650700swr LIZIZ;
            public final boolean LIZJ;
            public final boolean LIZLLL;
            public final boolean LJ;
            public final C1650020svl LJFF;
            public boolean LJI;

            @Override // X.InterfaceC1650740swv
            public final GiftPreloadResType resourceType() {
                return GiftPreloadResType.GIFT_PANEL_VIEW;
            }

            @Override // X.InterfaceC1650740swv
            public final void clear() {
                this.LIZIZ.LIZIZ.clear();
            }

            public final void LJFF() throws Throwable {
                int i;
                if (this.LIZJ) {
                    i = 2;
                } else {
                    i = 1;
                }
                C1650700swr c1650700swr = this.LIZIZ;
                c1650700swr.getClass();
                C1650680swp c1650680swp = new C1650680swp(c1650700swr);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftOnlineReceiverView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftOnlineReceiverViewOld, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftComboView, i);
                c1650680swp.LIZ(GiftPanelPreloadView.ComboViewOpt, i);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftVerticalListView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftTabView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftGroupTopView, 1);
                LJ(c1650680swp);
                c1650680swp.LIZ(GiftPanelPreloadView.VerticalPageItem, 2);
                c1650680swp.LIZ(GiftPanelPreloadView.TabViewHolder, 6);
                if (this.LIZJ) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftSearchView, 1);
                }
                c1650680swp.LIZ(GiftPanelPreloadView.GridViewHolderItem, 12);
                LIZLLL(c1650680swp);
                c1650680swp.LIZ(GiftPanelPreloadView.SendGiftView, 1);
                c1650680swp.LIZIZ();
            }

            public final void LJI() throws Throwable {
                int i;
                if (this.LIZJ) {
                    i = 2;
                } else {
                    i = 1;
                }
                C1650700swr c1650700swr = this.LIZIZ;
                c1650700swr.getClass();
                C1650680swp c1650680swp = new C1650680swp(c1650700swr);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftOnlineReceiverView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftOnlineReceiverViewOld, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftComboView, i);
                c1650680swp.LIZ(GiftPanelPreloadView.ComboViewOpt, i);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftVerticalListView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftTabView, 1);
                c1650680swp.LIZ(GiftPanelPreloadView.GiftGroupTopView, 1);
                LJ(c1650680swp);
                if (this.LIZJ) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftSearchView, 1);
                }
                c1650680swp.LIZ(GiftPanelPreloadView.VerticalPageItem, 2);
                LIZLLL(c1650680swp);
                c1650680swp.LIZIZ();
            }

            public final void LIZLLL(C1650680swp c1650680swp) {
                if (C1646760sqV.LJI()) {
                    c1650680swp.LIZ(GiftPanelPreloadView.TopicViewPageItem, 1);
                }
                if (C1646420spx.LJIIIIZZ().LIZIZ()) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftMostlyUsedHeaderViewHolderItem, 1);
                }
                if (this.LIZLLL) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftDynamicPanel, 1);
                }
            }

            @Override // X.InterfaceC1650740swv
            public final boolean LIZIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (this.LJI) {
                    C21223317um.LIZJ(4, "ttlive_gift_preload_new", "view preloading is in progress, skip", null);
                    return false;
                }
                if (trigger instanceof C1643830slm) {
                    return this.LIZ.LIZIZ();
                }
                if (!(trigger instanceof C1643980sm1) && !(trigger instanceof C1647800ssB) && !(trigger instanceof C1650030svm)) {
                    if (trigger instanceof C1647790ssA) {
                        return this.LJFF.LIZJ();
                    }
                    if (trigger instanceof C1649980svh) {
                        return this.LJFF.LIZLLL();
                    }
                    if (trigger instanceof C1649940svd) {
                        if (!((C1649940svd) trigger).LIZ || !this.LJFF.LJ()) {
                            return false;
                        }
                        return true;
                    }
                    if (!(trigger instanceof C1649990svi)) {
                        return true;
                    }
                    if (!this.LJFF.LIZIZ() || ((C1649990svi) trigger).LIZ > 3) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, java.lang.Object] */
            @Override // X.InterfaceC1650740swv
            public final View LIZJ(AbstractC1650750sww cacheKey) {
                Pair pair;
                LinkedList<View> linkedList;
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                Object obj = cacheKey.LIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                C1650700swr c1650700swr = this.LIZIZ;
                Object obj2 = ((LinkedHashMap) c1650700swr.LIZJ).get(Integer.valueOf(iIntValue));
                Object objLJFF = null;
                if (obj2 != null && (linkedList = c1650700swr.LIZIZ.get(obj2)) != null && !linkedList.isEmpty()) {
                    pair = TuplesKt.to(linkedList.poll(), obj2);
                } else {
                    pair = TuplesKt.to(null, obj2);
                }
                ?? first = pair.getFirst();
                Object second = pair.getSecond();
                if (first != 0 && ((second == GiftPanelPreloadView.GiftSearchView && this.LIZJ) || (second == GiftPanelPreloadView.VerticalPageItem && !this.LIZJ))) {
                    C17ZK.j4.getClass();
                    GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                    if (giftPanelScopeLIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, GiftPanelMonitorService.class);
                    }
                    GiftPanelMonitorService giftPanelMonitorService = (GiftPanelMonitorService) objLJFF;
                    if (giftPanelMonitorService != null) {
                        giftPanelMonitorService.f6555t = true;
                    }
                }
                return first;
            }

            public final void LJ(C1650680swp c1650680swp) {
                if (!this.LJ) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftRechargeView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftMinorsNoticeView, 1);
                }
                if (!this.LIZLLL) {
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftActivityTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftCustomBarTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftDetailTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftDIYTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftLynxGrowthTouchView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftMarketingTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftSeriesTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftBuffCardTopView, 1);
                    c1650680swp.LIZ(GiftPanelPreloadView.GiftLynxCarnivalTopView, 1);
                }
            }

            @Override // X.InterfaceC1650740swv
            public final void LIZ(AbstractC1649950sve trigger) throws Throwable {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                this.LJI = true;
                if (trigger instanceof C1643830slm) {
                    LJI();
                } else if ((trigger instanceof C1643980sm1) || (trigger instanceof C1647800ssB)) {
                    LJFF();
                } else if (trigger instanceof C1650030svm) {
                    LJI();
                } else {
                    int iMin = 12;
                    if (trigger instanceof C1649980svh) {
                        C1650730swu c1650730swu = ((C1649980svh) trigger).LIZ;
                        if (c1650730swu != null) {
                            if (c1650730swu.LIZLLL <= 0) {
                                int i = c1650730swu.LIZJ;
                                if (i > 1) {
                                    iMin = Math.min(12, i * 4);
                                    C1650700swr c1650700swr = this.LIZIZ;
                                    c1650700swr.getClass();
                                    C1650680swp c1650680swp = new C1650680swp(c1650700swr);
                                    c1650680swp.LIZ(GiftPanelPreloadView.GridViewHolderItem, iMin);
                                    c1650680swp.LIZIZ();
                                }
                            } else {
                                C1650700swr c1650700swr2 = this.LIZIZ;
                                c1650700swr2.getClass();
                                C1650680swp c1650680swp2 = new C1650680swp(c1650700swr2);
                                c1650680swp2.LIZ(GiftPanelPreloadView.GridViewHolderItem, iMin);
                                c1650680swp2.LIZIZ();
                            }
                        }
                    } else if (trigger instanceof C1649940svd) {
                        C1650700swr c1650700swr3 = this.LIZIZ;
                        c1650700swr3.getClass();
                        C1650680swp c1650680swp3 = new C1650680swp(c1650700swr3);
                        c1650680swp3.LIZ(GiftPanelPreloadView.GridViewHolderItem, 12);
                        c1650680swp3.LIZIZ();
                    } else if (trigger instanceof C1649990svi) {
                        C1650700swr c1650700swr4 = this.LIZIZ;
                        c1650700swr4.getClass();
                        C1650680swp c1650680swp4 = new C1650680swp(c1650700swr4);
                        c1650680swp4.LIZ(GiftPanelPreloadView.GridViewHolderItem, 12);
                        c1650680swp4.LIZIZ();
                    } else if (trigger instanceof C1647790ssA) {
                        LJFF();
                    } else if (trigger instanceof C1649960svf) {
                        C1650700swr c1650700swr5 = this.LIZIZ;
                        c1650700swr5.getClass();
                        C1650680swp c1650680swp5 = new C1650680swp(c1650700swr5);
                        c1650680swp5.LIZ(GiftPanelPreloadView.SendGiftView, 1);
                        c1650680swp5.LIZIZ();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                this.LJI = false;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "preloadContext");
                this.LIZ = this;
                this.LIZIZ = new C1650700swr(context);
                this.LIZJ = C1646760sqV.LIZIZ();
                this.LIZLLL = C1646760sqV.LIZ();
                this.LJ = C1646760sqV.LIZLLL();
                this.LJFF = GiftPreloadSettingsKt.LIZ();
            }
        };
        this.g = new C1649930svc(this);
        this.h = new GiftExtraPreloader(giftExtraRepo, this);
        this.i = new InterfaceC1650740swv<C1650950sxG>() { // from class: X.0swq
            public C1650950sxG LIZ;
            public long LIZIZ;
            public boolean LIZJ;
            public final boolean LIZLLL = GiftPreloadSettingsKt.LIZ().LJII();

            @Override // X.InterfaceC1650740swv
            public final void clear() {
                this.LIZ = null;
            }

            @Override // X.InterfaceC1650740swv
            public final GiftPreloadResType resourceType() {
                return GiftPreloadResType.ANNIE_LYNX_MODEL;
            }

            @Override // X.InterfaceC1650740swv
            public final boolean LIZIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (!this.LIZLLL || this.LIZJ || ((this.LIZ != null && System.currentTimeMillis() - this.LIZIZ < PageSessionHandleDelay.DEFAULT) || (!(trigger instanceof C1643980sm1) && !(trigger instanceof C1647790ssA)))) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1650740swv
            public final C1650950sxG LIZJ(AbstractC1650750sww cacheKey) {
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                if (!this.LIZLLL || this.LIZ == null || System.currentTimeMillis() - this.LIZIZ >= PageSessionHandleDelay.DEFAULT) {
                    return null;
                }
                C1650950sxG c1650950sxG = this.LIZ;
                this.LIZ = null;
                return c1650950sxG;
            }

            @Override // X.InterfaceC1650740swv
            public final void LIZ(AbstractC1649950sve trigger) {
                List<Behavior> listEmptyList;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                this.LIZJ = true;
                String strLIZ = C1646440spz.LJIIJ().LIZ();
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1650790sx0 interfaceC1650790sx0 = (InterfaceC1650790sx0) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1650790sx0.class);
                if (interfaceC1650790sx0 == null || (listEmptyList = interfaceC1650790sx0.getBehaviorList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                InterfaceC21093917Zu interfaceC21093917Zu = (InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class);
                Uri uri = Uri.parse(strLIZ);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                this.LIZ = new C1650950sxG(interfaceC21093917Zu.kq0(uri, CollectionsKt__CollectionsKt.emptyList(), listEmptyList));
                this.LIZIZ = System.currentTimeMillis();
                this.LIZJ = false;
            }
        };
        this.j = roomDataService.k6();
    }
}
