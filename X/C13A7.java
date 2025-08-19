package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13A7, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13A7 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public double LJIILL;
    public Map<String, float[]> LJIILLIIL;

    public static float[] LIZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        float[] fArr = new float[listSplit$default.size()];
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            try {
                fArr[i] = Float.parseFloat((String) listSplit$default.get(i));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.tra31.rep70", "paflar", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return null;
            }
        }
        return fArr;
    }

    public C13A7(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = MLConstants.debug;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("train_set_positive_");
        sb.append(scene);
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("train_set_negative_");
        sb2.append(scene);
        this.LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("train_Negative_size_");
        sb3.append(scene);
        this.LIZLLL = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("train_Positive_size_");
        sb4.append(scene);
        this.LJ = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("sub_val_set_");
        sb5.append(scene);
        this.LJFF = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("val_set_");
        sb6.append(scene);
        this.LJI = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("val_set_size_");
        sb7.append(scene);
        this.LJII = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("sub_val_set_size_");
        sb8.append(scene);
        this.LJIIIIZZ = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("val_zeros_size_");
        sb9.append(scene);
        this.LJIIIZ = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("collect_count_");
        sb10.append(scene);
        this.LJIIJ = StringBuilderCache.release(sb10);
        this.LJIIJJI = 64;
        this.LJIIL = 64;
        this.LJIILIIL = 32;
        this.LJIILJJIL = 1024;
        this.LJIILL = 0.2d;
        this.LJIILLIIL = new LinkedHashMap();
    }
}
