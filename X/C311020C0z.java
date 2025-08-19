package X;

import android.view.View;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311020C0z extends C0C1L {
    public final boolean LJFF;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        int i;
        if (this.LJFF) {
            i = R.string.__res_0x7f119b1a;
        } else {
            i = R.string.__res_0x7f119bea;
        }
        String strLJJIII = C1621630sBy.LJJIII(i);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ.cameraOperation();
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (this.LJFF) {
            icon.setActualImageResource(R.drawable.__res_0x7f086fd9);
        } else {
            icon.setActualImageResource(R.drawable.__res_0x7f086fda);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C311020C0z(InterfaceC310990C0w action, boolean z) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJFF = z;
    }
}
