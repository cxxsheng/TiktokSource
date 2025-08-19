package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338250kou {
    public static void LIZIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        AbsFlashMobDetailBottomSheet.callbackRef.remove(cid);
    }

    @JvmStatic
    public static AbsFlashMobDetailBottomSheet LIZ(InteractStickerStruct interactStickerStruct, FlashMobDetailCommonData flashMobDetailCommonData, String cid) {
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Bundle bundle = new Bundle();
        bundle.putSerializable("flash_mob_sticker_info", interactStickerStruct);
        bundle.putSerializable("enter_flash_mob_common_mob_data", flashMobDetailCommonData);
        bundle.putString("flash_mob_creation_id", cid);
        AbsFlashMobDetailBottomSheet absFlashMobDetailBottomSheetLIZ = C1338160kol.LIZIZ.LIZ();
        absFlashMobDetailBottomSheetLIZ.setArguments(bundle);
        return absFlashMobDetailBottomSheetLIZ;
    }
}
