package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MFG {
    public static final /* synthetic */ C0MFG LIZ = new C0MFG();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0MFF] */
    public static C0MFF LIZ(final Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new C0MFH() { // from class: X.0MFF
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                block.invoke(view, sessionInfo);
            }
        };
    }
}
