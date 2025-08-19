package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.168X, reason: invalid class name */
/* loaded from: classes38.dex */
public class C168X extends C168Y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C168X(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final void LIZ(Aweme aweme) throws JSONException {
        if (aweme == null) {
            return;
        }
        put("_param_for_special", "micro_app");
        put("entrance_form", "poi_detail");
        put("group_id", aweme.getAid());
        put("author_id", aweme.getAuthorUid());
    }

    public final void LIZIZ(String str, String enterPosition) throws JSONException {
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        if (str == null) {
            return;
        }
        put("enter_from_merge", str);
        put("enter_position", enterPosition);
    }
}
