package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.NotMappedException;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21571619Nn {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final BottomBarName LIZJ;
    public boolean LIZLLL;
    public final Map<String, Integer> LJ;
    public final ILargeFontModeService LJFF;
    public final Map<BottomBarName, Map<Integer, Integer>> LJI;

    public final View LIZ() throws NotMappedException {
        if (this.LIZLLL) {
            return this.LIZIZ;
        }
        throw new NotMappedException();
    }

    public final void LIZIZ() {
        LIZLLL(40, 12, 0, 0, 0);
        LJ(8.0f, ResUtilKt.getColor(R.color.__res_0x7f060078));
        LIZJ();
    }

    public final void LIZJ() {
        int iIntValue;
        if (this.LIZLLL) {
            return;
        }
        Map<Integer, Integer> map = this.LJI.get(this.LIZJ);
        if (map != null) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, entry.getKey().intValue());
                Integer value = entry.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = -1;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setId(iIntValue);
                SceneContextHookUtil.setViewInvokePoint(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.CommonFeedLeftBottomViewAdapter.mappingViewId()");
            }
        }
        this.LIZLLL = true;
    }

    public final void LJ(float f, int i) {
        float[] fArr = new float[8];
        int i2 = 0;
        do {
            fArr[i2] = f;
            i2++;
        } while (i2 < 8);
        LJFF(i, fArr);
    }

    public final void LJFF(int i, float[] fArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.r_y_res_0x7f0a78ec);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            ArrayList arrayList = new ArrayList(fArr.length);
            for (float f : fArr) {
                arrayList.add(Float.valueOf(DuxUnitExtensionKt.dp2px(f)));
            }
            gradientDrawable.setCornerRadii(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
            gradientDrawable.setColor(i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        }
    }

    public C21571619Nn(Context context, ViewGroup commonFeedLeftBottomView, BottomBarName barName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commonFeedLeftBottomView, "commonFeedLeftBottomView");
        Intrinsics.checkNotNullParameter(barName, "barName");
        this.LIZ = context;
        this.LIZIZ = commonFeedLeftBottomView;
        this.LIZJ = barName;
        IHotSpotFeedService.Companion.getClass();
        Map<String, Integer> hotSpotFeedBottomViewLayoutIds = C1331610keC.LIZIZ.getHotSpotFeedBottomViewLayoutIds();
        this.LJ = hotSpotFeedBottomViewLayoutIds;
        this.LJFF = LargeFontModeService.LIZ();
        BottomBarName bottomBarName = BottomBarName.RELATED_SEARCH;
        Integer numValueOf = Integer.valueOf(R.id.kj8);
        Integer numValueOf2 = Integer.valueOf(R.id.kk0);
        Integer numValueOf3 = Integer.valueOf(R.id.title);
        Integer numValueOf4 = Integer.valueOf(R.id.z0q);
        Integer numValueOf5 = Integer.valueOf(R.id.z0k);
        this.LJI = MapsKt__MapsKt.mapOf(TuplesKt.to(BottomBarName.COMPILATION_DETAIL, MapsKt__MapsKt.emptyMap()), TuplesKt.to(bottomBarName, MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, Integer.valueOf(R.id.yyj)), TuplesKt.to(numValueOf2, numValueOf3), TuplesKt.to(numValueOf4, Integer.valueOf(R.id.content)), TuplesKt.to(numValueOf5, Integer.valueOf(R.id.hp5)))), TuplesKt.to(BottomBarName.RELATED_TOUTIAO, MapsKt__MapsKt.emptyMap()), TuplesKt.to(BottomBarName.RELATED_XIGUA, MapsKt__MapsKt.emptyMap()), TuplesKt.to(BottomBarName.PLAYLET, MapsKt__MapsKt.emptyMap()), TuplesKt.to(BottomBarName.TRENDING_PAGE, MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(R.id.kj9), hotSpotFeedBottomViewLayoutIds.get("head_icon_container")), TuplesKt.to(numValueOf, hotSpotFeedBottomViewLayoutIds.get("head_icon")), TuplesKt.to(Integer.valueOf(R.id.ooy), hotSpotFeedBottomViewLayoutIds.get("normal_container_text")), TuplesKt.to(numValueOf2, hotSpotFeedBottomViewLayoutIds.get("head_text")), TuplesKt.to(numValueOf4, hotSpotFeedBottomViewLayoutIds.get("title_text")), TuplesKt.to(Integer.valueOf(R.id.hqf), hotSpotFeedBottomViewLayoutIds.get("tail_text")), TuplesKt.to(numValueOf5, hotSpotFeedBottomViewLayoutIds.get("tail_icon")))), TuplesKt.to(BottomBarName.RELATED_LIVE, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(numValueOf4, numValueOf3))), TuplesKt.to(BottomBarName.DISLIKE, MapsKt__MapsKt.emptyMap()), TuplesKt.to(BottomBarName.RECOMMEND_RELATED_PAGE, MapsKt__MapsKt.emptyMap()));
    }

    public final void LIZLLL(int i, int i2, int i3, int i4, int i5) {
        FrameLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.r_y_res_0x7f0a78ec);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.height = DuxUnitExtensionKt.dp2px(i);
                layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(i4));
                layoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(i3);
                layoutParams.topMargin = DuxUnitExtensionKt.dp2px(i2);
                layoutParams.setMarginStart(DuxUnitExtensionKt.dp2px(i5));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }
}
