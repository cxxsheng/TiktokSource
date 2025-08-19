package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581110r8c implements InterfaceC1579640r6F {
    public static final C1587540rIz f;
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final C1586890rHw e;

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return this.b;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.a;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.c;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E689DCFB");
        c1587540rIzLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E689DCFB");
        f = c1587540rIzLIZ;
    }

    public C1581110r8c(C1579130r5Q message) {
        C1586890rHw c1586890rHw;
        Text displayText;
        Intrinsics.checkNotNullParameter(message, "message");
        this.a = message.getMessageId();
        this.b = message.b;
        this.c = message.isFromFirstRequest();
        message.getReceiveTime();
        this.d = !message.isFromFirstRequest();
        CommonMessageData commonMessageData = message.baseMessage;
        if (commonMessageData != null && (displayText = commonMessageData.getDisplayText()) != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(displayText, f);
        } else {
            c1586890rHw = new C1586890rHw();
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(""));
        }
        c1586890rHw.LIZIZ = f;
        this.e = c1586890rHw;
    }
}
