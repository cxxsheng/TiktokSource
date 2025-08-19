package X;

import Y.ACallableS424S0100000_37;
import android.graphics.Bitmap;
import android.util.JsonReader;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.0zRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900210zRI {
    public static final Map<String, C0HV5<LottieComposition>> LIZ = new HashMap();

    public static C1900180zRF<LottieComposition> LJ(ZipInputStream zipInputStream, String str) {
        try {
            return LJFF(zipInputStream, str);
        } finally {
            C2367381Hf3.LIZJ(zipInputStream);
        }
    }

    public static C1900200zRH LIZIZ(LottieComposition lottieComposition, String str) {
        for (C1900200zRH c1900200zRH : lottieComposition.LIZLLL.values()) {
            if (c1900200zRH.LIZ.equals(str)) {
                return c1900200zRH;
            }
        }
        return null;
    }

    public static C0HV5<LottieComposition> LIZ(final String str, Callable<C1900180zRF<LottieComposition>> callable) {
        C1900190zRG c1900190zRG = C1900190zRG.LIZIZ;
        if (str == null) {
            c1900190zRG.getClass();
        } else {
            LottieComposition lottieComposition = c1900190zRG.LIZ.get(str);
            if (lottieComposition != null) {
                return new C0HV5<>(new ACallableS424S0100000_37(lottieComposition, 2));
            }
        }
        HashMap map = (HashMap) LIZ;
        if (map.containsKey(str)) {
            return (C0HV5) map.get(str);
        }
        C0HV5<LottieComposition> c0hv5 = new C0HV5<>(callable);
        c0hv5.LIZIZ(new C0HV8<LottieComposition>() { // from class: X.0zRJ
            @Override // X.C0HV8
            public final void onResult(LottieComposition lottieComposition2) {
                String str2 = str;
                if (str2 != null) {
                    C1900190zRG.LIZIZ.LIZ.put(str2, lottieComposition2);
                }
                ((HashMap) C1900210zRI.LIZ).remove(str);
            }
        });
        c0hv5.LIZ(new C0HV8<Throwable>() { // from class: X.0zRK
            @Override // X.C0HV8
            public final void onResult(Throwable th) {
                ((HashMap) C1900210zRI.LIZ).remove(str);
            }
        });
        map.put(str, c0hv5);
        return c0hv5;
    }

    public static C1900180zRF<LottieComposition> LJFF(ZipInputStream zipInputStream, String str) throws IOException {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            LottieComposition lottieComposition = null;
            while (nextEntry != null) {
                if (nextEntry.getName().contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    lottieComposition = LIZJ(zipInputStream, str, false).LIZ;
                } else if (nextEntry.getName().contains(".png")) {
                    map.put(nextEntry.getName().split("/")[r1.length - 1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (lottieComposition == null) {
                return new C1900180zRF<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C1900200zRH c1900200zRHLIZIZ = LIZIZ(lottieComposition, (String) entry.getKey());
                if (c1900200zRHLIZIZ != null) {
                    c1900200zRHLIZIZ.LIZIZ = (Bitmap) entry.getValue();
                }
            }
            for (Map.Entry<String, C1900200zRH> entry2 : lottieComposition.LIZLLL.entrySet()) {
                if (entry2.getValue().LIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("There is no image for ");
                    sb.append(entry2.getValue().LIZ);
                    return new C1900180zRF<>(new IllegalStateException(StringBuilderCache.release(sb)));
                }
            }
            C1900190zRG c1900190zRG = C1900190zRG.LIZIZ;
            if (str == null) {
                c1900190zRG.getClass();
            } else {
                c1900190zRG.LIZ.put(str, lottieComposition);
            }
            return new C1900180zRF<>(lottieComposition);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.LottieCompositionFactory", "fromZipStreamSyncInternal", "java/io/IOException", ProfileManager.VERSION);
            return new C1900180zRF<>(e);
        }
    }

    public static C1900180zRF<LottieComposition> LIZJ(InputStream inputStream, String str, boolean z) {
        try {
            return LIZLLL(new JsonReader(new InputStreamReader(inputStream)), str, false);
        } finally {
            if (z) {
                C2367381Hf3.LIZJ(inputStream);
            }
        }
    }

    public static C1900180zRF<LottieComposition> LIZLLL(JsonReader jsonReader, String str, boolean z) {
        try {
            LottieComposition lottieCompositionLIZ = C2367761Hff.LIZ(jsonReader);
            C1900190zRG c1900190zRG = C1900190zRG.LIZIZ;
            if (str == null) {
                c1900190zRG.getClass();
            } else {
                c1900190zRG.LIZ.put(str, lottieCompositionLIZ);
            }
            return new C1900180zRF<>(lottieCompositionLIZ);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.lot.LottieCompositionFactory", "fromJsonReaderSync", "java/lang/Throwable", ProfileManager.VERSION);
                C1900180zRF<LottieComposition> c1900180zRF = new C1900180zRF<>(th);
                if (z) {
                    C2367381Hf3.LIZJ(jsonReader);
                }
                return c1900180zRF;
            } finally {
                if (z) {
                    C2367381Hf3.LIZJ(jsonReader);
                }
            }
        }
    }
}
