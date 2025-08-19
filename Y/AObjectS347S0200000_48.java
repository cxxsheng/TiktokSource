package Y;

import X.C041H;
import X.C1317804yz;
import X.C1317904z0;
import X.C19452010wl;
import X.C1D3C;
import X.C2231941CHd;
import X.C2253651D2q;
import X.C2261661DXl;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.service.MainPageExperimentService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class AObjectS347S0200000_48 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$5(AObjectS347S0200000_48 aObjectS347S0200000_48) {
        return C2261661DXl.LLLZIL((C2261661DXl) aObjectS347S0200000_48.l0, (MainPageExperimentService) aObjectS347S0200000_48.l1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS347S0200000_48 aObjectS347S0200000_48) {
        ((TagLayout) aObjectS347S0200000_48.l0).setVideoItemParams((VideoItemParams) aObjectS347S0200000_48.l1);
        return null;
    }

    public static final Object invoke$4(AObjectS347S0200000_48 aObjectS347S0200000_48) {
        boolean z;
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS347S0200000_48.l0;
        Configuration configuration = (Configuration) aObjectS347S0200000_48.l1;
        headerDetailActivity.getClass();
        if (configuration.orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        headerDetailActivity.r4(z);
        return null;
    }

    public static final Object invoke$3(AObjectS347S0200000_48 aObjectS347S0200000_48) {
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS347S0200000_48.l0;
        TagLayout tagLayout = (TagLayout) aObjectS347S0200000_48.l1;
        c2253651D2q.w.LJIIL();
        if (tagLayout != null && (iFamiliarRecommendTagHandler = tagLayout.f8670m) != null) {
            iFamiliarRecommendTagHandler.LIZ();
        }
        VideoItemParams videoItemParams = c2253651D2q.k;
        if (videoItemParams != null && videoItemParams.getAweme() != null && C2253651D2q.LJJJLIIL(c2253651D2q.k.getAweme())) {
            return null;
        }
        C2231941CHd.LIZIZ(tagLayout);
        return null;
    }

    public static final Object invoke$2(AObjectS347S0200000_48 aObjectS347S0200000_48) {
        Long l;
        C2253651D2q c2253651D2q = (C2253651D2q) aObjectS347S0200000_48.l0;
        final TagLayout tagLayout = (TagLayout) aObjectS347S0200000_48.l1;
        c2253651D2q.w.LJIIJJI();
        if (tagLayout != null) {
            tagLayout.LJIIIZ(new C1D3C(c2253651D2q));
        }
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2253651D2q.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJIL().getRootView(), R.id.jm);
        if (tagLayout != null) {
            for (final View view : SequencesKt___SequencesKt.filterNotNull(C2231941CHd.LIZ(tagLayout))) {
                Object tag = view.getTag(R.id._2w_res_0x7f0a04d7);
                if ((tag instanceof Long) && (l = (Long) tag) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1CHe
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2231941CHd.LIZJ(tagLayout, view, viewGroup);
                            }
                        }, jLongValue);
                    }
                }
                C2231941CHd.LIZJ(tagLayout, view, viewGroup);
            }
        }
        return null;
    }

    public static final Object invoke$1(AObjectS347S0200000_48 aObjectS347S0200000_48) throws Resources.NotFoundException {
        int iIntValue;
        TagLayout tagLayout = (TagLayout) aObjectS347S0200000_48.l0;
        Aweme aweme = (Aweme) aObjectS347S0200000_48.l1;
        tagLayout.d = aweme;
        tagLayout.LJIIJ(Boolean.FALSE);
        if (tagLayout.g == null) {
            tagLayout.g = IMProxy.get().getFeedService().LJIIJJI(tagLayout.a);
        }
        int iDp2px = UnitUtils.dp2px(28.0d);
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        Integer numLJ = c19452010wl.LIZ().LJ(Integer.valueOf(iDp2px));
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = iDp2px;
        }
        if (!IMProxy.get().getFeedService().LJII()) {
            iDp2px = iIntValue;
        }
        if (tagLayout.g.getParent() == null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, iDp2px);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(tagLayout.getResources(), R.color.__res_0x7f060095);
            String strLIZ = c19452010wl.tagService().LIZ(null);
            if (!TextUtils.isEmpty(strLIZ)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            }
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(tagLayout.g);
            c1317904z0LIZ.LIZJ.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
            c1317904z0LIZ.LIZJ();
            tagLayout.addView(tagLayout.g, layoutParams);
        }
        if (tagLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tagLayout.getLayoutParams();
            marginLayoutParams.height = iDp2px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagLayout, marginLayoutParams);
        }
        tagLayout.setVisibility(0);
        C041H c041h = tagLayout.g;
        aweme.getRelationLabel();
        String str = tagLayout.b;
        if (str == null) {
            str = "";
        }
        c041h.LIZ(aweme, str);
        return null;
    }

    public AObjectS347S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
