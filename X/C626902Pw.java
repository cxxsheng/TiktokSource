package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C626902Pw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (roomId.length() == 0) {
            return;
        }
        Keva repo = Keva.getRepo("need_delete_room_after_report");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        String[] stringArray = repo.getStringArray("room_list", new String[0]);
        if (stringArray == null) {
            stringArray = new String[0];
        }
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        if (!mutableList.contains(roomId)) {
            if (mutableList.size() >= 10) {
                mutableList.remove(0);
            }
            mutableList.add(roomId);
        }
        repo.storeStringArray("room_list", (String[]) mutableList.toArray(new String[0]));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record need deleted room ");
        sb.append(roomId);
        sb.append(" in keva");
        ALogger.d("ReportRoomHelper", StringBuilderCache.release(sb));
    }
}
