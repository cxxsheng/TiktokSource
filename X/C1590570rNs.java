package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0rNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590570rNs implements InterfaceC1589690rMS {
    public static final C1590570rNs LIZ = new C1590570rNs();
    public static C1590580rNt LIZIZ;

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            c1590580rNt.LJIILJJIL = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
        IRoom iRoom;
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null && (iRoom = c1590580rNt.LIZIZ) != null) {
            InteractivityMonitor.LIZIZ(InteractivityMonitor.Event.PublicScreenRenderError, iRoom, 1, String.valueOf(i), 16);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        boolean zAreEqual;
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            if (abstractC1587520rIx != null) {
                zAreEqual = Intrinsics.areEqual(abstractC1587520rIx.LJIIZILJ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                c1590580rNt.LJIIIZ++;
            } else {
                c1590580rNt.LJIIIIZZ++;
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        boolean zAreEqual;
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            if (abstractC1587520rIx != null) {
                zAreEqual = Intrinsics.areEqual(abstractC1587520rIx.LJIIZILJ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                c1590580rNt.LJIIIZ++;
            } else {
                c1590580rNt.LJIIIIZZ++;
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        boolean zAreEqual;
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            if (abstractC1587520rIx != null) {
                zAreEqual = Intrinsics.areEqual(abstractC1587520rIx.LJIIZILJ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                c1590580rNt.LJIIIZ++;
            } else {
                c1590580rNt.LJIIIIZZ++;
            }
        }
    }

    public final String LJIJJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        String messageMethod;
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 == 0) {
            return "";
        }
        if (C1577560r2t.LIZ(t2)) {
            return "WebcastGiftMessage";
        }
        T t3 = abstractC1587520rIx.LIZIZ;
        if (t3 == 0 || (messageMethod = t3.getMessageMethod()) == null) {
            return "UnknownMessageType";
        }
        return messageMethod;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            c1590580rNt.LJIIL += System.currentTimeMillis() - c1590580rNt.LJIILJJIL;
            c1590580rNt.LJIILIIL++;
            if (c1590580rNt.LJIIJJI == 0) {
                c1590580rNt.LJIIJJI = System.currentTimeMillis();
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            c1590580rNt.LJFF++;
            c1590580rNt.LJII++;
            C1590590rNu c1590590rNu = (C1590590rNu) ((LinkedHashMap) c1590580rNt.LJIJJ).get(LIZ.LJIJJ(abstractC1587520rIx));
            if (c1590590rNu != null) {
                c1590590rNu.LIZ(abstractC1587520rIx);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> message) {
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            c1590580rNt.LJ++;
            if (c1590580rNt.LJIIJ == 0) {
                c1590580rNt.LJIIJ = System.currentTimeMillis();
            }
            C1590590rNu c1590590rNu = (C1590590rNu) ((LinkedHashMap) c1590580rNt.LJIJJ).get(LIZ.LJIJJ(message));
            if (c1590590rNu != null) {
                Intrinsics.checkNotNullParameter(message, "message");
                T t2 = message.LIZIZ;
                if (t2 != 0 && t2.getReceiveTime() > 0) {
                    c1590590rNu.LIZIZ++;
                }
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) throws JSONException {
        C1590580rNt c1590580rNt = LIZIZ;
        if (c1590580rNt != null) {
            c1590580rNt.LJFF++;
            c1590580rNt.LJI++;
            if (abstractC1587520rIx != null) {
                C1590590rNu c1590590rNu = (C1590590rNu) ((LinkedHashMap) c1590580rNt.LJIJJ).get(LIZ.LJIJJ(abstractC1587520rIx));
                if (c1590590rNu != null) {
                    c1590590rNu.LIZ(abstractC1587520rIx);
                }
            } else {
                return;
            }
        } else if (abstractC1587520rIx == null) {
            return;
        }
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 != 0 && t2.isInsert() && t2.getHttpSendTime() > 0 && t2.getReceiveTime() >= t2.getHttpSendTime()) {
            C1578360r4B.LIZ(System.currentTimeMillis() - t2.getHttpSendTime(), t2.getReceiveTime() - t2.getHttpSendTime(), UGCMonitor.EVENT_COMMENT, "public_screen");
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget iWidget, String str) {
        C1578290r44.LIZIZ(iWidget, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0236  */
    @Override // X.InterfaceC1589690rMS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.livesdk.chatroom.viewmodule.IWidget r14, com.bytedance.android.livesdkapi.depend.model.live.IRoom r15, X.C1578230r3y r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1590570rNs.LJIILJJIL(com.bytedance.android.livesdk.chatroom.viewmodule.IWidget, com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.0r3y):void");
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        C1590580rNt c1590580rNt = new C1590580rNt();
        LIZIZ = c1590580rNt;
        c1590580rNt.LIZ = room.getId();
        c1590580rNt.LIZIZ = room;
        c1590580rNt.LIZJ = System.currentTimeMillis();
    }
}
