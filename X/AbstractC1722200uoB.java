package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1722200uoB implements InterfaceC1718620uiP {
    public final InputPanelParams LIZ;

    public boolean LIZ() {
        return false;
    }

    public void LIZIZ() {
    }

    public String LIZJ() {
        return null;
    }

    public abstract int LIZLLL();

    public abstract int LJ();

    public abstract int LJFF();

    public void LJI(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
    }

    public abstract boolean LJII(Context context, Fragment fragment);

    public AbstractC1722200uoB(InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }
}
