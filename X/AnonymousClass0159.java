package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

@ABKey("im_video_transcode_opt_msg_type")
/* renamed from: X.0159, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0159 {

    @Group(isDefault = true, value = "默认白名单")
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;

    static {
        List<Integer> list;
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        List list2 = (List) ABManager.getInstance().getValueSafely(true, "im_video_transcode_opt_msg_type", 31744, List.class, arrayList);
        if (list2 != null) {
            list = CollectionsKt___CollectionsKt.toList(list2);
        } else {
            list = null;
        }
        LIZIZ = list;
    }
}
