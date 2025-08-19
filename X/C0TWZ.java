package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWZ {
    public static final boolean LIZIZ(LivePhotoDraftModel livePhotoDraftModel) {
        Intrinsics.checkNotNullParameter(livePhotoDraftModel, "<this>");
        if (livePhotoDraftModel.getMode() == 1) {
            return true;
        }
        return false;
    }

    public static final LivePhotoMode LIZLLL(int i) {
        for (LivePhotoMode livePhotoMode : LivePhotoMode.values()) {
            if (livePhotoMode.getModeValue() == i) {
                return livePhotoMode;
            }
        }
        return null;
    }

    public static final String LJ(LivePhotoDraftModel livePhotoDraftModel) {
        Intrinsics.checkNotNullParameter(livePhotoDraftModel, "<this>");
        int mode = livePhotoDraftModel.getMode();
        if (mode != 1) {
            if (mode != 2) {
                if (mode != 3) {
                    return null;
                }
                return "still";
            }
            return "loop";
        }
        return "live";
    }

    public static final boolean LIZJ(LivePhotoDraftModel livePhotoDraftModel) {
        if (livePhotoDraftModel == null || livePhotoDraftModel.getMode() == 0 || TextUtils.isEmpty(livePhotoDraftModel.getImageSource()) || TextUtils.isEmpty(livePhotoDraftModel.getVideoSource()) || TextUtils.isEmpty(livePhotoDraftModel.getEffectId()) || TextUtils.isEmpty(livePhotoDraftModel.getEffectPath())) {
            return false;
        }
        return true;
    }

    public static final LivePhotoDraftModel LIZ(LivePhotoModel livePhotoModel) {
        Intrinsics.checkNotNullParameter(livePhotoModel, "<this>");
        if (RecordLivePhotoOptimize.LIZ()) {
            return null;
        }
        if (livePhotoModel.getEffect() != null && livePhotoModel.isOpen()) {
            if (!TextUtils.isEmpty(livePhotoModel.getPhotoPath()) && !TextUtils.isEmpty(livePhotoModel.getVideoPath())) {
                LivePhotoDraftModel livePhotoDraftModel = new LivePhotoDraftModel(0, "", "", "", "", null, null);
                Effect effect = livePhotoModel.getEffect();
                Intrinsics.checkNotNull(effect);
                livePhotoDraftModel.setEffectId(effect.getEffectId());
                Effect effect2 = livePhotoModel.getEffect();
                Intrinsics.checkNotNull(effect2);
                livePhotoDraftModel.setEffectPath(effect2.getUnzipPath());
                livePhotoDraftModel.setImageSource(livePhotoModel.getPhotoPath());
                livePhotoDraftModel.setVideoSource(livePhotoModel.getVideoPath());
                livePhotoDraftModel.setMode(1);
                return livePhotoDraftModel;
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("convert2Edit failed photoPath:");
            sb.append(livePhotoModel.getPhotoPath());
            sb.append(", videoPath:");
            sb.append(livePhotoModel.getVideoPath());
            ToolsLogUtil.i(c1339120kqJ, "livephoto", StringBuilderCache.release(sb));
            return null;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("convert2Edit failed effect:");
        sb2.append(livePhotoModel.getEffect());
        sb2.append(", isOpen:");
        sb2.append(livePhotoModel.isOpen());
        ToolsLogUtil.i(c1339120kqJ2, "livephoto", StringBuilderCache.release(sb2));
        return null;
    }
}
