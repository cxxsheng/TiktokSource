package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataHandler$readTranDataOnce$2;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0lyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1382560lyN {
    public final Socket LIZ;
    public final C1383050lzA LIZIZ;
    public final C1383060lzB LIZJ;
    public boolean LIZLLL;
    public final Map<String, Long> LJ;

    public Object LIZ(C1382590lyQ c1382590lyQ, Continuation<? super Unit> continuation) {
        throw null;
    }

    public final Object LJ(SuspendLambda suspendLambda) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TransDataHandler$readTranDataOnce$2(this, null), suspendLambda);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    public final void LIZLLL(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.LJ).put(action, Long.valueOf(jCurrentTimeMillis));
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Time , Action : ");
        sb.append(action);
        sb.append(" , startTime : ");
        sb.append(jCurrentTimeMillis);
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
    }

    public final void LIZJ(String action) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((HashMap) this.LJ).get(action);
        if (l == null || (strValueOf = String.valueOf(jCurrentTimeMillis - l.longValue())) == null) {
            strValueOf = "error ... ";
        }
        ((HashMap) this.LJ).put(action, null);
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Time , Action : ");
        sb.append(action);
        sb.append(" , endTime : ");
        sb.append(jCurrentTimeMillis);
        sb.append(" , duration : ");
        sb.append(strValueOf);
        sb.append(" ms");
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String action, String msg) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action : ");
        sb.append(action);
        sb.append(" , Msg :  ");
        sb.append(msg);
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
    }

    public C1382560lyN(Socket socket, Cipher encryptCipher, Cipher decryptCipher) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(encryptCipher, "encryptCipher");
        Intrinsics.checkNotNullParameter(decryptCipher, "decryptCipher");
        this.LIZ = socket;
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        this.LIZIZ = new C1383050lzA(inputStream instanceof BufferedInputStream ? inputStream : new BufferedInputStream(inputStream, 8192), decryptCipher);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        this.LIZJ = new C1383060lzB(outputStream instanceof BufferedOutputStream ? outputStream : new BufferedOutputStream(outputStream, 8192), encryptCipher);
        this.LJ = new HashMap();
    }
}
