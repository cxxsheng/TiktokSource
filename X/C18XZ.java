package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.18XZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XZ {
    public static final InterfaceC21341818Xd[] LIZ = {new InterfaceC21341818Xd() { // from class: X.18Xa
        @Override // X.InterfaceC21341818Xd
        public final void LIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZLLL(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        }

        @Override // X.InterfaceC21341818Xd
        public final boolean LIZIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            return !C21342318Xi.LJIL(downloadInfo.getKey(), C18WR.LJII());
        }

        @Override // X.InterfaceC21341818Xd
        public final void LJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) throws JSONException {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.getClass();
            if (!C20464714vi.LIZIZ(downloadInfo.getKey())) {
                c18wrLJII.LJIIZILJ(downloadInfo.getKey());
            }
            C18XQ c18xqLJI = C18XQ.LJI();
            long j = downloadFlags.LIZJ;
            c18xqLJI.getClass();
            C18XQ.LIZ(j, localPath);
        }
    }, new InterfaceC21341818Xd() { // from class: X.18Xb
        @Override // X.InterfaceC21341818Xd
        public final void LIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        }

        @Override // X.InterfaceC21341818Xd
        public final boolean LIZIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            return true;
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            C18XS c18xs = downloadFlags.LIZIZ;
            if (c18xs != null) {
                c18xs.LIZLLL--;
                c18xs.LIZ();
            }
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZLLL(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            C18XS c18xs = downloadFlags.LIZIZ;
            if (c18xs != null) {
                c18xs.LJ = true;
                c18xs.LIZ();
            }
        }

        @Override // X.InterfaceC21341818Xd
        public final void LJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            C18XS c18xs = downloadFlags.LIZIZ;
            if (c18xs != null) {
                c18xs.LIZ();
            }
        }
    }, new InterfaceC21341818Xd() { // from class: X.18XY
        public final HashMap<String, Long> LIZ = new HashMap<>();

        @Override // X.InterfaceC21341818Xd
        public final boolean LIZIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            return true;
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            HashMap<String, Long> map = this.LIZ;
            String key = downloadInfo.getKey();
            if (key == null) {
                key = "";
            }
            map.put(key, Long.valueOf(System.currentTimeMillis()));
        }

        @Override // X.InterfaceC21341818Xd
        public final void LIZLLL(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            boolean z;
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            HashMap<String, Long> map = this.LIZ;
            String key = downloadInfo.getKey();
            if (key == null) {
                key = "";
            }
            Long lValueOf = map.get(key);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(System.currentTimeMillis());
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - lValueOf.longValue();
            C18XQ c18xqLJI = C18XQ.LJI();
            if (downloadFlags.LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            c18xqLJI.getClass();
            C18XQ.LJII(jCurrentTimeMillis, localPath, !z, false);
        }

        @Override // X.InterfaceC21341818Xd
        public final void LJ(InterfaceC21342018Xf downloadInfo, String localPath, C21341918Xe downloadFlags) {
            boolean z;
            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Intrinsics.checkNotNullParameter(downloadFlags, "downloadFlags");
            HashMap<String, Long> map = this.LIZ;
            String key = downloadInfo.getKey();
            if (key == null) {
                key = "";
            }
            Long lValueOf = map.get(key);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(System.currentTimeMillis());
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - lValueOf.longValue();
            C18XQ c18xqLJI = C18XQ.LJI();
            if (downloadFlags.LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            c18xqLJI.getClass();
            C18XQ.LJII(jCurrentTimeMillis, localPath, !z, true);
        }
    }};

    public static void LIZ(InterfaceC21342018Xf interfaceC21342018Xf, long j) {
        if (interfaceC21342018Xf == null) {
            return;
        }
        C18XX c18xx = null;
        C21341918Xe c21341918Xe = new C21341918Xe(2, null);
        c21341918Xe.LIZJ = j;
        if (interfaceC21342018Xf instanceof C21342618Xl) {
            c18xx = new C18XX();
        }
        String strLJIILJJIL = C21342318Xi.LJIILJJIL(interfaceC21342018Xf.getKey());
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        LIZJ(interfaceC21342018Xf, strLJIILJJIL, c21341918Xe, c18xx);
    }

    public static void LIZIZ(InterfaceC21342018Xf interfaceC21342018Xf, C21341918Xe flags, C18YD splashItem, C18XX c18xx) {
        String strLJIILJJIL;
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(splashItem, "splashItem");
        flags.LIZJ = splashItem.LJJIL();
        String str = "";
        if (interfaceC21342018Xf != null && (strLJIILJJIL = C21342318Xi.LJIILJJIL(interfaceC21342018Xf.getKey())) != null) {
            str = strLJIILJJIL;
        }
        LIZJ(interfaceC21342018Xf, str, flags, c18xx);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.18Xc] */
    public static void LIZJ(final InterfaceC21342018Xf interfaceC21342018Xf, final String str, final C21341918Xe c21341918Xe, C18XX c18xx) {
        String key;
        final InterfaceC21341818Xd[] interfaceC21341818XdArr;
        Object objCreateFailure;
        if (interfaceC21342018Xf != null) {
            int i = 0;
            if (!StringsKt__StringsKt.isBlank(str) && (key = interfaceC21342018Xf.getKey()) != null && !StringsKt__StringsKt.isBlank(key)) {
                String downloadUrl = interfaceC21342018Xf.getDownloadUrl();
                if (downloadUrl != null && !StringsKt__StringsKt.isBlank(downloadUrl)) {
                    if (c18xx != null) {
                        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                        spreadBuilder.add(c18xx);
                        spreadBuilder.addSpread(LIZ);
                        interfaceC21341818XdArr = (InterfaceC21341818Xd[]) spreadBuilder.toArray(new InterfaceC21341818Xd[spreadBuilder.size()]);
                    } else {
                        interfaceC21341818XdArr = LIZ;
                    }
                    for (InterfaceC21341818Xd interfaceC21341818Xd : interfaceC21341818XdArr) {
                        if (!interfaceC21341818Xd.LIZIZ(interfaceC21342018Xf, str, c21341918Xe)) {
                            SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Not Start Download：Observer not allow download. url = ");
                            sb.append(downloadUrl);
                            splashAdLogger.d("SplashAdResourceDownloader", StringBuilderCache.release(sb));
                            int length = interfaceC21341818XdArr.length;
                            while (i < length) {
                                interfaceC21341818XdArr[i].LIZJ(interfaceC21342018Xf, str, c21341918Xe);
                                i++;
                            }
                            return;
                        }
                    }
                    int length2 = interfaceC21341818XdArr.length;
                    while (i < length2) {
                        interfaceC21341818XdArr[i].LIZ(interfaceC21342018Xf, str, c21341918Xe);
                        i++;
                    }
                    ?? r5 = new Object() { // from class: X.18Xc
                        public final void LIZ() {
                            InterfaceC21341818Xd[] interfaceC21341818XdArr2 = interfaceC21341818XdArr;
                            InterfaceC21342018Xf interfaceC21342018Xf2 = interfaceC21342018Xf;
                            String str2 = str;
                            C21341918Xe c21341918Xe2 = c21341918Xe;
                            for (InterfaceC21341818Xd interfaceC21341818Xd2 : interfaceC21341818XdArr2) {
                                interfaceC21341818Xd2.LIZLLL(interfaceC21342018Xf2, str2, c21341918Xe2);
                            }
                        }

                        public final void LIZIZ() {
                            InterfaceC21341818Xd[] interfaceC21341818XdArr2 = interfaceC21341818XdArr;
                            InterfaceC21342018Xf interfaceC21342018Xf2 = interfaceC21342018Xf;
                            String str2 = str;
                            C21341918Xe c21341918Xe2 = c21341918Xe;
                            for (InterfaceC21341818Xd interfaceC21341818Xd2 : interfaceC21341818XdArr2) {
                                interfaceC21341818Xd2.LJ(interfaceC21342018Xf2, str2, c21341918Xe2);
                            }
                        }
                    };
                    SplashAdLogger.REQUEST.d("SplashAdResourceDownloader", "begin download url " + downloadUrl);
                    try {
                        objCreateFailure = Boolean.valueOf(C1293930jfQ.LIZ(downloadUrl, str));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.pre1.spl51", "dowsy", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        objCreateFailure = Boolean.FALSE;
                    }
                    boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
                    SplashAdLogger.REQUEST.d("SplashAdResourceDownloader", "download url " + downloadUrl + " , download result = " + zBooleanValue);
                    if (zBooleanValue) {
                        r5.LIZIZ();
                        return;
                    } else {
                        r5.LIZ();
                        return;
                    }
                }
                SplashAdLogger.REQUEST.d("SplashAdResourceDownloader", "Not Start Download：download url is null.");
                return;
            }
        }
        SplashAdLogger.REQUEST.d("SplashAdResourceDownloader", "Not Start Download：download info is null.");
    }
}
