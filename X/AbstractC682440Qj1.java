package X;

import android.view.View;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC682440Qj1 extends AbstractC682500Qj7 implements InterfaceC680210QfQ {
    public Function0<Boolean> a;
    public Function1<? super List<View>, Unit> b;

    public abstract RecordDockBarSlotItemStyle LJI();

    public boolean LJII() {
        return true;
    }

    public void LJIIIIZZ() {
    }

    public void LJIIJ(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
    }

    public abstract RecordDockBarSlotItemId LJIIJJI();

    public abstract boolean LJIIL();

    public void LJIIIZ(Function1<? super List<View>, Unit> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b = provider;
    }
}
