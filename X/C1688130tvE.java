package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688130tvE implements InterfaceC1688340tvZ {
    @Override // X.InterfaceC1688340tvZ
    public final boolean LJFF() {
        return true;
    }

    @Override // X.InterfaceC1688340tvZ
    public final Float LJIIIZ() {
        Integer numLJIIIZ;
        C2335241GMl c2335241GMlLIZIZ = JXHomePageC2UIExp.LIZIZ();
        if (c2335241GMlLIZIZ != null && (numLJIIIZ = c2335241GMlLIZIZ.LJIIIZ()) != null) {
            return Float.valueOf(numLJIIIZ.intValue());
        }
        return null;
    }

    @Override // X.InterfaceC1688340tvZ
    public String LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return CardUIUtilsKt.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }
}
