package X;

import com.bytedance.als.AttachOption;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.PropShootStickerComponentDirectLoad;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.StickerRecordComponentOptimizeConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportStickerComponentDelayLoad;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Quv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689820Quv {
    public static final AttachOption LIZ(ShortVideoContext shortVideoContext, AttachOption defaultOption) {
        RecordPresetResource recordPresetResource;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(defaultOption, "defaultOption");
        if (StickerRecordComponentOptimizeConfig.LIZIZ(shortVideoContext)) {
            return AttachOption.IMMEDIATE;
        }
        if (((Boolean) PropShootStickerComponentDirectLoad.LIZ.getValue()).booleanValue() && (recordPresetResource = shortVideoContext.L1) != null && recordPresetResource.containsEffect()) {
            return AttachOption.IMMEDIATE;
        }
        if (EnableRecordEffectIconOpti.LIZIZ) {
            return AttachOption.IMMEDIATE;
        }
        if (((Boolean) SupportStickerComponentDelayLoad.LIZ.getValue()).booleanValue()) {
            return defaultOption;
        }
        return AttachOption.IMMEDIATE;
    }
}
