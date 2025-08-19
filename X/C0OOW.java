package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.model.response.ECRitTag;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOW implements InterfaceC622900OOn {
    @Override // X.InterfaceC622900OOn
    public final String getType() {
        return "user_right_tag_widget";
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C617570O4a(context);
    }

    @Override // X.InterfaceC622900OOn
    public final boolean LIZIZ(C621580OJl data) {
        List<ECRitTag> list;
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, List<ECRitTag>> ritTag = data.a.getRitTag();
        if (ritTag != null && (list = ritTag.get("live_room_good_list_user_right")) != null && (!list.isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZ(Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        return C622880OOl.LIZ(this, context, lruCache);
    }
}
