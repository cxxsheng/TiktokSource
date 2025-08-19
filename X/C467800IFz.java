package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.0IFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467800IFz extends AbstractC467790IFy {
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public InterfaceC467770IFw LJFF;
    public String LJI;
    public WeakReference<Activity> LJII;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("libwbsafeedit");
        sb.append(".so");
        LJIIIZ = StringBuilderCache.release(sb);
        String str = Build.CPU_ABI;
        if (str != null && !str.equals("")) {
            if (str.equalsIgnoreCase("arm64-v8a")) {
                LJIIIIZZ = "libwbsafeedit_64";
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("libwbsafeedit_64");
                sb2.append(".so");
                LJIIIZ = StringBuilderCache.release(sb2);
                C0IFT.LJFF("openSDK_LOG.AuthAgent", "is arm64-v8a architecture");
                return;
            }
            if (str.equalsIgnoreCase("x86")) {
                LJIIIIZZ = "libwbsafeedit_x86";
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("libwbsafeedit_x86");
                sb3.append(".so");
                LJIIIZ = StringBuilderCache.release(sb3);
                C0IFT.LJFF("openSDK_LOG.AuthAgent", "is x86 architecture");
                return;
            }
            if (str.equalsIgnoreCase("x86_64")) {
                LJIIIIZZ = "libwbsafeedit_x86_64";
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("libwbsafeedit_x86_64");
                sb4.append(".so");
                LJIIIZ = StringBuilderCache.release(sb4);
                C0IFT.LJFF("openSDK_LOG.AuthAgent", "is x86_64 architecture");
                return;
            }
            LJIIIIZZ = "libwbsafeedit";
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("libwbsafeedit");
            sb5.append(".so");
            LJIIIZ = StringBuilderCache.release(sb5);
            C0IFT.LJFF("openSDK_LOG.AuthAgent", "is arm(default) architecture");
            return;
        }
        LJIIIIZZ = "libwbsafeedit";
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("libwbsafeedit");
        sb6.append(".so");
        LJIIIZ = StringBuilderCache.release(sb6);
        C0IFT.LJFF("openSDK_LOG.AuthAgent", "is arm(default) architecture");
    }

    public C467800IFz(C0IG9 c0ig9) {
        super(c0ig9);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a6  */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0IG2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJI(android.app.Activity r21, java.lang.String r22, X.InterfaceC467770IFw r23) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467800IFz.LJI(android.app.Activity, java.lang.String, X.0IFw):int");
    }
}
