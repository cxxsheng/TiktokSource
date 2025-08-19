package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.GlobalProxyLancet;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* renamed from: X.0IGV, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0IGV extends C0IGU {
    public final WeakReference<InterfaceC467770IFw> LIZ;
    public final /* synthetic */ C467800IFz LIZIZ;

    @Override // X.InterfaceC467770IFw
    public final void onCancel() {
        if (this.LIZ.get() != null) {
            this.LIZ.get().onCancel();
        }
    }

    @Override // X.InterfaceC467770IFw
    public final void LIZIZ(C467840IGd c467840IGd) {
        if (this.LIZ.get() != null) {
            this.LIZ.get().LIZIZ(c467840IGd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02f3  */
    @Override // X.InterfaceC467770IFw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onComplete(final java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IGV.onComplete(java.lang.Object):void");
    }

    public C0IGV(C467800IFz c467800IFz, InterfaceC467770IFw interfaceC467770IFw) {
        this.LIZIZ = c467800IFz;
        this.LIZ = new WeakReference<>(interfaceC467770IFw);
    }

    public static Drawable LIZ(String str, Context context) throws IOException {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
        try {
            InputStream inputStreamOpen = context.getApplicationContext().getAssets().open(str);
            if (inputStreamOpen == null) {
                return null;
            }
            if (str.endsWith(".9.png")) {
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen);
                } catch (OutOfMemoryError e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = null;
                }
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream == null) {
                    return null;
                }
                byte[] ninePatchChunk = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getNinePatchChunk();
                NinePatch.isNinePatchChunk(ninePatchChunk);
                return new NinePatchDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, ninePatchChunk, new Rect(), null);
            }
            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, str);
            inputStreamOpen.close();
            return drawableCreateFromStream;
        } catch (IOException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
