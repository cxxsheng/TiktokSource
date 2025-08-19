package X;

import Y.ACListenerS16S0200000_2;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.1EIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283181EIf extends AbsFragment {
    public static final /* synthetic */ int l = 0;
    public DuxTextView c;
    public DuxLineInputView d;
    public DuxCheckBox e;
    public LinearLayout f;
    public DuxButton g;
    public ProfileEditPromptApi.FreqCheckResult h;
    public ProfileEditPromptApi.FreqCheckResult j;
    public ProfileEditPromptApi.ProtectedNickname k;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileProtectedNicknameEditFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileProtectedNicknameEditFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        EditText interEditText;
        super.onPause();
        DuxLineInputView duxLineInputView = this.d;
        if (duxLineInputView != null && (interEditText = duxLineInputView.getInterEditText()) != null && interEditText.isFocused()) {
            AhaUtil.Companion.getClass();
            KeyboardUtils.dismissKeyboard(interEditText);
        }
    }

    public final String uV() {
        String text;
        DuxLineInputView duxLineInputView = this.d;
        if (duxLineInputView != null && (text = duxLineInputView.getText()) != null) {
            return StringsKt__StringsKt.trim((CharSequence) text).toString();
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ProfileEditPromptApi.ProtectedNickname protectedNickname;
        ProfileEditPromptApi.FreqCheckResult freqCheckResult;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("protected_name_data");
            ProfileEditPromptApi.FreqCheckResult freqCheckResult2 = null;
            if (serializable instanceof ProfileEditPromptApi.ProtectedNickname) {
                protectedNickname = (ProfileEditPromptApi.ProtectedNickname) serializable;
            } else {
                protectedNickname = null;
            }
            this.k = protectedNickname;
            Serializable serializable2 = arguments.getSerializable("protected_name_freq");
            if (serializable2 instanceof ProfileEditPromptApi.FreqCheckResult) {
                freqCheckResult = (ProfileEditPromptApi.FreqCheckResult) serializable2;
            } else {
                freqCheckResult = null;
            }
            this.h = freqCheckResult;
            Serializable serializable3 = arguments.getSerializable("protected_nickname_freq");
            if (serializable3 instanceof ProfileEditPromptApi.FreqCheckResult) {
                freqCheckResult2 = (ProfileEditPromptApi.FreqCheckResult) serializable3;
            }
            this.j = freqCheckResult2;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        EditText interEditText;
        DuxLineInputView duxLineInputView;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        DuxLineInputView duxLineInputView2 = (DuxLineInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lyt);
        if (duxLineInputView2 != null) {
            duxLineInputView2.setAutoHideClearWhenTextEmpty(true);
            duxLineInputView2.setTextExceedLengthListener(new InterfaceC2283201EIh() { // from class: X.1EId
                @Override // X.InterfaceC2283201EIh
                public final void LIZ(String s) {
                    int iIntValue;
                    Integer num;
                    Intrinsics.checkNotNullParameter(s, "s");
                    DuxLineInputView duxLineInputView3 = this.LIZ.d;
                    if (duxLineInputView3 != null) {
                        DuxLineInputView.Config config = duxLineInputView3.getConfig();
                        if (config != null && (num = config.LJI) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 20;
                        }
                        duxLineInputView3.setText(StringExtKt.LIZ(iIntValue, s));
                    }
                    DuxToast.showText(this.LIZ.requireContext(), "最多输入20个字符！");
                }
            });
            duxLineInputView2.getInterEditText().requestFocus();
        } else {
            duxLineInputView2 = null;
        }
        this.d = duxLineInputView2;
        this.e = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zsm);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zsl);
        this.g = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zd__res_0x7f0aa5c4);
        ProfileEditPromptApi.FreqCheckResult freqCheckResult = this.j;
        if (freqCheckResult != null && freqCheckResult.getCode() == 1 && (linearLayout = this.f) != null) {
            ViewExtensionsKt.makeGone(linearLayout);
        }
        ProfileEditPromptApi.ProtectedNickname protectedNickname = this.k;
        if (protectedNickname != null) {
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setText(protectedNickname.getDesc());
            }
            DuxLineInputView duxLineInputView3 = this.d;
            if (duxLineInputView3 != null) {
                duxLineInputView3.setText(protectedNickname.getContent());
            }
        }
        ProfileEditPromptApi.FreqCheckResult freqCheckResult2 = this.h;
        if (freqCheckResult2 != null && (duxLineInputView = this.d) != null) {
            duxLineInputView.L1(freqCheckResult2.getPrompt());
        }
        DuxCheckBox duxCheckBox = this.e;
        if (duxCheckBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox, new ACListenerS16S0200000_2(duxCheckBox, this, 913));
        }
        DuxLineInputView duxLineInputView4 = this.d;
        if (duxLineInputView4 != null && (interEditText = duxLineInputView4.getInterEditText()) != null) {
            interEditText.addTextChangedListener(new TextWatcher() { // from class: X.1EIg
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void afterTextChanged(android.text.Editable r4) {
                    /*
                        r3 = this;
                        X.1EIf r0 = r3.a
                        com.bytedance.dux.button.DuxButton r2 = r0.g
                        if (r2 == 0) goto L28
                        java.lang.String r0 = java.lang.String.valueOf(r4)
                        boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
                        if (r0 == 0) goto L2b
                        java.lang.String r1 = java.lang.String.valueOf(r4)
                        X.1EIf r0 = r3.a
                        com.ss.android.ugc.aweme.profile.api.ProfileEditPromptApi$ProtectedNickname r0 = r0.k
                        if (r0 == 0) goto L29
                        java.lang.String r0 = r0.getContent()
                    L1e:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L2b
                        r0 = 1
                    L25:
                        r2.setEnabled(r0)
                    L28:
                        return
                    L29:
                        r0 = 0
                        goto L1e
                    L2b:
                        r0 = 0
                        goto L25
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2283191EIg.afterTextChanged(android.text.Editable):void");
                }
            });
        }
        DuxButton duxButton = this.g;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 914));
        }
        ProfileEditPromptApi.FreqCheckResult freqCheckResult3 = this.h;
        if (freqCheckResult3 != null && freqCheckResult3.getCode() == 1) {
            DuxLineInputView duxLineInputView5 = this.d;
            if (duxLineInputView5 != null) {
                int i = DuxLineInputView.N;
                duxLineInputView5.setMode(3, null);
            }
            DuxButton duxButton2 = this.g;
            if (duxButton2 != null) {
                duxButton2.setEnabled(false);
            }
            DuxCheckBox duxCheckBox2 = this.e;
            if (duxCheckBox2 != null) {
                duxCheckBox2.setClickable(false);
                return;
            }
            return;
        }
        DuxLineInputView duxLineInputView6 = this.d;
        if (duxLineInputView6 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(duxLineInputView6, new Runnable() { // from class: X.1EIe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText interEditText2;
                AhaUtil.Companion.getClass();
                DuxLineInputView duxLineInputView7 = this.a.d;
                if (duxLineInputView7 != null) {
                    interEditText2 = duxLineInputView7.getInterEditText();
                } else {
                    interEditText2 = null;
                }
                KeyboardUtils.openKeyboardImplicit(interEditText2);
            }
        }, 200L);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac9, viewGroup, false);
    }
}
