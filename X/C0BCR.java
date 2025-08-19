package X;

import Y.ACListenerS19S0200000_6;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.jedi.PullUpLoadMoreHelper;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCR, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCR extends RecyclerView.ViewHolder {
    public final TextView a;
    public PullUpLoadMoreHelper b;
    public final /* synthetic */ AbstractC342640DOp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BCR(AbstractC342640DOp abstractC342640DOp, LoadMoreStatusView loadMoreStatusView, TextView mErrorText) {
        super(loadMoreStatusView);
        Intrinsics.checkNotNullParameter(mErrorText, "mErrorText");
        this.c = abstractC342640DOp;
        Intrinsics.checkNotNull(loadMoreStatusView);
        this.a = mErrorText;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mErrorText, new ACListenerS19S0200000_6(abstractC342640DOp, this, 54));
    }
}
