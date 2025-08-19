package X;

import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderErrorResponse;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.01yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551701yi {
    public static final Map<String, BlenderResponse> LIZ = new LinkedHashMap();
    public static final Map<String, InterfaceC551801yj> LIZIZ = new LinkedHashMap();
    public static final int LIZJ = -1;
    public static final int LIZLLL = 1;
    public static final Map<String, Boolean> LJ = new LinkedHashMap();
    public static final Map<String, C023O> LJFF = new LinkedHashMap();
    public static final Map<String, Map<String, BlenderResponse>> LJI = new LinkedHashMap();

    public static void LIZ(String str, BlenderResponse blenderResponse) {
        int iIntValue;
        Map<String, InterfaceC551801yj> map = LIZIZ;
        InterfaceC551801yj interfaceC551801yj = (InterfaceC551801yj) ((LinkedHashMap) map).get(str);
        if (interfaceC551801yj == null) {
            String str2 = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[blender][prefetch] requestId: ");
            sb.append(str);
            sb.append(" prefetch finish before jsb");
            Logger.LJ(StringBuilderCache.release(sb), "PrefetchFinishBeforeJsb");
            LIZ.put(str, blenderResponse);
            return;
        }
        map.remove(str);
        if (blenderResponse instanceof BlenderErrorResponse) {
            String str3 = Logger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[blender][prefetch] requestId: ");
            sb2.append(str);
            sb2.append(" prefetch finish after jsb in failed");
            Logger.LJ(StringBuilderCache.release(sb2), "PrefetchFinishAfterJsbInFailed");
            BlenderErrorResponse blenderErrorResponse = (BlenderErrorResponse) blenderResponse;
            Integer blenderErrorCode = blenderErrorResponse.getBlenderErrorCode();
            if (blenderErrorCode != null) {
                iIntValue = blenderErrorCode.intValue();
            } else {
                iIntValue = LIZJ;
            }
            interfaceC551801yj.onFailed(iIntValue, blenderErrorResponse.getBlenderErrorMessage());
            return;
        }
        String str4 = Logger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[blender][prefetch] requestId: ");
        sb3.append(str);
        sb3.append(" prefetch finish after jsb in success");
        Logger.LJ(StringBuilderCache.release(sb3), "PrefetchFinishAfterJsbInSuccess");
        interfaceC551801yj.LIZ(blenderResponse.getRawJson(), Integer.valueOf(LIZLLL));
    }
}
