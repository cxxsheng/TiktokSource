package X;

import android.content.Context;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pE1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507580pE1 extends AbstractC1507550pDy implements InterfaceC2229151C6k {
    public static final /* synthetic */ int LJI = 0;
    public C1506810pCm LJFF;

    public final boolean LJ() {
        int i;
        C1506810pCm c1506810pCm = this.LJFF;
        if (c1506810pCm == null || !c1506810pCm.LIZ.isConnected()) {
            return false;
        }
        synchronized (this) {
            i = this.LIZLLL;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC518480KEx
    public final String sendMessage(byte[] byteData) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        if (LJ()) {
            C1506810pCm c1506810pCm = this.LJFF;
            if (c1506810pCm != null) {
                c1506810pCm.LIZ(byteData, 2);
                return null;
            }
            return null;
        }
        return "the socket is disconnected";
    }

    @Override // X.InterfaceC518480KEx
    public final String sendMessage(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJ()) {
            C1506810pCm c1506810pCm = this.LJFF;
            if (c1506810pCm != null) {
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = msg.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                c1506810pCm.LIZ(bytes, 1);
                return null;
            }
            return null;
        }
        return "the socket is disconnected";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1507580pE1(Context context, C970770bGC requestTask) {
        super(context, requestTask);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
    }

    @Override // X.InterfaceC2229151C6k
    public final void onMessage(byte[] bArr, int i) {
        String str;
        if (1 == i) {
            if (bArr != null) {
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                str = new String(bArr, UTF_8);
            } else {
                str = "";
            }
            InterfaceC1507600pE3 interfaceC1507600pE3 = this.LIZJ;
            if (interfaceC1507600pE3 != null) {
                interfaceC1507600pE3.onMessage(str);
                return;
            }
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        InterfaceC1507600pE3 interfaceC1507600pE32 = this.LIZJ;
        if (interfaceC1507600pE32 == null) {
            return;
        }
        interfaceC1507600pE32.onMessage(bArr);
    }

    @Override // X.InterfaceC2229151C6k
    public final void onConnStateChange(int i, String url, String reason) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    InterfaceC1507600pE3 interfaceC1507600pE3 = this.LIZJ;
                    if (interfaceC1507600pE3 != null) {
                        interfaceC1507600pE3.onConnected();
                    }
                    synchronized (this) {
                        this.LIZLLL = 1;
                    }
                    return;
                }
                return;
            }
            InterfaceC1507600pE3 interfaceC1507600pE32 = this.LIZJ;
            if (interfaceC1507600pE32 != null) {
                interfaceC1507600pE32.onClosed(true);
                return;
            }
            return;
        }
        if (reason != null && reason.length() != 0) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            InterfaceC1507600pE3 interfaceC1507600pE33 = this.LIZJ;
            if (interfaceC1507600pE33 != null) {
                interfaceC1507600pE33.onFailed(reason);
                return;
            }
            return;
        }
        InterfaceC1507600pE3 interfaceC1507600pE34 = this.LIZJ;
        if (interfaceC1507600pE34 != null) {
            interfaceC1507600pE34.onFailed("unknown error");
        }
    }
}
