package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.Closeable;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.BufferedSource;
import okio.Okio;

/* renamed from: X.1G2P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2P implements Closeable {
    public final TypedInput a;
    public final C1G2Q b;
    public final BufferedSource c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.c.close();
    }

    public final void LIZ() {
        try {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.str7.sse3", "rea", "java/lang/Exception", ProfileManager.VERSION);
                this.b.LIZ(e);
            }
            if (!this.c.isOpen()) {
                throw new IllegalStateException("closed");
            }
            while (!this.c.exhausted()) {
                String utf8Line = this.c.readUtf8Line();
                if (utf8Line != null) {
                    LIZIZ(utf8Line);
                }
            }
            this.b.onComplete();
        } finally {
            this.c.close();
        }
    }

    public final void LIZIZ(String str) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            C1G2Q c1g2q = this.b;
            String strSubstring = str.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            c1g2q.LIZIZ("data", strSubstring);
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "event:", false, 2, null)) {
            C1G2Q c1g2q2 = this.b;
            String strSubstring2 = str.substring(5);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            c1g2q2.LIZIZ("event", strSubstring2);
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "id:", false, 2, null)) {
            C1G2Q c1g2q3 = this.b;
            String strSubstring3 = str.substring(3);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            c1g2q3.LIZIZ("id", strSubstring3);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public C1G2P(TypedInput typedInput, C1G2Q subscriber) {
        Intrinsics.checkNotNullParameter(typedInput, "typedInput");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.a = typedInput;
        this.b = subscriber;
        InputStream inputStreamIn = typedInput.in();
        Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
        this.c = Okio.buffer(Okio.source(inputStreamIn));
    }
}
