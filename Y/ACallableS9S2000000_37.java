package Y;

import X.C1900180zRF;
import X.C1900190zRG;
import X.C1900200zRH;
import X.C1900210zRI;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes32.dex */
public class ACallableS9S2000000_37 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S2000000_37 aCallableS9S2000000_37) {
        return LottieCompositionFactory.fromJsonStringSync(aCallableS9S2000000_37.s0, aCallableS9S2000000_37.s1);
    }

    public static final Object call$1(ACallableS9S2000000_37 aCallableS9S2000000_37) {
        String str = aCallableS9S2000000_37.s0;
        String str2 = aCallableS9S2000000_37.s1;
        HashMap map = new HashMap();
        File file = new File(str);
        LinkedList linkedList = new LinkedList();
        linkedList.offer(file);
        LottieComposition lottieComposition = null;
        while (!linkedList.isEmpty()) {
            try {
                File file2 = (File) linkedList.poll();
                if (file2 != null) {
                    for (File file3 : file2.listFiles()) {
                        if (file3.isDirectory()) {
                            linkedList.add(file3);
                        } else if (file3.getName().contains(".json")) {
                            lottieComposition = C1900210zRI.LIZJ(new FileInputStream(file3), str2, true).LIZ;
                        } else if (file3.getName().contains(".png")) {
                            String[] strArrSplit = file3.getName().split("/");
                            map.put(strArrSplit[strArrSplit.length - 1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file3.getPath()));
                        }
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.lot.LottieCompositionFactory", "fromJsonDirSyncInternal", "java/io/IOException", ProfileManager.VERSION);
                return new C1900180zRF(e);
            }
        }
        if (lottieComposition == null) {
            return new C1900180zRF(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C1900200zRH c1900200zRHLIZIZ = C1900210zRI.LIZIZ(lottieComposition, (String) entry.getKey());
            if (c1900200zRHLIZIZ != null) {
                c1900200zRHLIZIZ.LIZIZ = (Bitmap) entry.getValue();
            }
        }
        for (Map.Entry<String, C1900200zRH> entry2 : lottieComposition.LIZLLL.entrySet()) {
            if (entry2.getValue().LIZIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("There is no image for ");
                sb.append(entry2.getValue().LIZ);
                return new C1900180zRF(new IllegalStateException(StringBuilderCache.release(sb)));
            }
        }
        C1900190zRG c1900190zRG = C1900190zRG.LIZIZ;
        if (str2 == null) {
            c1900190zRG.getClass();
        } else {
            c1900190zRG.LIZ.put(str2, lottieComposition);
        }
        return new C1900180zRF(lottieComposition);
    }

    public ACallableS9S2000000_37(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
