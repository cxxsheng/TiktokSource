package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388100m7J {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ(boolean z, int i, boolean z2, C1388180m7R entrance) {
        String str;
        int i2;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "private_tab");
        eventMapBuilderNewBuilder.appendParam("is_own_photo", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("click_cnt", C0JZ8.LIZIZ().getEntranceClickCount(i));
        eventMapBuilderNewBuilder.appendParam("flashback_status", z2 ? 1 : 0);
        if (entrance.LJI) {
            str = "memories_recall";
        } else {
            str = "flashback";
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, str);
        eventMapBuilderNewBuilder.appendParam("story_category", "memories");
        List<MemoriesThemeVideoServerInfo> list = entrance.LJFF;
        if (list != null && !list.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("has_memories_recall", i2 ^ 1);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }
}
