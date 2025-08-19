package com.bytedance.android.livesdk.interactivity.comment;

import X.AbstractC281020At7;
import X.C07F3;
import X.C1303204wd;
import X.C1486650ogG;
import X.C1575350qzK;
import X.C1575460qzV;
import X.C1583240rC3;
import X.C1583260rC5;
import X.C1583420rCL;
import X.C1621630sBy;
import X.C1674706aM;
import X.InterfaceC1575990r0M;
import X.InterfaceC1577010r20;
import X.InterfaceC1577020r21;
import X.InterfaceC1636390sZm;
import X.ViewOnClickListenerC1575330qzI;
import Y.ACListenerS69S0100000_32;
import Y.ARunnableS0S0102100_32;
import Y.ARunnableS368S0100000_32;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.ui.KeyboardShadowView;
import com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.comment.view.BarrageView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveInteractFunction;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class LiveInputDialogFragment extends DialogFragment implements InterfaceC1577010r20, SceneInterface {
    public InterfaceC1577020r21 callback;
    public String mAudienceCommentHint;
    public BarrageView mBarrageView;
    public boolean mCanDanmu;
    public AbstractC281020At7 mCommentGiftGuideView;
    public InputFilter mFilter;
    public String mInput;
    public View mInputContainer;
    public InterfaceC1575990r0M mInputListener;
    public boolean mIsAnchor;
    public boolean mIsDanmuOpen;
    public boolean mIsOfficial;
    public boolean mIsUserBanned;
    public EditText mMessageEditView;
    public TextView mMessageEditViewHint;
    public View mRootView;
    public ImageView mSendMessageView;
    public final int mMaxInputLength = C1583260rC5.LIZ.getValue().intValue();
    public final View.OnClickListener mViewClickListener = new ACListenerS69S0100000_32(this, 11);
    public final TextWatcher mTextWatcher = new C1583240rC3(this);
    public final View.OnLayoutChangeListener mLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0rC4
        public float a = -1.0f;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.b.mRootView == null) {
                return;
            }
            if (this.a < 0.0f) {
                this.a = r2.getResources().getDisplayMetrics().heightPixels * 0.75f;
            }
            if (i4 < this.a) {
                LiveInputDialogFragment liveInputDialogFragment = this.b;
                if (!liveInputDialogFragment.mKeyboardShown) {
                    liveInputDialogFragment.mKeyboardShown = true;
                    liveInputDialogFragment.mRootView.setVisibility(0);
                    RxBus.LIZJ().LIZ(new C1483580obJ(i8 - i4, true));
                    return;
                }
                return;
            }
            LiveInputDialogFragment liveInputDialogFragment2 = this.b;
            if (!liveInputDialogFragment2.mKeyboardShown) {
                return;
            }
            liveInputDialogFragment2.mKeyboardShown = false;
            liveInputDialogFragment2.mRootView.setVisibility(4);
            try {
                this.b.dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.LiveInputDialogFragment$2", "onLayoutChange", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            RxBus.LIZJ().LIZ(new C1483580obJ(0, false));
        }
    };
    public DataCenter dataCenter = null;
    public boolean mKeyboardShown = false;
    public boolean mRestoreKeyboardWhenResume = false;
    public boolean isViewValid = false;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/comment/LiveInputDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveInputDialogFragment";
    }

    @Override // X.InterfaceC1577010r20
    public void dismissInputDialog() {
        hideSoftKeyBoard();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isViewValid = false;
    }

    public void hideSoftKeyBoard() {
        if (this.mMessageEditView == null) {
            return;
        }
        C1303204wd.LIZ(getContext(), this.mMessageEditView);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRootView.removeOnLayoutChangeListener(this.mLayoutChangeListener);
        this.mRestoreKeyboardWhenResume = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResume$2() {
        if (!isAdded()) {
            return;
        }
        this.mMessageEditView.requestFocus();
        C1303204wd.LIZIZ(getContext(), this.mMessageEditView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.mRestoreKeyboardWhenResume) {
            this.mRestoreKeyboardWhenResume = false;
            tryRestoreSoftKeyboard(200L, 1, 5);
        } else {
            TimonTransmit.android_view_View_postDelayed(this.mMessageEditView, new ARunnableS368S0100000_32(this, 5), 100L);
        }
    }

    private void onInputDanmuClick() {
        if (this.mIsUserBanned) {
            return;
        }
        if (this.mIsDanmuOpen) {
            this.mIsDanmuOpen = false;
            this.mBarrageView.LIZ();
            AbstractC281020At7 abstractC281020At7 = this.mCommentGiftGuideView;
            if (abstractC281020At7 != null) {
                abstractC281020At7.setGuideEnable(true);
            }
        } else {
            this.mIsDanmuOpen = true;
            this.mBarrageView.LIZJ(true);
            AbstractC281020At7 abstractC281020At72 = this.mCommentGiftGuideView;
            if (abstractC281020At72 != null) {
                abstractC281020At72.setGuideEnable(false);
            }
        }
        onStateChange();
    }

    private void onSendClick() {
        if (ServiceManager.getService(IMiddlewareUserService.class) == null) {
            return;
        }
        if (!((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().isLogin()) {
            if (getActivity() == null) {
                ToastUtil.centerToast(R.string.__res_0x7f119469);
                return;
            }
            IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
            FragmentActivity activity = getActivity();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a562));
            builder.setSource("comment_live");
            builder.setFromType(1000);
            iMiddlewareUserCenterUser.login(activity, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().interceptOperation(LiveInteractFunction.COMMENT) || ServiceManager.getService(IMiddleWareHostContext.class) == null) {
            return;
        }
        if (this.mIsDanmuOpen && ((IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class)).isNeedProtectUnderage()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a3fc);
            return;
        }
        if (this.mInputListener == null || this.mMessageEditView.getText() == null) {
            return;
        }
        String string = this.mMessageEditView.getText().toString();
        if (!isValidInput(string)) {
            return;
        }
        ((C1575350qzK) this.mInputListener).LIZ(string, this.mIsDanmuOpen, 0, false, null, null, null);
        dismissInputDialog();
    }

    private void onStateChange() {
        if (!isAdded()) {
            return;
        }
        if (this.mIsUserBanned) {
            this.mMessageEditView.setText("");
            this.mMessageEditViewHint.setText(R.string.__res_0x7f11a536);
            this.mMessageEditView.setEnabled(false);
            return;
        }
        this.mMessageEditView.setText(this.mInput);
        if (!TextUtils.isEmpty(this.mInput)) {
            this.mMessageEditView.setSelection(this.mInput.length());
        }
        this.mMessageEditView.setTextSize(1, 17.0f);
        if (this.mIsDanmuOpen) {
            this.mMessageEditViewHint.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1194fb, LiveCoinConfigUtils.INSTANCE.getCurrency()));
        } else if (this.mIsAnchor) {
            this.mMessageEditViewHint.setText(R.string.__res_0x7f1191d3);
        } else if (!TextUtils.isEmpty(this.mAudienceCommentHint)) {
            this.mMessageEditViewHint.setText(this.mAudienceCommentHint);
        } else {
            this.mMessageEditViewHint.setText(R.string.__res_0x7f11a4bc);
        }
        this.mMessageEditView.setEnabled(true);
    }

    public void dismissInputDialogWith(int i) {
        dismissInputDialog();
    }

    @Override // X.InterfaceC1577010r20
    public void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    @Override // X.InterfaceC1577010r20
    public void setInputListener(InterfaceC1575990r0M interfaceC1575990r0M) {
        this.mInputListener = interfaceC1575990r0M;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mRestoreKeyboardWhenResume = this.mKeyboardShown;
    }

    public void removeFilter(EditText editText) {
        if (this.mFilter != null) {
            editText.setFilters(new InputFilter[0]);
            this.mFilter = null;
        }
    }

    public static boolean isValidInput(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                if (str.length() <= 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id == R.id.bpp) {
            onInputDanmuClick();
        } else {
            if (id != R.id.xs__res_0x7f0a9b7d) {
                return;
            }
            onSendClick();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // X.InterfaceC1577010r20
    public void updateBanned(boolean z) {
        if (!isAdded()) {
            return;
        }
        if (this.mIsUserBanned) {
            if (z) {
                return;
            }
        } else if (!z) {
            return;
        }
        this.mIsUserBanned = z;
        onStateChange();
    }

    @Override // X.InterfaceC1577010r20
    public void updateInput(String str) {
        if (!isAdded() || this.mIsUserBanned) {
            return;
        }
        this.mInput = str;
        onStateChange();
    }

    @Override // X.InterfaceC1577010r20
    public void updateDanmu(boolean z) {
        if (isAdded() && !this.mIsUserBanned) {
            if (this.mIsDanmuOpen) {
                if (z) {
                    return;
                }
            } else if (!z) {
                return;
            }
            this.mIsDanmuOpen = z;
            if (z) {
                this.mBarrageView.LIZJ(true);
            } else {
                this.mBarrageView.LIZ();
            }
            onStateChange();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isViewValid = true;
        setStyle(1, R.style.__res_0x7f120beb);
        setCancelable(true);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        this.mIsDanmuOpen = arguments.getBoolean("live.intent.extra.DANMU_OPEN", false);
        this.mIsAnchor = arguments.getBoolean("live.intent.extra.IS_BROADCASTER", false);
        this.mIsUserBanned = arguments.getBoolean("live.intent.extra.USER_BANNED", false);
        this.mInput = arguments.getString("live.intent.extra.INPUT", "");
        this.mCanDanmu = arguments.getBoolean("live.inter.extra.CAN_DANMU", true);
        this.mIsOfficial = arguments.getBoolean("live.inter.extra.IS_OFFICIAL", false);
        this.mAudienceCommentHint = arguments.getString("live.intent.extra.COMMENT_HINT", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    @Override // androidx.fragment.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.app.Dialog onCreateDialog(android.os.Bundle r7) {
        /*
            r6 = this;
            android.app.Dialog r4 = super.onCreateDialog(r7)
            r5 = 0
            r4.setCanceledOnTouchOutside(r5)
            android.view.Window r3 = r4.getWindow()
            if (r3 == 0) goto L6d
            r0 = 80
            r3.setGravity(r0)
            r1 = -1
            r0 = -2
            r3.setLayout(r1, r0)
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r5)
            r3.setBackgroundDrawable(r0)
            X.07R3 r0 = X.C07R3.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6e
            r0 = 19
        L30:
            r3.setSoftInputMode(r0)
            r0 = 32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r3, r0)
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L48
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJI(r0)
            if (r0 != 0) goto L64
        L48:
            boolean r0 = r6.mIsAnchor
            if (r0 != 0) goto L69
            androidx.fragment.app.FragmentActivity r2 = r6.getActivity()
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(r0)
            r0 = 1
            if (r1 != r0) goto L5c
            r5 = 1
        L5c:
            boolean r0 = r6.mIsAnchor
            boolean r0 = com.bytedance.android.live.core.utils.DigHoleScreenUtil.LIZIZ(r2, r5, r0)
            if (r0 != 0) goto L69
        L64:
            r0 = 1024(0x400, float:1.435E-42)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r3, r0)
        L69:
            r0 = 2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r3, r0)
        L6d:
            return r4
        L6e:
            r0 = 3
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C07F3.LIZLLL().LIZJ = false;
        C07F3.LIZLLL().LJFF();
        super.onDismiss(dialogInterface);
        if (this.mInputListener != null) {
            C1575460qzV c1575460qzV = new C1575460qzV();
            c1575460qzV.LIZIZ = this.mIsAnchor;
            c1575460qzV.LIZJ = this.mIsUserBanned;
            c1575460qzV.LIZ = this.mIsDanmuOpen;
            c1575460qzV.LIZLLL = this.mCanDanmu;
            c1575460qzV.LJ = this.mAudienceCommentHint;
            C1575350qzK c1575350qzK = (C1575350qzK) this.mInputListener;
            ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = c1575350qzK.LIZ;
            viewOnClickListenerC1575330qzI.A = null;
            if (C1674706aM.LIZ(viewOnClickListenerC1575330qzI.dataCenter, viewOnClickListenerC1575330qzI.dataContext) != null) {
                ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI2 = c1575350qzK.LIZ;
                C1674706aM.LIZ(viewOnClickListenerC1575330qzI2.dataCenter, viewOnClickListenerC1575330qzI2.dataContext).Gw().setValue(Boolean.valueOf(c1575460qzV.LIZJ));
            }
            c1575350qzK.LIZ.B.LJIIJ = 0;
            this.mInputListener = null;
            this.mKeyboardShown = false;
        }
    }

    @Override // X.InterfaceC1577010r20
    public void show(Activity activity, String str) {
        show(((FragmentActivity) activity).getSupportFragmentManager(), str);
    }

    public void setCharLimit(EditText editText, int i) {
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i);
        this.mFilter = lengthFilter;
        editText.setFilters(new InputFilter[]{lengthFilter});
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.show(fragmentManager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.showNow(fragmentManager, str);
    }

    public static LiveInputDialogFragment newInstance(C1575460qzV c1575460qzV, InterfaceC1577020r21 interfaceC1577020r21) {
        LiveInputDialogFragment liveInputDialogFragment = new LiveInputDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("live.intent.extra.DANMU_OPEN", c1575460qzV.LIZ);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", c1575460qzV.LIZIZ);
        bundle.putBoolean("live.intent.extra.USER_BANNED", c1575460qzV.LIZJ);
        bundle.putBoolean("live.inter.extra.CAN_DANMU", c1575460qzV.LIZLLL);
        bundle.putBoolean("live.inter.extra.IS_OFFICIAL", false);
        bundle.putString("live.intent.extra.COMMENT_HINT", c1575460qzV.LJ);
        liveInputDialogFragment.setArguments(bundle);
        return liveInputDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMessageEditView.addTextChangedListener(this.mTextWatcher);
        this.mMessageEditView.setOnKeyListener(new View.OnKeyListener() { // from class: X.0rC6
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.a.lambda$onViewCreated$1(view2, i, keyEvent);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBarrageView, this.mViewClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSendMessageView, this.mViewClickListener);
        if (this.mIsOfficial) {
            UIUtils.setViewVisibility(this.mBarrageView, 8);
        }
        onStateChange();
        if (!this.mIsUserBanned && this.mIsDanmuOpen) {
            this.mBarrageView.LIZJ(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onViewCreated$1(View view, int i, KeyEvent keyEvent) {
        if (66 == i && 1 == keyEvent.getAction()) {
            this.mSendMessageView.performClick();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryRestoreSoftKeyboard$3(long j, int i, int i2) {
        if (isResumed() && this.mKeyboardShown) {
            C1303204wd.LIZIZ(getContext(), this.mMessageEditView);
            tryRestoreSoftKeyboard(j, i + 1, i2);
        }
    }

    private void tryRestoreSoftKeyboard(long j, int i, int i2) {
        EditText editText = this.mMessageEditView;
        if (editText != null && i <= i2) {
            TimonTransmit.android_view_View_postDelayed(editText, new ARunnableS0S0102100_32(this, j, i, i2, 1), j);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bcf, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnLayoutChangeListener(this.mLayoutChangeListener);
        KeyboardShadowView keyboardShadowView = (KeyboardShadowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id._4qo_res_0x7f0ac748);
        keyboardShadowView.setActivity(getActivity());
        if (this.mIsAnchor && (getActivity() == null || !OrientationUtils.LJI(getActivity()))) {
            z = true;
        } else {
            z = false;
        }
        keyboardShadowView.setShowStatusBar(z);
        this.mInputContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jc__res_0x7f0a404f);
        this.mSendMessageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xs__res_0x7f0a9b7d);
        this.mBarrageView = (BarrageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bpp);
        this.mMessageEditView = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.edit_text);
        this.mMessageEditViewHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hhz);
        this.mInputContainer.getLayoutParams().width = (getResources().getDisplayMetrics().widthPixels - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getPaddingLeft()) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getPaddingRight();
        BarrageView barrageView = this.mBarrageView;
        if (this.mCanDanmu) {
            i = 0;
        } else {
            i = 8;
        }
        UIUtils.setViewVisibility(barrageView, i);
        if (!this.mCanDanmu) {
            this.mIsDanmuOpen = false;
        }
        if (C1583420rCL.LIZ.getValue().LIZ()) {
            AbstractC281020At7 commentGiftGuideView = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getCommentGiftGuideView(getContext());
            this.mCommentGiftGuideView = commentGiftGuideView;
            if (commentGiftGuideView != null) {
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j0d)).addView(this.mCommentGiftGuideView);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
