package X;

import android.content.Context;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507570pE0 extends AbstractC1507560pDz implements InterfaceC2229141C6j {
    public static final /* synthetic */ int LJI = 0;
    public C1506890pCu LJFF;

    public final boolean LJ() {
        int i;
        C1506890pCu c1506890pCu = this.LJFF;
        if (c1506890pCu == null || !c1506890pCu.LIZ.isConnected()) {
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

    @Override // X.InterfaceC1507040pD9
    public final String sendMessage(byte[] byteData) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        if (LJ()) {
            C1506890pCu c1506890pCu = this.LJFF;
            if (c1506890pCu != null) {
                c1506890pCu.LIZ(byteData, 2);
                return null;
            }
            return null;
        }
        return "the socket is disconnected";
    }

    @Override // X.InterfaceC1507040pD9
    public final String sendMessage(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJ()) {
            C1506890pCu c1506890pCu = this.LJFF;
            if (c1506890pCu != null) {
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = msg.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                c1506890pCu.LIZ(bytes, 1);
                return null;
            }
            return null;
        }
        return "the socket is disconnected";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1507570pE0(Context context, C970780bGD requestTask) {
        super(context, requestTask);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
    }

    @Override // X.InterfaceC2229141C6j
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
            InterfaceC1507590pE2 interfaceC1507590pE2 = this.LIZJ;
            if (interfaceC1507590pE2 != null) {
                interfaceC1507590pE2.onMessage(str);
                return;
            }
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        InterfaceC1507590pE2 interfaceC1507590pE22 = this.LIZJ;
        if (interfaceC1507590pE22 == null) {
            return;
        }
        interfaceC1507590pE22.onMessage(bArr);
    }

    @Override // X.InterfaceC2229141C6j
    public final void onConnStateChange(int i, String url, String reason) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    InterfaceC1507590pE2 interfaceC1507590pE2 = this.LIZJ;
                    if (interfaceC1507590pE2 != null) {
                        interfaceC1507590pE2.onConnected();
                    }
                    synchronized (this) {
                        this.LIZLLL = 1;
                    }
                    return;
                }
                return;
            }
            InterfaceC1507590pE2 interfaceC1507590pE22 = this.LIZJ;
            if (interfaceC1507590pE22 != null) {
                interfaceC1507590pE22.onClosed(true);
                return;
            }
            return;
        }
        if (reason != null && reason.length() != 0) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            InterfaceC1507590pE2 interfaceC1507590pE23 = this.LIZJ;
            if (interfaceC1507590pE23 != null) {
                interfaceC1507590pE23.onFailed(reason);
                return;
            }
            return;
        }
        InterfaceC1507590pE2 interfaceC1507590pE24 = this.LIZJ;
        if (interfaceC1507590pE24 != null) {
            interfaceC1507590pE24.onFailed("unknown error");
        }
    }
}
