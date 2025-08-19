package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.common.text.TextBottomSheetDialogFragment;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667890tOa {
    @JvmStatic
    public static TextBottomSheetDialogFragment LIZ(ArrayList arrayList, InteractStickerParams interactStickerParams) {
        String str;
        String str2;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        Long lValueOf = null;
        if (C410370FwG.LIZ(arrayList)) {
            return null;
        }
        TextBottomSheetDialogFragment textBottomSheetDialogFragment = new TextBottomSheetDialogFragment(interactStickerParams);
        Bundle bundle = new Bundle();
        Intrinsics.checkNotNull(arrayList);
        bundle.putSerializable("TextInteractionStickerStruct", arrayList);
        if (interactStickerParams == null || (c1665280tKN2 = interactStickerParams.LJIJI) == null || (str = c1665280tKN2.LIZ) == null) {
            str = "";
        }
        bundle.putSerializable("EVENT_TYPE", str);
        if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str2 = c1665280tKN.LJII) == null) {
            str2 = "previous_page";
        }
        bundle.putSerializable("PREVIOUS_PAGE", str2);
        if (interactStickerParams != null) {
            lValueOf = Long.valueOf(interactStickerParams.LJIIIZ);
        }
        bundle.putSerializable("GROUP_ID", lValueOf);
        textBottomSheetDialogFragment.setArguments(bundle);
        return textBottomSheetDialogFragment;
    }
}
