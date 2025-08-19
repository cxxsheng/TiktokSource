package X;

import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877700yqz {
    public CharSequence LIZ;
    public TextUtils.TruncateAt LIZIZ;
    public int LJ;
    public int LJFF;
    public int LJII;
    public boolean LJIIIIZZ;
    public Integer LJIIIZ;
    public Layout LJIIJ;
    public Integer LJIIJJI;
    public InterfaceC1872950yjK LJIIL;
    public Function2<? super String, ? super Throwable, Unit> LJIILIIL;
    public int LIZJ = UserPublishActiveness.INVALID_VALUE;
    public Layout.Alignment LIZLLL = Layout.Alignment.ALIGN_NORMAL;
    public TextPaint LJI = new TextPaint(1);

    public final void LIZIZ() {
        this.LJIIJ = null;
        this.LJIIIZ = null;
    }

    public final void LIZJ() {
        if (this.LJIIIIZZ) {
            TextPaint textPaint = new TextPaint(this.LJI);
            textPaint.set(this.LJI);
            this.LJI = textPaint;
            this.LJIIIIZZ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091 A[LOOP:0: B:30:0x0061->B:44:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.text.StaticLayout] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.text.BoringLayout] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.text.Layout] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.text.Layout LIZ() {
        /*
            r19 = this;
            r1 = r19
            android.text.Layout r0 = r1.LJIIJ
            if (r0 == 0) goto L7
            return r0
        L7:
            int r10 = r1.LJII
            if (r10 >= 0) goto Lc
            r10 = 0
        Lc:
            java.lang.CharSequence r0 = r1.LIZ
            r2 = 1
            if (r0 == 0) goto L1c
            int r0 = r0.length()
            if (r0 == 0) goto L1c
            r0 = 0
        L18:
            r14 = 0
            if (r0 == 0) goto L1e
            return r14
        L1c:
            r0 = 1
            goto L18
        L1e:
            java.lang.CharSequence r8 = r1.LIZ
            int r7 = r1.LIZJ
            java.lang.String r4 = "c.b.lo.tempo2.v.tex.TempoTextLayoutBuilder"
            java.lang.String r3 = "1"
            if (r7 != r2) goto L3c
            android.text.TextPaint r0 = r1.LJI     // Catch: java.lang.NullPointerException -> L2f
            android.text.BoringLayout$Metrics r14 = android.text.BoringLayout.isBoring(r8, r0)     // Catch: java.lang.NullPointerException -> L2f
            goto L3c
        L2f:
            r5 = move-exception
            java.lang.String r2 = "java/lang/NullPointerException"
            java.lang.String r0 = "isBoringLayout"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r0, r2, r3)
            java.lang.String r0 = "isBoringLayoutFail"
            r1.LIZLLL(r0, r5)
        L3c:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r0 = "bu"
            if (r14 == 0) goto L61
            android.text.TextPaint r9 = r1.LJI     // Catch: java.lang.Throwable -> L57
            android.text.Layout$Alignment r11 = r1.LIZLLL     // Catch: java.lang.Throwable -> L57
            r12 = 1065353216(0x3f800000, float:1.0)
            android.text.TextUtils$TruncateAt r5 = r1.LIZIZ     // Catch: java.lang.Throwable -> L57
            r13 = 0
            r15 = 0
            r17 = r10
            r16 = r5
            android.text.BoringLayout r2 = android.text.BoringLayout.make(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L55
            goto La9
        L55:
            r5 = move-exception
            goto L58
        L57:
            r5 = move-exception
        L58:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r0, r2, r3)
            java.lang.String r0 = "createBoringLayoutFail"
            r1.LIZLLL(r0, r5)
            goto La8
        L61:
            if (r8 != 0) goto L66
            java.lang.String r11 = ""
            goto L67
        L66:
            r11 = r8
        L67:
            if (r8 == 0) goto L6a
            goto L6c
        L6a:
            r12 = 0
            goto L70
        L6c:
            int r12 = r8.length()     // Catch: java.lang.IndexOutOfBoundsException -> L84 java.lang.Throwable -> L9f
        L70:
            android.text.TextPaint r13 = r1.LJI     // Catch: java.lang.IndexOutOfBoundsException -> L84 java.lang.Throwable -> L9f
            android.text.Layout$Alignment r6 = r1.LIZLLL     // Catch: java.lang.IndexOutOfBoundsException -> L84 java.lang.Throwable -> L9f
            android.text.TextUtils$TruncateAt r5 = r1.LIZIZ     // Catch: java.lang.IndexOutOfBoundsException -> L84 java.lang.Throwable -> L9f
            r9 = r10
            r14 = r10
            r15 = r6
            r16 = r5
            r17 = r10
            r18 = r7
            android.text.StaticLayout r2 = X.C20556015Ox.LIZ(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.IndexOutOfBoundsException -> L87 java.lang.Throwable -> L97
            goto La9
        L84:
            r6 = move-exception
            r9 = r10
            goto L88
        L87:
            r6 = move-exception
        L88:
            java.lang.String r5 = "java/lang/IndexOutOfBoundsException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r4, r0, r5, r3)
            boolean r5 = r8 instanceof java.lang.String
            if (r5 != 0) goto L99
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r10 = r9
            goto L61
        L97:
            r5 = move-exception
            goto La0
        L99:
            java.lang.String r0 = "makeStaticLayoutFailHappenedIOE"
            r1.LIZLLL(r0, r6)
            goto La8
        L9f:
            r5 = move-exception
        La0:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r0, r2, r3)
            java.lang.String r0 = "makeStaticLayoutFailHappenedThrowable"
            r1.LIZLLL(r0, r5)
        La8:
            r2 = 0
        La9:
            r0 = 1
            r1.LJIIIIZZ = r0
            r1.LJIIJ = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1877700yqz.LIZ():android.text.Layout");
    }

    public final void LIZLLL(String msg, Throwable exception) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Function2<? super String, ? super Throwable, Unit> function2 = this.LJIILIIL;
        if (function2 != null) {
            function2.invoke(msg, exception);
            return;
        }
        try {
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("msg", msg), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, exception.toString()));
            C1870220yev.LJ();
            C1869350ydW.LIZ.LIZ("tempo2_error_event", mapMapOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.tex.TempoTextLayoutBuilder", "postException$tempo2_core_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
