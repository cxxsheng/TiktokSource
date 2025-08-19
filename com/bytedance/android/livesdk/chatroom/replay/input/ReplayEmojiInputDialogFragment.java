package com.bytedance.android.livesdk.chatroom.replay.input;

import X.AnonymousClass0701;
import X.C07F3;
import X.C1303204wd;
import X.C1478810oTc;
import X.C1582890rBU;
import X.C1621630sBy;
import X.C1696306dq;
import X.C1704906fE;
import X.C1706706fW;
import X.C1721806hx;
import X.C1724606iP;
import X.C1726806il;
import X.C1741306l6;
import X.C1899407Ph;
import X.C435320GvP;
import X.InterfaceC1726706ik;
import X.InterfaceC1727406ir;
import X.InterfaceC1728406j1;
import X.InterfaceC1899607Pj;
import X.InterfaceC1899707Pk;
import X.InterfaceC1900307Pq;
import X.ViewOnFocusChangeListenerC1899007Pd;
import Y.ACListenerS41S0100000_3;
import Y.ARunnableS145S0200000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.live.core.widget.text.ILiveSpan;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.HashMap;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ReplayEmojiInputDialogFragment extends DialogFragment implements InterfaceC1726706ik, InterfaceC1900307Pq, SceneInterface {
    public InterfaceC1728406j1 callback;
    public String mAudienceCommentHint;
    public boolean mCanDanmu;
    public boolean mCanSendEmoji;
    public DataCenter mDataCenter;
    public FrameLayout mEmojiEditTextContainer;
    public FrameLayout mEmojiPanelContainer;
    public InputFilter mFilter;
    public String mInput;
    public InterfaceC1727406ir mInputListener;
    public boolean mIsAnchor;
    public boolean mIsDanmuOpen;
    public boolean mIsUserBanned;
    public ReplayKeyboardShadowView mKeyBoardShadowView;
    public EditText mMessageEditView;
    public TextView mMessageEditViewHint;
    public String mOffAllowGift;
    public ImageView mOpenEmojiView;
    public InputLinearLayout mRootView;
    public ImageView mSendMessageView;
    public final int mMaxInputLength = ReplayConfigSettingKeys.REPLAY_COMMENT_WORDS_COUNT_LIMIT.getValue().intValue();
    public int mCurSizeAsEmojiCalced = 0;
    public final View.OnClickListener mViewClickListener = new ACListenerS41S0100000_3(this, 447);
    public final TextWatcher mTextWatcher = new TextWatcher() { // from class: X.07Pb
        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            String string;
            int i;
            int i2;
            String string2;
            int iLJFF;
            ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment = this.a;
            if (!replayEmojiInputDialogFragment.isViewValid) {
                return;
            }
            Editable text = replayEmojiInputDialogFragment.mMessageEditView.getText();
            ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment2 = this.a;
            if (text == null) {
                string = "";
            } else {
                string = text.toString();
            }
            replayEmojiInputDialogFragment2.mInput = string;
            if (TextUtils.isEmpty(this.a.mInput)) {
                this.a.mMessageEditViewHint.setVisibility(0);
                this.a.mSendMessageView.setImageResource(R.drawable.__res_0x7f086cbe);
            } else {
                this.a.mMessageEditViewHint.setVisibility(8);
                this.a.mSendMessageView.setImageResource(R.drawable.__res_0x7f086cbd);
            }
            int trimmedLength = TextUtils.getTrimmedLength(this.a.mInput);
            C1584790rEY c1584790rEYLIZ = C1584760rEV.LIZ(this.a.mMaxInputLength, text, true);
            if (c1584790rEYLIZ != null) {
                i = c1584790rEYLIZ.LIZ;
                trimmedLength = c1584790rEYLIZ.LIZIZ;
            } else {
                i = 0;
            }
            ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment3 = this.a;
            replayEmojiInputDialogFragment3.mCurSizeAsEmojiCalced = trimmedLength;
            int i3 = 15;
            if (replayEmojiInputDialogFragment3.mIsDanmuOpen) {
                i2 = 15;
            } else {
                i2 = replayEmojiInputDialogFragment3.mMaxInputLength;
            }
            if (trimmedLength > i2) {
                replayEmojiInputDialogFragment3.setCharLimit(replayEmojiInputDialogFragment3.mMessageEditView, replayEmojiInputDialogFragment3.mInput.length());
            } else {
                replayEmojiInputDialogFragment3.removeFilter(replayEmojiInputDialogFragment3.mMessageEditView);
            }
            ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment4 = this.a;
            boolean z = replayEmojiInputDialogFragment4.mIsDanmuOpen;
            if (!z) {
                i3 = replayEmojiInputDialogFragment4.mMaxInputLength;
            }
            if (trimmedLength > i3) {
                if (z) {
                    string2 = replayEmojiInputDialogFragment4.getString(R.string.__res_0x7f11adb2);
                } else {
                    string2 = replayEmojiInputDialogFragment4.getString(R.string.__res_0x7f11adb0, Integer.valueOf(replayEmojiInputDialogFragment4.mMaxInputLength));
                }
                C1741306l6.LIZIZ(string2, 1);
                int length = this.a.mInput.length();
                if (!this.a.mIsDanmuOpen && i != 0) {
                    iLJFF = Math.min(i, length);
                } else {
                    InterfaceC1899607Pj interfaceC1899607PjLJ = AnonymousClass0701.LJ();
                    ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment5 = this.a;
                    iLJFF = interfaceC1899607PjLJ.LJFF(replayEmojiInputDialogFragment5.mMaxInputLength, replayEmojiInputDialogFragment5.mInput, replayEmojiInputDialogFragment5.mIsDanmuOpen);
                }
                this.a.mMessageEditView.setText(this.a.mInput.substring(0, iLJFF));
                try {
                    EditText editText = this.a.mMessageEditView;
                    editText.setSelection(editText.getText().length());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.inp.ReplayEmojiInputDialogFragment$1", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                    C1706706fW.LIZ().LIZ(e.getStackTrace());
                }
            }
        }
    };
    public final InterfaceC1899707Pk mEmojiSelectListener = new C1899407Ph(this);
    public boolean mKeyboardShown = false;
    public boolean mRestoreKeyboardWhenResume = false;
    public boolean isViewValid = false;
    public boolean hasInitEmojiPanel = false;
    public PanelStatus currPanelStatus = PanelStatus.KeyBroad;
    public int textEmojiSizeInPx = C1621630sBy.LIZJ(18.0f);
    public DataCenter dataCenter = null;

    public enum PanelStatus {
        KeyBroad,
        Emoji,
        Close
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/input/ReplayEmojiInputDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplayEmojiInputDialogFragment";
    }

    @Override // X.InterfaceC1726706ik
    public void dismissInputDialog() {
        hideSoftKeyBoard();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isViewValid = false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mRestoreKeyboardWhenResume = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        unregisterKeyboardListener();
    }

    private void logShowEmojiPanel() {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("input_comment_emoji_panel_show", ReplayCommentStatisticLog.LIZ(dataCenter), new Object[0]);
        }
    }

    private void registerKeyboardListener() {
        InputLinearLayout inputLinearLayout = this.mRootView;
        if (inputLinearLayout == null) {
            return;
        }
        inputLinearLayout.getKeyBoardObservable().LIZ(this);
        C1582890rBU.LIZIZ("registerKeyboardListener with keyBoardObservable");
    }

    private void unregisterKeyboardListener() {
        InputLinearLayout inputLinearLayout = this.mRootView;
        if (inputLinearLayout == null) {
            return;
        }
        inputLinearLayout.getKeyBoardObservable().LIZIZ(this);
        C1582890rBU.LIZIZ("unregisterKeyboardListener with keyBoardObservable");
    }

    public void hideDialog() {
        if (this.mKeyboardShown) {
            this.mKeyboardShown = false;
            this.mRootView.setVisibility(4);
            try {
                dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.inp.rep27", "hidi", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
    }

    public void hideSoftKeyBoard() {
        if (this.mMessageEditView == null) {
            C1582890rBU.LIZIZ("hide key board return, messageedit view null");
        } else {
            C1303204wd.LIZ(getContext(), this.mMessageEditView);
        }
    }

    private void onInputDanmuClick() {
        if (this.mIsUserBanned) {
            return;
        }
        if (!TextUtils.isEmpty(this.mOffAllowGift)) {
            C1741306l6.LIZIZ(this.mOffAllowGift, 0);
            return;
        }
        if (this.mIsDanmuOpen) {
            this.mIsDanmuOpen = false;
        } else {
            this.mIsDanmuOpen = true;
        }
        onStateChange();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        registerKeyboardListener();
        if (this.mRestoreKeyboardWhenResume && this.currPanelStatus == PanelStatus.KeyBroad) {
            this.mRestoreKeyboardWhenResume = false;
            tryRestoreSoftKeyboard(200L, 1, 5);
        } else {
            if (this.currPanelStatus != PanelStatus.KeyBroad) {
                return;
            }
            TimonTransmit.android_view_View_post(this.mMessageEditView, new Runnable() { // from class: X.07Pc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.mMessageEditView.requestFocus();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.inp.ReplayEmojiInputDialogFragment$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
            this.mMessageEditView.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1899007Pd(this));
        }
    }

    private void switchEmojiPanelClick() {
        boolean z;
        if (this.mIsUserBanned) {
            C1582890rBU.LIZIZ("swift emoji panel error user banned");
            return;
        }
        PanelStatus panelStatus = this.currPanelStatus;
        PanelStatus panelStatus2 = PanelStatus.Emoji;
        if (panelStatus == panelStatus2) {
            this.currPanelStatus = PanelStatus.KeyBroad;
            LiveAccessibilityHelper.LIZ(this.mOpenEmojiView, C1621630sBy.LJJIII(R.string.__res_0x7f118dbc));
        } else {
            this.currPanelStatus = panelStatus2;
            LiveAccessibilityHelper.LIZ(this.mOpenEmojiView, C1621630sBy.LJJIII(R.string.__res_0x7f118dc1));
        }
        openKeyboard(this.currPanelStatus);
        if (this.currPanelStatus == PanelStatus.KeyBroad) {
            z = false;
        } else {
            z = true;
        }
        logSwitchPanel(z);
    }

    private void onSendClick() {
        if (!C1696306dq.LIZ().isLogin()) {
            if (getActivity() == null) {
                C1741306l6.LIZ(R.string.__res_0x7f11ad96);
                return;
            } else {
                C1696306dq.LIZ().LIZLLL(getActivity(), C1621630sBy.LJJIII(R.string.__res_0x7f11adb9), "comment_live", null, null, null, 1000).subscribe(new LiveEmptyObserver());
                return;
            }
        }
        if (C1696306dq.LIZ().LJIILIIL()) {
            C1582890rBU.LIZIZ("send click error, user intercepted");
            return;
        }
        if (this.mIsDanmuOpen && C1724606iP.LIZ().isNeedProtectUnderage()) {
            C1741306l6.LIZ(R.string.__res_0x7f11adcc);
            return;
        }
        if (this.mInputListener == null) {
            C1582890rBU.LIZIZ("send click error, listener null");
            return;
        }
        if (this.mMessageEditView.getText() == null) {
            C1582890rBU.LIZIZ("send click error, text null");
            return;
        }
        String string = this.mMessageEditView.getText().toString();
        if (!isValidInput(string)) {
            C1582890rBU.LIZIZ("send click error, invalide content ");
            return;
        }
        if (this.mIsDanmuOpen && this.mCurSizeAsEmojiCalced > 15) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11adb2);
            return;
        }
        ILiveSpan[] iLiveSpanArr = (ILiveSpan[]) this.mMessageEditView.getText().getSpans(0, string.length(), ILiveSpan.class);
        HashMap map = new HashMap();
        if (iLiveSpanArr != null) {
            map.put("emoji_count", Integer.valueOf(iLiveSpanArr.length));
        }
        this.mInputListener.onSendMessage(string, map);
        dismissInputDialog();
    }

    private void onStateChange() {
        if (!isAdded()) {
            return;
        }
        if (this.mIsUserBanned) {
            this.mMessageEditView.setText("");
            this.mMessageEditViewHint.setText(R.string.__res_0x7f11adb8);
            this.mMessageEditView.setEnabled(false);
            return;
        }
        this.mMessageEditView.setText(this.mInput);
        if (!TextUtils.isEmpty(this.mInput)) {
            this.mMessageEditView.setSelection(this.mInput.length());
        }
        this.mMessageEditView.setTextSize(1, 17.0f);
        if (this.mIsDanmuOpen) {
            this.mMessageEditViewHint.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ad9d, AnonymousClass0701.LIZ().LJFF()));
        } else if (this.mIsAnchor) {
            this.mMessageEditViewHint.setText(R.string.__res_0x7f11ad84);
        } else if (!TextUtils.isEmpty(this.mAudienceCommentHint)) {
            this.mMessageEditViewHint.setText(this.mAudienceCommentHint);
        } else {
            this.mMessageEditViewHint.setText(R.string.__res_0x7f11adb7);
        }
        this.mMessageEditView.setEnabled(true);
    }

    public void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    @Override // X.InterfaceC1726706ik
    public void setInputListener(InterfaceC1727406ir interfaceC1727406ir) {
        this.mInputListener = interfaceC1727406ir;
    }

    private void logSwitchPanel(boolean z) {
        ReplayCommentStatisticLog.LIZLLL(this.mDataCenter, null, z);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mRestoreKeyboardWhenResume = this.mKeyboardShown;
    }

    private void openKeyboard(PanelStatus panelStatus) {
        TimonTransmit.android_view_View_post(this.mMessageEditView, new ARunnableS145S0200000_3(this, panelStatus, 2));
    }

    private void tryInitEmojiPanel(ViewGroup viewGroup) {
        TimonTransmit.android_view_View_post(viewGroup, new ARunnableS145S0200000_3(this, viewGroup, 7));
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
        if (id == R.id.xs__res_0x7f0a9b7d) {
            onSendClick();
        } else {
            if (id != R.id.skj) {
                return;
            }
            C1582890rBU.LIZIZ("on emoji click");
            switchEmojiPanelClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openKeyboard$4(PanelStatus panelStatus) {
        if (panelStatus == PanelStatus.KeyBroad) {
            if (getContext() == null) {
                C1582890rBU.LIZIZ("openKeyboard error context null");
                return;
            } else {
                C1303204wd.LIZIZ(getContext(), this.mMessageEditView);
                return;
            }
        }
        hideSoftKeyBoard();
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

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        InputLinearLayout inputLinearLayout = this.mRootView;
        if (inputLinearLayout != null && C435320GvP.LIZ()) {
            inputLinearLayout.b++;
        }
    }

    @Override // X.InterfaceC1726706ik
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
            onStateChange();
        }
    }

    @Override // X.InterfaceC1726706ik
    public void updateInput(String str) {
        if (!isAdded() || this.mIsUserBanned) {
            return;
        }
        this.mInput = str;
        onStateChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$tryInitEmojiPanel$1(ViewGroup viewGroup) {
        boolean z;
        if (this.hasInitEmojiPanel) {
            C1582890rBU.LIZIZ("init emoji panel error already have");
            return;
        }
        FragmentActivity activityContext = ReplayRoomFragmentScopeUtil.LIZ.getActivityContext();
        if (activityContext == null) {
            C1582890rBU.LIZIZ("init emoji panel error context null");
            return;
        }
        InterfaceC1899607Pj interfaceC1899607PjLJ = AnonymousClass0701.LJ();
        InterfaceC1728406j1 interfaceC1728406j1 = this.callback;
        if (interfaceC1728406j1 != null && !interfaceC1728406j1.isPortrait()) {
            z = false;
        } else {
            z = true;
        }
        View viewLJII = interfaceC1899607PjLJ.LJII(activityContext, z, viewGroup.getWidth(), this.mEmojiSelectListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJII, new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(viewLJII);
        this.hasInitEmojiPanel = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        setStyle(1, R.style.__res_0x7f120bd1);
        super.onCreate(bundle);
        this.isViewValid = true;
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
        this.mAudienceCommentHint = arguments.getString("live.intent.extra.COMMENT_HINT", "");
        this.mOffAllowGift = arguments.getString("live.intent.extra.OFF_ALLOW_GIFT", "");
        this.mCanSendEmoji = arguments.getBoolean("live.intent.extra.CAN_SEND_EMOJI", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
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
            if (r3 == 0) goto L69
            r0 = 80
            r3.setGravity(r0)
            r1 = -1
            r0 = -2
            r3.setLayout(r1, r0)
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r5)
            r3.setBackgroundDrawable(r0)
            X.06jl r0 = X.AnonymousClass0701.LIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L6a
            r0 = 19
        L2c:
            r3.setSoftInputMode(r0)
            r0 = 32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r3, r0)
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 == 0) goto L44
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            boolean r0 = com.bytedance.android.livesdk.utils.OrientationUtils.LJI(r0)
            if (r0 != 0) goto L60
        L44:
            boolean r0 = r6.mIsAnchor
            if (r0 != 0) goto L65
            androidx.fragment.app.FragmentActivity r2 = r6.getActivity()
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(r0)
            r0 = 1
            if (r1 != r0) goto L58
            r5 = 1
        L58:
            boolean r0 = r6.mIsAnchor
            boolean r0 = com.bytedance.android.live.core.utils.DigHoleScreenUtil.LIZIZ(r2, r5, r0)
            if (r0 != 0) goto L65
        L60:
            r0 = 1024(0x400, float:1.435E-42)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(r3, r0)
        L65:
            r0 = 2
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r3, r0)
        L69:
            return r4
        L6a:
            r0 = 3
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment.onCreateDialog(android.os.Bundle):android.app.Dialog");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C07F3.LIZLLL().LIZJ = false;
        C07F3.LIZLLL().LJFF();
        if (C1704906fE.LIZLLL() != null) {
            C1704906fE.LIZLLL().e1(false);
        }
        super.onDismiss(dialogInterface);
        C1706706fW.LIZ().i(C1706706fW.LIZ().LIZJ(), "input dialog dismiss");
        if (this.mInputListener != null) {
            C1726806il c1726806il = new C1726806il();
            c1726806il.LIZIZ = this.mIsAnchor;
            c1726806il.LIZJ = this.mIsUserBanned;
            c1726806il.LIZ = this.mIsDanmuOpen;
            c1726806il.LJFF = this.mInput;
            c1726806il.LIZLLL = this.mCanDanmu;
            c1726806il.LJ = this.mAudienceCommentHint;
            this.mInputListener.LIZ(c1726806il);
            this.mInputListener = null;
            this.mKeyboardShown = false;
        }
    }

    private EditText initEmojiEditView(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        this.mEmojiEditTextContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hlt);
        GradientEditText gradientEditTextLIZ = AnonymousClass0701.LJ().LIZ(this.textEmojiSizeInPx, getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 8388627;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gradientEditTextLIZ, layoutParams);
        gradientEditTextLIZ.setImeOptions(268435460);
        gradientEditTextLIZ.setInputType(1);
        gradientEditTextLIZ.setLineSpacing(C1621630sBy.LIZJ(5.0f), gradientEditTextLIZ.getLineSpacingMultiplier());
        gradientEditTextLIZ.setTextAlignment(5);
        gradientEditTextLIZ.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06208b));
        gradientEditTextLIZ.setTextSize(C1621630sBy.LJJIJIIJIL(15.0f));
        gradientEditTextLIZ.setBackground(null);
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(gradientEditTextLIZ, Integer.valueOf(R.drawable.__res_0x7f086705));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.inp.rep27", "inemedv", "java/lang/Exception", ProfileManager.VERSION);
            C1582890rBU.LIZ(e, "emoji key board mCursorDrawableRes");
        }
        this.mEmojiEditTextContainer.addView(gradientEditTextLIZ);
        return gradientEditTextLIZ;
    }

    public void setCharLimit(EditText editText, int i) {
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i);
        this.mFilter = lengthFilter;
        editText.setFilters(new InputFilter[]{lengthFilter});
    }

    @Override // X.InterfaceC1726706ik
    public void show(Activity activity, String str) {
        show(((FragmentActivity) activity).getSupportFragmentManager(), str);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("input_comment_word_panel_show", ReplayCommentStatisticLog.LIZ(dataCenter), new Object[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMessageEditView.addTextChangedListener(this.mTextWatcher);
        this.mMessageEditView.setOnKeyListener(new View.OnKeyListener() { // from class: X.07Pf
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return this.a.lambda$onViewCreated$2(view2, i, keyEvent);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSendMessageView, this.mViewClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mOpenEmojiView, this.mViewClickListener);
        onStateChange();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.show(fragmentManager, str);
        C1706706fW.LIZ().i(C1706706fW.LIZ().LIZJ(), "input dialog show");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        C07F3.LIZLLL().LIZJ = true;
        C07F3.LIZLLL().LIZ();
        super.showNow(fragmentManager, str);
        C1706706fW.LIZ().i(C1706706fW.LIZ().LIZJ(), "input dialog showNow");
    }

    @Override // X.InterfaceC1900307Pq
    public void updateSoftKeyboardState(boolean z, int i) {
        if (z) {
            PanelStatus panelStatus = this.currPanelStatus;
            PanelStatus panelStatus2 = PanelStatus.KeyBroad;
            if (panelStatus != panelStatus2) {
                this.currPanelStatus = panelStatus2;
            }
            this.mKeyboardShown = true;
            this.mOpenEmojiView.setImageResource(R.drawable.__res_0x7f086ac4);
            C1582890rBU.LIZIZ("key board visible gone emoji container");
            this.mEmojiPanelContainer.setVisibility(8);
            if (C1704906fE.LIZLLL() != null) {
                C1704906fE.LIZLLL().e1(true);
            }
        } else if (this.currPanelStatus == PanelStatus.Emoji) {
            C1582890rBU.LIZIZ("try show emoji");
            this.mRootView.setVisibility(0);
            this.mOpenEmojiView.setImageResource(R.drawable.__res_0x7f086ac5);
            if (this.mEmojiPanelContainer.getVisibility() != 0) {
                C1582890rBU.LIZIZ("emoji not visible, try init");
                this.mEmojiPanelContainer.setVisibility(0);
                tryInitEmojiPanel(this.mEmojiPanelContainer);
                logShowEmojiPanel();
            } else {
                C1582890rBU.LIZIZ("emoji already visible");
            }
            if (C1704906fE.LIZLLL() != null) {
                C1704906fE.LIZLLL().e1(true);
            }
        } else {
            hideDialog();
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.mRootView, iArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSoftKeyboardState, keyBoardVisible: ");
        sb.append(z);
        sb.append("，keyBoardHeight： ");
        sb.append(i);
        sb.append(", currPanelStatus: ");
        sb.append(this.currPanelStatus);
        sb.append(", rootViewHeight: ");
        sb.append(this.mRootView.getHeight());
        sb.append(", rootViewPosition: ");
        sb.append(iArr[0]);
        sb.append(", ");
        sb.append(iArr[1]);
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
    }

    private void tryRestoreSoftKeyboard(final long j, final int i, final int i2) {
        EditText editText = this.mMessageEditView;
        if (editText != null && i <= i2) {
            TimonTransmit.android_view_View_postDelayed(editText, new Runnable() { // from class: X.07Pg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$tryRestoreSoftKeyboard$3(j, i, i2);
                }
            }, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onViewCreated$2(View view, int i, KeyEvent keyEvent) {
        if (66 == i && 1 == keyEvent.getAction()) {
            this.mSendMessageView.performClick();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryRestoreSoftKeyboard$3(long j, int i, int i2) {
        if (isResumed() && this.mKeyboardShown && getContext() != null) {
            C1303204wd.LIZIZ(getContext(), this.mMessageEditView);
            tryRestoreSoftKeyboard(j, i + 1, i2);
        } else {
            C1582890rBU.LIZIZ("itryRestoreSoftKeyboard return");
        }
    }

    public static ReplayEmojiInputDialogFragment newInstance(C1726806il c1726806il, InterfaceC1728406j1 interfaceC1728406j1, DataCenter dataCenter) {
        String string;
        ReplayEmojiInputDialogFragment replayEmojiInputDialogFragment = new ReplayEmojiInputDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("live.intent.extra.DANMU_OPEN", c1726806il.LIZ);
        bundle.putBoolean("live.intent.extra.IS_BROADCASTER", c1726806il.LIZIZ);
        bundle.putBoolean("live.intent.extra.USER_BANNED", c1726806il.LIZJ);
        CharSequence charSequence = c1726806il.LJFF;
        if (charSequence == null) {
            string = null;
        } else {
            string = charSequence.toString();
        }
        bundle.putString("live.intent.extra.INPUT", string);
        bundle.putBoolean("live.inter.extra.CAN_DANMU", c1726806il.LIZLLL);
        bundle.putBoolean("live.inter.extra.IS_OFFICIAL", false);
        bundle.putString("live.intent.extra.COMMENT_HINT", c1726806il.LJ);
        bundle.putString("live.intent.extra.OFF_ALLOW_GIFT", null);
        bundle.putBoolean("live.intent.extra.CAN_SEND_EMOJI", true);
        replayEmojiInputDialogFragment.setArguments(bundle);
        replayEmojiInputDialogFragment.callback = interfaceC1728406j1;
        replayEmojiInputDialogFragment.mDataCenter = dataCenter;
        return replayEmojiInputDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d40d1, viewGroup, false);
        InputLinearLayout inputLinearLayout = (InputLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.mRootView = inputLinearLayout;
        ReplayKeyboardShadowView replayKeyboardShadowView = (ReplayKeyboardShadowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(inputLinearLayout, R.id._4qo_res_0x7f0ac748);
        this.mKeyBoardShadowView = replayKeyboardShadowView;
        replayKeyboardShadowView.setIsAnchor(this.mIsAnchor);
        ReplayKeyboardShadowView replayKeyboardShadowView2 = this.mKeyBoardShadowView;
        boolean z2 = true;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(getActivity()) == 1) {
            z = true;
        } else {
            z = false;
        }
        replayKeyboardShadowView2.setIsPortrait(z);
        this.mKeyBoardShadowView.setActivity(getActivity());
        ReplayKeyboardShadowView replayKeyboardShadowView3 = this.mKeyBoardShadowView;
        if (getActivity() != null && OrientationUtils.LJI(getActivity())) {
            z2 = false;
        }
        replayKeyboardShadowView3.setShowStatusBar(z2);
        this.mOpenEmojiView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.skj);
        this.mSendMessageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xs__res_0x7f0a9b7d);
        this.mMessageEditViewHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hhz);
        if (!this.mCanDanmu) {
            this.mIsDanmuOpen = false;
        }
        this.mMessageEditView = initEmojiEditView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mEmojiPanelContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl__res_0x7f0a352c);
        if (this.mCanSendEmoji) {
            this.mOpenEmojiView.setVisibility(0);
        } else {
            this.mOpenEmojiView.setVisibility(8);
        }
        if (getDialog() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mKeyBoardShadowView, new ACListenerS41S0100000_3(this, 123));
        }
        LiveAccessibilityHelper.LIZ(this.mSendMessageView, C1621630sBy.LJJIII(R.string.__res_0x7f118dc3));
        LiveAccessibilityHelper.LIZ(this.mOpenEmojiView, C1621630sBy.LJJIII(R.string.__res_0x7f118dbc));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
