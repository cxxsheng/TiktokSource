package com.bytedance.android.gamecp.business.comment.edit;

import O.O;
import X.AbstractC19678911sG;
import X.C0VXV;
import X.C0WPS;
import X.C0WQU;
import X.C12CK;
import X.C1631580sS1;
import X.C1753206n1;
import X.C19552811Vb;
import X.C19604111gC;
import X.C19605711gS;
import X.C19612611hZ;
import X.C19613311hg;
import X.C19613911hm;
import X.C19615711i4;
import X.C19616011i7;
import X.C19622311j8;
import X.C19661211pP;
import X.C19678511sC;
import X.C19679011sH;
import X.C19679311sK;
import X.C19679411sL;
import X.C19694311uk;
import X.C19759412Cn;
import X.C2470109fM;
import X.C826900WPd;
import X.C828200WUd;
import X.InterfaceC19616911iG;
import X.InterfaceC19679111sI;
import Y.AActionS599S0100000_39;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import Y.AObjectS176S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentEntranceInfo;
import com.bytedance.android.gamecp.business.comment.data.CommentLabelMarkSpan;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.MakeCommentResponse;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentEditText;
import com.bytedance.android.gamecp.business.comment.edit.view.CommentLabelsRecycleView;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentEditorExitConfirmDialog;
import com.bytedance.android.gamecp.business.view.GamePromoteCommonRatingBar;
import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS1S0121000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CommentEditorFullscreenDialog extends DialogFragment {
    public static final C19679411sL Companion = new Object() { // from class: X.11sL
    };
    public CommentEditorImageAdapter commentEditorImageAdapter;
    public View contentView;
    public Function0<Unit> dismissAction;
    public int filterLength;
    public C19616011i7 initCommentEntranceInfo;
    public C0VXV inputPanelAdjustHelper;
    public final /* synthetic */ C19679311sK $$delegate_0 = new C19679311sK();
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 13));
    public final Lazy editPanel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 30));
    public final Lazy sendComment$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 40));
    public final Lazy ratingBar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 37));
    public final Lazy commentProtocol$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 29));
    public final Lazy inputCount$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 33));
    public final Lazy rvImagesSummary$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 38));
    public final Lazy cbDevice$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 26));
    public final Lazy clBottomLabels$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 27));
    public final Lazy rvLabels$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 39));
    public final Lazy ivGameIcon$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 35));
    public final Lazy tvGameName$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 42));
    public final Lazy tvStarDesc$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 43));
    public final Lazy ivClose$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 34));
    public final Lazy loading$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 36));
    public final Lazy clEditorContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 28));
    public final Lazy hideSoftView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 32));
    public final Lazy gameInfoContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 31));
    public String emptyToast = C0WQU.LIZJ;
    public int minLength = 2;
    public String minToast = C0WQU.LIZLLL;
    public int maxLength = 5000;
    public String maxToast = C0WQU.LJ;
    public Map<Integer, String> startPrompts = C0WQU.LIZ;

    public final Function0<Unit> getDismissAction() {
        return this.dismissAction;
    }

    public final int getFilterLength() {
        return this.filterLength;
    }

    public InterfaceC19679111sI getOnGlobalLayoutDelegate() {
        return this.$$delegate_0.LIZ;
    }

    public final void keyBoardHide() {
        setBottomLabelsVisibility(false);
    }

    public final void keyBoardShow() {
        setBottomLabelsVisibility(true);
    }

    private final CheckBox getCbDevice() {
        Object value = this.cbDevice$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    private final ConstraintLayout getClBottomLabels() {
        Object value = this.clBottomLabels$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final ConstraintLayout getClEditorContainer() {
        Object value = this.clEditorContainer$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    private final View getCommentProtocol() {
        Object value = this.commentProtocol$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final LinearLayout getGameInfoContainer() {
        Object value = this.gameInfoContainer$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final View getHideSoftView() {
        Object value = this.hideSoftView$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getInputCount() {
        Object value = this.inputCount$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView getIvClose() {
        Object value = this.ivClose$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getTvStarDesc() {
        Object value = this.tvStarDesc$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final void initDialogKeyListener() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0XfG
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4 || keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getRepeatCount() != 0 || !this.a.showDismissConfirmDialog()) {
                        return false;
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Function0<Unit> function0 = this.dismissAction;
        if (function0 == null) {
            super.dismiss();
        } else {
            function0.invoke();
        }
    }

    public final CommentEditText getEditPanel() {
        Object value = this.editPanel$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentEditText) value;
    }

    public final HSImageView getIvGameIcon() {
        Object value = this.ivGameIcon$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HSImageView) value;
    }

    public final LoadingStatusView getLoading() {
        Object value = this.loading$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LoadingStatusView) value;
    }

    public final GamePromoteCommonRatingBar getRatingBar() {
        Object value = this.ratingBar$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GamePromoteCommonRatingBar) value;
    }

    public final RecyclerView getRvImagesSummary() {
        Object value = this.rvImagesSummary$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final CommentLabelsRecycleView getRvLabels() {
        Object value = this.rvLabels$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentLabelsRecycleView) value;
    }

    public final View getSendComment() {
        Object value = this.sendComment$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final TextView getTvGameName() {
        Object value = this.tvGameName$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final CommentEditViewModel getViewModel() {
        return (CommentEditViewModel) this.viewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        removeGlobalLayoutListener(getDialog(), this.inputPanelAdjustHelper);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        sendLiveAdLog("othershow", "landing_page_new_comment_detail");
    }

    public final void updateSendCommentStatus() {
        getSendComment().setAlpha(1.0f);
    }

    private final boolean hasRated() {
        if (getRatingBar().getScore() > 0.0f) {
            return true;
        }
        return false;
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
    }

    private final View getErrorView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1389, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2bq_res_0x7f0ab84f), new ACListenerS43S0100000_6(this, 22));
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final void initData() {
        getViewModel().al1(this.initCommentEntranceInfo);
        getViewModel().b.observe(this, new AObjectS176S0100000_39(this, 0));
        getViewModel().Yk1().observe(this, new AObjectS176S0100000_39(this, 1));
    }

    private final void initImagesSummary() {
        final ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 8);
        View view = null;
        if (getViewModel().g) {
            aLambdaS904S0100000_20.invoke(null);
            return;
        }
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view = view2;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.11oL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function1<Integer, Unit> function1 = aLambdaS904S0100000_20;
                View view3 = this.contentView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    view3 = null;
                }
                function1.invoke(Integer.valueOf(view3.getWidth()));
            }
        });
    }

    private final void initInputPanelAdjustHelper() {
        View view = this.contentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        this.inputPanelAdjustHelper = new C0VXV(view, getClEditorContainer(), new ALambdaS833S0100000_2(this, 12), UtilityKotlinExtentionsKt.LIZJ(12));
        addGlobalLayoutListener(getDialog(), this.inputPanelAdjustHelper);
    }

    private final boolean ratedCheck() {
        String str;
        CommentEntranceInfo commentEntranceInfo;
        C2470109fM c2470109fM;
        C19616011i7 value = getViewModel().b.getValue();
        if (value == null || (commentEntranceInfo = value.LIZJ) == null || (c2470109fM = commentEntranceInfo.g) == null || (str = c2470109fM.a) == null) {
            Map<Integer, String> map = C0WQU.LIZ;
            str = C0WQU.LIZIZ;
        }
        if (!hasRated()) {
            ToastUtil.LIZIZ(str, 0);
            return false;
        }
        return true;
    }

    public final boolean showDismissConfirmDialog() {
        Context context;
        if (getViewModel().Yk1().getValue() != CommentEditViewModel.LoadingStatus.SUCCESS || (context = getContext()) == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommentEditorExitConfirmDialog(context, new ALambdaS870S0100000_39(this, 41)));
        return true;
    }

    private final String filterEmptyLabel() {
        int length;
        Editable element = getEditPanel().getText();
        Intrinsics.checkNotNullExpressionValue(element, "element");
        if (element.length() == 0) {
            return "";
        }
        CommentLabelMarkSpan[] commentLabelMarkSpanArr = (CommentLabelMarkSpan[]) element.getSpans(0, element.length() - 1, CommentLabelMarkSpan.class);
        Intrinsics.checkNotNull(commentLabelMarkSpanArr);
        if (commentLabelMarkSpanArr.length == 0) {
            return element.toString();
        }
        LinkedList linkedList = new LinkedList();
        int length2 = commentLabelMarkSpanArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length2) {
            CommentLabelMarkSpan commentLabelMarkSpan = commentLabelMarkSpanArr[i];
            int i4 = i3 + 1;
            int spanStart = element.getSpanStart(commentLabelMarkSpan);
            int spanEnd = element.getSpanEnd(commentLabelMarkSpan);
            if (i3 != commentLabelMarkSpanArr.length - 1) {
                length = element.getSpanStart(commentLabelMarkSpanArr[i4]);
            } else {
                length = element.length();
                i2 = 1;
            }
            char[] cArr = new char[length - spanEnd];
            element.getChars(spanEnd, length, cArr, 0);
            String strValueOf = String.valueOf(cArr);
            Intrinsics.checkNotNull(strValueOf);
            if (StringsKt__StringsKt.trim((CharSequence) strValueOf).toString().length() == 0) {
                linkedList.offerFirst(new Pair(Integer.valueOf(spanStart), Integer.valueOf(length)));
            }
            i++;
            i3 = i4;
        }
        String string = element.toString();
        this.filterLength = i2;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            string = StringsKt__StringsKt.removeRange((CharSequence) string, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue()).toString();
            this.filterLength += ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue();
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C19678511sC getCommentSourceInfo() {
        /*
            r12 = this;
            com.bytedance.android.gamecp.common.track.GamecpTracker r0 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ
            android.view.View r0 = r12.getSendComment()
            r10 = 0
            java.util.Map r3 = com.bytedance.android.gamecp.common.track.GamecpTracker.LJIIJ(r0, r10)
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.lang.String r0 = "traffic_extra"
            java.lang.Object r1 = r3.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "promote_scene_sub"
            java.lang.Object r8 = r3.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "gcom1soi"
            java.lang.String r4 = "c.b.a.g.bu.com4.edi.com177"
            if (r1 == 0) goto L45
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L47
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L47
            X.0Att r9 = new X.0Att     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = "is_other_channel"
            java.lang.String r1 = r2.optString(r0)     // Catch: java.lang.Throwable -> L47
            java.lang.String r0 = "traffic_type"
            java.lang.String r0 = r2.optString(r0)     // Catch: java.lang.Throwable -> L47
            r9.<init>(r1, r0)     // Catch: java.lang.Throwable -> L47
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L43
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L43
            goto L53
        L43:
            r0 = move-exception
            goto L49
        L45:
            r9 = r10
            goto L56
        L47:
            r0 = move-exception
            r9 = r10
        L49:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L53:
            kotlin.Result.m1865boximpl(r0)
        L56:
            if (r8 == 0) goto L80
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L72
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L72
            X.0H1w r1 = new X.0H1w     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = "sub_scene"
            java.lang.String r0 = r2.optString(r0)     // Catch: java.lang.Throwable -> L72
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L72
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6f
            r10 = r1
            goto L7d
        L6f:
            r0 = move-exception
            r10 = r1
            goto L73
        L72:
            r0 = move-exception
        L73:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L7d:
            kotlin.Result.m1865boximpl(r0)
        L80:
            java.lang.String r0 = "promote_scene"
            java.lang.Object r5 = r3.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "content_id"
            java.lang.Object r6 = r3.get(r0)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "enter_method"
            java.lang.Object r7 = r3.get(r0)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r0 = "traffic_source"
            java.lang.Object r8 = r3.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel r0 = r12.getViewModel()
            java.lang.String r11 = r0.j
            if (r11 != 0) goto Laa
            java.lang.String r11 = "promote_detail"
        Laa:
            X.11sC r4 = new X.11sC
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog.getCommentSourceInfo():X.11sC");
    }

    private final void initView() {
        getInputCount().setVisibility(8);
        Context context = getContext();
        if (context == null) {
            return;
        }
        updateSendCommentStatus();
        Integer num = getViewModel().f;
        if (num != null && num.intValue() >= 0.0f) {
            getRatingBar().setProgress(num.intValue());
            updateSendCommentStatus();
            updateStarTextDesc((int) getRatingBar().getScore());
        }
        getRatingBar().setOnCommonRatingBarScoreListener(new C19679011sH() { // from class: X.11sE
            @Override // X.C19679011sH, X.InterfaceC773870UHe
            public final void LIZ(float f, int i) {
                this.LIZ.updateSendCommentStatus();
                this.LIZ.updateStarTextDesc((int) f);
            }
        });
        getRvLabels().LJIJJLI(getEditPanel());
        getEditPanel().addTextChangedListener(new AbstractC19678911sG() { // from class: X.11sF
            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence != null && charSequence.length() != 0) {
                    this.a.updateSendCommentStatus();
                }
            }
        });
        getCbDevice().setChecked(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSendComment(), new ACListenerS40S0100000_2(this, 69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCommentProtocol(), new ACListenerS40S0100000_2(this, 70));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getIvClose(), new ACListenerS40S0100000_2(this, 71));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getHideSoftView(), new ACListenerS40S0100000_2(this, 72));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getClEditorContainer(), new View.OnClickListener() { // from class: X.04eU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1190704eU.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1190704eU viewOnClickListenerC1190704eU, View view) {
                String simpleName;
                viewOnClickListenerC1190704eU.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1190704eU.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenDialog$initView$9", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorFullscreenDialog$initView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        initImagesSummary();
        initInputPanelAdjustHelper();
        initDialogKeyListener();
        LoadingStatusView loading = getLoading();
        C19661211pP c19661211pPLIZ = C19661211pP.LIZ(getContext());
        c19661211pPLIZ.LIZLLL = getErrorView();
        c19661211pPLIZ.LIZIZ = new DouyinLoadingLayout(context);
        loading.setBuilder(c19661211pPLIZ);
    }

    private final void initTrack() {
        String strLIZIZ;
        Iterator<String> itKeys;
        View contentView = this.contentView;
        if (contentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            contentView = null;
        }
        Bundle arguments = getArguments();
        CommentEditViewModel viewModel = getViewModel();
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (arguments != null && (strLIZIZ = C19622311j8.LIZIZ(arguments, "report_params")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                HashMap map = new HashMap();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game_info");
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.optString(next));
                    }
                }
                HashMap map2 = new HashMap();
                map2.put(GPCommonFilterName.USER_INFO, MapsKt__MapsKt.hashMapOf(TuplesKt.to("user_type", jSONObject.optString("user_type", "user"))));
                map2.put(GPCommonFilterName.CONTENT_INFO, MapsKt__MapsKt.hashMapOf(TuplesKt.to("content_id", jSONObject.optString("content_id", ""))));
                map2.put(GPCommonFilterName.TRAFFIC_INFO, MapsKt__MapsKt.hashMapOf(TuplesKt.to("traffic_source", jSONObject.optString("traffic_source", ""))));
                map2.put(GPCommonFilterName.BIZ_INFO, MapsKt__MapsKt.hashMapOf(TuplesKt.to("promote_scene", jSONObject.optString("promote_scene", ""))));
                map2.put(GPCommonFilterName.GAME_INFO, MapsKt__MapsKt.hashMapOf(TuplesKt.to("game_info", jSONObject.optString("game_info"))));
                String strOptString = jSONObject.optString("enter_way");
                String strOptString2 = jSONObject.optString("enter_page");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    viewModel.getClass();
                    Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
                    viewModel.i = strOptString;
                }
                if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2)) {
                    viewModel.j = strOptString2;
                }
                GPCommonFilterName.Companion.getClass();
                C19694311uk c19694311uk = new C19694311uk(C19613311hg.LIZIZ(map2), new C19605711gS(false), true);
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJ(this, contentView, c19694311uk);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com4.edi.tr.com254", "incomatt6", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
        View view = this.contentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Pair[] pairArr = new Pair[2];
        String str = getViewModel().j;
        if (str == null) {
            str = "promote_detail";
        }
        pairArr[0] = TuplesKt.to("previous_page", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[\"");
        sb.append(getViewModel().i);
        sb.append("\"]");
        pairArr[1] = TuplesKt.to("previous_module", StringBuilderCache.release(sb));
        GamecpTracker.LJIJI(this, view, "comment_write", mapEmptyMap, MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.11sJ
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 1;
            }
        }, true);
        GamecpTracker.LJIIZILJ(getSendComment(), "comment_write", MapsKt__MapsKt.emptyMap(), null, false, 56);
    }

    public final void setDismissAction(Function0<Unit> function0) {
        this.dismissAction = function0;
    }

    public final void setFilterLength(int i) {
        this.filterLength = i;
    }

    public final void preloadData(C19616011i7 entranceInfo) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        this.initCommentEntranceInfo = entranceInfo;
    }

    public void setOnGlobalLayoutDelegate(InterfaceC19679111sI interfaceC19679111sI) {
        this.$$delegate_0.LIZ = interfaceC19679111sI;
    }

    public final void setTitleBarAndPublishVisible(boolean z) {
        UtilityKotlinExtentionsKt.LJIIJJI(getGameInfoContainer(), z);
        UtilityKotlinExtentionsKt.LJIIJJI(getSendComment(), z);
    }

    private final int getRealContentLength(String str) {
        return (str.length() - (getRvLabels().getLabelManager().LIZLLL + (r0.LIZJ.size() - 1))) + this.filterLength;
    }

    private final boolean isInputEmpty(String str) {
        if (str.length() != 0 && getRealContentLength(str) > 0) {
            return false;
        }
        return true;
    }

    private final void setBottomLabelsVisibility(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIIJ(getClBottomLabels());
        } else {
            UtilityKotlinExtentionsKt.LJIIIIZZ(getClBottomLabels());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        Window window;
        super.onActivityCreated(bundle);
        if (C0WPS.LIZ() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setType(1000);
        }
    }

    public final void updateStarTextDesc(int i) {
        String str = this.startPrompts.get(Integer.valueOf(i));
        if (str == null) {
            getTvStarDesc().setText("");
        } else {
            getTvStarDesc().setText(str);
        }
    }

    private final boolean commentCheck(String str) {
        if (isInputEmpty(str)) {
            ToastUtil.LIZIZ(this.emptyToast, 0);
            return false;
        }
        Pair<Boolean, String> pairIsLengthValid = isLengthValid(str);
        if (!pairIsLengthValid.getFirst().booleanValue()) {
            ToastUtil.LIZIZ(pairIsLengthValid.getSecond(), 0);
            return false;
        }
        return ratedCheck();
    }

    private final Pair<Boolean, String> isLengthValid(String str) {
        if (!StringsKt__StringsKt.isBlank(str) && str.length() >= this.minLength) {
            if (getRealContentLength(str) < this.minLength) {
                return new Pair<>(Boolean.FALSE, this.minToast);
            }
            if (str.length() > this.maxLength) {
                Boolean bool = Boolean.FALSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str.length());
                sb.append("字/");
                sb.append(this.maxToast);
                return new Pair<>(bool, StringBuilderCache.release(sb));
            }
            return new Pair<>(Boolean.TRUE, "");
        }
        return new Pair<>(Boolean.FALSE, this.minToast);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttach(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.onAttach(r5)
            com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel r2 = r4.getViewModel()
            android.os.Bundle r3 = r4.getArguments()
            if (r3 == 0) goto L5b
            r2.getClass()
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "rating"
            java.lang.Integer r0 = X.C19622311j8.LIZ(r1, r0, r3)
        L20:
            r2.f = r0
            if (r3 == 0) goto L59
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.String r0 = "enter_from_portrait"
            java.lang.Object r0 = r3.get(r0)
            java.lang.Boolean r0 = com.bytedance.android.gamecp.common.utils.GameCPSafeConvertUtils.LIZIZ(r0)
            if (r0 != 0) goto L57
            if (r1 == 0) goto L59
        L34:
            boolean r0 = r1.booleanValue()
        L38:
            r2.g = r0
            java.lang.String r1 = ""
            if (r3 == 0) goto L46
            java.lang.String r0 = "game_id"
            java.lang.String r0 = X.C19622311j8.LIZIZ(r3, r0)
            if (r0 != 0) goto L47
        L46:
            r0 = r1
        L47:
            r2.h = r0
            if (r3 == 0) goto L54
            java.lang.String r0 = "enter_way"
            java.lang.String r0 = X.C19622311j8.LIZIZ(r3, r0)
            if (r0 == 0) goto L54
            r1 = r0
        L54:
            r2.i = r1
            return
        L57:
            r1 = r0
            goto L34
        L59:
            r0 = 1
            goto L38
        L5b:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog.onAttach(android.content.Context):void");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.11iS] */
    private final void sendComment(boolean z) throws JSONException {
        boolean z2;
        int size;
        Object obj;
        Object obj2;
        String str;
        Object objLIZ;
        CommentEntranceInfo commentEntranceInfo;
        String str2;
        ArrayList<C828200WUd> arrayListZk1;
        ArrayList<C828200WUd> value;
        if (getContext() == null) {
            return;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) filterEmptyLabel()).toString();
        boolean zIsChecked = getCbDevice().isChecked();
        int length = string.length();
        if (isInputEmpty(string) && (value = getViewModel().d.getValue()) != null && value.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View sendComment = getSendComment();
        GPTrackAction gPTrackAction = GPTrackAction.CLICK;
        Map<String, ? extends Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Pair[] pairArr = new Pair[7];
        CommentEditViewModel viewModel = getViewModel();
        if (viewModel != null && (arrayListZk1 = viewModel.Zk1()) != null) {
            size = arrayListZk1.size();
        } else {
            size = 0;
        }
        String str3 = "0";
        if (size <= 0) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("if_with_picture", obj);
        pairArr[1] = TuplesKt.to("rating", String.valueOf(getRatingBar().getScore() * 2.0d));
        pairArr[2] = TuplesKt.to("enter_way", getViewModel().i);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_starred_only", obj2);
        if (zIsChecked) {
            str3 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("if_phone_info_shown", str3);
        pairArr[5] = TuplesKt.to("keyword_count", String.valueOf(getRvLabels().getLabelManager().LIZJ.size()));
        pairArr[6] = TuplesKt.to("text_length", String.valueOf(length));
        GamecpTracker.LIZ.LJIIL(sendComment, gPTrackAction, mapEmptyMap, MapsKt__MapsKt.mapOf(pairArr), false, 0.0f);
        CommentEditViewModel viewModel2 = getViewModel();
        Context context = getContext();
        if (!HostProxy.getHostService().getUserService().user().isLogin()) {
            Disposable disposableSubscribe = HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            viewModel2.a.LIZ(disposableSubscribe);
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11987e), 0);
            return;
        }
        final ALambdaS1S0121000_39 aLambdaS1S0121000_39 = new ALambdaS1S0121000_39(this, zIsChecked, length, z2, 0);
        String str4 = "";
        if (!z2) {
            if (!commentCheck(string)) {
                return;
            }
            final CommentEditViewModel viewModel3 = getViewModel();
            C19678511sC commentSourceInfo = getCommentSourceInfo();
            final ?? r6 = new InterfaceC19616911iG() { // from class: X.11iS
                @Override // X.InterfaceC19616911iG
                public final void onFail() {
                }

                @Override // X.InterfaceC19616911iG
                public final void LIZ(CommentDetail commentDetail, long j) {
                    aLambdaS1S0121000_39.invoke(String.valueOf(j));
                    this.dismiss();
                }
            };
            EvaluationInfo evaluationInfo = new EvaluationInfo();
            evaluationInfo.f = string;
            evaluationInfo.c = viewModel3.h;
            evaluationInfo.e = getRatingBar().getScore() * 2.0d;
            evaluationInfo.h = System.currentTimeMillis() / 1000;
            ArrayList<C828200WUd> arrayListZk12 = viewModel3.Zk1();
            if (arrayListZk12 == null) {
                arrayListZk12 = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<C828200WUd> it = arrayListZk12.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C828200WUd next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C828200WUd c828200WUd = next;
                ImageModelLive imageModelLive = new ImageModelLive();
                imageModelLive.setUri(c828200WUd.g);
                imageModelLive.setWidth(c828200WUd.i);
                imageModelLive.setHeight(c828200WUd.j);
                arrayList.add(imageModelLive);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ImageModel) it2.next()).getUri());
            }
            GameCPLogger.LIZJ("CommentEditorDialogV2", O.C("评论带图片 ", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(20), 31, null)));
            evaluationInfo.g = arrayList;
            if (zIsChecked) {
                C19616011i7 value2 = viewModel3.b.getValue();
                if (value2 != null && (commentEntranceInfo = value2.LIZJ) != null && (str2 = commentEntranceInfo.d) != null) {
                    str4 = str2;
                }
                evaluationInfo.f5383m = str4;
            }
            InterfaceC19616911iG interfaceC19616911iG = new InterfaceC19616911iG() { // from class: X.11iH
                @Override // X.InterfaceC19616911iG
                public final void onFail() {
                    InterfaceC19616911iG interfaceC19616911iG2 = r6;
                    if (interfaceC19616911iG2 != null) {
                        interfaceC19616911iG2.onFail();
                    }
                }

                @Override // X.InterfaceC19616911iG
                public final void LIZ(CommentDetail commentDetail, long j) {
                    if (commentDetail == null) {
                        return;
                    }
                    commentDetail.a = 8;
                    EvaluationInfo evaluationInfo2 = commentDetail.h;
                    if (evaluationInfo2 != null) {
                        evaluationInfo2.o = Boolean.TRUE;
                    }
                    C1478570oTE.LIZ().LIZIZ(new C19616711iE(viewModel3.h, commentDetail));
                    InterfaceC19616911iG interfaceC19616911iG2 = r6;
                    if (interfaceC19616911iG2 != null) {
                        interfaceC19616911iG2.LIZ(commentDetail, j);
                    }
                }
            };
            if (!viewModel3.l) {
                viewModel3.l = true;
                List<ImageModelLive> list = evaluationInfo.g;
                JSONArray jSONArray = new JSONArray();
                if (list != null) {
                    for (ImageModelLive imageModelLive2 : list) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("uri", imageModelLive2.getUri());
                        jSONObject.put("width", imageModelLive2.getWidth());
                        jSONObject.put("height", imageModelLive2.getHeight());
                        jSONArray.put(jSONObject);
                    }
                }
                String string2 = jSONArray.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Object obj3 = null;
                if (commentSourceInfo == null) {
                    objLIZ = null;
                } else {
                    try {
                        objLIZ = C1753206n1.LIZ(commentSourceInfo);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.com4.edi.com223", "upcom1", "java/lang/Throwable", ProfileManager.VERSION);
                        objLIZ = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objLIZ);
                    }
                }
                Result.m1866constructorimpl(objLIZ);
                if (!Result.m1872isFailureimpl(objLIZ)) {
                    obj3 = objLIZ;
                }
                Observable<C19759412Cn<MakeCommentResponse>> observableMakeComment = ((GamePromoteApi) C12CK.LIZ().LIZIZ(GamePromoteApi.class)).makeComment(evaluationInfo.c, Double.valueOf(evaluationInfo.e), evaluationInfo.f, Long.valueOf(evaluationInfo.h), string2, evaluationInfo.f5383m, (String) obj3);
                AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
                Disposable disposableSubscribe2 = observableMakeComment.compose(new C1631580sS1()).doFinally(new AActionS599S0100000_39(viewModel3, 3)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(viewModel3, interfaceC19616911iG, 3), 10), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(interfaceC19616911iG, viewModel3, 4), 10));
                if (disposableSubscribe2 != null) {
                    viewModel3.a.LIZ(disposableSubscribe2);
                    return;
                }
                return;
            }
            return;
        }
        if (!ratedCheck()) {
            return;
        }
        CommentEditViewModel viewModel4 = getViewModel();
        int score = (int) getRatingBar().getScore();
        ALambdaS512S0200000_39 aLambdaS512S0200000_39 = new ALambdaS512S0200000_39((Function1) aLambdaS1S0121000_39, (Function1<? super String, Unit>) this, (CommentEditorFullscreenDialog) 5);
        String str5 = viewModel4.h;
        C19616011i7 value3 = viewModel4.b.getValue();
        if (value3 != null && (str = value3.LIZIZ) != null) {
            str4 = str;
        }
        Disposable disposableLIZ = C19615711i4.LIZ(score, str5, str4, new ALambdaS923S0100000_39(aLambdaS512S0200000_39, (Function1<? super String, Unit>) 22));
        if (disposableLIZ != null) {
            viewModel4.a.LIZ(disposableLIZ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initView();
        initData();
        initTrack();
    }

    public void addGlobalLayoutListener(Dialog dialog, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        InterfaceC19679111sI interfaceC19679111sI = this.$$delegate_0.LIZ;
        if (interfaceC19679111sI == null) {
            if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                return;
            }
            return;
        }
        interfaceC19679111sI.LIZIZ(onGlobalLayoutListener);
    }

    public void removeGlobalLayoutListener(Dialog dialog, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        InterfaceC19679111sI interfaceC19679111sI = this.$$delegate_0.LIZ;
        if (interfaceC19679111sI == null) {
            if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                return;
            }
            return;
        }
        interfaceC19679111sI.LIZ(onGlobalLayoutListener);
    }

    public final void sendLiveAdLog(String str, String str2) throws JSONException {
        Bundle arguments;
        Long longOrNull;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && (arguments = getArguments()) != null && arguments.getInt("promot_scene", -1) == 0) {
            String string = arguments.getString("anchor_id");
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("anchor_id", arguments.getString("anchor_id"));
            jSONObject.putOpt("room_id", string);
            jSONObject.putOpt("game_name", arguments.getString("game_name"));
            jSONObject.putOpt("game_id", arguments.getString("game_id"));
            if (string != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
            } else {
                longOrNull = null;
            }
            C19552811Vb.LJFF(str, str2, longOrNull, jSONObject, true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1409, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* synthetic */ void sendComment$default(CommentEditorFullscreenDialog commentEditorFullscreenDialog, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = false;
        }
        commentEditorFullscreenDialog.sendComment(z);
    }
}
