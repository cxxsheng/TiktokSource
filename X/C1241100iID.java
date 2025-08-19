package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import java.util.LinkedList;

/* renamed from: X.0iID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241100iID {
    public final LinkedList<String> LIZ = new LinkedList<>();
    public long LIZIZ;
    public final C1235350i8w LIZJ;
    public final C1241060iI9 LIZLLL;

    public final void LIZ(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        if (this.LIZ.size() > 0 && z) {
            LIZIZ(this.LIZ);
            return;
        }
        if (this.LIZ.size() > this.LIZJ.LIZIZ().LIZ()) {
            LIZIZ(this.LIZ);
            return;
        }
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= this.LIZJ.LIZIZ().LIZIZ()) {
            if (this.LIZ.size() <= 0) {
                return;
            }
            HandlerC1235990i9y handlerC1235990i9y = SFWLogTrace.LJI;
            QmiHandler.removeMessages2(handlerC1235990i9y, 1);
            handlerC1235990i9y.sendEmptyMessageDelayed(1, Math.max(0L, this.LIZJ.LIZIZ().LIZIZ() - jCurrentTimeMillis));
            return;
        }
        LIZIZ(this.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1 A[Catch: all -> 0x0101, TryCatch #3 {all -> 0x0101, blocks: (B:35:0x00ab, B:37:0x00b1, B:38:0x00b6, B:41:0x00bd, B:47:0x00ec, B:55:0x00f9, B:56:0x00fc, B:34:0x00a1, B:43:0x00c1, B:46:0x00e2, B:44:0x00d8, B:32:0x0098), top: B:72:0x0098, outer: #9, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.LinkedList<java.lang.String> r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1241100iID.LIZIZ(java.util.LinkedList):void");
    }

    public C1241100iID(C1235350i8w c1235350i8w, C1241060iI9 c1241060iI9) {
        this.LIZJ = c1235350i8w;
        this.LIZLLL = c1241060iI9;
    }
}
