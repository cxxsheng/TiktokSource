package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uS1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708460uS1 extends C574150MXa<C1708440uRz> {
    public static final /* synthetic */ int j = 0;
    public AvatarImageView a;
    public DmtTextView b;
    public DmtTextView c;
    public EllipsizeLayout d;
    public DmtTextView e;
    public DmtTextView f;
    public LinearLayout g;
    public DmtTextView h;
    public ImageView i;

    @Override // X.C574150MXa
    public final void k2() {
        this.a = (AvatarImageView) h2(R.id.avatar_iv);
        h2(R.id.qpc);
        this.b = (DmtTextView) h2(R.id.k81);
        this.c = (DmtTextView) h2(R.id.k82);
        this.d = (EllipsizeLayout) h2(R.id.qsx);
        this.e = (DmtTextView) h2(R.id.k80);
        this.f = (DmtTextView) h2(R.id.k8z);
        this.g = (LinearLayout) h2(R.id.qpk);
        this.h = (DmtTextView) h2(R.id.k84);
        this.i = (ImageView) h2(R.id.dh3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1708460uS1(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
