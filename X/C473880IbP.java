package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.texturerender.VideoSurface;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* renamed from: X.0IbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C473880IbP implements VideoSurface.SaveFrameCallback, Serializable {
    public final /* synthetic */ InterfaceC469190ILi a;

    public /* synthetic */ C473880IbP(InterfaceC469190ILi interfaceC469190ILi) {
        this.a = interfaceC469190ILi;
    }

    @Override // com.ss.texturerender.VideoSurface.SaveFrameCallback
    public final int onFrame(ByteBuffer byteBuffer, int i, int i2) {
        InterfaceC469190ILi interfaceC469190ILi = this.a;
        if (byteBuffer == null) {
            interfaceC469190ILi.LIZ(0, 0, null);
            return 0;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer);
        interfaceC469190ILi.LIZ(i, i2, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        return 0;
    }
}
