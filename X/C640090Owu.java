package X;

import android.opengl.GLES20;
import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;

/* renamed from: X.0Owu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640090Owu implements InterfaceC639840OwV, LiveCore.ILiveCoreVideoFrameAvailableListener {
    public static int k;
    public static int l;

    /* renamed from: m, reason: collision with root package name */
    public static int f1940m;
    public InterfaceC640100Owv b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public final String a = "InteractVideoClient";
    public final C640070Ows j = new C640070Ows();

    public final void LIZ() {
        this.i++;
        f1940m++;
        int iGlGetError = GLES20.glGetError();
        String strRelease = "";
        int i = 0;
        boolean z = false;
        while (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(", error code:");
            sb.append(iGlGetError);
            strRelease = StringBuilderCache.release(sb);
            if (iGlGetError == 1282) {
                this.g++;
                k++;
                z = true;
            } else if (iGlGetError == 1285) {
                this.h++;
                l++;
            }
            iGlGetError = GLES20.glGetError();
            i++;
            if (i >= 10) {
                break;
            }
        }
        if (!TextUtils.isEmpty(strRelease)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("rtc opengl error:");
            sb2.append(strRelease);
            AVLog.ioe("GLUtil", StringBuilderCache.release(sb2));
            if (!this.e) {
                this.e = true;
                String str = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("rtc opengl error:");
                sb3.append(strRelease);
                AVLog.logKibana(6, str, StringBuilderCache.release(sb3), null);
            } else if (z && !this.f) {
                this.f = true;
                String str2 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("rtc opengl error:");
                sb4.append(strRelease);
                AVLog.logKibana(6, str2, StringBuilderCache.release(sb4), null);
            }
        }
        if (this.i % 75 == 0) {
            if (this.g > 0 || this.h > 0) {
                AVLog.logKibana(6, this.a, String.format("RTC OPENGL errors:[current 5s(1285_occurs:%d, 1282_occurs:%d) ,total(1285_occurs:%d, 1282_occurs:%d), total_frames_number:%d]", Integer.valueOf(this.h), Integer.valueOf(this.g), Integer.valueOf(l), Integer.valueOf(k), Integer.valueOf(f1940m)), null);
                this.g = 0;
                this.h = 0;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
    public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... objArr) {
        long jCurrentTimeMillis;
        C640070Ows c640070Ows = this.j;
        if (c640070Ows != null) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        int length = objArr.length;
        InterfaceC640100Owv interfaceC640100Owv = this.b;
        if (interfaceC640100Owv != null && this.c) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - this.d > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                this.d = jCurrentTimeMillis2;
            }
            ((C640860Oy9) interfaceC640100Owv).LIZIZ(byteBuffer, i, i2, j / 1000000, false, objArr);
        }
        if (c640070Ows != null) {
            c640070Ows.LIZ(System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTextureFrameAvailable(javax.microedition.khronos.egl.EGLContext r26, int r27, boolean r28, int r29, int r30, long r31, float[] r33, java.lang.Object... r34) {
        /*
            r25 = this;
            r21 = r31
            r7 = r25
            X.0Ows r4 = r7.j
            if (r4 == 0) goto L40
            long r12 = java.lang.System.currentTimeMillis()
        Lc:
            r3 = r34
            int r1 = r3.length
            r0 = 1
            X.0Owv r2 = r7.b
            if (r2 == 0) goto L9b
            boolean r0 = r7.c
            if (r0 == 0) goto L9b
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = r7.d
            long r10 = r5 - r0
            r8 = 10000(0x2710, double:4.9407E-320)
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            r8 = r27
            if (r0 <= 0) goto L43
            java.lang.String r9 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Input interact video frame tex "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.avframework.utils.AVLog.ioi(r9, r0)
            r7.d = r5
            goto L43
        L40:
            r12 = 0
            goto Lc
        L43:
            android.opengl.EGLContext r15 = com.ss.avframework.opengl.GLThreadManager.getEGLContext()     // Catch: java.lang.Throwable -> L64
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r21 = r21 / r0
            r23 = 0
            r14 = r2
            X.0Oy9 r14 = (X.C640860Oy9) r14     // Catch: java.lang.Throwable -> L64
            r18 = r33
            r19 = r29
            r17 = r28
            r20 = r30
            r24 = r3
            r16 = r8
            r14.LIZ(r15, r16, r17, r18, r19, r20, r21, r23, r24)     // Catch: java.lang.Throwable -> L66
            r7.LIZ()     // Catch: java.lang.Throwable -> L66
            goto L9b
        L64:
            r6 = move-exception
            goto L67
        L66:
            r6 = move-exception
        L67:
            java.lang.String r5 = "c.b.a.liv6.InteractVideoClient"
            java.lang.String r3 = "onTextureFrameAvailable"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r3, r1, r0)
            java.lang.String r1 = r7.a
            java.lang.String r0 = "Rtc updateVideoFrame error"
            com.ss.avframework.utils.AVLog.ioe(r1, r0, r6)
            r7.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "VideoClient update frame exception("
            r1.append(r0)
            java.lang.String r0 = r6.getMessage()
            r1.append(r0)
            java.lang.String r0 = ")"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0Oy9 r2 = (X.C640860Oy9) r2
            X.0OyW r0 = r2.LJFF
            r0.LJJJJ = r1
        L9b:
            if (r4 == 0) goto La6
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r12
            double r0 = (double) r2
            r4.LIZ(r0)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C640090Owu.onTextureFrameAvailable(javax.microedition.khronos.egl.EGLContext, int, boolean, int, int, long, float[], java.lang.Object[]):void");
    }
}
