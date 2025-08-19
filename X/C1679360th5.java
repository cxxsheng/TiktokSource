package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParamsV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0th5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679360th5 extends C1231970i3U {
    public View b2;
    public KolVideoParamsV2 g2;

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
    public final boolean isUnderMainTab() {
        return true;
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    public final boolean LLLZZ() {
        return this.mCommentDialogShowing;
    }

    public C1679360th5() {
        super("head_kol_video_page", EnvDetectWindow.WINDOW_MASK);
    }

    public final void LLLZLZ() {
        if (this.mCommentDialogShowing) {
            C1093670eSQ c1093670eSQ = this.mDialogController;
            c1093670eSQ.getClass();
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLL(c1093670eSQ.a);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC20128713ic
    public final String getTracker() throws JSONException {
        Aweme currentAweme;
        String str;
        if (this.g2 == null || (currentAweme = getCurrentAweme()) == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("kol_video_rank", getCurrentIndex());
        jSONObject.put("kol_video_id", currentAweme.getAid());
        if (currentAweme.getAwemeType() == 68) {
            str = "tuwen";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        jSONObject.put("kol_video_type", str);
        jSONObject.put("kol_author_id", currentAweme.getAuthorUid());
        jSONObject.put("kol_video_source_page", "head_kol_video_page");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.C1231970i3U, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        super.showLoadMoreError(exc);
        if (!isViewValid()) {
            return;
        }
        DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f11853d).show();
    }

    @Override // X.C1231970i3U
    public final void LLLLL(List list, boolean z) {
        LoadMoreFrameLayout loadMoreFrameLayout;
        super.LLLLL(list, z);
        EventBusWrapper.post(new C20222813xn());
        if (!z && (loadMoreFrameLayout = this.mLoadMoreLayout) != null) {
            loadMoreFrameLayout.LJIIJJI();
        }
    }

    @Override // X.C1231970i3U, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1979207iN, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.b2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (context = viewGroup.getContext()) != null) {
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ij2), R.id._4i__res_0x7f0ac61e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0b47, viewGroup, true);
            CustomizedUISeekBar customizedUISeekBar = (CustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4i__res_0x7f0ac61d);
            RoundImageView roundImageView = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qer);
            if (customizedUISeekBar != null) {
                ViewGroup.LayoutParams layoutParams = customizedUISeekBar.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(context, 61.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(customizedUISeekBar, marginLayoutParams);
                Intrinsics.checkNotNull(linearLayout);
                new C1679380th7(new C1671620tUb(customizedUISeekBar, linearLayout, roundImageView), this);
            }
        }
    }
}
