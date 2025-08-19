package X;

import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentTabTypeEnum;
import com.bytedance.android.shopping.commentv3.data.StatIdEnum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RQ {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, Object> LIZ;

    public final boolean LIZ() {
        if (LIZIZ() && LIZLLL() == StatIdEnum.PIC_VIDEO.getId()) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        Map<? extends Object, Object> mapLIZJ = LIZJ();
        CommentTabTypeEnum commentTabTypeEnum = CommentTabTypeEnum.STAT;
        if (C621002Np.LIZJ(commentTabTypeEnum.getType(), "tag_type", mapLIZJ) == commentTabTypeEnum.getType()) {
            return true;
        }
        return false;
    }

    public final Map<? extends Object, Object> LIZJ() {
        Map<? extends Object, Object> map;
        Object obj = this.LIZ.get("selected_tab");
        if (!(obj instanceof Map) || (map = (Map) obj) == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public final long LIZLLL() {
        return C621002Np.LIZJ(StatIdEnum.ALL.getId(), "id", LIZJ());
    }

    public C15RQ(Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }
}
