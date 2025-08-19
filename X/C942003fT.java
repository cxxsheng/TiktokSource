package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C942003fT {
    public static final boolean LIZ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "<this>");
        if (C939503f4.LIZ[aiContainerScene.ordinal()] != 1) {
            return true;
        }
        return false;
    }

    public static final int LIZIZ(AiContainerScene aiContainerScene) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "<this>");
        if (aiContainerScene == AiContainerScene.MAIN_BOT) {
            boolean z = C942103fU.LIZ;
            if (C942103fU.LIZ) {
                return R.color.__res_0x7f060121;
            }
            return R.color.__res_0x7f060004;
        }
        return R.color.__res_0x7f060004;
    }
}
