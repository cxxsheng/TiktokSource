package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1062, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1062 extends C106T<AnchorCell, AnonymousClass1062>.a {
    public final RemoteRoundImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1062(AnonymousClass1061 anonymousClass1061, View itemView) {
        super(anonymousClass1061, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kzt);
    }
}
