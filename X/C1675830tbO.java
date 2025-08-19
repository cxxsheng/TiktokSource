package X;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumOuterSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchDetailFeedDataExtension;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675830tbO {
    public static final /* synthetic */ int LJIJJLI = 0;
    public final Context LIZ;
    public Aweme LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public Boolean LJ;
    public View LJFF;
    public Integer LJI;
    public View LJII;
    public Boolean LJIIIIZZ;
    public Boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Integer LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public String LJIJ;
    public IPlayerManager LJIJI;
    public Surface LJIJJ;

    public final void LIZJ() throws JSONException {
        String str;
        InterfaceC2387481IRj interfaceC2387481IRj;
        SearchCommonMobParam searchCommonMobParamLIZ;
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("refer", this.LJIIL);
        bundle.putInt("page_type", this.LJIIZILJ);
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
            str = "";
        }
        bundle.putString("search_id", str);
        bundle.putInt("photos_position", RangesKt___RangesKt.coerceAtLeast(this.LJIILLIIL, 0));
        bundle.putString("search_params", this.LJIJ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_result_id", "aweme_id");
        bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putString("id", aweme.getAid());
        bundle.putString("video_from", this.LJIILL);
        SearchBtmProvider.INSTANCE.getClass();
        FragmentBundleDataDelegateKt.put(bundle, "source_btm_token", SearchCardMobHelper.LJ(this.LJFF, aweme, SearchBtmProvider.LIZIZ(aweme)));
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(this.LIZ);
        detailFeedRouterBuildRoute.animConfig(new C1BGF(0, Integer.valueOf(R.anim.__res_0x7f01029e), Integer.valueOf(R.anim.__res_0x7f01029f), null, 28));
        WeakReference<InterfaceC2387481IRj> weakReference = C0ZDG.LIZ;
        if (weakReference != null && (interfaceC2387481IRj = weakReference.get()) != null) {
            detailFeedRouterBuildRoute.dataExtension(SearchDetailFeedDataExtension.class, interfaceC2387481IRj.getAwemeList());
        } else {
            detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
        }
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
    }

    public C1675830tbO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJIIZILJ = 9;
    }

    public final void LIZLLL(View view, final Function0<Unit> function0) {
        C1079290e5E.LIZIZ.LIZ(LIZ(view, 2, new ALambdaS917S0100000_33(this, 604)), new IEnterResultHandler() { // from class: X.0tbP
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() throws JSONException {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                } else {
                    this.LIZJ();
                }
            }
        });
    }

    public final SlidesStartContext LIZ(View view, int i, Function1<? super SlidesDetailParamsProxy.Builder, Unit> function1) {
        C1678930tgO c1678930tgO = SlidesDetailParamsProxy.Companion;
        c1678930tgO.getClass();
        SlidesDetailParamsProxy.Builder builderLIZIZ = C1678930tgO.LIZIZ();
        builderLIZIZ.LJIIJ(this.LJIIZILJ);
        builderLIZIZ.LJFF(Intrinsics.areEqual(this.LJIIIIZZ, Boolean.TRUE));
        String str = this.LJIJ;
        if (str != null) {
            Bundle bundle = builderLIZIZ.LIZ;
            c1678930tgO.getClass();
            bundle.putString(SlidesDetailParamsProxy.intentKeys[19], str);
        }
        builderLIZIZ.LJIIJJI(RangesKt___RangesKt.coerceAtLeast(this.LJIILLIIL, 0));
        builderLIZIZ.LJI(this.LJIILJJIL);
        builderLIZIZ.LJIILJJIL(i);
        String str2 = this.LJIIJ;
        if (str2 != null) {
            Bundle bundle2 = builderLIZIZ.LIZ;
            c1678930tgO.getClass();
            bundle2.putString(SlidesDetailParamsProxy.intentKeys[33], str2);
        }
        Bundle bundle3 = new Bundle();
        Boolean bool = this.LJ;
        if (bool != null) {
            bundle3.putBoolean("end_multi_photo_consume_ignore_first_report", bool.booleanValue());
        }
        Aweme aweme = this.LIZIZ;
        SearchBtmProvider.INSTANCE.getClass();
        FragmentBundleDataDelegateKt.put(bundle3, "source_btm_token", SearchCardMobHelper.LJ(this.LJFF, aweme, SearchBtmProvider.LIZIZ(aweme)));
        bundle3.putString("search_id", this.LJIIJJI);
        builderLIZIZ.setOptExtraBundle(bundle3);
        if (function1 != null) {
            function1.invoke(builderLIZIZ);
        }
        Boolean bool2 = this.LJIIIZ;
        if (bool2 != null) {
            builderLIZIZ.LJIIIZ(bool2.booleanValue());
        }
        Integer num = this.LJIILIIL;
        if (num != null) {
            builderLIZIZ.LJII(num.intValue());
        }
        IPlayerManager iPlayerManager = this.LJIJI;
        Surface surface = this.LJIJJ;
        String str3 = this.LJIIL;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        C1673290tXI.LIZ(builderLIZIZ, str3);
        Context context = this.LIZ;
        Aweme aweme2 = this.LIZIZ;
        String str5 = this.LJIIL;
        if (str5 != null) {
            str4 = str5;
        }
        SlidesStartContext slidesStartContext = new SlidesStartContext(context, aweme2, str4, builderLIZIZ);
        slidesStartContext.LJI = iPlayerManager;
        slidesStartContext.setSurface(surface);
        slidesStartContext.LJIIIZ = view;
        if (SearchAlbumStyleAB.LIZJ()) {
            Lazy lazy = SearchAlbumOuterSilence.LIZ;
            if (SearchAlbumOuterSilence.LIZ(slidesStartContext.LIZIZ) && iPlayerManager != null) {
                slidesStartContext.LJFF = new InterfaceC1662920tGZ() { // from class: X.0tbR
                    @Override // X.InterfaceC1662920tGZ
                    public final void LIZ(long j, String str6) {
                    }

                    @Override // X.InterfaceC1662920tGZ
                    public final void LIZIZ(float f) {
                    }

                    @Override // X.InterfaceC1662920tGZ
                    public final void LIZJ(String str6) {
                    }
                };
            }
        }
        return slidesStartContext;
    }

    public static void LIZIZ(final C1675830tbO c1675830tbO, String str, boolean z, boolean z2, boolean z3, Function0 function0, int i) {
        int iIntValue;
        final Function0 function02 = function0;
        final boolean z4 = z3;
        final boolean z5 = z2;
        final boolean z6 = z;
        final String str2 = str;
        if ((i & 1) != 0) {
            str2 = null;
        }
        if ((i & 2) != 0) {
            z6 = false;
        }
        if ((i & 4) != 0) {
            z5 = false;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        if ((i & 16) != 0) {
            function02 = null;
        }
        IEnterResultHandler iEnterResultHandler = new IEnterResultHandler() { // from class: X.0tbQ
            @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
            public final void onEnterFail() throws JSONException {
                Function0<Unit> function03 = function02;
                if (function03 != null) {
                    function03.invoke();
                } else {
                    c1675830tbO.LIZJ();
                }
            }
        };
        Function1<SlidesDetailParamsProxy.Builder, Unit> function1 = new Function1<SlidesDetailParamsProxy.Builder, Unit>() { // from class: com.ss.android.ugc.aweme.search.utils.SearchFullPageRouter$open$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy.Builder r8) {
                /*
                    Method dump skipped, instructions count: 348
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.utils.SearchFullPageRouter$open$2.invoke(java.lang.Object):java.lang.Object");
            }
        };
        View view = c1675830tbO.LJII;
        Integer num = c1675830tbO.LJI;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
        SlidesStartContext slidesStartContextLIZ = c1675830tbO.LIZ(null, iIntValue, function1);
        if (view != null) {
            slidesStartContextLIZ.LJIIIZ = view;
        }
        c1079290e5E.LIZ(slidesStartContextLIZ, iEnterResultHandler);
    }

    public static void LJFF(C1675830tbO c1675830tbO, String str, String str2, String str3, Integer num, String str4, String str5, int i) {
        String str6;
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            str6 = "from_search_module_detail";
        } else {
            str6 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        c1675830tbO.LJIIL = str;
        c1675830tbO.LJIILJJIL = str2;
        c1675830tbO.LJIIZILJ = 9;
        c1675830tbO.LJIJ = str3;
        c1675830tbO.LJIILIIL = num;
        c1675830tbO.LJIILL = str6;
        c1675830tbO.LJIIJJI = str4;
        c1675830tbO.LJIIJ = str5;
    }

    public static void LJ(C1675830tbO c1675830tbO, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, View view, Boolean bool5, Integer num, View view2, int i) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        if ((i & 4) != 0) {
            bool3 = null;
        }
        if ((i & 8) != 0) {
            bool4 = null;
        }
        if ((i & 16) != 0) {
            view = null;
        }
        if ((i & 32) != 0) {
            bool5 = null;
        }
        if ((i & 64) != 0) {
            num = null;
        }
        if ((i & 128) != 0) {
            view2 = null;
        }
        c1675830tbO.LJIIIIZZ = bool;
        c1675830tbO.LJIIIZ = bool2;
        c1675830tbO.LIZJ = bool3;
        c1675830tbO.LJ = bool4;
        c1675830tbO.LJFF = view;
        c1675830tbO.LIZLLL = bool5;
        c1675830tbO.LJI = num;
        c1675830tbO.LJII = view2;
    }
}
