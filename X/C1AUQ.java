package X;

import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AUQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AUQ extends C1AUR<ComposeUserModel> {
    public final SmartImageView b;

    @Override // X.C1AUR
    public final void h2() {
        this.b.setAttached(false);
        this.b.setUserVisibleHint(false);
        this.b.stopAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AUQ(C04FB smartImageView) {
        super(smartImageView);
        Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
        this.b = smartImageView;
    }

    @Override // X.C1AUR
    public final void i2(int i) {
        this.b.setAttached(true);
        this.b.setUserVisibleHint(true);
        this.b.startAnimation();
    }
}
