package X;

import Y.ACListenerS42S0300000_46;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardLargeFontExp;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.dislike.C2ActionPanel;
import com.ss.android.ugc.aweme.c2page.impl.ui.RoundStateButton;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204901BBd {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public C1BBZ LIZJ;
    public final /* synthetic */ C2ActionPanel LIZLLL;

    public C2204901BBd(C2ActionPanel c2ActionPanel, ViewGroup parent, C1BBZ actionItem) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(actionItem, "actionItem");
        this.LIZLLL = c2ActionPanel;
        this.LIZ = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c2ActionPanel.getContext()), R.layout.__res_0x7f0d1109, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        RoundStateButton roundStateButton = (RoundStateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s0);
        C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2ActionPanel.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS42S0300000_46(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, c2ActionPanel, 2));
        this.LIZJ = actionItem;
        roundStateButton.setText(actionItem.LIZ());
        roundStateButton.setContentDescription(c2ActionPanel.getContext().getString(R.string.__res_0x7f110f36, actionItem.LIZ()));
        C2ViewHelper.LIZ.getClass();
        C2ViewHelper.LJI(roundStateButton, 2);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.GridLayout.LayoutParams");
        GridLayout.LayoutParams layoutParams2 = (GridLayout.LayoutParams) layoutParams;
        layoutParams2.width = 0;
        layoutParams2.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
        parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (C2CardLargeFontExp.LIZ()) {
            roundStateButton.setTextDpSize(C2CardLargeFontExp.LIZIZ(14.0f, 15.0f, 16.0f));
        }
    }
}
