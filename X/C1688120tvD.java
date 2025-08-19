package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688120tvD implements InterfaceC1688340tvZ {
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
        return CardUIUtilsKt.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC1688340tvZ
    public final void LIZLLL(Aweme aweme, TextView textView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ()) {
            if (textView != null) {
                textView.setLines(2);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setMaxLines(2);
        }
    }
}
