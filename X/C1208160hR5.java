package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.ShareType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208160hR5 {
    public static final ShareType LIZJ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        if (C1207590hQA.LIZ[aiContainerScene.ordinal()] == 1) {
            return ShareType.SHARE_CAN_SCROLL;
        }
        return ShareType.SHARE_DIRECT;
    }

    public static final int LIZ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        int i = C1207590hQA.LIZ[aiContainerScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    boolean z = C896980Z0r.LIZ;
                    if (C896980Z0r.LIZ) {
                        return R.layout.__res_0x7f0d01f4;
                    }
                }
                return R.layout.__res_0x7f0d01f3;
            }
            return R.layout.__res_0x7f0d01fe;
        }
        boolean z2 = C896980Z0r.LIZ;
        if (C896980Z0r.LIZ) {
            return R.layout.__res_0x7f0d01ff;
        }
        return R.layout.__res_0x7f0d01fd;
    }

    public static final List<OperationType> LIZIZ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        int i = C1207590hQA.LIZ[aiContainerScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    return CollectionsKt__CollectionsKt.mutableListOf(OperationType.COPY, OperationType.DISLIKE, OperationType.VOICE, OperationType.SHARE, OperationType.DEEP_RE_ANSWER);
                }
                boolean z = C896980Z0r.LIZ;
                if (C896980Z0r.LIZ) {
                    return CollectionsKt__CollectionsKt.mutableListOf(OperationType.COPY, OperationType.DISLIKE, OperationType.VOICE, OperationType.SHARE, OperationType.DEEP_RE_ANSWER, OperationType.PUBLISH);
                }
                return CollectionsKt__CollectionsKt.mutableListOf(OperationType.COPY, OperationType.DISLIKE, OperationType.VOICE, OperationType.SHARE, OperationType.DEEP_RE_ANSWER);
            }
            return CollectionsKt__CollectionsKt.mutableListOf(OperationType.COPY, OperationType.DISLIKE, OperationType.VOICE, OperationType.SHARE, OperationType.RE_ANSWER);
        }
        boolean z2 = C896980Z0r.LIZ;
        if (C896980Z0r.LIZ) {
            return CollectionsKt__CollectionsKt.mutableListOf(OperationType.DISLIKE, OperationType.COPY, OperationType.SHARE, OperationType.RE_ANSWER, OperationType.VOICE, OperationType.PUBLISH);
        }
        return CollectionsKt__CollectionsKt.mutableListOf(OperationType.COPY, OperationType.DISLIKE, OperationType.VOICE, OperationType.SHARE, OperationType.RE_ANSWER);
    }
}
