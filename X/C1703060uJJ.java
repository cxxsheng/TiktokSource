package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703060uJJ {
    public final C1703070uJK LIZ = new C1703070uJK();

    public final void LIZ(Context context, boolean z) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z4 = true;
        if (ImThreadConfigsSetting.LIZ()) {
            this.LIZ.LIZ = -2;
        } else {
            this.LIZ.LIZ = C1743720vMt.LIZ(0, context, true);
        }
        this.LIZ.LIZIZ = z;
        if (z && !ImThreadConfigsSetting.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZ.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z2).LJIIIIZZ);
        if (z && !ImThreadConfigsSetting.LIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZ.LIZLLL = z3;
        if (!z || ImThreadConfigsSetting.LIZ()) {
            z4 = false;
        }
        this.LIZ.LJ = ContextCompat.getDrawable(context, MessageCellStyleHelper.LIZ(z4).LIZ);
        this.LIZ.LJII = MessageCellStyleHelper.LIZ(z).LJIIIZ;
    }
}
