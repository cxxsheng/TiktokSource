package X;

import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.105y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192327105y extends C106T<AnchorCell, C192327105y>.c {
    public final SmartImageView e;
    public final DmtTextView f;
    public final Button g;
    public final /* synthetic */ C192326105x h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192327105y(C192326105x c192326105x, View itemView) {
        super(c192326105x, itemView, c192326105x.d);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = c192326105x;
        this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kwy);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1j2_res_0x7f0ab352);
        this.g = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ceo);
    }
}
