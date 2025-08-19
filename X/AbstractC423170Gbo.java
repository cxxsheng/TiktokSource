package X;

import com.ss.android.ugc.aweme.tools.cutsamemv.model.MvDataChangeEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC423170Gbo {
    public boolean LIZIZ;
    public final ArrayList<InterfaceC423180Gbp> LIZ = new ArrayList<>();
    public boolean LIZJ = true;

    public abstract void LIZ();

    public final void LIZIZ(MvDataChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC423180Gbp> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIZILJ(event);
        }
    }
}
