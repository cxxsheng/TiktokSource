package X;

import X.C06TT;
import X.C504530Jjk;
import X.C605410Ni4;
import X.C606020Nj3;
import X.C608240Nmd;
import X.C608400Nmt;
import X.C608450Nmy;
import X.C608740NnR;
import X.C608970Nno;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.util.BcmExtKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.event.WindowProductTagShowEvent;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$behavior$1;
import com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$eventReporter$1;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.ECWindowComponentUtil;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Nmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608450Nmy extends AbstractC609130No4 {
    public static final /* synthetic */ int q = 0;
    public final InterfaceC609470Noc i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Object> f1887m;
    public final C608510Nn4 n;
    public final ECWindowPlayableProductCardGroupPresenter$behavior$1 o;
    public final ECWindowPlayableProductCardGroupPresenter$eventReporter$1 p;

    static {
        new C608400Nmt();
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return this.o;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return this.n;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC609170No8 LLJLILLLLZIIL() {
        return this.p;
    }

    public final BaseWindowTabViewModel LLJZIJLIL() {
        return (BaseWindowTabViewModel) this.k.getValue();
    }

    public final ECWindowViewModel LLL() {
        return (ECWindowViewModel) this.j.getValue();
    }

    public final String LLJZ(WindowV2ProductItemVO windowV2ProductItemVO) {
        Integer num = (Integer) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJIII);
        if (num != null) {
            int iIntValue = num.intValue();
            String str = (String) LLL().h.LJ.LIZ(C608240Nmd.LIZJ);
            if (str == null) {
                str = "a1.b7635.c68164";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".d066686_i");
            sb.append(iIntValue);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Nn4] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$behavior$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$eventReporter$1] */
    public C608450Nmy(final Fragment fragment, final WindowLayoutType windowLayoutType, Function1 schemaProcessor) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(schemaProcessor, "schemaProcessor");
        this.i = null;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 820));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 818));
        this.f1887m = new LinkedHashMap();
        this.n = new InterfaceC608690NnM() { // from class: X.0Nn4
            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return this.LIZ.LLL().i.getSecAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return this.LIZ.LLL().i.getAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLL().s;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_home_product_card");
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                if (windowLayoutType2 != null && C608600NnD.LIZ[windowLayoutType2.ordinal()] == 1) {
                    return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
                }
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
        };
        this.o = new InterfaceC609110No2() { // from class: com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$behavior$1
            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (!C06TT.LIZ(tag.getId()) && (tag instanceof WindowFollowCouponTagView)) {
                    this.LIZ.LLJZIJLIL().bl1(new ALambdaS539S0200000_14(this.LIZ, tag, 145));
                    DisposableScopeKt.addTo(ECWindowComponentUtil.LIZ(this.LIZ.LLL(), ((WindowFollowCouponTagView) tag).getFansCouponSceneParam()), this.LIZ.LLL());
                }
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                BaseWindowTabViewModel baseWindowTabViewModelLLJZIJLIL = this.LIZ.LLJZIJLIL();
                C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
                if (!baseWindowTabViewModelLLJZIJLIL.cl1(C608240Nmd.LJIIIIZZ, item.a)) {
                    return;
                }
                this.LIZ.LLJZIJLIL().bl1(new ALambdaS539S0200000_14(item, this.LIZ, 144));
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                String strLIZJ;
                C608740NnR c608740NnR;
                C608740NnR c608740NnR2;
                Intrinsics.checkNotNullParameter(tag, "tag");
                BaseWindowTabViewModel baseWindowTabViewModelLLJZIJLIL = this.LIZ.LLJZIJLIL();
                C605410Ni4<Set<String>> c605410Ni4 = C608240Nmd.LJII;
                StringBuilder sb = StringBuilderCache.get();
                C504530Jjk<C608740NnR> fansCouponSceneParam = tag.getFansCouponSceneParam();
                String strLIZ = null;
                if (fansCouponSceneParam != null && (c608740NnR2 = fansCouponSceneParam.LIZIZ) != null) {
                    strLIZJ = c608740NnR2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb.append(strLIZJ);
                C504530Jjk<C608740NnR> fansCouponSceneParam2 = tag.getFansCouponSceneParam();
                if (fansCouponSceneParam2 != null && (c608740NnR = fansCouponSceneParam2.LIZIZ) != null) {
                    strLIZ = c608740NnR.LIZ();
                }
                sb.append(strLIZ);
                if (baseWindowTabViewModelLLJZIJLIL.cl1(c605410Ni4, StringBuilderCache.release(sb))) {
                    this.LIZ.LLJZIJLIL().bl1(new ALambdaS539S0200000_14(this.LIZ, tag, 146));
                }
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) throws JSONException {
                String strBuild;
                Intrinsics.checkNotNullParameter(item, "item");
                if (StringUtilsKt.isNonNullOrEmpty(item.r)) {
                    int i = item.f;
                    if (i == 1) {
                        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(item.r);
                        C608450Nmy c608450Nmy = this.LIZ;
                        JSONObject jSONObject = BtmExtKt.toJSONObject(c608450Nmy.LLL().dl1());
                        jSONObject.put("author_id", c608450Nmy.LLL().i.getAuthorId());
                        urlBuilderV2.addOrReplaceParam("meta_info", jSONObject);
                        String strBuild2 = urlBuilderV2.build();
                        QContext qContext = this.LIZ.getQContext();
                        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                            fragmentActivityFindFragmentActivity = qContext.activity();
                        }
                        ECWindowViewModel eCWindowViewModelLLL = this.LIZ.LLL();
                        PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        C606020Nj3.LIZIZ(fragmentActivityFindFragmentActivity, eCWindowViewModelLLL, strBuild2, "a1.b7635.c68164.d22909", pageFinderVia, null);
                        this.LIZ.LLL().doEventAction("window_tag_click", TuplesKt.to("entrance_location", "store_page_product_card"), TuplesKt.to("enter_from", "store_page_product_card"), TuplesKt.to("product_id", item.a), TuplesKt.to("tag_type", "101"));
                        return;
                    }
                    if (i != 2) {
                        return;
                    }
                    String str = item.r;
                    if (str != null) {
                        C608450Nmy c608450Nmy2 = this.LIZ;
                        ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                        eCUrlBuilder.addParam("enter_from", "store_page_product_card");
                        eCUrlBuilder.addParam("pre_product_id", c608450Nmy2.LLL().i.getPreProductId());
                        eCUrlBuilder.addParam("pre_group_id", c608450Nmy2.LLL().i.getPreGroupId());
                        eCUrlBuilder.addParam("pre_room_id", c608450Nmy2.LLL().i.getPreRoomId());
                        eCUrlBuilder.addParam("entrance_location", "store_page_product_card");
                        String storeSourcePage = c608450Nmy2.LLL().i.getStoreSourcePage();
                        if (storeSourcePage == null) {
                            storeSourcePage = "";
                        }
                        eCUrlBuilder.addParam("store_source_page", storeSourcePage);
                        String storeSourceMethod = c608450Nmy2.LLL().i.getStoreSourceMethod();
                        if (storeSourceMethod == null) {
                            storeSourceMethod = "";
                        }
                        eCUrlBuilder.addParam("store_source_method", storeSourceMethod);
                        String storeGroupType = c608450Nmy2.LLL().i.getStoreGroupType();
                        if (storeGroupType == null) {
                            storeGroupType = "";
                        }
                        eCUrlBuilder.addParam("store_group_type", storeGroupType);
                        eCUrlBuilder.addParam("pass_through_api", (String) c608450Nmy2.LLL().i.getPassThroughParam("pass_through_api"));
                        strBuild = eCUrlBuilder.build();
                    } else {
                        strBuild = null;
                    }
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LIZ.LLJZ(item), Boolean.TRUE);
                    btmItemBuilder.withBtmPage(this.LIZ.l.getValue());
                    BcmParams bcmParams = new BcmParams();
                    bcmParams.put("category_id", this.LIZ.LLJZIJLIL().f);
                    BcmExtKt.setDescription(btmItemBuilder, bcmParams);
                    BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
                    QContext qContext2 = this.LIZ.getQContext();
                    FragmentActivity fragmentActivityFindFragmentActivity2 = ECUIExtensionsKt.findFragmentActivity(qContext2.context());
                    if (!(fragmentActivityFindFragmentActivity2 instanceof FragmentActivity) || fragmentActivityFindFragmentActivity2 == null) {
                        fragmentActivityFindFragmentActivity2 = qContext2.activity();
                    }
                    ECWindowViewModel eCWindowViewModelLLL2 = this.LIZ.LLL();
                    if (strBuild == null) {
                        strBuild = "";
                    }
                    PageFinder pageFinderVia2 = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                    C606020Nj3.LIZIZ(fragmentActivityFindFragmentActivity2, eCWindowViewModelLLL2, strBuild, "a1.b7635.c68164.d22909", pageFinderVia2, null);
                    ECWindowViewModel eCWindowViewModelLLL3 = this.LIZ.LLL();
                    PageFinder pageFinderVia3 = PageFinder.via(fragment);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
                    Pair[] pairArr = new Pair[8];
                    pairArr[0] = TuplesKt.to("author_id", this.LIZ.LLL().i.getAuthorId());
                    pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
                    pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
                    String storeSourcePage2 = this.LIZ.LLL().i.getStoreSourcePage();
                    if (storeSourcePage2 == null) {
                        storeSourcePage2 = "";
                    }
                    pairArr[3] = TuplesKt.to("store_source_page", storeSourcePage2);
                    String storeSourceMethod2 = this.LIZ.LLL().i.getStoreSourceMethod();
                    if (storeSourceMethod2 == null) {
                        storeSourceMethod2 = "";
                    }
                    pairArr[4] = TuplesKt.to("store_source_method", storeSourceMethod2);
                    String storeGroupType2 = this.LIZ.LLL().i.getStoreGroupType();
                    if (storeGroupType2 == null) {
                        storeGroupType2 = "";
                    }
                    pairArr[5] = TuplesKt.to("store_group_type", storeGroupType2);
                    pairArr[6] = TuplesKt.to("store_type", "shop");
                    pairArr[7] = TuplesKt.to("product_id", item.a);
                    eCWindowViewModelLLL3.doAnyEventActionWithBtm("a1.b7635.c68164.d22909", pageFinderVia3, "click_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:117:0x03a8  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x03e8 A[PHI: r6
              0x03e8: PHI (r6v2 java.lang.String) = (r6v19 java.lang.String), (r6v20 java.lang.String) binds: [B:113:0x039f, B:111:0x0399] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:134:0x042d  */
            /* JADX WARN: Removed duplicated region for block: B:173:0x05a4  */
            /* JADX WARN: Removed duplicated region for block: B:176:0x05ac  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x02d4  */
            @Override // X.InterfaceC609110No2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r47) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1531
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$behavior$1.LIZIZ(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO):void");
            }
        };
        this.p = new InterfaceC609170No8() { // from class: com.bytedance.android.window.shop.product.presenter.playable.ECWindowPlayableProductCardGroupPresenter$eventReporter$1
            public final Set<EventTags> LIZ;
            public final Set<EventTags> LIZIZ;

            @Override // X.InterfaceC609170No8
            public final Set<EventTags> LIZ() {
                return this.LIZIZ;
            }

            {
                Set<EventTags> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(EventTags.SECKILL_INFO);
                this.LIZ = setMutableSetOf;
                this.LIZIZ = setMutableSetOf;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC609170No8
            public final void LIZIZ(WindowV2ProductItemVO item, List<ECRitTag> ritTagList, Map<String, ? extends Object> eventParams) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(ritTagList, "ritTagList");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                String strLLJZ = this.LIZJ.LLJZ(item);
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strLLJZ, Boolean.FALSE);
                btmItemBuilder.withBtmPage(this.LIZJ.l.getValue());
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("category_id", this.LIZJ.LLJZIJLIL().f);
                BcmExtKt.setDescription(btmItemBuilder, bcmParams);
                this.LIZJ.f1887m.putAll(eventParams);
                View view = this.LIZJ.getView();
                WindowLayoutType windowLayoutType2 = windowLayoutType;
                ECWindowViewModel eCWindowViewModelLLL = this.LIZJ.LLL();
                BaseWindowTabViewModel baseWindowTabViewModelLLJZIJLIL = this.LIZJ.LLJZIJLIL();
                WindowLayoutType windowLayoutType3 = windowLayoutType;
                String str = this.LIZJ.LLJZIJLIL().f;
                if (str == null) {
                    str = "";
                }
                WindowBstReport.LJI(view, strLLJZ, item, windowLayoutType2, C608400Nmt.LIZ(eCWindowViewModelLLL, baseWindowTabViewModelLLJZIJLIL, item, windowLayoutType3, str), this.LIZJ.LLL(), this.LIZJ.LLJZIJLIL());
                if (!this.LIZJ.LLJZIJLIL().cl1(C608240Nmd.LJI, item.a)) {
                    return;
                }
                String str2 = (String) item.C.LIZ(C608240Nmd.LIZLLL);
                if (str2 == null) {
                    str2 = "product_card";
                }
                C608450Nmy c608450Nmy = this.LIZJ;
                Iterator<ECRitTag> it = ritTagList.iterator();
                while (it.hasNext()) {
                    WindowProductTagShowEvent windowProductTagShowEvent = new WindowProductTagShowEvent(true, it.next().getTrackParam(), str2, item);
                    windowProductTagShowEvent.with(c608450Nmy.LLL().f7344O, c608450Nmy.LLJZIJLIL().j.getValue());
                    windowProductTagShowEvent.post(null, null);
                }
                this.LIZJ.LLJZIJLIL().bl1(new ALambdaS845S0100000_14(this.LIZJ, 819));
            }
        };
    }
}
