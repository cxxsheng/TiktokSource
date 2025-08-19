package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC212786188v;
import X.AnonymousClass1890;
import X.AnonymousClass1892;
import X.AnonymousClass1896;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C189G;
import X.C189N;
import X.C212783188s;
import X.InterfaceC1616790s4A;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.utils.AnnounceSequenceTipShowUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceBaseConfig;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnounceCreateSuccessDialog extends AnnounceBaseDialog {
    public static final AnonymousClass1892 Companion = new AnonymousClass1892();
    public static final String tag = "AnnounceCreateSuccessDialog";
    public Long announcementId;
    public Long calendarStartTime;
    public final int closeButtonVisible;
    public AnonymousClass1890 dialogCallback;
    public boolean fromChooseDialog;
    public Context mContext;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int yesTextViewVisible = 8;
    public final int backTextViewVisible = 8;
    public final int backIvVisible = 8;

    @JvmStatic
    public static final void open(AnonymousClass1896 anonymousClass1896) {
        Companion.getClass();
        AnonymousClass1892.LIZ(anonymousClass1896);
    }

    public final Long getAnnouncementId() {
        return this.announcementId;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackIvVisible() {
        return this.backIvVisible;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getBackTextViewVisible() {
        return this.backTextViewVisible;
    }

    public final Long getCalendarStartTime() {
        return this.calendarStartTime;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getCloseButtonVisible() {
        return this.closeButtonVisible;
    }

    public final AnonymousClass1890 getDialogCallback() {
        return this.dialogCallback;
    }

    public final boolean getFromChooseDialog() {
        return this.fromChooseDialog;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public int getYesTextViewVisible() {
        return this.yesTextViewVisible;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    /* renamed from: getTitle */
    public String mo292getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e24);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        AnonymousClass1890 anonymousClass1890;
        if (C189G.LIZIZ(Integer.valueOf(getEnterFromType())) && (anonymousClass1890 = this.dialogCallback) != null) {
            anonymousClass1890.LJ(IAnnouncementService.CloseAction.CREATE_SUCCESS);
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void afterOnViewCreated() {
        ImageView closeButton = getCloseButton();
        if (closeButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeButton, new ACListenerS40S0100000_2(this, 184));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.n_l_res_0x7f0a5f38), new ACListenerS40S0100000_2(this, 185));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.aiw), new ACListenerS43S0100000_6(this, 49));
        AnnounceSequenceTipShowUtil.LIZ(getEnterFromType(), getContext());
    }

    public final void close() {
        if (!this.fromChooseDialog) {
            C212783188s c212783188s = AnnounceChooseDialog.Companion;
            OpenAnnounceChooseConfig openAnnounceChooseConfig = new OpenAnnounceChooseConfig(getContext(), getEnterFromType(), this.dialogCallback, null, null, null, null, null, CameraPositionSearchWaitTime.DEFAULT);
            c212783188s.getClass();
            C212783188s.LIZ(openAnnounceChooseConfig);
            int enterFromType = getEnterFromType();
            OpenAnnounceBaseConfig.LIZLLL.getClass();
            if (enterFromType == OpenAnnounceBaseConfig.LJIIL || getEnterFromType() == OpenAnnounceBaseConfig.LJIILIIL) {
                ToastUtil.centerToast("添加成功！请选择并确认关联");
            }
            dismiss();
            return;
        }
        AnonymousClass1890 anonymousClass1890 = this.dialogCallback;
        if (anonymousClass1890 != null) {
            anonymousClass1890.LJI(IAnnouncementService.CloseAction.ANNOUNCE_CHANGED);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void createViewModel() {
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 18));
        setAnnounceVM((AbstractC212786188v) pairLIZ.getFirst());
        Disposable announceVMDisposable = getAnnounceVMDisposable();
        if (announceVMDisposable != null && (!announceVMDisposable.isDisposed())) {
            announceVMDisposable.dispose();
        }
        setAnnounceVMDisposable((Disposable) pairLIZ.getSecond());
        C183P.LIZLLL("AnnounceCreateSuccessViewModel", (C1627510sLS) pairLIZ.getFirst());
        if (getAnnounceVM() instanceof C189N) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceCreateSuccessViewModel");
            C189N c189n = (C189N) announceVM;
            Long l = this.announcementId;
            c189n.i = getEnterFromType();
            Context context = c189n.b;
            if (context != null) {
                new CalendarManager(context);
            }
            c189n.l = String.valueOf(l);
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public void observeViewModel() {
        super.observeViewModel();
        if (getAnnounceVM() instanceof C189N) {
            AbstractC212786188v announceVM = getAnnounceVM();
            Intrinsics.checkNotNull(announceVM, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.viewmodel.AnnounceCreateSuccessViewModel");
            C189N c189n = (C189N) announceVM;
            RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c189n.k.LIZ(c189n, C189N.n[0])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 56), 80)), getCd());
        }
    }

    public final void setAnnouncementId(Long l) {
        this.announcementId = l;
    }

    public final void setCalendarStartTime(Long l) {
        this.calendarStartTime = l;
    }

    public final void setDialogCallback(AnonymousClass1890 anonymousClass1890) {
        this.dialogCallback = anonymousClass1890;
    }

    public final void setFromChooseDialog(boolean z) {
        this.fromChooseDialog = z;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBaseDialog
    public View onCreateContentView(FrameLayout frameLayout) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            if (frameLayout != null) {
                layoutParams3 = frameLayout.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        } else {
            if (frameLayout != null) {
                layoutParams2 = frameLayout.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                if (frameLayout != null) {
                    layoutParams3 = frameLayout.getLayoutParams();
                }
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.height = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams4);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d391d, frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
