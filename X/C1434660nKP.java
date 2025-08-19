package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0nKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434660nKP {
    public static Single<Sticker> LIZJ(final Effect effect) {
        return Single.create(new SingleOnSubscribe() { // from class: X.0nKU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                singleEmitter.onSuccess(C1434660nKP.LIZIZ(effect));
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
    }

    public static Single<List<Sticker>> LJ(final List<Effect> list) {
        return Single.create(new SingleOnSubscribe() { // from class: X.0GD5
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(list2.size());
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(C1434660nKP.LIZIZ((Effect) it.next()));
                }
                singleEmitter.onSuccess(arrayList);
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
    }

    public static Effect LIZ(Sticker sticker) {
        UrlModel urlModel;
        if (sticker.getEffect() != null) {
            return sticker.getEffect();
        }
        Effect effect = new Effect();
        effect.setId(sticker.getRealId());
        effect.setEffectId(sticker.getEffectId());
        C1484910odS icon = sticker.getIcon();
        if (icon == null) {
            urlModel = new UrlModel();
        } else {
            urlModel = new UrlModel();
            urlModel.setUri(icon.LIZ());
            urlModel.setUrlList(icon.LIZIZ());
        }
        effect.setIconUrl(urlModel);
        effect.setUnzipPath(sticker.getUnzipPath());
        effect.setHint(sticker.getHint());
        effect.setTags(sticker.getTags());
        effect.setDownloaded(sticker.isDownloaded());
        effect.setEffectId(sticker.getEffectId());
        String tagsUpdatedAt = sticker.getTagsUpdatedAt();
        if (tagsUpdatedAt != null) {
            effect.setTagsUpdatedAt(tagsUpdatedAt);
        }
        effect.setExtra(sticker.getExtra());
        effect.setTypes(sticker.getTypes());
        String sdkExtra = sticker.getSdkExtra();
        if (sdkExtra != null) {
            effect.setSdkExtra(sdkExtra);
        }
        return effect;
    }

    public static Sticker LIZIZ(Effect effect) {
        C1484910odS c1484910odS;
        SystemClock.uptimeMillis();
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
        sticker.setResourceId(effect.getResourceId());
        sticker.setEffectId(effect.getEffectId());
        sticker.setUnzipPath(effect.getUnzipPath());
        sticker.setHint(effect.getHint());
        sticker.setDownloaded(effect.isDownloaded());
        sticker.setTags(effect.getTags());
        String tagsUpdatedAt = effect.getTagsUpdatedAt();
        if (tagsUpdatedAt != null) {
            sticker.setTagsUpdatedAt(tagsUpdatedAt);
        }
        sticker.setTypes(effect.getTypes());
        sticker.setName(effect.getName());
        sticker.setEffect(effect);
        sticker.setExtra(effect.getExtra());
        sticker.setComposerConfigList(C1434680nKR.LIZIZ(effect.getExtra()));
        if (sticker.getEffect() != null) {
            sticker.setStickerPanel(sticker.getEffect().getPanel());
        }
        String sdkExtra = effect.getSdkExtra();
        if (sdkExtra != null) {
            sticker.setSdkExtra(sdkExtra);
        }
        LJII(sticker);
        LJIIIIZZ(sticker);
        C1434680nKR.LIZJ(sticker.getEffect(), sticker);
        return sticker;
    }

    public static void LJII(Sticker sticker) {
        if (sticker == null) {
            return;
        }
        if (StringUtils.isEmpty(sticker.getExtra())) {
            if (C1431860nFt.LIZJ.equals(sticker.getStickerPanel()) || C1431860nFt.LJ.equals(sticker.getStickerPanel()) || "live_camera_move".equals(sticker.getStickerPanel())) {
                sticker.getCoexistGroup().addAll(Arrays.asList(1, 2));
                return;
            }
            return;
        }
        try {
            JsonObject asJsonObject = new JsonParser().parse(sticker.getExtra()).getAsJsonObject();
            if (asJsonObject.has("RepelPanel")) {
                sticker.setStickerFeature(asJsonObject.get("RepelPanel").getAsInt());
            }
            if (asJsonObject.has("disableEffectPreview")) {
                sticker.setDisableEffectPreview(asJsonObject.get("disableEffectPreview").getAsInt());
            }
            if (asJsonObject.has("is_blessing_sticker")) {
                sticker.setBlessing(asJsonObject.get("is_blessing_sticker").getAsBoolean());
            }
            if (asJsonObject.has("game")) {
                sticker.setGame(asJsonObject.get("game").getAsBoolean());
            }
            if (asJsonObject.has("video_tag")) {
                sticker.setVideoTag(asJsonObject.get("video_tag").getAsString());
            }
            if (asJsonObject.has("beautyConfig")) {
                List<C1434790nKc> list = (List) GsonHelper.get().fromJson(new JsonParser().parse(asJsonObject.get("beautyConfig").getAsString()).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<C1434790nKc>>() { // from class: X.0nKZ
                }.getType());
                sticker.setComposerConfigList(list);
                Iterator<C1434790nKc> it = list.iterator();
                while (it.hasNext()) {
                    sticker.getUpdateKeys().add(it.next().LJFF());
                }
            }
            if (LiveEffectSettings.LIVE_ENABLE_STICKER_BEAUTY_TEMPLATE.getValue().booleanValue() && asJsonObject.has("styleType")) {
                sticker.setStyleType(asJsonObject.get("styleType").getAsInt());
            }
            if (C1431860nFt.LIZJ.equals(sticker.getStickerPanel()) || C1431860nFt.LJ.equals(sticker.getStickerPanel()) || "live_camera_move".equals(sticker.getStickerPanel())) {
                LJFF(asJsonObject, sticker);
            }
            if (asJsonObject.has("Review_original_frame")) {
                sticker.setReviewOriginalFrame(asJsonObject.get("Review_original_frame").getAsBoolean());
            }
            if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue() && asJsonObject.has("forbidden_linkage_share")) {
                sticker.setDisableEffectLink(asJsonObject.get("forbidden_linkage_share").getAsBoolean());
            }
            if (asJsonObject.has("enable_customize_duration")) {
                sticker.setHasCustomizeDurationConfigFromLoki(true);
                sticker.setEnableCustomizeDurationFromLoki(asJsonObject.get("enable_customize_duration").getAsBoolean());
            }
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_EXTRA_TIPS.getValue().booleanValue() && asJsonObject.has("tip_text")) {
                Sticker.EffectTipsInfo effectTipsInfo = new Sticker.EffectTipsInfo();
                effectTipsInfo.LIZJ(asJsonObject.get("tip_text").getAsString());
                if (asJsonObject.has("jump_url")) {
                    effectTipsInfo.LIZIZ(asJsonObject.get("jump_url").getAsString());
                }
                sticker.setEffectExtraTipsInfo(effectTipsInfo);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.st.LiveEffectStickerUtils", "stiextmod", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIIIZZ(Sticker sticker) {
        if (!StringUtils.isEmpty(sticker.getSdkExtra())) {
            sticker.setSdkExtraModel((C1433490nIW) GsonProtectorUtils.fromJson(GsonHelper.get(), sticker.getSdkExtra(), C1433490nIW.class));
            try {
                if (sticker.getSdkExtra() != null) {
                    JsonObject asJsonObject = new JsonParser().parse(sticker.getSdkExtra()).getAsJsonObject();
                    if (asJsonObject.has("live_custom_data")) {
                        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("live_custom_data");
                        if (asJsonObject2.has("aigc_info")) {
                            sticker.setAigcEffectInfo((Sticker.AigcEffectInfo) GsonHelper.get().fromJson(asJsonObject2.getAsJsonObject("aigc_info"), new TypeToken<Sticker.AigcEffectInfo>() { // from class: X.0nKd
                            }.getType()));
                        }
                        if (asJsonObject2.has("interact_info")) {
                            sticker.setInteractRules(asJsonObject2.getAsJsonObject("interact_info").toString());
                        }
                        if (asJsonObject2.has("effect_tips")) {
                            sticker.setEffectTipsInfo((Sticker.EffectTipsInfo) GsonHelper.get().fromJson(asJsonObject2.getAsJsonObject("effect_tips"), new TypeToken<Sticker.EffectTipsInfo>() { // from class: X.0nFn
                            }.getType()));
                        }
                    }
                    if (asJsonObject.has("attachment_effect")) {
                        List list = (List) GsonHelper.get().fromJson(asJsonObject.getAsJsonArray("attachment_effect").toString(), new TypeToken<List<C1433190nI2>>() { // from class: X.0FfS
                        }.getType());
                        if (!list.isEmpty()) {
                            sticker.setMvBindStickerInfo((C1433190nI2) list.get(0));
                        }
                    }
                    if (asJsonObject.has("enable_customize_duration")) {
                        sticker.setEnableCustomizeDurationFromExtra(asJsonObject.get("enable_customize_duration").getAsBoolean());
                    }
                    if (asJsonObject.has("effect_duration")) {
                        sticker.setDefaultDuration(asJsonObject.get("effect_duration").getAsLong());
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ef.st.LiveEffectStickerUtils", "stisdextmod", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("stickerSdkExtraToModel", th);
            }
        }
    }

    public static boolean LJI(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                if (asJsonObject.has(str2)) {
                    return asJsonObject.get(str2).getAsBoolean();
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ef.st.LiveEffectStickerUtils", "hastiexfla", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static void LJFF(JsonObject jsonObject, Sticker sticker) {
        boolean z;
        boolean z2;
        if (jsonObject.has("gift_sticker") && jsonObject.get("gift_sticker").getAsBoolean()) {
            z = true;
        } else {
            z = false;
        }
        if (jsonObject.has("gift_sticker_repel_high") && jsonObject.get("gift_sticker_repel_high").getAsBoolean()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || z2) {
            sticker.getCoexistGroup().clear();
            sticker.getCoexistGroup().addAll(Arrays.asList(1, 2));
            if (z2) {
                sticker.setHighCost(true);
            }
        }
    }

    public static Sticker LIZLLL(Effect effect, String str) {
        C1484910odS c1484910odS;
        SystemClock.uptimeMillis();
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
        sticker.setResourceId(effect.getResourceId());
        sticker.setEffectId(effect.getEffectId());
        sticker.setUnzipPath(effect.getUnzipPath());
        sticker.setHint(effect.getHint());
        sticker.setDownloaded(effect.isDownloaded());
        sticker.setTags(effect.getTags());
        String tagsUpdatedAt = effect.getTagsUpdatedAt();
        if (tagsUpdatedAt != null) {
            sticker.setTagsUpdatedAt(tagsUpdatedAt);
        }
        sticker.setTypes(effect.getTypes());
        sticker.setName(effect.getName());
        sticker.setEffect(effect);
        sticker.setExtra(effect.getExtra());
        sticker.setComposerConfigList(C1434680nKR.LIZIZ(effect.getExtra()));
        if (str != null && !str.isEmpty()) {
            sticker.setStickerPanel(str);
        } else if (sticker.getEffect() != null) {
            sticker.setStickerPanel(sticker.getEffect().getPanel());
        }
        String sdkExtra = effect.getSdkExtra();
        if (sdkExtra != null) {
            sticker.setSdkExtra(sdkExtra);
        }
        LJII(sticker);
        LJIIIIZZ(sticker);
        C1434680nKR.LIZJ(sticker.getEffect(), sticker);
        return sticker;
    }
}
