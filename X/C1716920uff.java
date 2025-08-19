package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716920uff extends ExViewStub implements InterfaceC1716930ufg {
    public DmtTextView a;
    public int b;
    public Function0<Unit> c;

    @Override // X.InterfaceC1716930ufg
    public final View getDividerLine() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final ExternalRefInfo getExternalRef() {
        return null;
    }

    @Override // X.InterfaceC1716930ufg
    public final Message getRefMsg() {
        return null;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1b2f;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgAwemeStatusChange(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgCracking(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgDeleted(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgEdited(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgHidden(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean onMsgReCalled(Message message) {
        return false;
    }

    @Override // X.InterfaceC1716930ufg
    public final void updateByCurMsg() {
    }

    @Override // X.InterfaceC1716930ufg
    public final View getContainerView() {
        return getParentView();
    }

    @Override // X.InterfaceC1716930ufg
    public final void hideNow() {
        setVisibility(8);
    }

    @Override // X.InterfaceC1716930ufg
    public final void showNow() {
        setVisibility(0);
    }

    @Override // X.InterfaceC1716930ufg
    public final boolean hasContent() {
        DmtTextView dmtTextView;
        CharSequence text;
        if (getVisibility() != 0 || (dmtTextView = this.a) == null || (text = dmtTextView.getText()) == null || text.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1716930ufg
    public final void panelClear() {
        setVisibility(8);
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null) {
            dmtTextView.setText("");
        }
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716920uff(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.b = -1;
    }

    @Override // X.InterfaceC1716930ufg
    public final void onActivateStatusChange(boolean z) {
        if (getVisibility() == 8) {
            return;
        }
        C1865790yXm.LJIILJJIL();
    }

    @Override // X.InterfaceC1716930ufg
    public final void bindView(Object value) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(value, "value");
        if ((value instanceof String) && (dmtTextView = this.a) != null) {
            dmtTextView.setText((CharSequence) value);
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_hint);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2487));
        }
    }
}
