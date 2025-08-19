package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770210w3c {
    public static volatile C1770210w3c LIZJ;
    public volatile boolean LIZ;
    public final C1770230w3e LIZIZ;

    public C1770210w3c() {
        try {
            this.LIZIZ = new C1770230w3e();
        } catch (Throwable th) {
            Logger.throwException(th);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0w3i] */
    public final void LIZ(int i, final int i2, final int i3) {
        final C1770230w3e c1770230w3e = this.LIZIZ;
        if (c1770230w3e != null) {
            int iMax = Math.max(1, 0);
            Uri uri = c1770230w3e.LIZIZ;
            if (uri != null && !StringUtils.isEmpty(uri.getPath()) && iMax >= 1) {
                try {
                    String path = uri.getPath();
                    if (c1770230w3e.LIZJ != null) {
                        final ?? r1 = new InterfaceC1770350w3q(i2, i3) { // from class: X.0w3i
                            @Override // X.InterfaceC1770350w3q
                            public final void LIZ(Bitmap bitmap) {
                                InterfaceC1770370w3s interfaceC1770370w3s = this.LIZ.LIZ;
                                if (interfaceC1770370w3s != null) {
                                    C1770300w3l c1770300w3l = (C1770300w3l) interfaceC1770370w3s;
                                    C1770230w3e c1770230w3e2 = c1770300w3l.LIZ.LIZIZ;
                                    if (c1770230w3e2 != null) {
                                        c1770230w3e2.LIZ = null;
                                    }
                                    if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0) {
                                        if (c1770300w3l.LIZJ == null) {
                                            InterfaceC2150508Nw interfaceC2150508Nw = c1770300w3l.LIZIZ;
                                            if (interfaceC2150508Nw != null) {
                                                C0LX4.LIZ(interfaceC2150508Nw, 2);
                                            }
                                            if (!bitmap.isRecycled()) {
                                                bitmap.recycle();
                                                return;
                                            }
                                            return;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("main_cover_pick");
                                        sb.append(System.currentTimeMillis());
                                        String strRelease = StringBuilderCache.release(sb);
                                        if (C707802in.LIZ(bitmap, c1770300w3l.LJ.LIZ, strRelease)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("main_cover_pick_");
                                            long jCurrentTimeMillis = c1770300w3l.LIZLLL;
                                            if (jCurrentTimeMillis <= 0) {
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                            }
                                            sb2.append(jCurrentTimeMillis);
                                            sb2.append(".jpeg");
                                            String strRelease2 = StringBuilderCache.release(sb2);
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(c1770300w3l.LJ.LIZ);
                                            sb3.append(strRelease2);
                                            C437190GyQ.LIZ(StringBuilderCache.release(sb3));
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(c1770300w3l.LJ.LIZ);
                                            sb4.append(strRelease);
                                            String strRelease3 = StringBuilderCache.release(sb4);
                                            if (FileUtils.copyFile(strRelease3, c1770300w3l.LJ.LIZ, strRelease2)) {
                                                C437190GyQ.LIZ(strRelease3);
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append(c1770300w3l.LJ.LIZ);
                                                sb5.append(strRelease2);
                                                strRelease3 = StringBuilderCache.release(sb5);
                                            }
                                            c1770300w3l.LIZJ.i = Uri.fromFile(new File(strRelease3));
                                            InterfaceC2150508Nw interfaceC2150508Nw2 = c1770300w3l.LIZIZ;
                                            if (interfaceC2150508Nw2 != null) {
                                                C0LX4.LIZ(interfaceC2150508Nw2, 1);
                                            }
                                        } else {
                                            InterfaceC2150508Nw interfaceC2150508Nw3 = c1770300w3l.LIZIZ;
                                            if (interfaceC2150508Nw3 != null) {
                                                C0LX4.LIZ(interfaceC2150508Nw3, 2);
                                            }
                                        }
                                        if (bitmap.isRecycled()) {
                                            return;
                                        }
                                        bitmap.recycle();
                                        return;
                                    }
                                    InterfaceC2150508Nw interfaceC2150508Nw4 = c1770300w3l.LIZIZ;
                                    if (interfaceC2150508Nw4 == null) {
                                        return;
                                    }
                                    C0LX4.LIZ(interfaceC2150508Nw4, 2);
                                }
                            }
                        };
                        if (path != null && path != "") {
                            int[] iArr = {Math.max(i, 0)};
                            Intrinsics.checkNotNull(path);
                            VEUtils.getVideoFrames(path, iArr, i2, i3, false, new InterfaceC1760420vnp() { // from class: X.0w3h
                                @Override // X.InterfaceC1760420vnp
                                public final boolean processFrame(ByteBuffer byteBuffer, int i4, int i5, int i6) {
                                    if (byteBuffer == null) {
                                        r1.LIZ(null);
                                        return true;
                                    }
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                                    r1.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                    return true;
                                }
                            });
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }
}
