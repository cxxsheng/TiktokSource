package X;

import Y.ACListenerS42S0300000_46;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.dislike.ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.ui.RoundStateButton;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBT extends RecyclerView.ViewHolder {
    public final RoundStateButton a;
    public C1BBZ b;
    public final Lazy c;
    public final /* synthetic */ ActionPanel d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BBT(View itemView, ActionPanel actionPanel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = actionPanel;
        this.a = (RoundStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0300000_46(itemView, this, actionPanel, 1));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(actionPanel, 172));
    }
}
