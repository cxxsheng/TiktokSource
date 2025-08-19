package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitTargetScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419150GOw {
    public final AIProfilePortraitTargetScene LIZ;
    public final InspireCategory LIZIZ;
    public final AiPortraitModelListResponse LIZJ;
    public final List<String> LIZLLL;

    public C419150GOw(AIProfilePortraitTargetScene targetScene, InspireCategory category, AiPortraitModelListResponse aiPortraitModelListResponse, List list) {
        Intrinsics.checkNotNullParameter(targetScene, "targetScene");
        Intrinsics.checkNotNullParameter(category, "category");
        this.LIZ = targetScene;
        this.LIZIZ = category;
        this.LIZJ = aiPortraitModelListResponse;
        this.LIZLLL = list;
    }
}
