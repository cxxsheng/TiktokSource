package Y;

import X.C1108360eq7;
import X.C1141200fh5;
import X.C2252361Cz1;
import X.C2253651D2q;
import X.C2262271DZu;
import X.C2262291DZw;
import X.C2264801Ddz;
import X.C2264881De7;
import X.C2264931DeC;
import X.RunnableC2250811CwW;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.launch.register.RedPointTask;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.CastInnerService;
import com.ss.android.ugc.aweme.projectscreen_impl.service.CastService;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AObjectS525S0100000_48 implements Function0 {
    public final int $t;
    public Object l0;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        ((RedPointTask) aObjectS525S0100000_48.l0).LIZ();
        return 0;
    }

    public static final Object invoke$1(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        ((RedPointTask) aObjectS525S0100000_48.l0).LIZ();
        return null;
    }

    public static final Object invoke$10(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        return ((C2252361Cz1) aObjectS525S0100000_48.l0).LJIIIZ();
    }

    public static final Object invoke$11(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        return ((C2252361Cz1) aObjectS525S0100000_48.l0).LIZIZ();
    }

    public static final Object invoke$4(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        return ((HeaderDetailActivity) aObjectS525S0100000_48.l0).getResources().getString(R.string.__res_0x7f116d21);
    }

    public static final Object invoke$5(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        return ((HeaderDetailActivity) aObjectS525S0100000_48.l0).getResources().getString(R.string.__res_0x7f116d20);
    }

    public static final Object invoke$6(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        ((HeaderDetailActivity) aObjectS525S0100000_48.l0).onBackPressed();
        return null;
    }

    public static final Object invoke$2(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        IFamiliarRecommendTagHandler iFamiliarRecommendTagHandler;
        TagLayout tagLayout = (TagLayout) ((C2253651D2q) aObjectS525S0100000_48.l0).b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
        if (tagLayout != null && (iFamiliarRecommendTagHandler = tagLayout.f8670m) != null) {
            iFamiliarRecommendTagHandler.LJII();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        BdpTransferActivity bdpTransferActivity = ((RunnableC2250811CwW) aObjectS525S0100000_48.l0).b.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bdpTransferActivity.e, bdpTransferActivity.d);
        return null;
    }

    public static final Object invoke$7(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        boolean z;
        HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS525S0100000_48.l0;
        if (headerDetailActivity.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        headerDetailActivity.r4(z);
        return null;
    }

    public static final Object invoke$12(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        C2262271DZu c2262271DZu = (C2262271DZu) aObjectS525S0100000_48.l0;
        if (c2262271DZu.s.getItemCount() == 0) {
            c2262271DZu.WV(true);
            return null;
        }
        c2262271DZu.s.LLLLLLLLLL();
        c2262271DZu.s.setShowFooter(true);
        c2262271DZu.v.reset();
        return null;
    }

    public static final Object invoke$14(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        VerticalViewPager verticalViewPager = (VerticalViewPager) aObjectS525S0100000_48.l0;
        int i = VerticalViewPager.K4;
        verticalViewPager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerticalViewPager scrollTo:");
        sb.append(verticalViewPager.x4);
        sb.append("/");
        sb.append(verticalViewPager.w4);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$8(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        C1141200fh5 c1141200fh5;
        if (Intrinsics.areEqual(C2264801Ddz.LIZJ.getValue(), Boolean.TRUE) && (c1141200fh5 = ((CastInnerService) aObjectS525S0100000_48.l0).LIZIZ) != null) {
            Rect rect = new Rect();
            c1141200fh5.getGlobalVisibleRect(rect);
            return new C1108360eq7("douyinCastPendant", rect);
        }
        return null;
    }

    public static final Object invoke$9(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        C1141200fh5 c1141200fh5;
        ((CastService) aObjectS525S0100000_48.l0).getClass();
        C2264931DeC<Boolean> c2264931DeC = C2264881De7.LJIIIZ;
        if (c2264931DeC != null && Intrinsics.areEqual(c2264931DeC.getValue(), Boolean.TRUE) && (c1141200fh5 = ((CastService) aObjectS525S0100000_48.l0).LIZJ) != null) {
            Rect rect = new Rect();
            c1141200fh5.getGlobalVisibleRect(rect);
            return new C1108360eq7("douyinCastPendant", rect);
        }
        return null;
    }

    public static final Object invoke$13(AObjectS525S0100000_48 aObjectS525S0100000_48) {
        C2262291DZw c2262291DZw = (C2262291DZw) aObjectS525S0100000_48.l0;
        int iFindFirstCompletelyVisibleItemPosition = c2262291DZw.w.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = c2262291DZw.w.findLastCompletelyVisibleItemPosition();
        List<T> list = c2262291DZw.f4740O.mItems;
        if (list != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("others profile current data size: ");
            sb.append(list.size());
            VideoPlayOptKt.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("others profile list visible items: ");
            sb2.append(iFindFirstCompletelyVisibleItemPosition);
            sb2.append(" - ");
            sb2.append(iFindLastCompletelyVisibleItemPosition);
            VideoPlayOptKt.LIZ(StringBuilderCache.release(sb2));
            if (iFindFirstCompletelyVisibleItemPosition >= 0 && iFindFirstCompletelyVisibleItemPosition <= list.size() && iFindLastCompletelyVisibleItemPosition >= 0) {
                if (iFindLastCompletelyVisibleItemPosition > list.size()) {
                    iFindLastCompletelyVisibleItemPosition = list.size();
                }
                return list.subList(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition);
            }
            return null;
        }
        return null;
    }

    public AObjectS525S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
