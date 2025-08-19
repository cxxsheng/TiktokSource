package X;

import com.bytedance.android.live.liveinteract.voicechat.emoji.icon.IconFilterFactory$Receiver;
import com.bytedance.android.live.liveinteract.voicechat.emoji.icon.IconFilterFactory$Scene;
import com.bytedance.android.live.liveinteract.voicechat.emoji.icon.IconFilterFactory$Sender;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310810C0e {
    public static C310960C0t LIZ(IconFilterFactory$Sender senderType, IconFilterFactory$Receiver receiverType, IconFilterFactory$Scene sceneType, C311000C0x functionFilter) {
        InterfaceC311280C1z c0c13;
        InterfaceC311280C1z c0c1x;
        InterfaceC311280C1z c0c1v;
        Intrinsics.checkNotNullParameter(senderType, "senderType");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(functionFilter, "functionFilter");
        int i = C310830C0g.LIZ[senderType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                c0c13 = new C311120C1j();
            } else {
                c0c13 = new C0C12();
            }
        } else {
            c0c13 = new C0C13();
        }
        int i2 = C310830C0g.LIZIZ[sceneType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    c0c1x = new C311050C1c();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c0c1x = new C0C1X();
            }
        } else {
            c0c1x = new C0C11() { // from class: X.0C1i
                @Override // X.C0C11, X.InterfaceC311280C1z
                public final boolean LIZ(C0C1L item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return super.LIZ(item);
                }
            };
        }
        int i3 = C310830C0g.LIZJ[receiverType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5) {
                            c0c1v = new C311040C1b();
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c0c1v = new C0C1W();
                    }
                } else {
                    c0c1v = new C311030C1a();
                }
            } else {
                c0c1v = new C311090C1g();
            }
        } else {
            c0c1v = new C0C1V();
        }
        return new C310960C0t(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC311280C1z[]{c0c13, c0c1x, c0c1v, functionFilter}));
    }
}
