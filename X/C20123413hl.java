package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.DetailFeedLaunchReportSampleHit;
import com.ss.android.ugc.aweme.utils.DetailPageDelayReportExp;
import com.ss.android.ugc.aweme.utils.DetailPageMobNameExp;
import com.ss.android.ugc.aweme.utils.DetailRenderType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.13hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123413hl {
    @JvmStatic
    public static void LIZLLL(String str) {
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            map.remove(StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static InterfaceC20123613hn LJ(String str) {
        if (str == null) {
            return null;
        }
        InterfaceC20123613hn interfaceC20123613hn = C20123513hm.LJJIJLIJ.get(str);
        if (interfaceC20123613hn == null) {
            return LIZJ(str, null);
        }
        return interfaceC20123613hn;
    }

    @JvmStatic
    public static void LJFF(String str) {
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LJIIZILJ();
            }
        }
    }

    @JvmStatic
    public static void LJII(String str) {
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LIZLLL();
            }
        }
    }

    @JvmStatic
    public static void LJI(int i, String str) {
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                if (i <= 0) {
                    interfaceC20123613hn.LJIILIIL();
                }
                interfaceC20123613hn.LJII(i);
            }
        }
    }

    @JvmStatic
    public static void LJIIIIZZ(String str, DetailRenderType renderType) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LJIIL("render_type", renderType.getMsg());
                interfaceC20123613hn.LJIIIIZZ();
            }
        }
    }

    @JvmStatic
    public static C20123513hm LIZJ(String str, String str2) {
        C20123513hm c20123513hm = null;
        if (!C156100c0.LIZ) {
            return null;
        }
        if (str != null) {
            Lazy lazy = DetailFeedLaunchReportSampleHit.LIZ;
            if (Random.Default.nextFloat() >= ((Number) DetailFeedLaunchReportSampleHit.LIZ.getValue()).floatValue()) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c20123513hm = new C20123513hm(strRelease);
            C20123513hm.LJJIJLIJ.put(strRelease, c20123513hm);
            c20123513hm.LIZLLL = str2;
            c20123513hm.LJJIJ = ((Number) DetailPageDelayReportExp.LIZ.getValue()).longValue();
            String str3 = (String) DetailPageMobNameExp.LIZ.getValue();
            if (str3 != null && str3.length() != 0) {
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c20123513hm.LIZJ = str3;
            }
        }
        return c20123513hm;
    }

    @JvmStatic
    public static void LIZ(Object obj, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LJIIL(key, obj);
            }
        }
    }

    @JvmStatic
    public static void LIZIZ(Object obj, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LIZJ(obj, key);
            }
        }
    }

    public static void LJIIIZ(long j, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            HashMap<String, InterfaceC20123613hn> map = C20123513hm.LJJIJLIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detail:");
            sb.append(str);
            InterfaceC20123613hn interfaceC20123613hn = map.get(StringBuilderCache.release(sb));
            if (interfaceC20123613hn != null) {
                interfaceC20123613hn.LIZJ(Long.valueOf(j - interfaceC20123613hn.getStart()), key);
            }
        }
    }
}
