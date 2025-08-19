package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1435005cn extends C1435605ct {
    public static final /* synthetic */ int f = 0;
    public final View d;
    public final TextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1435005cn(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k7_);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k7__res_0x7f0a4bed);
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        this.a = selfFansGroup;
        this.b = i;
        View imFansGroupAssistantEntrance = this.d;
        Intrinsics.checkNotNullExpressionValue(imFansGroupAssistantEntrance, "imFansGroupAssistantEntrance");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imFansGroupAssistantEntrance, new ACListenerS40S0100000_2(this, 2777));
        this.e.setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113ba3));
    }
}
