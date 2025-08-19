package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419480GQd implements InterfaceC419650GQu, InterfaceC419670GQw {
    public final AiPortraitModelStruct a;

    @Override // X.InterfaceC419650GQu
    public final AIGCUgcFusionToolsData.ContentType getContentType() {
        return AIGCUgcFusionToolsData.ContentType.Portrait;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsPageCreateObjectPortraitData:%s", this.a);
    }

    public C419480GQd(AiPortraitModelStruct model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419480GQd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C419480GQd) obj).a}, new Object[]{this.a});
    }
}
