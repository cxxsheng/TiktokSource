package X;

import Y.ACListenerS33S0200000_20;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WEN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WEN extends RecyclerView.ViewHolder {
    public final DmtStatusView a;
    public final TextView b;
    public final View c;
    public C858650XfY d;
    public final /* synthetic */ C1334210kiO e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WEN(C1334210kiO c1334210kiO, DmtStatusView holderView, TextView errorText, View view) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        this.e = c1334210kiO;
        this.a = holderView;
        this.b = errorText;
        this.c = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(errorText, new ACListenerS33S0200000_20(this, c1334210kiO, 92));
    }
}
