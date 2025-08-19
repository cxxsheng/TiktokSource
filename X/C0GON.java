package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateItem;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GON, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GON {
    public final List<MultiLoraTemplateItem> LIZ;
    public final AiProfileModelResponse LIZIZ;
    public final AiPortraitModelListResponse LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GON)) {
            return false;
        }
        C0GON c0gon = (C0GON) obj;
        return Intrinsics.areEqual(this.LIZ, c0gon.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gon.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gon.LIZJ);
    }

    public final int hashCode() {
        List<MultiLoraTemplateItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        AiProfileModelResponse aiProfileModelResponse = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aiProfileModelResponse == null ? 0 : aiProfileModelResponse.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZJ;
        return iHashCode2 + (aiPortraitModelListResponse != null ? aiPortraitModelListResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLoraDuetPanelState(duetItemList=");
        sb.append(this.LIZ);
        sb.append(", aiPortraitModel=");
        sb.append(this.LIZIZ);
        sb.append(", multiPortraitModelList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GON() {
        this(null, null, null);
    }

    public C0GON(List<MultiLoraTemplateItem> list, AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
        this.LIZ = list;
        this.LIZIZ = aiProfileModelResponse;
        this.LIZJ = aiPortraitModelListResponse;
    }
}
