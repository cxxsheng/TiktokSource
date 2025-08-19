package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1060, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1060 extends C106T<AnchorCell, AnonymousClass1060>.a {
    public final RemoteRoundImageView a;
    public final DmtTextView b;
    public final DmtTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1060(C192328105z c192328105z, View itemView) {
        super(c192328105z, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7w);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ix_res_0x7f0ab971);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2iz_res_0x7f0ab973);
    }
}
