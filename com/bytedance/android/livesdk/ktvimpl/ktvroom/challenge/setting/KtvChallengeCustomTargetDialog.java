package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting;

import X.C0XNL;
import X.C1621630sBy;
import X.C291010BMa;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class KtvChallengeCustomTargetDialog extends BaseKtvDialogFragment implements View.OnClickListener {
    public static final C291010BMa Companion = new Object() { // from class: X.0BMa
    };
    public TextView mCancelBtn;
    public TextView mConfirmBtn;
    public Function2<? super Integer, ? super Long, Unit> mConfirmCallback;
    public EditText mEditText;
    public TextView mTargetRangTipsTv;
    public Pair<Long, Long> mTargetRange = new Pair<>(1L, 100L);
    public int mChallengeType = KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue();

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "KtvChallengeCustomTargetDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39e4;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EditText editText = this.mEditText;
        if (editText != null) {
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0BMb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText2 = this.a.mEditText;
                    if (editText2 != null) {
                        editText2.setFocusable(true);
                    }
                    EditText editText3 = this.a.mEditText;
                    if (editText3 != null) {
                        editText3.setFocusableInTouchMode(true);
                    }
                    EditText editText4 = this.a.mEditText;
                    if (editText4 != null) {
                        editText4.requestFocus();
                    }
                    InputMethodUtil.showImm(this.a.mEditText);
                }
            });
        }
    }

    private final void handleConfirmClick() throws NumberFormatException {
        String string;
        long j;
        Editable text;
        EditText editText = this.mEditText;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (checkInput(string)) {
            if (string != null) {
                j = Long.parseLong(string);
            } else {
                j = 0;
            }
            Function2<? super Integer, ? super Long, Unit> function2 = this.mConfirmCallback;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(this.mChallengeType), Long.valueOf(j));
            }
            if (isShowing()) {
                dismiss();
            }
        }
    }

    private final void initView() {
        EditText editText;
        TextView textView;
        TextView textView2;
        View rootView = getRootView();
        TextView textView3 = null;
        if (rootView != null) {
            editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z1b);
        } else {
            editText = null;
        }
        this.mEditText = editText;
        View rootView2 = getRootView();
        if (rootView2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.z0__res_0x7f0aa961);
        } else {
            textView = null;
        }
        this.mCancelBtn = textView;
        View rootView3 = getRootView();
        if (rootView3 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.z0__res_0x7f0aa963);
        } else {
            textView2 = null;
        }
        this.mConfirmBtn = textView2;
        View rootView4 = getRootView();
        if (rootView4 != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.z1c);
        }
        this.mTargetRangTipsTv = textView3;
        TextView textView4 = this.mCancelBtn;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, this);
        }
        TextView textView5 = this.mConfirmBtn;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, this);
        }
        TextView textView6 = this.mTargetRangTipsTv;
        if (textView6 != null) {
            textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119db2, this.mTargetRange.getFirst(), this.mTargetRange.getSecond()));
        }
    }

    public void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog__onClick$___twin___(View view) throws NumberFormatException {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.z0__res_0x7f0aa961) {
                if (isShowing()) {
                    dismiss();
                }
            } else {
                if (numValueOf.intValue() != R.id.z0__res_0x7f0aa963) {
                    return;
                }
                handleConfirmClick();
            }
        }
    }

    private final boolean checkInput(String str) throws NumberFormatException {
        int i;
        if (TextUtils.isEmpty(str)) {
            ToastUtil.centerToast(R.string.__res_0x7f119db5);
            return false;
        }
        if (str != null) {
            try {
                i = Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.set.ktv16", "chinp", "java/lang/Exception", ProfileManager.VERSION);
                ToastUtil.centerToast(R.string.__res_0x7f119db7);
            }
        } else {
            i = 0;
        }
        long j = i;
        if (j >= this.mTargetRange.getFirst().longValue() && j <= this.mTargetRange.getSecond().longValue()) {
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119db4);
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(KtvChallengeCustomTargetDialog ktvChallengeCustomTargetDialog, View view) throws NumberFormatException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ktvChallengeCustomTargetDialog, view);
        } else {
            OperateMonitor.onClick(view, ktvChallengeCustomTargetDialog.getClass().getName());
            com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ktvChallengeCustomTargetDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(KtvChallengeCustomTargetDialog ktvChallengeCustomTargetDialog, View view) throws NumberFormatException {
        String simpleName;
        ktvChallengeCustomTargetDialog.com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ktvChallengeCustomTargetDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.set.ktv16", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_setting_KtvChallengeCustomTargetDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
