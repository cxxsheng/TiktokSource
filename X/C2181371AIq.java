package X;

import Y.ACListenerS42S0300000_46;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.category.view.RoundStateButton;
import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutLongPressPanelAB;
import com.bytedance.ies.ugc.aweme.hangout.feed.panel.ui.ActionPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181371AIq extends RecyclerView.ViewHolder {
    public final RoundStateButton a;
    public C2181391AIs b;
    public final /* synthetic */ ActionPanel c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181371AIq(ActionPanel actionPanel, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = actionPanel;
        RoundStateButton roundStateButton = (RoundStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s0);
        this.a = roundStateButton;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0300000_46(itemView, this, actionPanel, 0));
        if (((Boolean) HangoutLongPressPanelAB.LIZJ.getValue()).booleanValue()) {
            roundStateButton.setRadius(ViewUtilsKt.LIZ(6.0f));
        }
    }
}
