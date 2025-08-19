package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue.AudioQueueListenerDispatcher;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Grn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349801Grn {
    public static final PlayMode LJ;
    public static final InterfaceC2349871Gru LJFF;
    public final InterfaceC2349861Grt LIZ;
    public InterfaceC2349761Grj LIZIZ;
    public PlayMode LIZJ;
    public InterfaceC2349871Gru LIZLLL;

    static {
        PlayMode playMode = PlayMode.SEQUENCE;
        LJ = playMode;
        LJFF = C2349831Grq.LIZ(playMode);
    }

    public C2349801Grn(AudioQueueListenerDispatcher mListener) {
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        this.LIZJ = LJ;
        this.LIZLLL = LJFF;
    }

    public final void LIZ(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        String id;
        InterfaceC2349761Grj interfaceC2349761Grj = this.LIZIZ;
        if (interfaceC2349761Grj != null) {
            int i = -1;
            List<InterfaceC2200501AxZ> listLIZIZ = interfaceC2349761Grj.LIZIZ();
            if (listLIZIZ != null) {
                Iterator<InterfaceC2200501AxZ> it = listLIZIZ.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String id2 = it.next().getId();
                    if (interfaceC2200501AxZ != null) {
                        id = interfaceC2200501AxZ.getId();
                    } else {
                        id = null;
                    }
                    if (Intrinsics.areEqual(id2, id)) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
            }
            interfaceC2349761Grj.LIZ(i);
        }
        this.LIZ.LJI(interfaceC2200501AxZ);
    }
}
