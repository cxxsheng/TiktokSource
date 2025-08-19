package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718240uhn extends AbstractC1718440ui7 {
    public final int LJIIJ;

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return C1718150uhe.LIZ(this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718240uhn(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 7;
    }

    @Override // X.AbstractC1718440ui7
    public final C1718500uiD LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABIMExperienceOptPart1.LJFF()) {
            return new C1718500uiD(ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 1));
        }
        return null;
    }
}
