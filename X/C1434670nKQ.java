package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0nKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434670nKQ {
    public static IStickerService.FaceSticker LIZJ(Sticker sticker) {
        IStickerService.FaceSticker faceSticker = new IStickerService.FaceSticker();
        if (sticker != null) {
            faceSticker.stickerId = sticker.getId();
            faceSticker.name = sticker.getName();
            C1484910odS icon = sticker.getIcon();
            ToolsUrlModel toolsUrlModel = new ToolsUrlModel();
            if (icon != null) {
                toolsUrlModel.LIZJ(icon.LIZ());
                toolsUrlModel.LIZLLL(icon.LIZIZ());
            }
            faceSticker.iconUrl = toolsUrlModel;
            faceSticker.hint = sticker.getHint();
            faceSticker.localPath = sticker.getUnzipPath();
            faceSticker.types = sticker.getTypes();
            faceSticker.extra = sticker.getExtra();
        }
        return faceSticker;
    }

    public static Sticker LIZ(IStickerService.FaceSticker faceSticker) {
        Sticker sticker = new Sticker();
        if (faceSticker != null) {
            sticker.setId(faceSticker.stickerId);
            sticker.setEffectId(String.valueOf(faceSticker.stickerId));
            sticker.setName(faceSticker.name);
            ToolsUrlModel toolsUrlModel = faceSticker.iconUrl;
            C1484910odS c1484910odS = new C1484910odS();
            if (toolsUrlModel != null) {
                c1484910odS.LIZJ(toolsUrlModel.LIZ());
                c1484910odS.LIZLLL(toolsUrlModel.LIZIZ());
            }
            sticker.setIcon(c1484910odS);
            sticker.setHint(faceSticker.hint);
            sticker.setUnzipPath(faceSticker.localPath);
            sticker.setTypes(faceSticker.types);
            sticker.setExtra(faceSticker.extra);
            sticker.setStickerPanel("livestreaming");
            sticker.setSdkExtra(faceSticker.sdkExtra);
            sticker.setRealId(String.valueOf(faceSticker.stickerId));
            sticker.setVideoUsedSticker(faceSticker.isVideoUsedSticker);
            sticker.setTags(faceSticker.tags);
            try {
                JsonObject asJsonObject = new JsonParser().parse(faceSticker.extra).getAsJsonObject();
                if (asJsonObject.has("RepelPanel")) {
                    sticker.setStickerFeature(asJsonObject.get("RepelPanel").getAsInt());
                }
                if (asJsonObject.has("is_blessing_sticker")) {
                    sticker.setBlessing(asJsonObject.get("is_blessing_sticker").getAsBoolean());
                }
                if (asJsonObject.has("Review_original_frame")) {
                    sticker.setReviewOriginalFrame(asJsonObject.get("Review_original_frame").getAsBoolean());
                    return sticker;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.StickerAdapter", "valuesOf", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return sticker;
    }

    public static Sticker LIZIZ(Effect effect) {
        C1484910odS c1484910odS;
        Sticker sticker = new Sticker();
        UrlModel iconUrl = effect.getIconUrl();
        if (iconUrl == null) {
            c1484910odS = new C1484910odS();
        } else {
            c1484910odS = new C1484910odS();
            c1484910odS.LIZJ(iconUrl.getUri());
            c1484910odS.LIZLLL(iconUrl.getUrlList());
        }
        sticker.setIcon(c1484910odS);
        sticker.setId(Long.valueOf(effect.getEffectId()).longValue());
        sticker.setRealId(effect.getId());
        sticker.setEffectId(effect.getEffectId());
        sticker.setUnzipPath(effect.getUnzipPath());
        sticker.setHint(effect.getHint());
        sticker.setDownloaded(effect.isDownloaded());
        sticker.setTags(effect.getTags());
        sticker.setTagsUpdatedAt(effect.getTagsUpdatedAt());
        sticker.setTypes(effect.getTypes());
        sticker.setName(effect.getName());
        sticker.setEffect(effect);
        sticker.setExtra(effect.getExtra());
        sticker.setStickerPanel(effect.getPanel());
        try {
            JsonObject asJsonObject = new JsonParser().parse(effect.getExtra()).getAsJsonObject();
            if (asJsonObject.has("RepelPanel")) {
                sticker.setStickerFeature(asJsonObject.get("RepelPanel").getAsInt());
            }
            if (asJsonObject.has("is_blessing_sticker")) {
                sticker.setBlessing(asJsonObject.get("is_blessing_sticker").getAsBoolean());
            }
            if (asJsonObject.has("Review_original_frame")) {
                sticker.setReviewOriginalFrame(asJsonObject.get("Review_original_frame").getAsBoolean());
                return sticker;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv3.StickerAdapter", "valuesOf", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sticker;
    }
}
