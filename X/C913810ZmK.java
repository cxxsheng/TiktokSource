package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.core.utils.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913810ZmK extends C913560Zlv implements InterfaceC913700Zm9 {
    public final InterfaceC913840ZmN f;

    public C913810ZmK(InterfaceC913840ZmN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJII(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIIIIZZ(int i, Bitmap bitmap, C913570Zlw result) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        C913820ZmL c913820ZmL = (C913820ZmL) this.f;
        c913820ZmL.getClass();
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        int i2 = c913820ZmL.LIZLLL + 1;
        c913820ZmL.LIZLLL = i2;
        ((HashMap) c913820ZmL.LJFF).put(Integer.valueOf(i2), Long.valueOf(result.LIZJ.LIZJ));
        if (!TextUtils.equals(result.LIZ.optString("detect_results"), "[]")) {
            c913820ZmL.LJ++;
        }
        c913820ZmL.LIZLLL();
        if (((ArrayDeque) c913820ZmL.LIZJ).isEmpty()) {
            FileUtils.writeFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ()), "qrCodeScan_flag").getAbsolutePath(), "done");
        }
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i, Bitmap bitmap, C913570Zlw result, DetectTaskException error) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(error, "error");
        this.f.getClass();
    }
}
