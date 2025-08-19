package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05EC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05EC extends ExViewStub {
    public DuxCheckBox a;
    public DuxTextView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1b4b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05EC(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.b8a);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.text_view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView, new ACListenerS40S0100000_2(this, 2912));
    }
}
