package com.bytedance.android.live.liveinteract.linkpanel.dialog;

import X.C0B3Z;
import X.C0BP5;
import X.C0C58;
import X.C0CCE;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C292810BSy;
import X.C295010Baa;
import X.C295060Baf;
import X.C309360Bxj;
import X.InterfaceC1461790o2A;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC295130Bam;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoRoomAudiencePreApplyDialog extends LiveDialogFragment implements InterfaceC295130Bam, C0B3Z {
    public static final C295010Baa Companion = new Object() { // from class: X.0Baa
    };
    public DataCenter dataCenter;
    public C295060Baf guestApplyWidget;
    public boolean mIsAdded;
    public VideoRoomAudiencePreApplyViewModel mViewModel;
    public IRoom room;
    public C1627510sLS roomContext;
    public C292810BSy topBarWidget;
    public final CompositeDisposable mDisposables = new CompositeDisposable();
    public String requestPage = "";

    public int getWaitingListType() {
        return 0;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final C295060Baf getGuestApplyWidget() {
        return this.guestApplyWidget;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final C1627510sLS getRoomContext() {
        return this.roomContext;
    }

    public final C292810BSy getTopBarWidget() {
        return this.topBarWidget;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mDisposables.dispose();
    }

    @Override // X.InterfaceC295130Bam
    public void applySuccess() {
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel = this.mViewModel;
        if (videoRoomAudiencePreApplyViewModel != null) {
            videoRoomAudiencePreApplyViewModel.cl1(this.room, true);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC295130Bam
    public void cancelSuccess() {
        ToastUtil.centerToast(R.string.__res_0x7f119d1d);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
        }
        dismiss();
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setGuestApplyWidget(C295060Baf c295060Baf) {
        this.guestApplyWidget = c295060Baf;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setRoomContext(C1627510sLS c1627510sLS) {
        this.roomContext = c1627510sLS;
    }

    public final void setTopBarWidget(C292810BSy c292810BSy) {
        this.topBarWidget = c292810BSy;
    }

    public final void setRequestPage(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0BaZ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setSoftInputMode(48);
            C0BP5.LIZIZ(window, 0, 14);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0Bab
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mIsAdded = false;
        super.onDismiss(dialog);
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel = this.mViewModel;
        if (videoRoomAudiencePreApplyViewModel != null) {
            videoRoomAudiencePreApplyViewModel.k.clear();
            videoRoomAudiencePreApplyViewModel.d = "";
            videoRoomAudiencePreApplyViewModel.h.setValue(null);
            videoRoomAudiencePreApplyViewModel.g = true;
            videoRoomAudiencePreApplyViewModel.j.setValue(null);
            videoRoomAudiencePreApplyViewModel.l = false;
            C0C58.LJIIL().LJJJIL = 0L;
        }
    }

    public final void show(Context context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isShowing() && !this.mIsAdded) {
            this.mIsAdded = true;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                show(supportFragmentManager, "VideoRoomAudiencePreApplyDialog");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        Pair pairLIZ = C183P.LIZ(new ALambdaS837S0100000_6(this, 90));
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel = (VideoRoomAudiencePreApplyViewModel) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.mViewModel = videoRoomAudiencePreApplyViewModel;
        this.mDisposables.add(disposable);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(this.roomContext).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 178), 95))) != null) {
            this.mDisposables.add(disposableSubscribe);
        }
    }

    @JvmStatic
    public static final VideoRoomAudiencePreApplyDialog newInstance(IRoom iRoom, DataCenter dataCenter) {
        Companion.getClass();
        VideoRoomAudiencePreApplyDialog videoRoomAudiencePreApplyDialog = new VideoRoomAudiencePreApplyDialog();
        videoRoomAudiencePreApplyDialog.setRoom(iRoom);
        videoRoomAudiencePreApplyDialog.setDataCenter(dataCenter);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC1591810rPs.class);
        if (!(c1627510sLSLJFF instanceof C1627510sLS)) {
            c1627510sLSLJFF = null;
        }
        videoRoomAudiencePreApplyDialog.setRoomContext(c1627510sLSLJFF);
        return videoRoomAudiencePreApplyDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.topBarWidget = new C292810BSy(this.mViewModel, this.room, this.requestPage, this);
        WidgetManager.of(this, view).load(R.id.v8x, this.topBarWidget);
        this.guestApplyWidget = new C295060Baf(this.mViewModel, this.room);
        WidgetManager.of(this, view).load(R.id.kaj, this.guestApplyWidget);
        if (OrientationUtils.LJIIL()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kaj);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = C1621630sBy.LJIL() - C1621630sBy.LIZJ(56.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3ac2, viewGroup);
    }
}
