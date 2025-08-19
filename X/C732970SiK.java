package X;

import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.restore.CutoutTemplateResourceSlotRestoreTask;
import com.ss.android.ugc.gamora.editor.v2.sticker.restore.PoiStickerRestoreTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732970SiK {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC737680Spv LIZ(StickerItemModel sticker, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        int i = sticker.type;
        if (i != -1) {
            if (i != 0) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 10) {
                            if (i != 11) {
                                if (i != 29) {
                                    if (i != 30) {
                                        switch (i) {
                                            case 15:
                                            case 16:
                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                return new C732930SiG(sticker, diContainer);
                                            default:
                                                return null;
                                        }
                                    }
                                    return new CutoutTemplateResourceSlotRestoreTask(sticker, diContainer);
                                }
                                return new C733050SiS(sticker, diContainer);
                            }
                            return new C732940SiH(sticker, diContainer);
                        }
                    } else {
                        return new C732960SiJ(sticker, diContainer);
                    }
                } else {
                    return new C732950SiI(sticker, diContainer);
                }
            }
            if (TextUtils.isEmpty(sticker.inPath)) {
                return new C732990SiM(sticker, diContainer);
            }
            return new C732980SiL(sticker, diContainer);
        }
        return new PoiStickerRestoreTask(sticker, diContainer);
    }
}
