package X;

import android.app.Dialog;
import com.bytedance.android.sif.container.ContainerType;
import com.bytedance.android.sif.container.xscreen.SifXScreenVideoActivity;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1545290qCq implements InterfaceC1541730q76 {
    public abstract SifXScreenVideoActivity LIZ();

    public float LIZIZ() {
        return 7.0f;
    }

    public BottomSheetBehavior.BottomSheetCallback LIZJ() {
        return null;
    }

    public void LIZLLL(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // X.InterfaceC1541730q76
    public final ContainerType getType() {
        return ContainerType.XSCREEN_DIALOG;
    }
}
