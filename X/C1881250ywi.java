package X;

import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ywi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881250ywi {
    public static final /* synthetic */ int LIZIZ = 0;
    public final CopyOnWriteArrayList<InterfaceC1881260ywj> LIZ = new CopyOnWriteArrayList<>();

    public final void LIZ(InterfaceC1881260ywj eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        if (this.LIZ.contains(eventListener)) {
            return;
        }
        this.LIZ.add(eventListener);
    }

    public final void LIZIZ(InterfaceC1881260ywj eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        if (this.LIZ.contains(eventListener)) {
            this.LIZ.remove(eventListener);
        }
    }

    public final void onReceiveXPlayerEvent(PlayerEvent playerEvent) {
        Iterator<InterfaceC1881260ywj> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1881260ywj next = it.next();
            if (next != null) {
                next.onXPlayerEvent(playerEvent);
            }
        }
    }
}
