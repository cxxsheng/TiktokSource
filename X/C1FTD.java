package X;

import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FTD, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FTD {
    public final AwemePermissionModifierTag LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final String LIZIZ() {
        return this.LIZ.name();
    }

    public final String LIZ() {
        String str;
        Map<String, Object> map = this.LIZJ;
        Object obj = null;
        if (map != null) {
            obj = map.get("only_story_MODIFIER_BIZ_TAG");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZJ() {
        Boolean bool;
        Map<String, Object> map = this.LIZJ;
        Object obj = null;
        if (map != null) {
            obj = map.get("is_story_publish");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public /* synthetic */ C1FTD(AwemePermissionModifierTag awemePermissionModifierTag, String str) {
        this(awemePermissionModifierTag, str, null);
    }

    public C1FTD(AwemePermissionModifierTag tag, String id, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = tag;
        this.LIZIZ = id;
        this.LIZJ = map;
    }
}
