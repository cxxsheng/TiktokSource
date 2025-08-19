package X;

import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusMvGuideDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PXJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PXJ {
    @JvmStatic
    public static OpusMvGuideDialog LIZ(KtvContext ktvContext, KtvRoomInteractViewModel roomViewModel, C0PWQ info) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(roomViewModel, "roomViewModel");
        Intrinsics.checkNotNullParameter(info, "info");
        OpusMvGuideDialog opusMvGuideDialog = new OpusMvGuideDialog();
        opusMvGuideDialog.ktvContext = ktvContext;
        opusMvGuideDialog.roomViewModel = roomViewModel;
        opusMvGuideDialog.mvInfo = info;
        return opusMvGuideDialog;
    }
}
