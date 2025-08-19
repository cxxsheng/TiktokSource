package X;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728440Sb1 {
    public final int LIZ;
    public final int LIZIZ;
    public final InterfaceC728520Sb9 LIZJ;
    public final InterfaceC726900SWn LIZLLL;
    public final InterfaceC728580SbF LJ;

    public C728440Sb1() {
        this(0, 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728440Sb1)) {
            return false;
        }
        C728440Sb1 c728440Sb1 = (C728440Sb1) obj;
        return this.LIZ == c728440Sb1.LIZ && this.LIZIZ == c728440Sb1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c728440Sb1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c728440Sb1.LIZLLL) && Intrinsics.areEqual(this.LJ, c728440Sb1.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        InterfaceC728520Sb9 interfaceC728520Sb9 = this.LIZJ;
        int iHashCode = (i + (interfaceC728520Sb9 == null ? 0 : interfaceC728520Sb9.hashCode())) * 31;
        InterfaceC726900SWn interfaceC726900SWn = this.LIZLLL;
        int iHashCode2 = (iHashCode + (interfaceC726900SWn == null ? 0 : interfaceC726900SWn.hashCode())) * 31;
        InterfaceC728580SbF interfaceC728580SbF = this.LJ;
        return iHashCode2 + (interfaceC728580SbF != null ? interfaceC728580SbF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerConfig(defaultVideoWidth=");
        sb.append(this.LIZ);
        sb.append(", defaultVideoHeight=");
        sb.append(this.LIZIZ);
        sb.append(", stickerDeleteViewFactory=");
        sb.append(this.LIZJ);
        sb.append(", borderLineViewFactory=");
        sb.append(this.LIZLLL);
        sb.append(", fakeFeedViewFactory=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C728440Sb1(int i, int i2, int i3) {
        C728480Sb5 c728480Sb5;
        InterfaceC726900SWn interfaceC726900SWn;
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        if ((i3 & 4) != 0) {
            c728480Sb5 = new InterfaceC728520Sb9() { // from class: X.0Sb5
            };
        } else {
            c728480Sb5 = null;
        }
        if ((i3 & 8) != 0) {
            interfaceC726900SWn = new InterfaceC726900SWn() { // from class: X.0Sb0
                @Override // X.InterfaceC726900SWn
                public final C728420Saz LIZ(FragmentActivity context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C728420Saz c728420Saz = new C728420Saz(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728420Saz, layoutParams);
                    c728420Saz.setDeltaX(0.0f);
                    c728420Saz.setLayerType(1, null);
                    return c728420Saz;
                }
            };
        } else {
            interfaceC726900SWn = null;
        }
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c728480Sb5;
        this.LIZLLL = interfaceC726900SWn;
        this.LJ = null;
    }
}
