package X;

import Y.ACListenerS53S0100000_16;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814200xCZ extends AbstractC1814210xCa {
    public final View e;
    public final Function0<Unit> f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1814200xCZ(View view, Function0<Unit> function0) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = view;
        this.f = function0;
    }

    @Override // X.AbstractC1814210xCa
    public final void h2(C1811430x86 model, int i, int i2) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(model, "model");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrInviteViewHolder bind ");
        C1824700xTV c1824700xTV = model.LIZIZ;
        if (c1824700xTV != null) {
            strLIZJ = c1824700xTV.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(" position: ");
        sb.append(i);
        sb.append(" itemDecoration: ");
        sb.append(i2);
        C1822560xQ3.LIZLLL(xrRtcLogger, "XrParticipantListViewHolder", StringBuilderCache.release(sb), null, 4);
        this.b.setText(XQContext.INSTANCE.getContextSecurity().getText(R.string.__res_0x7f11b9f8));
        this.c.setBackgroundResource(R.drawable.__res_0x7f087583);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS53S0100000_16(this, 25));
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
    }
}
