package X;

import android.graphics.drawable.Animatable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiPanelFirstFrameMobSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752580vbB extends BaseControllerListener<ImageInfo> {
    public final C1752590vbC LIZ;
    public Long LIZIZ;
    public boolean LIZJ;

    public C1752580vbB(C1752590vbC params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onRelease(String str) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onRelease(str);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onControllerStart(ImageRequest imageRequest, long j) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onControllerStart(imageRequest, j);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageFailed(String str, Throwable th) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onIntermediateImageFailed(str, th);
        }
        if (th != null) {
            IMLog.e(th);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, Object obj) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onIntermediateImageSet(str, obj);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onRelease(String str, ImageRequest imageRequest) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onRelease(str, imageRequest);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        String message;
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onFailure(str, th);
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        LIZIZ(message, false);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onSubmit(str, obj);
        }
        if (EmojiPanelFirstFrameMobSetting.LIZ()) {
            String str2 = this.LIZ.LJIIIIZZ;
            if (C1740790vIA.LIZ() && Intrinsics.areEqual(str2, C1740790vIA.LJ)) {
                C1740790vIA.LIZIZ++;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canRecord: ");
            sb.append(C1740790vIA.LIZ());
            sb.append(", emojiCnt: ");
            sb.append(C1740790vIA.LIZIZ);
            sb.append(", emojiTypeKey: ");
            sb.append(str2);
            sb.append(", emojiTypeKeyStr: ");
            sb.append(C1740790vIA.LJ);
            IMLog.LIZIZ("EmojiPerformanceMonitor", StringBuilderCache.release(sb));
        }
    }

    public final void LIZIZ(String str, boolean z) {
        if (this.LIZ.LJIIJ) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LJFF;
        if (!EmojiPanelFirstFrameMobSetting.LIZ() || !Intrinsics.areEqual(this.LIZ.LIZ, "emoji_panel") || this.LIZ.LJII) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, this.LIZ.LIZ);
            c1849320y7DLJI.LJIL(z ? 1 : 0, "success");
            c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis, "total_duration");
            Long l = this.LIZIZ;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            }
            c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis, "first_frame_duration");
            c1849320y7DLJI.LJIL(Intrinsics.areEqual(this.LIZ.LIZJ, Boolean.TRUE) ? 1 : 0, "is_local_res");
            c1849320y7DLJI.LJJIFFI("image_type", this.LIZ.LIZLLL);
            c1849320y7DLJI.LJI(Boolean.valueOf(this.LIZJ), "isCache");
            c1849320y7DLJI.LJJIFFI("emoji_type", this.LIZ.LIZIZ);
            c1849320y7DLJI.LJIL(this.LIZ.LJ ? 1 : 0, "is_click_send");
            Boolean bool = this.LIZ.LJI;
            if (bool != null) {
                c1849320y7DLJI.LJIL(bool.booleanValue() ? 1 : 0, "is_select_page");
            }
            if (!z) {
                c1849320y7DLJI.LJJIFFI("error_msg", str);
            }
            platformAbility.getMobEvent().onEventV3("big_emoji_load_tech_mob", c1849320y7DLJI.builder());
        }
        this.LIZ.LJIIJ = true;
        if (EmojiPanelFirstFrameMobSetting.LIZ() && Intrinsics.areEqual(this.LIZ.LIZ, "emoji_panel")) {
            C1752590vbC c1752590vbC = this.LIZ;
            C1740790vIA.LIZJ(c1752590vbC.LIZIZ, c1752590vbC.LJIIIIZZ, true);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onFinalImageSet(str, obj, animatable);
        }
        LIZIZ(null, true);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
        String message;
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onFailure(str, imageRequest, th);
        }
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        LIZIZ(message, false);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onIntermediateImageSet(str, imageInfo, animatable);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZ.LJIIIZ;
        if (baseControllerListener != null) {
            baseControllerListener.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
        }
        LIZIZ(null, true);
    }
}
