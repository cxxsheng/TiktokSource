package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayDialogUIStyle;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1737406kT extends C1737206kR {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // X.C1737206kR
    public final ReplayDialogUIStyle LJIILLIIL() {
        if (!LJII() && !LJ()) {
            return ReplayDialogUIStyle.BottomStyle;
        }
        return ReplayDialogUIStyle.RightBottomStyle;
    }

    public final int LJIIZILJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJ()) {
            return UtilityKotlinExtentionsKt.LIZJ(375);
        }
        return -1;
    }
}
