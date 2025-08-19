package X;

import Y.ACListenerS40S0100000_2;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582450rAm implements InterfaceC1582650rB6<C1582460rAn, InterfaceC1582520rAt> {
    public static final C1582440rAl LIZLLL = new InterfaceC1582520rAt() { // from class: X.0rAl
        @Override // X.InterfaceC1582520rAt
        public final void LIZLLL(boolean z) {
        }
    };
    public AbstractC1582200rAN LIZ;
    public C1582460rAn LIZIZ;
    public final C1582470rAo LIZJ = new InterfaceC1582520rAt() { // from class: X.0rAo
        @Override // X.InterfaceC1582520rAt
        public final void LIZLLL(boolean z) {
            C1582460rAn c1582460rAn = this.LIZ.LIZIZ;
            if (c1582460rAn != null) {
                c1582460rAn.LJII(z);
            }
        }
    };

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return InputSectionType.SEND_PORTRAIT;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        EditText editText;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        Editable text = null;
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4267, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        C1582460rAn c1582460rAn = new C1582460rAn(this, viewInflate, panelBridge);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582460rAn.a, R.id._2_e_res_0x7f0abdca);
        c1582460rAn.c = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(c1582460rAn.e, 747));
        }
        LiveAccessibilityHelper.LIZ(c1582460rAn.c, C1621630sBy.LJJIII(R.string.__res_0x7f118dc3));
        AbstractC1582200rAN abstractC1582200rAN = c1582460rAn.e.LIZ;
        if (abstractC1582200rAN != null && (editText = abstractC1582200rAN.LJIIIZ) != null) {
            text = editText.getText();
        }
        c1582460rAn.LJII(!TextUtils.isEmpty(text));
        this.LIZIZ = c1582460rAn;
        return viewInflate;
    }
}
