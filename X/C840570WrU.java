package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.report.IReportService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0WrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840570WrU {
    public static final C840570WrU LIZ = new C840570WrU();

    public static void LIZIZ(WeakReference context, Map tipOffParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tipOffParams, "tipOffParams");
        Context context2 = (Context) context.get();
        if (context2 != null) {
            IReportService iReportServiceReportService = ComplianceServiceProvider.reportService();
            Activity activityLIZ = C0WV8.LIZ(context2);
            Uri.Builder builder = new Uri.Builder();
            for (Map.Entry entry : ((LinkedHashMap) tipOffParams).entrySet()) {
                builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            iReportServiceReportService.LIZIZ(activityLIZ, builder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0WZN, android.view.View, com.bytedance.dux.selection.DuxSelectionPanelView, com.bytedance.dux.selection.DuxSingleSelectionPanelView] */
    public static void LIZ(WeakReference fragmentActivity, String title, final InterfaceC840590WrW interfaceC840590WrW) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(title, "title");
        final FragmentActivity fragmentActivity2 = (FragmentActivity) fragmentActivity.get();
        if (fragmentActivity2 != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final AttributeSet attributeSet = null;
            ?? r5 = new DuxSingleSelectionPanelView(fragmentActivity2, attributeSet) { // from class: X.0WZN
                @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.mor.PlaylistMorePanel", "com_ss_android_ugc_aweme_dsp_playlist_more_PlaylistMorePanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                public final void setItemsAndReplaceIcon(List<? extends DuxSelectionPanelView.SelectionItemData> items) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    setItems(items);
                    for (DuxSelectionPanelItemView duxSelectionPanelItemView : getItemViews()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(duxSelectionPanelItemView, duxSelectionPanelItemView.getRadioView());
                        duxSelectionPanelItemView.setId(R.id.s2q);
                        SceneContextHookUtil.setViewInvokePoint(duxSelectionPanelItemView, "com.ss.android.ugc.aweme.dsp.playlist.more.PlaylistMorePanel.setItemsAndReplaceIcon()");
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                        duxImageView.setId(R.id.s1o);
                        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.dsp.playlist.more.PlaylistMorePanel.setItemsAndReplaceIcon()");
                        Lazy lazy = UtilsKt.LIZ;
                        double d = 16;
                        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(d));
                        layoutParams.endToEnd = duxSelectionPanelItemView.getId();
                        layoutParams.bottomToBottom = duxSelectionPanelItemView.getId();
                        layoutParams.topToTop = duxSelectionPanelItemView.getId();
                        layoutParams.setMarginEnd(layoutParams.getMarginEnd() + 48);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        duxImageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08454b));
                        duxSelectionPanelItemView.addView(duxImageView);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0, 60, fragmentActivity2, attributeSet, null, false, false);
                    Intrinsics.checkNotNullParameter(fragmentActivity2, "context");
                }
            };
            r5.LJI();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new DuxSelectionPanelView.SelectionItemData(ContextCompat.getDrawable(fragmentActivity2, R.drawable.__res_0x7f08454c), "举报歌单", 0 == true ? 1 : 0, 12));
            r5.setItemsAndReplaceIcon(arrayList);
            r5.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.0WrV
                @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
                public final void onItemSelected(DuxSelectionPanelItemView view, int i) {
                    DuxBasicPanel duxBasicPanel;
                    Intrinsics.checkNotNullParameter(view, "view");
                    InterfaceC840590WrW interfaceC840590WrW2 = interfaceC840590WrW;
                    if (interfaceC840590WrW2 != null && interfaceC840590WrW2.LIZ(view) && (duxBasicPanel = objectRef.element) != null) {
                        duxBasicPanel.dismiss();
                    }
                }
            });
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity2, null, null, false, false, 30, null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(basicPanelDefaultHeader.LJIILIIL, R.id.tv_title);
            if (textView != null) {
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, title, null, null, 6, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 4551));
            basicPanelDefaultHeader.switchToBlackIconStyle();
            AppCompatImageView appCompatImageView = basicPanelDefaultHeader.LJII;
            appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(R.string.__res_0x7f110168));
            builder.header(basicPanelDefaultHeader);
            builder.content(r5);
            builder.useToneBg(true);
            builder.LJIILL = true;
            ?? Build = builder.build();
            objectRef.element = Build;
            Build.show(fragmentActivity2.getSupportFragmentManager(), "");
        }
    }
}
