package X;

import android.content.Context;
import android.net.Uri;
import com.hihonor.mcs.media.datacenter.livephoto.LivePhoto;
import com.hihonor.mcs.media.datacenter.livephoto.LivePhotoUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* renamed from: X.0wZC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1789790wZC implements InterfaceC682990Qju {
    public Context LIZ;

    @Override // X.InterfaceC682990Qju
    public boolean LIZIZ() {
        return LivePhotoUtils.isSupportLivePhotoPlay();
    }

    @Override // X.InterfaceC682990Qju
    public void setContext(Context context) {
        this.LIZ = context;
    }

    @Override // X.InterfaceC682990Qju
    public final boolean LIZLLL(String str) {
        return LivePhotoUtils.isLivePhoto(str);
    }

    @Override // X.InterfaceC682990Qju
    public final boolean LJ(Uri uri) {
        return LivePhotoUtils.isLivePhoto(this.LIZ, uri);
    }

    @Override // X.InterfaceC682990Qju
    public final int LIZ(C683000Qjv c683000Qjv, String str) {
        File file = new File(str);
        LivePhoto livePhoto = new LivePhoto();
        File file2 = new File(c683000Qjv.LIZ);
        File file3 = new File(c683000Qjv.LIZIZ);
        FileInputStream fileInputStream = new FileInputStream(file2);
        FileInputStream fileInputStream2 = new FileInputStream(file3);
        livePhoto.setPhoto(fileInputStream);
        livePhoto.setVideo(fileInputStream2);
        livePhoto.setStart(c683000Qjv.LIZJ / 1000);
        if (LivePhotoUtils.encode(file, livePhoto)) {
            return 0;
        }
        return -1;
    }

    @Override // X.InterfaceC682990Qju
    public final C683000Qjv decode(String str, String str2, String str3) throws FileNotFoundException {
        C683000Qjv c683000Qjv = new C683000Qjv();
        File file = new File(str2);
        File file2 = new File(str3);
        LivePhoto livePhotoDecode = LivePhotoUtils.decode(str);
        LivePhotoUtils.extractImage(str, file);
        LivePhotoUtils.extractVideo(str, file2);
        if (livePhotoDecode == null) {
            return null;
        }
        c683000Qjv.LIZ = str2;
        c683000Qjv.LIZIZ = str3;
        c683000Qjv.LIZJ = livePhotoDecode.getStart() * 1000;
        return c683000Qjv;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    @Override // X.InterfaceC682990Qju
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C683000Qjv LIZJ(android.net.Uri r9, android.net.Uri r10, android.net.Uri r11) {
        /*
            r8 = this;
            X.0Qjv r5 = new X.0Qjv
            r5.<init>()
            r7 = 0
            android.content.Context r0 = r8.LIZ     // Catch: java.io.IOException -> L2b
            com.hihonor.mcs.media.datacenter.livephoto.LivePhoto r6 = com.hihonor.mcs.media.datacenter.livephoto.LivePhotoUtils.decode(r0, r9)     // Catch: java.io.IOException -> L2b
            android.content.Context r2 = r8.LIZ     // Catch: java.io.IOException -> L29
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L29
            java.lang.String r0 = r10.getPath()     // Catch: java.io.IOException -> L29
            r1.<init>(r0)     // Catch: java.io.IOException -> L29
            com.hihonor.mcs.media.datacenter.livephoto.LivePhotoUtils.extractImage(r2, r9, r1)     // Catch: java.io.IOException -> L29
            android.content.Context r2 = r8.LIZ     // Catch: java.io.IOException -> L29
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L29
            java.lang.String r0 = r11.getPath()     // Catch: java.io.IOException -> L29
            r1.<init>(r0)     // Catch: java.io.IOException -> L29
            com.hihonor.mcs.media.datacenter.livephoto.LivePhotoUtils.extractVideo(r2, r9, r1)     // Catch: java.io.IOException -> L29
            goto L3b
        L29:
            r4 = move-exception
            goto L2d
        L2b:
            r4 = move-exception
            r6 = r7
        L2d:
            java.lang.String r3 = "java/io/IOException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.ve.liv219.VEHoLivephotoHelper"
            java.lang.String r0 = "dec"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3b:
            if (r6 != 0) goto L3e
            return r7
        L3e:
            java.lang.String r0 = r10.getPath()
            r5.LIZ = r0
            java.lang.String r0 = r11.getPath()
            r5.LIZIZ = r0
            long r2 = r6.getStart()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            r5.LIZJ = r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1789790wZC.LIZJ(android.net.Uri, android.net.Uri, android.net.Uri):X.0Qjv");
    }
}
