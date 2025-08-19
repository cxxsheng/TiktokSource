package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ttreader.tttext.lite.TTTextDefinition;
import com.ttreader.tttext.lite.TTTextUtils;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/* renamed from: X.1BtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223271BtC {
    public final Canvas LIZ;
    public final C0IO7 LIZIZ;
    public final InterfaceC2223331BtI LIZJ;
    public final Paint LIZLLL = new Paint();
    public boolean LJ;
    public boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BtH, java.io.DataInputStream, java.io.FilterInputStream] */
    public final void LIZ(byte[] bArr) {
        final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ?? r1 = new DataInputStream(byteArrayInputStream) { // from class: X.1BtH
        };
        while (r1.available() > 0) {
            try {
                LIZIZ(TTTextDefinition.GetCanvasOp(r1.readInt()), r1);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.xe.mar4.tttext.JavaCanvasHelper", "drawBuffer", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
    }

    public final Paint LIZJ(C2223321BtH c2223321BtH) throws IOException {
        boolean z;
        int i = c2223321BtH.readInt();
        boolean z2 = true;
        if (i != 0) {
            if (i != 1) {
                this.LIZLLL.setStyle(Paint.Style.FILL_AND_STROKE);
            } else {
                this.LIZLLL.setStyle(Paint.Style.STROKE);
            }
        } else {
            this.LIZLLL.setStyle(Paint.Style.FILL);
        }
        this.LIZLLL.setAntiAlias(true);
        this.LIZLLL.setStrokeWidth(TTTextUtils.Dp2Px(c2223321BtH.readFloat()));
        this.LIZLLL.setColor(c2223321BtH.readInt());
        this.LIZLLL.setTextSize(TTTextUtils.Dp2Px(c2223321BtH.readFloat()));
        if (c2223321BtH.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LJ = z;
        if (c2223321BtH.readInt() == 0) {
            z2 = false;
        }
        this.LJFF = z2;
        c2223321BtH.readInt();
        return this.LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ttreader.tttext.lite.TTTextDefinition.CanvasOp r10, X.C2223321BtH r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2223271BtC.LIZIZ(com.ttreader.tttext.lite.TTTextDefinition$CanvasOp, X.1BtH):void");
    }

    public C2223271BtC(Canvas canvas, C0IO7 c0io7, InterfaceC2223331BtI interfaceC2223331BtI) {
        this.LIZ = canvas;
        this.LIZIZ = c0io7;
        this.LIZJ = interfaceC2223331BtI;
    }
}
