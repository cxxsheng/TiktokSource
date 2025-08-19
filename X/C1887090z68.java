package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bmf_mods_api.VideoSuperResolutionAPI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fresco.sr.SRTaskTooManyException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0z68, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887090z68 implements InterfaceC1887120z6B {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static VideoSuperResolutionAPI LIZJ;
    public static C1FEM LIZLLL;
    public static int LJI;
    public static int LJII;
    public static int LJIIIIZZ;
    public static String LJIIJJI;
    public static int LJIILJJIL;
    public static int LJIILL;
    public static int LJIILLIIL;
    public static final ReadWriteLock LJ = new ReentrantReadWriteLock();
    public static final byte[] LJFF = new byte[0];
    public static int LJIIIZ = 1440;
    public static int LJIIJ = 1440;
    public static boolean LJIIL = false;
    public static int LJIILIIL = 4;

    public static Object LIZ(int i) {
        String str;
        if (i == 0) {
            str = "com.bytedance.bmf_mods.";
        } else {
            str = "com.bytedance.bmf_mods_lite.";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("VideoSuperResolution");
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb));
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        }
        return null;
    }

    public static String LIZIZ(int i) {
        String str;
        String str2;
        String strRelease;
        int iInit;
        String strRelease2;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) LJ;
        reentrantReadWriteLock.readLock().lock();
        if (i == 0 && LIZ) {
            reentrantReadWriteLock.readLock().unlock();
            return "success";
        }
        boolean z = true;
        if (i == 1 && LIZIZ) {
            reentrantReadWriteLock.readLock().unlock();
            return "success";
        }
        reentrantReadWriteLock.readLock().unlock();
        reentrantReadWriteLock.writeLock().lock();
        String str3 = "SuperResolutionLiteApi";
        String str4 = "VideoSuperResolutionAPI";
        try {
            if (i == 0) {
                LIZJ = (VideoSuperResolutionAPI) LIZ(i);
            } else {
                LIZLLL = (C1FEM) LIZ(i);
            }
            strRelease = "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fre.sr.BMFSR", "in", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            if (i != 0) {
                str = "SuperResolutionLiteApi";
            } else {
                str = "VideoSuperResolutionAPI";
            }
            sb.append(str);
            sb.append(" class not found, ");
            sb.append(e.getMessage());
            FLog.i("BMFSR", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            if (i != 0) {
                str2 = "SuperResolutionLiteApi";
            } else {
                str2 = "VideoSuperResolutionAPI";
            }
            sb2.append(str2);
            sb2.append(" class not found, ");
            sb2.append(e.getMessage());
            strRelease = StringBuilderCache.release(sb2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (i == 0) {
            if (LIZJ == null) {
                FLog.i("BMFSR", "VideoSuperResolutionAPI is null after initialization");
                String str5 = strRelease + "VideoSuperResolutionAPI is null after initialization";
                ((ReentrantReadWriteLock) LJ).writeLock().unlock();
                return str5;
            }
        } else if (LIZLLL == null) {
            FLog.i("BMFSR", "SuperResolutionLiteApi is null after initialization");
            String str6 = strRelease + "SuperResolutionLiteApi is null after initialization";
            ((ReentrantReadWriteLock) LJ).writeLock().unlock();
            return str6;
        }
        if (i == 0) {
            iInit = LIZJ.Init(LJI, LJIIIIZZ, LJII, 6, "", "", LJIIJJI, LJIIIZ, LJIIJ, 1);
            if (iInit != 0) {
                z = false;
            }
            LIZ = z;
        } else {
            iInit = LIZLLL.Init(4, LJIIIIZZ, LJII, 6, "", "", LJIIJJI, LJIIIZ, LJIIJ, 1);
            if (iInit != 0) {
                z = false;
            }
            LIZIZ = z;
        }
        if (iInit == 0) {
            if (i != 0) {
                str4 = "SuperResolutionLiteApi initialization success";
            }
            FLog.i("BMFSR", str4);
        } else {
            if (i == 0) {
                strRelease2 = "VideoSuperResolutionAPI";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SuperResolutionLiteApi initialization error, res = ");
                sb3.append(iInit);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            FLog.e("BMFSR", strRelease2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            if (i == 0) {
                str3 = "VideoSuperResolutionAPI";
            }
            sb4.append(str3);
            sb4.append(" initialization error, res = ");
            sb4.append(iInit);
            strRelease = StringBuilderCache.release(sb4);
        }
        ((ReentrantReadWriteLock) LJ).writeLock().unlock();
        if (i == 0) {
            if (LIZ) {
                return "success";
            }
        } else if (LIZIZ) {
            return "success";
        }
        return strRelease;
    }

    public C1887090z68(int i, int i2) {
        LJI = i;
        LJIIIIZZ = i2;
        LJII = 32768;
    }

    public C1887090z68(int i, int i2, int i3, int i4) {
        LJI = i;
        LJIIIIZZ = i2;
        LJII = 32768;
        LJIIIZ = i3;
        LJIIJ = i4;
    }

    public final CloseableReference<Bitmap> LIZLLL(int i, Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory, int i2) throws Exception {
        boolean z;
        int byteCount;
        C1FEM c1fem = LIZLLL;
        if (c1fem == null || i2 == -1) {
            return null;
        }
        if (LJIIL && c1fem.GetQueuingTaskNum() > LJIILIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Do not do SRProcess because the current number of sr tasks:");
            sb.append(LIZJ.GetQueuingTaskNum());
            sb.append(", mQueuingTaskNum:");
            sb.append(LJIILIIL);
            throw new SRTaskTooManyException(-200000, StringBuilderCache.release(sb));
        }
        C1887110z6A c1887110z6A = new C1887110z6A(i2);
        if ((i & 2) > 0) {
            if (LJIILLIIL == 0) {
                Bitmap bitmapProcessMultiScaleBitmap = LIZLLL.ProcessMultiScaleBitmap(bitmap, i, c1887110z6A, null);
                if (bitmapProcessMultiScaleBitmap != null) {
                    return CloseableReference.of(bitmapProcessMultiScaleBitmap, C1887100z69.LIZIZ());
                }
                throw new Exception("ProcessMultiScaleBitmap2 result is null!");
            }
            C1887100z69 c1887100z69LIZIZ = C1887100z69.LIZIZ();
            synchronized (c1887100z69LIZIZ) {
                z = false;
                if (bitmap == null) {
                    byteCount = 0;
                } else {
                    try {
                        byteCount = bitmap.getAllocationByteCount();
                    } catch (NullPointerException unused) {
                        byteCount = bitmap.getByteCount();
                    }
                }
                if (byteCount < c1887100z69LIZIZ.a - c1887100z69LIZIZ.b) {
                    z = true;
                }
            }
            if (z) {
                Bitmap bitmapProcessMultiScaleBitmap2 = LIZLLL.ProcessMultiScaleBitmap(bitmap, i, c1887110z6A, null);
                if (bitmapProcessMultiScaleBitmap2 != null) {
                    CloseableReference<Bitmap> closeableReferenceOf = CloseableReference.of(bitmapProcessMultiScaleBitmap2, C1887100z69.LIZIZ());
                    C1887100z69.LIZIZ().LIZ(bitmapProcessMultiScaleBitmap2);
                    return closeableReferenceOf;
                }
                throw new Exception("ProcessMultiScaleBitmap2 result is null!");
            }
            throw new Exception("ProcessMultiScaleBitmap2 HW Bitmap Pool is full");
        }
        Bitmap bitmapProcessMultiScaleBitmap3 = LIZLLL.ProcessMultiScaleBitmap(bitmap, i, c1887110z6A, null);
        if (bitmapProcessMultiScaleBitmap3 != null) {
            return platformBitmapFactory.createBitmap(bitmapProcessMultiScaleBitmap3);
        }
        throw new Exception("ProcessMultiScaleBitmap2 result is null!");
    }

    public final CloseableReference<Bitmap> LJ(boolean z, Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory, int i, int i2) throws Exception {
        CloseableReference<Bitmap> closeableReferenceCreateBitmap;
        VideoSuperResolutionAPI videoSuperResolutionAPI = LIZJ;
        if (videoSuperResolutionAPI != null && i2 != -1) {
            if (z) {
                if (LJIIL && videoSuperResolutionAPI.GetQueuingTaskNum() > LJIILIIL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Do not do SRProcess because the current number of sr tasks:");
                    sb.append(LIZJ.GetQueuingTaskNum());
                    sb.append(", mQueuingTaskNum:");
                    sb.append(LJIILIIL);
                    throw new SRTaskTooManyException(-200000, StringBuilderCache.release(sb));
                }
                Bitmap bitmapProcessMultiScaleBitmap = LIZJ.ProcessMultiScaleBitmap(bitmap, i, i2);
                if (bitmapProcessMultiScaleBitmap != null) {
                    return platformBitmapFactory.createBitmap(bitmapProcessMultiScaleBitmap);
                }
                throw new Exception("ProcessMultiScaleBitmap result is null!");
            }
            synchronized (LJFF) {
                Bitmap bitmapProcessMultiScaleBitmap2 = LIZJ.ProcessMultiScaleBitmap(bitmap, i, i2);
                if (bitmapProcessMultiScaleBitmap2 != null) {
                    closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmapProcessMultiScaleBitmap2);
                } else {
                    throw new Exception("ProcessMultiScaleBitmap result is null!");
                }
            }
            return closeableReferenceCreateBitmap;
        }
        return null;
    }

    public static String LIZJ(int i, int i2, int i3, int i4, String str, boolean z, int i5) {
        int i6;
        boolean z2;
        if (i3 <= 0) {
            i3 = 1440;
        }
        LJIIIZ = i3;
        if (i4 <= 0) {
            i4 = 1440;
        }
        LJIIJ = i4;
        LJIIJJI = str;
        boolean z3 = true;
        if (i == 1) {
            i6 = 4;
        } else {
            i6 = 7;
        }
        LJI = i6;
        LJIIIIZZ = 3;
        LJII = 32768;
        LJIIL = z;
        LJIILIIL = i5;
        LJIILJJIL = i;
        LJIILL = i2;
        if (i == 1) {
            if ((i2 & 1) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1889150z9S.setOptHardWareForSRProcessor(z2);
            if ((i2 & 2) != 0) {
                z3 = false;
            }
            C1889150z9S.setEnableSaveAfterSrPostBitmap(z3);
        }
        return LIZIZ(i);
    }
}
