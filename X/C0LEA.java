package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.composer.edit.BasicConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigCompat;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CommonSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.LyricSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MentionSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PoiSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Sticker;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.creation.base.User;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.CustomStickerConfig;
import com.ss.ugc.aweme.sticker.InfoStickerConfig;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import com.ss.ugc.aweme.sticker.MentionStickerConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import com.ss.ugc.aweme.sticker.PoiStickerConfig;
import com.ss.ugc.aweme.sticker.StickerAlign;
import com.ss.ugc.aweme.sticker.TextStickerExtra;
import com.ss.ugc.aweme.sticker.TextStickerExtraType;
import com.ss.ugc.aweme.sticker.TextStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0LEA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LEA {
    public static final float LJIIJ(int i) {
        return C1102804Cx.LIZIZ(r2, i) / C2317371Fga.LIZ.getResources().getDisplayMetrics().scaledDensity;
    }

    public static final C0LEG LJIILIIL(CustomSticker customSticker) {
        Intrinsics.checkNotNullParameter(customSticker, "<this>");
        C0LEG c0leg = new C0LEG(new CustomStickerConfig(LJIIJJI(customSticker), CollectionsKt__CollectionsKt.mutableListOf(customSticker.getPath()), null, null, null));
        c0leg.LIZLLL = customSticker.getExtra();
        Pair<Float, Float> normalizedSize = customSticker.getNormalizedSize();
        Intrinsics.checkNotNullParameter(normalizedSize, "<set-?>");
        c0leg.LIZIZ = normalizedSize;
        return c0leg;
    }

    public static final LyricStickerConfigCompat LJIILLIIL(LyricStickerConfig lyricStickerConfig) {
        Intrinsics.checkNotNullParameter(lyricStickerConfig, "<this>");
        LyricStickerConfigCompat lyricStickerConfigCompat = new LyricStickerConfigCompat(new BasicConfigCompat(), null);
        lyricStickerConfigCompat.setBasic(lyricStickerConfig.getBasic());
        lyricStickerConfigCompat.setEffectIdentifer(lyricStickerConfig.getEffectIdentifer());
        lyricStickerConfigCompat.setMusicId(lyricStickerConfig.getMusicId());
        lyricStickerConfigCompat.setExtra(lyricStickerConfig.getExtra());
        lyricStickerConfigCompat.setExtra2(lyricStickerConfig.getExtra2());
        lyricStickerConfigCompat.setExtra3(lyricStickerConfig.getExtra3());
        return lyricStickerConfigCompat;
    }

    public static final C0G9D LJIIZILJ(LyricSticker lyricSticker) {
        Intrinsics.checkNotNullParameter(lyricSticker, "<this>");
        BasicConfig basicConfigLJIIJJI = LJIIJJI(lyricSticker);
        String effectId = lyricSticker.getEffectId();
        if (effectId == null) {
            effectId = "";
        }
        C0G9D c0g9d = new C0G9D(new LyricStickerConfig(basicConfigLJIIJJI, effectId, null, null, null, null), lyricSticker.getMusicId());
        c0g9d.LIZLLL = lyricSticker.getExtra();
        return c0g9d;
    }

    public static final C0L99 LJIJ(MentionSticker mentionSticker) {
        User user;
        Intrinsics.checkNotNullParameter(mentionSticker, "<this>");
        BasicConfig basicConfigLJIIL = LJIIL(mentionSticker);
        com.ss.android.ugc.aweme.services.social.composer.slabs.User user2 = mentionSticker.getUser();
        if (user2 != null) {
            user = new User(user2.getUserId(), user2.getSecUserId(), user2.getNickname(), (int) user2.getFollowStatus());
        } else {
            user = new User("", "", "", 0);
        }
        return new C0L99(new MentionStickerConfig(basicConfigLJIIL, user));
    }

    public static final List<TextExtraStruct> LJIIIZ(List<TextStickerExtra> list) {
        int i;
        String userId;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (TextStickerExtra textStickerExtra : list) {
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            int followStatus = 0;
            if (textStickerExtra.getType() == TextStickerExtraType.HashTag) {
                i = 1;
            } else {
                i = 0;
            }
            textExtraStruct.setType(i);
            textExtraStruct.setStart(textStickerExtra.getStart());
            textExtraStruct.setEnd(textStickerExtra.getEnd());
            textExtraStruct.setHashTagName(textStickerExtra.getHashtag());
            User user = textStickerExtra.getUser();
            String secUserId = null;
            if (user != null) {
                userId = user.getUserId();
            } else {
                userId = null;
            }
            textExtraStruct.setUserId(userId);
            User user2 = textStickerExtra.getUser();
            if (user2 != null) {
                secUserId = user2.getSecUserId();
            }
            textExtraStruct.setSecUid(secUserId);
            User user3 = textStickerExtra.getUser();
            if (user3 != null) {
                followStatus = user3.getFollowStatus();
            }
            textExtraStruct.setUserUserFollowStatus(followStatus);
            arrayList.add(textExtraStruct);
        }
        return arrayList;
    }

    public static final BasicConfig LJIIJJI(CommonSticker commonSticker) {
        Intrinsics.checkNotNullParameter(commonSticker, "<this>");
        return new BasicConfig(new NormalizedLocation(commonSticker.getOffset().getFirst().floatValue(), commonSticker.getOffset().getSecond().floatValue(), commonSticker.getScale(), commonSticker.getRotate(), null, null, null), new GestureSupport(commonSticker.getInteractive(), commonSticker.getInteractive(), commonSticker.getInteractive(), commonSticker.getInteractive(), 1, null, null), commonSticker.getDeletable(), commonSticker.getInteractive(), "", 0.0f, commonSticker.getLayerWeight(), Integer.valueOf(commonSticker.getStartTime()), Integer.valueOf(commonSticker.getEndTime()), null, null);
    }

    public static final BasicConfig LJIIL(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "<this>");
        return new BasicConfig(new NormalizedLocation(sticker.getOffset().getFirst().floatValue(), sticker.getOffset().getSecond().floatValue(), sticker.getScale(), sticker.getRotate(), null, null, null), new GestureSupport(true, true, true, true, 1, null, null), sticker.getDeletable(), sticker.getInteractive(), "", 0.0f, sticker.getLayerWeight(), null, null, null, null);
    }

    public static final InfoStickerConfigCompat LJIILJJIL(InfoStickerConfig infoStickerConfig) {
        Intrinsics.checkNotNullParameter(infoStickerConfig, "<this>");
        InfoStickerConfigCompat infoStickerConfigCompat = new InfoStickerConfigCompat(new BasicConfigCompat(), null);
        infoStickerConfigCompat.setBasic(infoStickerConfig.getBasic());
        infoStickerConfigCompat.setEffectIdentifer(infoStickerConfig.getEffectIdentifer());
        infoStickerConfigCompat.setAnimIdentifer(infoStickerConfig.getAnimIdentifer());
        infoStickerConfigCompat.setAnimDuration(infoStickerConfig.getAnimDuration());
        infoStickerConfigCompat.setAnimLoop(infoStickerConfig.getAnimLoop());
        infoStickerConfigCompat.setExtra(infoStickerConfig.getExtra());
        infoStickerConfigCompat.setExtra2(infoStickerConfig.getExtra2());
        infoStickerConfigCompat.setExtra3(infoStickerConfig.getExtra3());
        return infoStickerConfigCompat;
    }

    public static final C0G9A LJIILL(InfoSticker infoSticker) {
        Intrinsics.checkNotNullParameter(infoSticker, "<this>");
        BasicConfig basicConfigLJIIJJI = LJIIJJI(infoSticker);
        String effectId = infoSticker.getEffectId();
        if (effectId == null) {
            effectId = "";
        }
        C0G9A c0g9a = new C0G9A(new InfoStickerConfig(basicConfigLJIIJJI, effectId, infoSticker.getInEffectId(), Integer.valueOf(infoSticker.getInDuration()), Boolean.valueOf(infoSticker.isAnimationLoop()), infoSticker.getExtra(), infoSticker.getExtra2(), infoSticker.getExtra3()));
        c0g9a.LIZLLL = infoSticker.getExtra();
        c0g9a.LJ = infoSticker.getExtra2();
        c0g9a.LJFF = infoSticker.getExtra3();
        return c0g9a;
    }

    public static final StickerItemModel LJII(C0G9D c0g9d) {
        String extra;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(c0g9d, "<this>");
        Effect effect = c0g9d.LIZ;
        if (effect == null) {
            return null;
        }
        String effect_id = effect.getEffect_id();
        String unzipPath = effect.getUnzipPath();
        if (TextUtils.isEmpty(c0g9d.LIZLLL)) {
            extra = effect.getExtra();
        } else {
            extra = c0g9d.LIZLLL;
        }
        int layerIndex = c0g9d.LJI.getBasic().getLayerIndex();
        Integer startTime = c0g9d.LJI.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = c0g9d.LJI.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel(effect_id, unzipPath, extra, layerIndex, false, iIntValue, iIntValue2, 3);
        stickerItemModel.currentOffsetX = c0g9d.LJI.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = c0g9d.LJI.getBasic().getLocation().getY();
        stickerItemModel.normalizedWidth = c0g9d.LIZIZ.getFirst().floatValue();
        stickerItemModel.normalizedHeight = c0g9d.LIZIZ.getSecond().floatValue();
        stickerItemModel.rotateAngle = c0g9d.LJI.getBasic().getLocation().getRotation();
        stickerItemModel.scale = c0g9d.LJI.getBasic().getLocation().getScale();
        stickerItemModel.deletable = c0g9d.LIZJ;
        stickerItemModel.isEnableInteraction = c0g9d.LJI.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        stickerItemModel.extra2 = c0g9d.LJ;
        stickerItemModel.extra3 = c0g9d.LJFF;
        stickerItemModel.type = 3;
        stickerItemModel.mLyricColor = c0g9d.LJIIIIZZ;
        stickerItemModel.mLyricInfo = c0g9d.LJIIIZ;
        stickerItemModel.mLyricStartTime = c0g9d.LJIIJ;
        stickerItemModel.mLyricFontPath = c0g9d.LJIIJJI;
        return stickerItemModel;
    }

    public static final C0G9C LJIJI(PoiSticker poiSticker) {
        Intrinsics.checkNotNullParameter(poiSticker, "<this>");
        return new C0G9C(new PoiStickerConfig(new BasicConfig(new NormalizedLocation(poiSticker.getOffset().getFirst().floatValue(), poiSticker.getOffset().getSecond().floatValue(), poiSticker.getScale(), poiSticker.getRotate(), null, null, null), new GestureSupport(poiSticker.getInteractive(), poiSticker.getInteractive(), poiSticker.getInteractive(), poiSticker.getInteractive(), 1, null, null), poiSticker.getDeletable(), poiSticker.getInteractive(), "", 0.0f, poiSticker.getLayerWeight(), Integer.valueOf(poiSticker.getStartTime()), Integer.valueOf(poiSticker.getEndTime()), null, null), poiSticker.getPoiId(), poiSticker.getPoiName(), poiSticker.getStyleEffectIds()), poiSticker.getPoiStruct());
    }

    public static final StickerItemModel LIZ(InfoStickerConfigCompat infoStickerConfigCompat) {
        Effect effect;
        int layerIndex;
        String extra;
        int iIntValue;
        int iIntValue2;
        String unzipPath = null;
        if (infoStickerConfigCompat == null || (effect = infoStickerConfigCompat.getEffect()) == null) {
            return null;
        }
        if (infoStickerConfigCompat.getBasic().getLayerIndex() == 0) {
            layerIndex = 20000;
        } else {
            layerIndex = infoStickerConfigCompat.getBasic().getLayerIndex();
        }
        String effect_id = effect.getEffect_id();
        String unzipPath2 = effect.getUnzipPath();
        String extra2 = infoStickerConfigCompat.getExtra();
        boolean zBooleanValue = true;
        int iIntValue3 = 0;
        if (extra2 != null && !StringsKt__StringsKt.isBlank(extra2)) {
            extra = infoStickerConfigCompat.getExtra();
        } else {
            extra = effect.getExtra();
        }
        Integer startTime = infoStickerConfigCompat.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = infoStickerConfigCompat.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 30000;
        }
        StickerItemModel stickerItemModel = new StickerItemModel(effect_id, unzipPath2, extra, layerIndex, false, iIntValue, iIntValue2, 0);
        stickerItemModel.currentOffsetX = infoStickerConfigCompat.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = infoStickerConfigCompat.getBasic().getLocation().getY();
        NormalizedSize normalizedSize = infoStickerConfigCompat.getBasic().getNormalizedSize();
        if (normalizedSize == null) {
            normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        }
        stickerItemModel.normalizedWidth = normalizedSize.getWidth();
        stickerItemModel.normalizedHeight = normalizedSize.getHeight();
        stickerItemModel.rotateAngle = infoStickerConfigCompat.getBasic().getLocation().getRotation();
        stickerItemModel.scale = infoStickerConfigCompat.getBasic().getLocation().getScale();
        stickerItemModel.deletable = infoStickerConfigCompat.getBasic().getDeletable();
        stickerItemModel.isEnableInteraction = infoStickerConfigCompat.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        stickerItemModel.extra2 = infoStickerConfigCompat.getExtra2();
        stickerItemModel.extra3 = infoStickerConfigCompat.getExtra3();
        stickerItemModel.inStickerId = infoStickerConfigCompat.getAnimIdentifer();
        Effect animEffect = infoStickerConfigCompat.getAnimEffect();
        if (animEffect != null) {
            unzipPath = animEffect.getUnzipPath();
        }
        stickerItemModel.inPath = unzipPath;
        Integer animDuration = infoStickerConfigCompat.getAnimDuration();
        if (animDuration != null) {
            iIntValue3 = animDuration.intValue();
        }
        stickerItemModel.inDuration = iIntValue3;
        Boolean animLoop = infoStickerConfigCompat.getAnimLoop();
        if (animLoop != null) {
            zBooleanValue = animLoop.booleanValue();
        }
        stickerItemModel.isAnimationLoop = zBooleanValue;
        stickerItemModel.enablePan = infoStickerConfigCompat.getBasic().getGestureSupport().getPan();
        stickerItemModel.enableScale = infoStickerConfigCompat.getBasic().getGestureSupport().getPinch();
        stickerItemModel.enableRotate = infoStickerConfigCompat.getBasic().getGestureSupport().getRotate();
        return stickerItemModel;
    }

    public static final StickerItemModel LIZIZ(LyricStickerConfigCompat lyricStickerConfigCompat) {
        Effect effect;
        String extra;
        int iIntValue;
        int iIntValue2;
        if (lyricStickerConfigCompat == null || (effect = lyricStickerConfigCompat.getEffect()) == null) {
            return null;
        }
        String effect_id = effect.getEffect_id();
        String unzipPath = effect.getUnzipPath();
        String extra2 = lyricStickerConfigCompat.getExtra();
        if (extra2 != null && !StringsKt__StringsKt.isBlank(extra2)) {
            extra = lyricStickerConfigCompat.getExtra();
            if (extra == null) {
                extra = new String();
            }
        } else {
            extra = effect.getExtra();
        }
        int layerIndex = lyricStickerConfigCompat.getBasic().getLayerIndex();
        Integer startTime = lyricStickerConfigCompat.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = lyricStickerConfigCompat.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel(effect_id, unzipPath, extra, layerIndex, false, iIntValue, iIntValue2, 3);
        stickerItemModel.currentOffsetX = lyricStickerConfigCompat.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = lyricStickerConfigCompat.getBasic().getLocation().getY();
        NormalizedSize normalizedSize = lyricStickerConfigCompat.getBasic().getNormalizedSize();
        if (normalizedSize == null) {
            normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        }
        stickerItemModel.normalizedWidth = normalizedSize.getWidth();
        stickerItemModel.normalizedHeight = normalizedSize.getHeight();
        stickerItemModel.rotateAngle = lyricStickerConfigCompat.getBasic().getLocation().getRotation();
        stickerItemModel.scale = lyricStickerConfigCompat.getBasic().getLocation().getScale();
        stickerItemModel.deletable = lyricStickerConfigCompat.getBasic().getDeletable();
        stickerItemModel.isEnableInteraction = lyricStickerConfigCompat.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        stickerItemModel.extra2 = lyricStickerConfigCompat.getExtra2();
        stickerItemModel.extra3 = lyricStickerConfigCompat.getExtra3();
        stickerItemModel.type = 3;
        stickerItemModel.mLyricColor = lyricStickerConfigCompat.getLyricColor();
        stickerItemModel.mLyricInfo = lyricStickerConfigCompat.getLyricInfo();
        stickerItemModel.mLyricFontPath = "";
        stickerItemModel.mLyricStartTime = lyricStickerConfigCompat.getPreviewStartTime();
        stickerItemModel.enablePan = lyricStickerConfigCompat.getBasic().getGestureSupport().getPan();
        stickerItemModel.enableScale = lyricStickerConfigCompat.getBasic().getGestureSupport().getPinch();
        stickerItemModel.enableRotate = lyricStickerConfigCompat.getBasic().getGestureSupport().getRotate();
        return stickerItemModel;
    }

    public static final StickerItemModel LJ(PoiStickerConfig poiStickerConfig) {
        boolean z;
        int iIntValue;
        Intrinsics.checkNotNullParameter(poiStickerConfig, "<this>");
        String poiName = poiStickerConfig.getPoiName();
        int iIntValue2 = 0;
        if (poiName != null && poiName.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || poiStickerConfig.getStyleEffectIds().isEmpty()) {
            return null;
        }
        int layerIndex = poiStickerConfig.getBasic().getLayerIndex();
        Integer startTime = poiStickerConfig.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = poiStickerConfig.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        }
        StickerItemModel stickerItemModel = new StickerItemModel("", "", "", layerIndex, false, iIntValue, iIntValue2, -1);
        stickerItemModel.type = -1;
        stickerItemModel.currentOffsetX = poiStickerConfig.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = poiStickerConfig.getBasic().getLocation().getY();
        NormalizedSize normalizedSize = poiStickerConfig.getBasic().getNormalizedSize();
        if (normalizedSize == null) {
            normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        }
        stickerItemModel.w = normalizedSize.getWidth();
        stickerItemModel.h = normalizedSize.getHeight();
        stickerItemModel.deletable = poiStickerConfig.getBasic().getDeletable();
        stickerItemModel.rotateAngle = poiStickerConfig.getBasic().getLocation().getRotation();
        stickerItemModel.scale = poiStickerConfig.getBasic().getLocation().getScale();
        stickerItemModel.deletable = poiStickerConfig.getBasic().getDeletable();
        stickerItemModel.isEnableInteraction = poiStickerConfig.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        PoiStruct poiStruct = new PoiStruct();
        poiStruct.poiName = poiStickerConfig.getPoiName();
        poiStruct.poiId = poiStickerConfig.getPoiId();
        stickerItemModel.enablePan = poiStickerConfig.getBasic().getGestureSupport().getPan();
        stickerItemModel.enableScale = poiStickerConfig.getBasic().getGestureSupport().getPinch();
        stickerItemModel.enableRotate = poiStickerConfig.getBasic().getGestureSupport().getRotate();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("poi_struct", CreativeNetworkFactory.LIZLLL().toJson(poiStruct));
            jSONObject.putOpt("style_effect_ids", CreativeNetworkFactory.LIZLLL().toJson(poiStickerConfig.getStyleEffectIds()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.uti.sti16", "con1tstiitmod", "java/lang/Exception", ProfileManager.VERSION);
        }
        stickerItemModel.extra2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        return stickerItemModel;
    }

    public static final StickerItemModel LJI(C0G9A c0g9a) {
        String extra;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(c0g9a, "<this>");
        Effect effect = c0g9a.LIZ;
        String unzipPath = null;
        if (effect == null) {
            return null;
        }
        String effect_id = effect.getEffect_id();
        String unzipPath2 = effect.getUnzipPath();
        if (TextUtils.isEmpty(c0g9a.LIZLLL)) {
            extra = effect.getExtra();
        } else {
            extra = c0g9a.LIZLLL;
        }
        int layerIndex = c0g9a.LJI.getBasic().getLayerIndex();
        Integer startTime = c0g9a.LJI.getBasic().getStartTime();
        int iIntValue3 = 0;
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = c0g9a.LJI.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel(effect_id, unzipPath2, extra, layerIndex, false, iIntValue, iIntValue2, 0);
        stickerItemModel.currentOffsetX = c0g9a.LJI.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = c0g9a.LJI.getBasic().getLocation().getY();
        stickerItemModel.normalizedWidth = c0g9a.LIZIZ.getFirst().floatValue();
        stickerItemModel.normalizedHeight = c0g9a.LIZIZ.getSecond().floatValue();
        stickerItemModel.rotateAngle = c0g9a.LJI.getBasic().getLocation().getRotation();
        stickerItemModel.scale = c0g9a.LJI.getBasic().getLocation().getScale();
        stickerItemModel.deletable = c0g9a.LIZJ;
        stickerItemModel.isEnableInteraction = c0g9a.LJI.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        stickerItemModel.extra2 = c0g9a.LJ;
        stickerItemModel.extra3 = c0g9a.LJFF;
        stickerItemModel.inStickerId = c0g9a.LJI.getAnimIdentifer();
        Effect effect2 = c0g9a.LJII;
        if (effect2 != null) {
            unzipPath = effect2.getUnzipPath();
        }
        stickerItemModel.inPath = unzipPath;
        Integer animDuration = c0g9a.LJI.getAnimDuration();
        if (animDuration != null) {
            iIntValue3 = animDuration.intValue();
        }
        stickerItemModel.inDuration = iIntValue3;
        Boolean animLoop = c0g9a.LJI.getAnimLoop();
        if (animLoop != null) {
            zBooleanValue = animLoop.booleanValue();
        } else {
            zBooleanValue = true;
        }
        stickerItemModel.isAnimationLoop = zBooleanValue;
        return stickerItemModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0LE5 LJIJJ(com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker r24) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LEA.LJIJJ(com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker):X.0LE5");
    }

    public static final StickerItemModel LJFF(C0LEG c0leg, Pair<Integer, Integer> pair) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(c0leg, "<this>");
        String str = c0leg.LJI.getImagePathList().get(0);
        int layerIndex = c0leg.LJI.getBasic().getLayerIndex();
        Integer startTime = c0leg.LJI.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = c0leg.LJI.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel("476219", str, "", layerIndex, false, iIntValue, iIntValue2, 11);
        stickerItemModel.currentOffsetX = c0leg.LJI.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = c0leg.LJI.getBasic().getLocation().getY();
        stickerItemModel.w = c0leg.LIZIZ.getFirst().floatValue();
        stickerItemModel.h = c0leg.LIZIZ.getSecond().floatValue();
        int iIntValue4 = 1;
        if (pair != null) {
            iIntValue3 = pair.getSecond().intValue();
        } else {
            iIntValue3 = 1;
        }
        float f = iIntValue3 * stickerItemModel.h;
        if (pair != null) {
            iIntValue4 = pair.getFirst().intValue();
        }
        stickerItemModel.ratio = f / (iIntValue4 * stickerItemModel.w);
        stickerItemModel.rotateAngle = c0leg.LJI.getBasic().getLocation().getRotation();
        stickerItemModel.scale = c0leg.LJI.getBasic().getLocation().getScale();
        stickerItemModel.deletable = c0leg.LIZJ;
        stickerItemModel.isEnableInteraction = c0leg.LJI.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        return stickerItemModel;
    }

    public static final StickerItemModel LIZLLL(CustomStickerConfig customStickerConfig, Pair<Integer, Integer> pair) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (customStickerConfig == null) {
            return null;
        }
        String str = customStickerConfig.getImagePathList().get(0);
        int layerIndex = customStickerConfig.getBasic().getLayerIndex();
        Integer startTime = customStickerConfig.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        Integer endTime = customStickerConfig.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        StickerItemModel stickerItemModel = new StickerItemModel("476219", str, "", layerIndex, false, iIntValue, iIntValue2, 11);
        stickerItemModel.currentOffsetX = customStickerConfig.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = customStickerConfig.getBasic().getLocation().getY();
        NormalizedSize normalizedSize = customStickerConfig.getBasic().getNormalizedSize();
        if (normalizedSize == null) {
            normalizedSize = new NormalizedSize(-1.0f, -1.0f);
        }
        stickerItemModel.w = normalizedSize.getWidth();
        stickerItemModel.h = normalizedSize.getHeight();
        int iIntValue4 = 1;
        if (pair != null) {
            iIntValue3 = pair.getSecond().intValue();
        } else {
            iIntValue3 = 1;
        }
        float f = iIntValue3 * stickerItemModel.h;
        if (pair != null) {
            iIntValue4 = pair.getFirst().intValue();
        }
        stickerItemModel.ratio = f / (iIntValue4 * stickerItemModel.w);
        stickerItemModel.rotateAngle = customStickerConfig.getBasic().getLocation().getRotation();
        stickerItemModel.scale = customStickerConfig.getBasic().getLocation().getScale();
        stickerItemModel.deletable = customStickerConfig.getBasic().getDeletable();
        stickerItemModel.isEnableInteraction = customStickerConfig.getBasic().getGestureSupport().getTap();
        stickerItemModel.uiStartTime = stickerItemModel.startTime;
        stickerItemModel.uiEndTime = stickerItemModel.endTime;
        stickerItemModel.enablePan = customStickerConfig.getBasic().getGestureSupport().getPan();
        stickerItemModel.enableScale = customStickerConfig.getBasic().getGestureSupport().getPinch();
        stickerItemModel.enableRotate = customStickerConfig.getBasic().getGestureSupport().getRotate();
        return stickerItemModel;
    }

    public static final StickerItemModel LIZJ(TextStickerConfigCompat textStickerConfigCompat, Pair<Integer, Integer> pair) throws NumberFormatException {
        int i;
        int value;
        int value2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        float x;
        float fFloatValue;
        List<TextExtraStruct> listLIZ;
        if (textStickerConfigCompat == null) {
            return null;
        }
        TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
        textStickerData.setTextStr(textStickerConfigCompat.getText());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String textStr = textStickerData.getTextStr();
        String str = "";
        if (textStr == null) {
            textStr = "";
        }
        linkedHashMap.put(new TextStickerString(textStr), new ArrayList());
        String textStr2 = textStickerData.getTextStr();
        if (textStr2 != null) {
            str = textStr2;
        }
        Pair pair2 = new Pair(str, new ArrayList());
        textStickerData.setTextWrapList(CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(linkedHashMap, pair2, ((String) pair2.getFirst()).length(), false, false)));
        textStickerData.setFontSize((int) LJIIJ((int) textStickerConfigCompat.getFontSize()));
        if (textStickerConfigCompat.getColor() == null) {
            textStickerData.setColor(-1);
        } else {
            String color = textStickerConfigCompat.getColor();
            if (color != null) {
                i = Integer.parseInt(color);
            } else {
                i = 0;
            }
            textStickerData.setColor(i);
        }
        textStickerData.setFontType(textStickerConfigCompat.getFontName());
        StickerAlign align = textStickerConfigCompat.getAlign();
        int i2 = 2;
        if (align != null) {
            value = align.getValue();
        } else {
            value = 2;
        }
        textStickerData.setAlign(value);
        TextStyle textStyle = textStickerConfigCompat.getTextStyle();
        if (textStyle != null) {
            value2 = textStyle.getValue();
        } else {
            value2 = 0;
        }
        textStickerData.setBgMode(value2);
        Integer startTime = textStickerConfigCompat.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        textStickerData.setStartTime(iIntValue);
        Integer endTime = textStickerConfigCompat.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        textStickerData.setEndTime(iIntValue2);
        Integer startTime2 = textStickerConfigCompat.getBasic().getStartTime();
        if (startTime2 != null) {
            iIntValue3 = startTime2.intValue();
        } else {
            iIntValue3 = 0;
        }
        textStickerData.setUiStartTime(iIntValue3);
        Integer endTime2 = textStickerConfigCompat.getBasic().getEndTime();
        if (endTime2 != null) {
            iIntValue4 = endTime2.intValue();
        } else {
            iIntValue4 = 0;
        }
        textStickerData.setUiEndTime(iIntValue4);
        textStickerData.setScale(textStickerConfigCompat.getBasic().getLocation().getScale());
        textStickerData.setRotation(textStickerConfigCompat.getBasic().getLocation().getRotation());
        float x2 = textStickerConfigCompat.getBasic().getLocation().getX();
        if (pair != null) {
            iIntValue5 = pair.getFirst().intValue();
        } else {
            iIntValue5 = 1080;
        }
        textStickerData.setX(x2 * iIntValue5);
        float y = textStickerConfigCompat.getBasic().getLocation().getY();
        if (pair != null) {
            iIntValue6 = pair.getSecond().intValue();
        } else {
            iIntValue6 = 1920;
        }
        textStickerData.setY(y * iIntValue6);
        if (textStickerConfigCompat.getBasic().getLocation().getX() == 0.0f) {
            x = 0.5f;
        } else {
            x = textStickerConfigCompat.getBasic().getLocation().getX();
        }
        textStickerData.setNormalizedCenterX(x);
        textStickerData.setNormalizedCenterY(textStickerConfigCompat.getBasic().getLocation().getY());
        Float alpha = textStickerConfigCompat.getAlpha();
        if (alpha != null) {
            fFloatValue = alpha.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        textStickerData.setAlpha(fFloatValue);
        textStickerData.setDisallowAllInteraction(!textStickerConfigCompat.getBasic().getGestureSupport().getTap());
        textStickerData.setDeletable(textStickerConfigCompat.getBasic().getDeletable());
        textStickerData.setDisallowEdit(!textStickerConfigCompat.getBasic().getGestureSupport().getTap());
        if (Intrinsics.areEqual(textStickerConfigCompat.isInteract(), Boolean.TRUE)) {
            if (!C0LEI.LIZ(textStickerConfigCompat.getExtraInfos())) {
                listLIZ = LJIIIZ(textStickerConfigCompat.getExtraInfos());
            } else {
                listLIZ = C0L7J.LIZ(textStickerConfigCompat.getText());
            }
            textStickerData.setTextExtraList(listLIZ);
        }
        textStickerData.setUseVERender(textStickerConfigCompat.getUseVE());
        if (textStickerConfigCompat.getUseVE()) {
            textStickerData.setX(textStickerConfigCompat.getBasic().getLocation().getX());
            textStickerData.setY(textStickerConfigCompat.getBasic().getLocation().getY());
        }
        textStickerData.setUseDefaultFontBackup(true);
        StickerItemModel stickerItemModel = new StickerItemModel();
        if (textStickerData.getUseVERender()) {
            i2 = 20;
        }
        stickerItemModel.type = i2;
        stickerItemModel.enablePan = textStickerConfigCompat.getBasic().getGestureSupport().getPan();
        stickerItemModel.enableScale = textStickerConfigCompat.getBasic().getGestureSupport().getPinch();
        stickerItemModel.enableRotate = textStickerConfigCompat.getBasic().getGestureSupport().getRotate();
        stickerItemModel.deletable = textStickerData.getDeletable();
        stickerItemModel.isEnableInteraction = !textStickerData.isDisallowAllInteraction();
        stickerItemModel.extra = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), textStickerData);
        return stickerItemModel;
    }

    public static final StickerItemModel LJIIIIZZ(C0LE5 c0le5, Pair<Integer, Integer> pair) throws NumberFormatException {
        int i;
        int value;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        float x;
        int i2;
        List<TextExtraStruct> listLIZ;
        Intrinsics.checkNotNullParameter(c0le5, "<this>");
        TextStickerData textStickerData = new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
        textStickerData.setTextStr(c0le5.LIZ.getText());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String textStr = textStickerData.getTextStr();
        String str = "";
        if (textStr == null) {
            textStr = "";
        }
        linkedHashMap.put(new TextStickerString(textStr), new ArrayList());
        String textStr2 = textStickerData.getTextStr();
        if (textStr2 != null) {
            str = textStr2;
        }
        Pair pair2 = new Pair(str, new ArrayList());
        textStickerData.setTextWrapList(CollectionsKt__CollectionsKt.arrayListOf(new TextStickerTextWrap(linkedHashMap, pair2, ((String) pair2.getFirst()).length(), false, false)));
        textStickerData.setFontSize((int) LJIIJ((int) c0le5.LIZ.getFontSize()));
        String color = c0le5.LIZ.getColor();
        if (color != null) {
            i = Integer.parseInt(color);
        } else {
            i = 0;
        }
        textStickerData.setColor(i);
        textStickerData.setFontType(c0le5.LIZ.getFontName());
        textStickerData.setAlign(c0le5.LJI);
        TextStyle textStyle = c0le5.LIZ.getTextStyle();
        if (textStyle != null) {
            value = textStyle.getValue();
        } else {
            value = 0;
        }
        textStickerData.setBgMode(value);
        Integer startTime = c0le5.LIZ.getBasic().getStartTime();
        if (startTime != null) {
            iIntValue = startTime.intValue();
        } else {
            iIntValue = 0;
        }
        textStickerData.setStartTime(iIntValue);
        Integer endTime = c0le5.LIZ.getBasic().getEndTime();
        if (endTime != null) {
            iIntValue2 = endTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        textStickerData.setEndTime(iIntValue2);
        Integer startTime2 = c0le5.LIZ.getBasic().getStartTime();
        if (startTime2 != null) {
            iIntValue3 = startTime2.intValue();
        } else {
            iIntValue3 = 0;
        }
        textStickerData.setUiStartTime(iIntValue3);
        Integer endTime2 = c0le5.LIZ.getBasic().getEndTime();
        if (endTime2 != null) {
            iIntValue4 = endTime2.intValue();
        } else {
            iIntValue4 = 0;
        }
        textStickerData.setUiEndTime(iIntValue4);
        textStickerData.setScale(c0le5.LIZ.getBasic().getLocation().getScale());
        float x2 = c0le5.LIZ.getBasic().getLocation().getX();
        if (pair != null) {
            iIntValue5 = pair.getFirst().intValue();
        } else {
            iIntValue5 = 1080;
        }
        textStickerData.setX(x2 * iIntValue5);
        float y = c0le5.LIZ.getBasic().getLocation().getY();
        if (pair != null) {
            iIntValue6 = pair.getSecond().intValue();
        } else {
            iIntValue6 = 1920;
        }
        textStickerData.setY(y * iIntValue6);
        if (c0le5.LIZ.getBasic().getLocation().getX() == 0.0f) {
            x = 0.5f;
        } else {
            x = c0le5.LIZ.getBasic().getLocation().getX();
        }
        textStickerData.setNormalizedCenterX(x);
        textStickerData.setNormalizedCenterY(c0le5.LIZ.getBasic().getLocation().getY());
        textStickerData.setAlpha(c0le5.LIZIZ);
        textStickerData.setDisallowAllInteraction(!c0le5.LIZ.getBasic().getGestureSupport().getTap());
        textStickerData.setDeletable(c0le5.LIZLLL);
        textStickerData.setDisallowEdit(!c0le5.LIZ.getBasic().getGestureSupport().getTap());
        if (c0le5.LIZJ) {
            if (!C0LEI.LIZ(c0le5.LIZ.getExtraInfos())) {
                listLIZ = LJIIIZ(c0le5.LIZ.getExtraInfos());
            } else {
                listLIZ = C0L7J.LIZ(c0le5.LIZ.getText());
            }
            textStickerData.setTextExtraList(listLIZ);
        }
        textStickerData.setUseVERender(c0le5.LJ);
        if (c0le5.LJ) {
            textStickerData.setX(c0le5.LIZ.getBasic().getLocation().getX());
            textStickerData.setY(c0le5.LIZ.getBasic().getLocation().getY());
        }
        textStickerData.setUseDefaultFontBackup(true);
        StickerItemModel stickerItemModel = new StickerItemModel();
        stickerItemModel.currentOffsetX = c0le5.LIZ.getBasic().getLocation().getX();
        stickerItemModel.currentOffsetY = c0le5.LIZ.getBasic().getLocation().getY();
        if (textStickerData.getUseVERender()) {
            i2 = 20;
        } else {
            i2 = 2;
        }
        stickerItemModel.type = i2;
        stickerItemModel.deletable = textStickerData.getDeletable();
        stickerItemModel.isEnableInteraction = !textStickerData.isDisallowAllInteraction();
        stickerItemModel.extra = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), textStickerData);
        return stickerItemModel;
    }
}
