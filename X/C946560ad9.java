package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.scan.ScanInteractStickerView;
import com.ss.ugc.aweme.ScanInteractionStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ad9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946560ad9 extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        String str;
        ScanInteractionStruct scanInteractionStruct;
        InteractStickerStruct interactStickerStruct = this.LIZ;
        if (interactStickerStruct != null && (scanInteractionStruct = interactStickerStruct.scanInteraction) != null) {
            str = scanInteractionStruct.label;
        } else {
            str = null;
        }
        if (str == null || StringsKt__StringsKt.isBlank(str) || !ABManager.getInstance().getBooleanValue(true, "enable_display_scan_interaction", 31744, false)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ScanInteractStickerView scanInteractStickerView = new ScanInteractStickerView(context);
        this.LIZJ = scanInteractStickerView;
        return scanInteractStickerView;
    }
}
