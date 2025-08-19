package X;

import Y.ACListenerS41S0300000_44;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.c2.C2DislikePanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21540519Bo extends RecyclerView.ViewHolder {
    public final TextView a;
    public C21540719Bq b;
    public final /* synthetic */ C2DislikePanel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21540519Bo(C2DislikePanel c2DislikePanel, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c2DislikePanel;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS41S0300000_44(itemView, this, c2DislikePanel, 0));
    }
}
