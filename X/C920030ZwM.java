package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.livesdk.chatroom.helper.EnterRoomTimeTracer;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0ZwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920030ZwM {
    public static String LIZIZ(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" : ");
        sb.append(j);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        return StringBuilderCache.release(sb);
    }

    public static long LIZ(SparseArray<C920060ZwP> sparseArray, EnterRoomTimeTracer.EventName eventName, EnterRoomTimeTracer.EventName eventName2) {
        C920060ZwP c920060ZwP = sparseArray.get(eventName.ordinal());
        C920060ZwP c920060ZwP2 = sparseArray.get(eventName2.ordinal());
        if (c920060ZwP != null && c920060ZwP2 != null) {
            long j = c920060ZwP.LIZIZ;
            if (j > 0) {
                long j2 = c920060ZwP2.LIZIZ;
                if (j2 > 0) {
                    return j2 - j;
                }
                return -1L;
            }
            return -1L;
        }
        return -1L;
    }

    public static String LIZJ(SparseArray<C920060ZwP> sparseArray, String str, EnterRoomTimeTracer.EventName eventName, EnterRoomTimeTracer.EventName eventName2) {
        if (sparseArray != null && sparseArray.get(EnterRoomTimeTracer.EventName.start_enter_room.ordinal()) != null && !TextUtils.isEmpty(str) && sparseArray.get(eventName.ordinal()) != null && sparseArray.get(eventName2.ordinal()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" : ");
            sb.append(LIZ(sparseArray, eventName, eventName2));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}
