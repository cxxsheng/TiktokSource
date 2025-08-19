package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19544211Rt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C11RP c11rp) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadShortInfo.extra ");
        if (c11rp != null) {
            jSONObject = c11rp.LJFF;
        } else {
            jSONObject = null;
        }
        sb.append(jSONObject);
        GameCPLogger.LIZ("AirCompressManager", StringBuilderCache.release(sb));
        if (c11rp == null || (jSONObject2 = c11rp.LJFF) == null) {
            return false;
        }
        return Intrinsics.areEqual(jSONObject2.opt("air_uncompress_auto_test"), (Object) 1);
    }
}
