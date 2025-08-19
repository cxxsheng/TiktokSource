package X;

import android.app.Application;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAH {
    public static final void LIZ(InterfaceC568000M9j interfaceC568000M9j) throws Throwable {
        Pair<Integer, Integer> pairLIZJ;
        InputStream inputStreamOpenInputStream;
        BitmapFactory.Options options;
        if (C0M9E.LIZLLL(interfaceC568000M9j)) {
            int[] iArrLJIIZILJ = FileMetaInfoQueryManager.LJIIZILJ(3, interfaceC568000M9j.getUri().toString());
            interfaceC568000M9j.setWidth(iArrLJIIZILJ[0]);
            interfaceC568000M9j.setHeight(iArrLJIIZILJ[1]);
            return;
        }
        if (C568020M9l.LIZLLL()) {
            Application applicationLIZ = CukaieManifest.LIZ();
            Uri uri = interfaceC568000M9j.getUri();
            Intrinsics.checkNotNullParameter(applicationLIZ, "<this>");
            if (uri == null) {
                pairLIZJ = new Pair<>(0, 0);
            } else {
                InputStream inputStream = null;
                try {
                    try {
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        inputStreamOpenInputStream = applicationLIZ.getContentResolver().openInputStream(uri);
                    } catch (Throwable th) {
                        th = th;
                        inputStreamOpenInputStream = inputStream;
                    }
                } catch (Exception e) {
                    e = e;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpenInputStream, null, options);
                    pairLIZJ = new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                } catch (Exception e2) {
                    e = e2;
                    inputStream = inputStreamOpenInputStream;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bit13", "getBitmapSize", "java/lang/Exception", ProfileManager.VERSION);
                    pairLIZJ = new Pair<>(0, 0);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    int iIntValue = pairLIZJ.getFirst().intValue();
                    int iIntValue2 = pairLIZJ.getSecond().intValue();
                    interfaceC568000M9j.setWidth(iIntValue);
                    interfaceC568000M9j.setHeight(iIntValue2);
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    throw th;
                }
            }
        } else {
            pairLIZJ = C527300KfN.LIZJ(interfaceC568000M9j.getPath());
        }
        int iIntValue3 = pairLIZJ.getFirst().intValue();
        int iIntValue22 = pairLIZJ.getSecond().intValue();
        interfaceC568000M9j.setWidth(iIntValue3);
        interfaceC568000M9j.setHeight(iIntValue22);
    }
}
