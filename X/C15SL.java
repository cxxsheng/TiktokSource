package X;

import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceCellData;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceCellDataConfig;
import com.bytedance.android.shopping.anchorv3.commentv2.api.SliceDataTypeEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SL implements C0DU7 {
    public final SliceCellData a;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSliceVhModel(data=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final boolean LIZ() {
        if (this.a.getType() == SliceDataTypeEnum.TYPE_TAB_CARD.getType()) {
            return true;
        }
        return false;
    }

    public C15SL(SliceCellData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    public final boolean equals(Object obj) {
        SliceCellDataConfig config;
        Map<String, String> extraParams;
        if (!(obj instanceof C15SL)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C15SL c15sl = (C15SL) obj;
        if (this.a.getType() != c15sl.a.getType() || !Intrinsics.areEqual(this.a.getBizData(), c15sl.a.getBizData()) || (config = this.a.getConfig()) == null || !config.equals(c15sl.a.getConfig())) {
            return false;
        }
        if ((this.a.getExtraParams() != null || c15sl.a.getExtraParams() != null) && ((extraParams = this.a.getExtraParams()) == null || !extraParams.equals(c15sl.a.getExtraParams()))) {
            return false;
        }
        return true;
    }
}
