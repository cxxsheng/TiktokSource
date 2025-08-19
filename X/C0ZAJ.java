package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZAJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAJ extends AbsSearchViewHolder implements InterfaceC872890Y6a, InterfaceC877010YLw {
    public static final /* synthetic */ int i = 0;
    public final DmtStatusView h;

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZAJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setVisibility(4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w8h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = dmtStatusView;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(getContext(), R.drawable.__res_0x7f0840c0));
        builder.LJFF(getContext().getString(R.string.__res_0x7f11b499));
        builder.LIZJ(getContext().getString(R.string.__res_0x7f11b49a));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.showEmpty();
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dmtStatusView, R.id.tv_title);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(2, 17.0f);
            ViewExtensionFunctionsKt.setBold(appCompatTextView, true, false);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dmtStatusView, R.id.tv_desc);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setTextSize(2, 14.0f);
        }
    }

    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String str, int i2, SearchAggregateCommodity searchAggregateCommodity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0Xkx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Pair<Integer, Integer> pairLIZ = C2303808td.LIZ(context);
                pairLIZ.getFirst().intValue();
                int iIntValue = pairLIZ.getSecond().intValue();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.itemView, iArr);
                this.a.itemView.setVisibility(0);
                View itemView = this.a.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                UtilsKt.LJI(iIntValue - iArr[1], itemView);
            }
        }, 500L);
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dmtStatusView, R.id.tv_title);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                try {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = DuxUnitExtensionKt.dp2px(20);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.sea79", "bi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            DmtStatusView dmtStatusView2 = this.h;
            if (dmtStatusView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dmtStatusView2, R.id.tv_desc)) != null) {
                try {
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.topMargin = DuxUnitExtensionKt.dp2px(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams4);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.sea79", "bi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
