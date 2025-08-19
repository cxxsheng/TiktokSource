package X;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.platform.core.keyboard.LiveRechargeKeyBoardView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21164417lH implements InterfaceC838910Woo {
    public final C21183117oI LIZ;
    public final C21157217k7 LIZIZ;
    public EditText LIZJ;
    public RechargeScope LIZLLL;

    @Override // X.InterfaceC838910Woo
    public final void LIZ() {
        Object systemService;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            systemService = contextLJI.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(15L);
    }

    @Override // X.InterfaceC838910Woo
    public final void onDelete() {
        int selectionEnd;
        EditText editText = this.LIZJ;
        if (editText == null || (selectionEnd = editText.getSelectionEnd()) <= 0) {
            return;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        text.delete(selectionEnd - 1, selectionEnd);
    }

    @Override // X.InterfaceC838910Woo
    public final void onDone() {
        long j;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        InterfaceC21156717k2 interfaceC21156717k2;
        String string;
        EditText editText = this.LIZJ;
        if (editText != null) {
            C21165317lQ c21165317lQLIZ = null;
            if (TextUtils.isEmpty(editText.getText())) {
                ((LiveData) this.LIZ.c.getValue()).postValue(null);
                return;
            }
            Editable text = editText.getText();
            if (text != null && (string = text.toString()) != null) {
                j = (long) (Long.parseLong(string) * 100.0f);
            } else {
                j = 0;
            }
            C21157217k7 c21157217k7 = this.LIZIZ;
            if (c21157217k7 != null && (c21156417jz = c21157217k7.f) != null && (propertyOwner = c21156417jz.LJJIIJ) != null && (interfaceC21156717k2 = (InterfaceC21156717k2) propertyOwner.c) != null) {
                c21165317lQLIZ = C21160617kf.LIZ(interfaceC21156717k2, j, false, 6);
            }
            ((LiveData) this.LIZ.c.getValue()).postValue(c21165317lQLIZ);
        }
    }

    @Override // X.InterfaceC838910Woo
    public final void onInput(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EditText editText = this.LIZJ;
        if (editText != null) {
            int selectionEnd = editText.getSelectionEnd();
            Editable text2 = editText.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            text2.insert(selectionEnd, text);
        }
    }

    public C21164417lH(C21183117oI mViewModel, C21157217k7 c21157217k7) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        this.LIZ = mViewModel;
        this.LIZIZ = c21157217k7;
    }

    public final void LIZIZ(LiveRechargeKeyBoardView liveRechargeKeyBoardView, EditText editText) {
        Context context;
        Context context2;
        Object systemService;
        if (liveRechargeKeyBoardView != null) {
            liveRechargeKeyBoardView.setKeyboardListener(this);
        }
        this.LIZJ = editText;
        if (editText != null) {
            editText.requestFocus();
        }
        EditText editText2 = this.LIZJ;
        if (editText2 != null) {
            editText2.setLongClickable(false);
        }
        EditText editText3 = this.LIZJ;
        IBinder windowToken = null;
        if (editText3 != null) {
            context = editText3.getContext();
        } else {
            context = null;
        }
        Activity activity = C1295704vQ.LIZ(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getWindow().setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            method.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, editText3, new Object[]{Boolean.FALSE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.uti.liv530", "hilime", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        EditText editText4 = this.LIZJ;
        if (editText4 != null) {
            context2 = editText4.getContext();
        } else {
            context2 = null;
        }
        Activity activityLIZ = C1295704vQ.LIZ(context2);
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText editText5 = this.LIZJ;
            if (editText5 != null) {
                windowToken = editText5.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
        final long jLIZIZ = C21176617nF.LIZIZ((Iterable) ((LiveData) this.LIZ.b.getValue()).getValue());
        final EditText editText6 = this.LIZJ;
        if (editText6 != null) {
            editText6.addTextChangedListener(new TextWatcher() { // from class: X.0doO
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    long j;
                    String string;
                    int length = 0;
                    if (charSequence != null && StringsKt__StringsKt.startsWith$default(charSequence, (CharSequence) "0", false, 2, (Object) null)) {
                        editText6.setText(Editable.Factory.getInstance().newEditable(charSequence.subSequence(1, charSequence.length()).toString()));
                        return;
                    }
                    if (TextUtils.isEmpty(charSequence)) {
                        ((LiveData) this.LIZ.a.getValue()).postValue(0L);
                        return;
                    }
                    if (charSequence != null && (string = charSequence.toString()) != null) {
                        j = (long) (Long.parseLong(string) * 100.0f);
                        if (j != 0) {
                            long j2 = jLIZIZ;
                            if (j > j2) {
                                editText6.setText(Editable.Factory.getInstance().newEditable(String.valueOf((long) (jLIZIZ / 100.0f))));
                                EditText editText7 = editText6;
                                Editable text = editText7.getText();
                                if (text != null) {
                                    length = text.length();
                                }
                                editText7.setSelection(length);
                                j = j2;
                            }
                        }
                        ((LiveData) this.LIZ.a.getValue()).postValue(Long.valueOf(j));
                    }
                    j = 0;
                    editText6.setText(Editable.Factory.getInstance().newEditable(""));
                    ((LiveData) this.LIZ.a.getValue()).postValue(Long.valueOf(j));
                }
            });
        }
    }
}
