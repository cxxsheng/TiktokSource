package X;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0kCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1314610kCm extends AmeBaseFragment {
    public EditText c;

    public abstract void AV(String str);

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/timelock/ui/fragment/AbsTimeLockFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsTimeLockFragment";
    }

    public int vV() {
        return R.string.__res_0x7f118b93;
    }

    public abstract void xV(boolean z);

    public final void uV() {
        if (C442330HGa.LJIIIZ() || C442330HGa.LJIIIIZZ()) {
            wV(this.c);
        }
    }

    public final void wV(View view) {
        if (getActivity() == null) {
            return;
        }
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public void zV(final View view) {
        view.setOnFocusChangeListener(new ViewOnFocusChangeListenerC1314630kCo(this, view, view.getOnFocusChangeListener()));
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0kCn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.requestFocus();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hh4);
        this.c = editText;
        zV(editText);
        this.c.addTextChangedListener(new TextWatcher() { // from class: X.0kCl
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (editable.length() == 4) {
                    String string = editable.toString();
                    this.a.getClass();
                    if (!TextUtils.isEmpty(string) && string.length() == 4) {
                        this.a.AV(string);
                    } else {
                        DmtToast.makeNeutralToast(this.a.getContext(), this.a.vV()).show();
                        this.a.xV(false);
                    }
                }
            }
        });
    }
}
