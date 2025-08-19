package X;

import com.bytedance.im.core.model.Message;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501300p3t {
    public static HashMap<String, List<Message>> LIZ;
    public static HashMap<String, Integer> LIZIZ;

    @JvmStatic
    public static final void LIZLLL(String str) {
        HashMap<String, List<Message>> map = LIZ;
        if (map != null) {
            map.remove(str);
        }
    }

    public static List LIZJ(String str) {
        HashMap<String, List<Message>> map = LIZ;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZ(Integer num, String str) {
        if (LIZIZ == null) {
            LIZIZ = new HashMap<>();
        }
        HashMap<String, Integer> map = LIZIZ;
        Intrinsics.checkNotNull(map);
        map.put(str, num);
    }

    @JvmStatic
    public static final void LIZIZ(String str, List<Message> list) {
        if (LIZ == null) {
            LIZ = new HashMap<>();
        }
        HashMap<String, List<Message>> map = LIZ;
        Intrinsics.checkNotNull(map);
        map.put(str, list);
    }
}
