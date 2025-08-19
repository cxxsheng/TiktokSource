package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577590MeI extends AbstractViewOnClickListenerC1702500uIP<C0MUA> {
    public final DmtStatusView b;
    public final MutableLiveData<Integer> c;
    public final InterfaceC1642406Ol d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577590MeI(DmtStatusView statusView) {
        super(statusView);
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        this.b = statusView;
        MutableLiveData<Integer> mutableLiveData = (MutableLiveData) InjectionViewModelKt.LIZJ(this, "load_more_status");
        this.c = mutableLiveData;
        this.d = (InterfaceC1642406Ol) InjectionViewModelKt.LIZJ(this, "load_more_listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusView.getStatusView(2), new ACListenerS41S0100000_3(this, 346));
        if (mutableLiveData != null) {
            Context context = statusView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            mutableLiveData.observe((ComponentActivity) context, new AObjectS151S0100000_13(this, 69));
        }
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public final void bind(C0MUA item, int i, List payloads) {
        int iIntValue;
        InterfaceC1642406Ol interfaceC1642406Ol;
        Integer value;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DmtStatusView dmtStatusView = this.b;
        MutableLiveData<Integer> mutableLiveData = this.c;
        if (mutableLiveData != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = -1;
        }
        dmtStatusView.setStatus(iIntValue);
        if (this.b.isReset() && (interfaceC1642406Ol = this.d) != null) {
            interfaceC1642406Ol.loadMore();
        }
    }
}
