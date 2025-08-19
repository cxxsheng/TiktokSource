package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688320tvX implements InterfaceC1688340tvZ {
    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        return C1688210tvM.LIZ();
    }

    @Override // X.InterfaceC1688340tvZ
    public final String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return aweme.getDesc();
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1688520tvr.LIZJ(aweme) && textView != null) {
            textView.setLines(2);
        }
    }
}
