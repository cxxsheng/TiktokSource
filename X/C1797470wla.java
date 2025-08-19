package X;

import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.game.health.util.HealthUtil;
import com.ss.android.ugc.aweme.R;
import java.util.regex.Pattern;

/* renamed from: X.0wla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797470wla {
    public final VerifyInputDialog LIZ;
    public final EditText LIZIZ;
    public final EditText LIZJ;
    public final int LIZLLL;

    public final boolean LIZJ() {
        EditText editText = this.LIZIZ;
        if (editText != null && editText.hasFocus()) {
            return true;
        }
        EditText editText2 = this.LIZJ;
        if (editText2 != null && editText2.hasFocus()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        int i;
        if (Boolean.TRUE.equals(this.LIZJ.getTag(R.id.qt1)) || 5 == (i = this.LIZLLL) || 4 == i || 3 == i) {
            return false;
        }
        if (TextUtils.isEmpty(this.LIZJ.getText())) {
            VerifyInputDialog verifyInputDialog = this.LIZ;
            verifyInputDialog.showToast(verifyInputDialog.getString(R.string.__res_0x7f11589b));
            return true;
        }
        VerifyInputDialog verifyInputDialog2 = this.LIZ;
        verifyInputDialog2.showToast(verifyInputDialog2.getString(R.string.__res_0x7f11589c));
        return true;
    }

    public final boolean LIZIZ() {
        int i;
        if (Boolean.TRUE.equals(this.LIZIZ.getTag(R.id.qt1)) || 5 == (i = this.LIZLLL) || 4 == i || 3 == i) {
            return false;
        }
        if (TextUtils.isEmpty(this.LIZIZ.getText())) {
            VerifyInputDialog verifyInputDialog = this.LIZ;
            verifyInputDialog.showToast(verifyInputDialog.getString(R.string.__res_0x7f11589d));
            return true;
        }
        VerifyInputDialog verifyInputDialog2 = this.LIZ;
        verifyInputDialog2.showToast(verifyInputDialog2.getString(R.string.__res_0x7f11589e));
        return true;
    }

    public C1797470wla(VerifyInputDialog verifyInputDialog, View view, int i) {
        this.LIZLLL = 1;
        this.LIZ = verifyInputDialog;
        this.LIZLLL = i;
        final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\S{2,20}$");
        final Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(^\\d{15}$)|(^\\d{18}$)|(^\\d{17}(\\d|X|x)$)");
        final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_w);
        this.LIZIZ = editText;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m_b_res_0x7f0a5937);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, verifyInputDialog);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener(editText, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) { // from class: X.0wlZ
            public final EditText a;
            public final View b;

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                if (z && !TextUtils.isEmpty(this.a.getText())) {
                    this.b.setVisibility(0);
                    return;
                }
                this.b.setVisibility(4);
                if (z || TextUtils.isEmpty(this.a.getText())) {
                    return;
                }
                if (!this.c.LIZIZ.hasFocus() && !this.c.LIZJ.hasFocus()) {
                    return;
                }
                if (this.a.equals(this.c.LIZIZ)) {
                    this.c.LIZIZ();
                } else {
                    if (!this.a.equals(this.c.LIZJ)) {
                        return;
                    }
                    this.c.LIZ();
                }
            }

            {
                this.a = editText;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        });
        editText.addTextChangedListener(new TextWatcher(editText, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile) { // from class: X.0wlb
            public final EditText a;
            public final View b;
            public final Pattern c;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string = editable.toString();
                boolean zMatches = false;
                zMatches = false;
                if (this.a.hasFocus() && !TextUtils.isEmpty(string)) {
                    this.b.setVisibility(0);
                } else {
                    this.b.setVisibility(4);
                }
                if (string.length() > 1) {
                    try {
                        zMatches = this.c.matcher(string).matches();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.di.ver22.ver23", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                        Object[] objArr = new Object[2];
                        objArr[zMatches ? 1 : 0] = "OpenJDK 17 Exception";
                        objArr[1] = e;
                        BdpLogger.e("VerifyInputTextManager", objArr);
                    }
                }
                this.a.setTag(R.id.qt1, Boolean.valueOf(zMatches));
                this.d.LIZ.onValidStateChanged();
            }

            {
                this.a = editText;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.c = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
            }
        });
        HealthUtil.hideEditTextSelectView(editText);
        final EditText editText2 = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwy);
        this.LIZJ = editText2;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mo6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, verifyInputDialog);
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener(editText2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) { // from class: X.0wlZ
            public final EditText a;
            public final View b;

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                if (z && !TextUtils.isEmpty(this.a.getText())) {
                    this.b.setVisibility(0);
                    return;
                }
                this.b.setVisibility(4);
                if (z || TextUtils.isEmpty(this.a.getText())) {
                    return;
                }
                if (!this.c.LIZIZ.hasFocus() && !this.c.LIZJ.hasFocus()) {
                    return;
                }
                if (this.a.equals(this.c.LIZIZ)) {
                    this.c.LIZIZ();
                } else {
                    if (!this.a.equals(this.c.LIZJ)) {
                        return;
                    }
                    this.c.LIZ();
                }
            }

            {
                this.a = editText2;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
        });
        editText2.addTextChangedListener(new TextWatcher(editText2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2) { // from class: X.0wlb
            public final EditText a;
            public final View b;
            public final Pattern c;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string = editable.toString();
                boolean zMatches = false;
                zMatches = false;
                if (this.a.hasFocus() && !TextUtils.isEmpty(string)) {
                    this.b.setVisibility(0);
                } else {
                    this.b.setVisibility(4);
                }
                if (string.length() > 1) {
                    try {
                        zMatches = this.c.matcher(string).matches();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.di.ver22.ver23", "aftecha1", "java/lang/Exception", ProfileManager.VERSION);
                        Object[] objArr = new Object[2];
                        objArr[zMatches ? 1 : 0] = "OpenJDK 17 Exception";
                        objArr[1] = e;
                        BdpLogger.e("VerifyInputTextManager", objArr);
                    }
                }
                this.a.setTag(R.id.qt1, Boolean.valueOf(zMatches));
                this.d.LIZ.onValidStateChanged();
            }

            {
                this.a = editText2;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                this.c = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2;
            }
        });
        HealthUtil.hideEditTextSelectView(editText2);
        editText2.setFilters(new InputFilter[]{new InputFilter() { // from class: X.058y
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                String string;
                String string2;
                if (charSequence == null) {
                    string = "";
                } else {
                    string = charSequence.toString();
                }
                if (spanned == null) {
                    string2 = "";
                } else {
                    string2 = spanned.toString();
                }
                for (int i6 = 0; i6 < string.length(); i6++) {
                    char cCharAt = string.charAt(i6);
                    if (!Character.isDigit(cCharAt) && 'X' != cCharAt && 'x' != cCharAt) {
                        if (i4 == i5) {
                            return "";
                        }
                        return string2;
                    }
                }
                return null;
            }
        }, new InputFilter.LengthFilter(18)});
    }
}
