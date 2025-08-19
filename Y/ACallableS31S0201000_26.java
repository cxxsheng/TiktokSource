package Y;

import X.C0YET;
import X.C1172180gV3;
import X.C1176270gbe;
import X.C1178600gfP;
import X.C1178790gfi;
import X.C1179810ghM;
import X.C1180130ghs;
import X.C1180140ght;
import X.C1209480hTD;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.GSAttachedText;
import com.ss.android.ugc.aweme.discover.model.GsIconStruct;
import com.ss.android.ugc.aweme.discover.model.GsIconStructKt;
import com.ss.android.ugc.aweme.discover.model.GsLabel;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTitle;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchTransferBitmapEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ACallableS31S0201000_26 implements Callable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$2(ACallableS31S0201000_26 aCallableS31S0201000_26) throws Throwable {
        ((SearchAsyncInflater) aCallableS31S0201000_26.l0).LJIIJ(aCallableS31S0201000_26.i2, (LinkedList) ((Ref.ObjectRef) aCallableS31S0201000_26.l1).element);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        if (Intrinsics.areEqual(((C1209480hTD) aCallableS31S0201000_26.l0).d.LIZIZ(), "dot_line")) {
            AiTextMarkdownControlPresenter aiTextMarkdownControlPresenter = (AiTextMarkdownControlPresenter) aCallableS31S0201000_26.l1;
            String str = ((C1209480hTD) aCallableS31S0201000_26.l0).e;
            if (str == null) {
                str = "";
            }
            aiTextMarkdownControlPresenter.i0(aCallableS31S0201000_26.i2, str, true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        if (C1178600gfP.LIZJ == null) {
            boolean zLIZIZ = C1178600gfP.LIZIZ(false);
            int i = aCallableS31S0201000_26.i2;
            C1172180gV3 c1172180gV3 = (C1172180gV3) aCallableS31S0201000_26.l0;
            FragmentActivity fragmentActivity = (FragmentActivity) aCallableS31S0201000_26.l1;
            if (i == c1172180gV3.a) {
                C1178600gfP.LIZJ = Boolean.valueOf(zLIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(fragmentActivity);
                sb.append(" async query location permission: ");
                sb.append(zLIZIZ);
                CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb));
            }
        }
        if (C1178600gfP.LIZLLL == null) {
            boolean zLIZ = C1178600gfP.LIZ(false);
            int i2 = aCallableS31S0201000_26.i2;
            C1172180gV3 c1172180gV32 = (C1172180gV3) aCallableS31S0201000_26.l0;
            FragmentActivity fragmentActivity2 = (FragmentActivity) aCallableS31S0201000_26.l1;
            if (i2 == c1172180gV32.a) {
                C1178600gfP.LIZLLL = Boolean.valueOf(zLIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(fragmentActivity2);
                sb2.append(" async query contact permission: ");
                sb2.append(zLIZ);
                CachalotALog.LJ("LocationPermissionPerfOpt", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        String enterFrom;
        String enterFromSecond;
        String searchFrom;
        VisualSearchTransferBitmapEvent visualSearchTransferBitmapEvent = new VisualSearchTransferBitmapEvent();
        visualSearchTransferBitmapEvent.LJLJL(aCallableS31S0201000_26.i2);
        visualSearchTransferBitmapEvent.LJLJLJ(((Ref.IntRef) aCallableS31S0201000_26.l0).element);
        VisualSearchParams visualSearchParams = (VisualSearchParams) aCallableS31S0201000_26.l1;
        String str = "";
        if (visualSearchParams == null || (enterFrom = visualSearchParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        visualSearchTransferBitmapEvent.LJJIJIIJI(enterFrom);
        VisualSearchParams visualSearchParams2 = (VisualSearchParams) aCallableS31S0201000_26.l1;
        if (visualSearchParams2 == null || (enterFromSecond = visualSearchParams2.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        visualSearchTransferBitmapEvent.LJJJLL(enterFromSecond);
        VisualSearchParams visualSearchParams3 = (VisualSearchParams) aCallableS31S0201000_26.l1;
        if (visualSearchParams3 != null && (searchFrom = visualSearchParams3.getSearchFrom()) != null) {
            str = searchFrom;
        }
        visualSearchTransferBitmapEvent.LJJJLZIJ(str);
        visualSearchTransferBitmapEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        String strLIZ;
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        trendingWordsShowMobEvent.LLIIL("guide_search");
        trendingWordsShowMobEvent.LJZI(((C1179810ghM) aCallableS31S0201000_26.l0).getSearchPosition());
        trendingWordsShowMobEvent.LJJIJIIJI(((C1179810ghM) aCallableS31S0201000_26.l0).getSearchPosition());
        trendingWordsShowMobEvent.LJJIJIL(((GuideSearchWord) aCallableS31S0201000_26.l1).getId());
        C0YET c0yet = ISearchContext.LIZ;
        String searchLabel = ((C1179810ghM) aCallableS31S0201000_26.l0).getSearchLabel();
        c0yet.getClass();
        C0YET.LIZIZ(searchLabel);
        trendingWordsShowMobEvent.LJJLIIIJ(C1176270gbe.LIZLLL());
        trendingWordsShowMobEvent.LJJLIIJ(0);
        trendingWordsShowMobEvent.LJZ(((C1179810ghM) aCallableS31S0201000_26.l0).getOriginalKeyword());
        C0YET.LIZIZ(((C1179810ghM) aCallableS31S0201000_26.l0).getSearchLabel());
        trendingWordsShowMobEvent.LJJLL(C1176270gbe.LIZLLL());
        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(aCallableS31S0201000_26.i2));
        trendingWordsShowMobEvent.LLIIIZ(((GuideSearchWord) aCallableS31S0201000_26.l1).getWord());
        trendingWordsShowMobEvent.LJLLLLLL(((GuideSearchWord) aCallableS31S0201000_26.l1).getQueryId());
        trendingWordsShowMobEvent.LJLLLL(((C1179810ghM) aCallableS31S0201000_26.l0).getOriginalKeyword());
        trendingWordsShowMobEvent.LLIILII(GsIconStructKt.LIZJ((GuideSearchWord) aCallableS31S0201000_26.l1));
        GsIconStruct icon = ((GuideSearchWord) aCallableS31S0201000_26.l1).getIcon();
        if (icon != null) {
            strLIZ = GsIconStructKt.LIZ(icon);
        } else {
            strLIZ = null;
        }
        trendingWordsShowMobEvent.LJJI("label_content", strLIZ);
        trendingWordsShowMobEvent.LJLJLJ();
        trendingWordsShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        String str;
        String id;
        String name;
        String strLIZ;
        GsTitle title;
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LLIIL("guide_search");
        String str2 = "search_order_center";
        if (C1178790gfi.LIZ(((C1180140ght) aCallableS31S0201000_26.l0).a)) {
            str = "search_order_center";
        } else {
            str = "ecommerce";
        }
        trendingWordsClickMobEvent.LJZI(str);
        if (!C1178790gfi.LIZ(((C1180140ght) aCallableS31S0201000_26.l0).a)) {
            str2 = "search_ecommerce";
        }
        trendingWordsClickMobEvent.LJJIJIIJI(str2);
        trendingWordsClickMobEvent.LJJIJIL(((GuideSearchWord) aCallableS31S0201000_26.l1).getId());
        trendingWordsClickMobEvent.LLIIIZ(((GuideSearchWord) aCallableS31S0201000_26.l1).getWord());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS31S0201000_26.i2));
        GsTab gsTab = ((C1180140ght) aCallableS31S0201000_26.l0).f3001m;
        String text = null;
        if (gsTab != null) {
            id = gsTab.getId();
        } else {
            id = null;
        }
        trendingWordsClickMobEvent.LLFFF(id);
        GsTab gsTab2 = ((C1180140ght) aCallableS31S0201000_26.l0).f3001m;
        if (gsTab2 != null && (title = gsTab2.getTitle()) != null) {
            name = title.getName();
        } else {
            name = null;
        }
        trendingWordsClickMobEvent.LLFF(name);
        trendingWordsClickMobEvent.LLFII(Integer.valueOf(((C1180140ght) aCallableS31S0201000_26.l0).i));
        GsIconStruct icon = ((GuideSearchWord) aCallableS31S0201000_26.l1).getIcon();
        if (icon != null) {
            strLIZ = GsIconStructKt.LIZ(icon);
        } else {
            strLIZ = null;
        }
        trendingWordsClickMobEvent.LJJI("label_content", strLIZ);
        GuideSearchWord guideSearchWord = (GuideSearchWord) aCallableS31S0201000_26.l1;
        List<GSAttachedText> attachedTextList = guideSearchWord.getAttachedTextList();
        if (attachedTextList != null && attachedTextList.size() > 0) {
            try {
                trendingWordsClickMobEvent.LJJI("sub_content", new Gson().toJson(guideSearchWord.getAttachedTextList()));
                Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                Result.m1866constructorimpl(trendingWordsClickMobEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.gui3.ada.CommodityGuideSearchV2RycAdapter$sendClickMobEventByItem$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        trendingWordsClickMobEvent.LJLLLLLL(((GuideSearchWord) aCallableS31S0201000_26.l1).getQueryId());
        trendingWordsClickMobEvent.LJJLL(((C1180140ght) aCallableS31S0201000_26.l0).j);
        trendingWordsClickMobEvent.LJJLIIIJ(((C1180140ght) aCallableS31S0201000_26.l0).j);
        trendingWordsClickMobEvent.LJJLIIJ(0);
        trendingWordsClickMobEvent.LJZ(((C1180140ght) aCallableS31S0201000_26.l0).l);
        trendingWordsClickMobEvent.LJJLIIIJJI(GsIconStructKt.LIZIZ((GuideSearchWord) aCallableS31S0201000_26.l1));
        trendingWordsClickMobEvent.LLIILII(GsIconStructKt.LIZJ((GuideSearchWord) aCallableS31S0201000_26.l1));
        GsLabel label = ((GuideSearchWord) aCallableS31S0201000_26.l1).getLabel();
        if (label != null) {
            text = label.getText();
        }
        trendingWordsClickMobEvent.LJJI("attribute", text);
        trendingWordsClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS31S0201000_26 aCallableS31S0201000_26) {
        String str;
        String id;
        String name;
        String strLIZ;
        GsTitle title;
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LLIIL("guide_search");
        String str2 = "search_order_center";
        if (C1178790gfi.LIZ(((C1180130ghs) aCallableS31S0201000_26.l0).a)) {
            str = "search_order_center";
        } else {
            str = "ecommerce";
        }
        trendingWordsClickMobEvent.LJZI(str);
        if (!C1178790gfi.LIZ(((C1180130ghs) aCallableS31S0201000_26.l0).a)) {
            str2 = "search_ecommerce";
        }
        trendingWordsClickMobEvent.LJJIJIIJI(str2);
        trendingWordsClickMobEvent.LJJIJIL(((GuideSearchWord) aCallableS31S0201000_26.l1).getId());
        trendingWordsClickMobEvent.LLIIIZ(((GuideSearchWord) aCallableS31S0201000_26.l1).getWord());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS31S0201000_26.i2));
        GsTab gsTab = ((C1180130ghs) aCallableS31S0201000_26.l0).f3000m;
        String text = null;
        if (gsTab != null) {
            id = gsTab.getId();
        } else {
            id = null;
        }
        trendingWordsClickMobEvent.LLFFF(id);
        GsTab gsTab2 = ((C1180130ghs) aCallableS31S0201000_26.l0).f3000m;
        if (gsTab2 != null && (title = gsTab2.getTitle()) != null) {
            name = title.getName();
        } else {
            name = null;
        }
        trendingWordsClickMobEvent.LLFF(name);
        trendingWordsClickMobEvent.LLFII(Integer.valueOf(((C1180130ghs) aCallableS31S0201000_26.l0).i));
        GsIconStruct icon = ((GuideSearchWord) aCallableS31S0201000_26.l1).getIcon();
        if (icon != null) {
            strLIZ = GsIconStructKt.LIZ(icon);
        } else {
            strLIZ = null;
        }
        trendingWordsClickMobEvent.LJJI("label_content", strLIZ);
        GuideSearchWord guideSearchWord = (GuideSearchWord) aCallableS31S0201000_26.l1;
        List<GSAttachedText> attachedTextList = guideSearchWord.getAttachedTextList();
        if (attachedTextList != null && attachedTextList.size() > 0) {
            try {
                trendingWordsClickMobEvent.LJJI("sub_content", new Gson().toJson(guideSearchWord.getAttachedTextList()));
                Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                Result.m1866constructorimpl(trendingWordsClickMobEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.gui3.ada.CommodityGuideSearchV3RycAdapter$sendClickMobEventByItem$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        trendingWordsClickMobEvent.LJLLLLLL(((GuideSearchWord) aCallableS31S0201000_26.l1).getQueryId());
        trendingWordsClickMobEvent.LJJLL(((C1180130ghs) aCallableS31S0201000_26.l0).j);
        trendingWordsClickMobEvent.LJJLIIIJ(((C1180130ghs) aCallableS31S0201000_26.l0).j);
        trendingWordsClickMobEvent.LJJLIIJ(0);
        trendingWordsClickMobEvent.LJZ(((C1180130ghs) aCallableS31S0201000_26.l0).l);
        trendingWordsClickMobEvent.LJJLIIIJJI(GsIconStructKt.LIZIZ((GuideSearchWord) aCallableS31S0201000_26.l1));
        trendingWordsClickMobEvent.LLIILII(GsIconStructKt.LIZJ((GuideSearchWord) aCallableS31S0201000_26.l1));
        GsLabel label = ((GuideSearchWord) aCallableS31S0201000_26.l1).getLabel();
        if (label != null) {
            text = label.getText();
        }
        trendingWordsClickMobEvent.LJJI("attribute", text);
        trendingWordsClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public ACallableS31S0201000_26(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.i2 = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
