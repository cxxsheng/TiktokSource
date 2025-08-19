package X;

import Y.ACListenerS3S0301000_6;
import Y.ACListenerS6S1201000_6;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4F, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B4F extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final C08TT a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B4F(View itemView, C08TT c08tt) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08tt;
        if (C286110B3e.LIZIZ() && OrientationUtils.LJIIL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8__res_0x7f0a4559).setPadding(C1621630sBy.LIZJ(20.0f), 0, 0, 0);
        }
    }

    public final void h2(C288140BAz searchSugEntity, String requestId, int i, C0B4H listener) {
        Intrinsics.checkNotNullParameter(searchSugEntity, "searchSugEntity");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_content)).setText(searchSugEntity.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_content), new ACListenerS6S1201000_6(searchSugEntity, i, this, requestId, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j8__res_0x7f0a4559), new ACListenerS3S0301000_6(searchSugEntity, listener, i, this, 0));
        LiveAccessibilityHelper.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j8__res_0x7f0a4559), C1621630sBy.LJJIII(R.string.__res_0x7f118db0));
    }
}
