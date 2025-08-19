package X;

import X.AbstractC664820Pvh;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC663910PuE<T extends AbstractC664820Pvh> extends AbstractC663290PtE<T> {
    public InterfaceC663930PuG d;

    public abstract IVoiceLiveTheme LJIJI();

    public final InterfaceC663930PuG LJIJJ() {
        return this.d;
    }

    public final void LJIJJLI(InterfaceC663930PuG interfaceC663930PuG) {
        this.d = interfaceC663930PuG;
    }

    public final void LJIL(InterfaceC663930PuG interfaceC663930PuG) {
        this.d = interfaceC663930PuG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC663910PuE(MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        super(scene, interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
