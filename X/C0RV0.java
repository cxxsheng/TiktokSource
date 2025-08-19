package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean;
import com.ss.android.ugc.aweme.utils.EffectParamUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RV0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RV0 {
    public static FaceStickerBean LIZ(Effect effect) {
        return LIZIZ(effect, "");
    }

    public static Effect LIZJ(List<Effect> list) {
        if (C410370FwG.LIZ(list)) {
            return null;
        }
        for (Effect effect : list) {
            if (!C0RQX.LJJIJIIJI(effect)) {
                return effect;
            }
        }
        return list.get(0);
    }

    public static FaceStickerBean LIZIZ(Effect effect, String str) {
        List<String> types;
        if (effect == null) {
            return FaceStickerBean.NONE;
        }
        FaceStickerBean faceStickerBean = new FaceStickerBean();
        String effectId = effect.getEffectId();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (C0RBG.LIZ.get(effectId) != null) {
            String effectId2 = effect.getEffectId();
            Intrinsics.checkNotNullParameter(effectId2, "effectId");
            HashMap<String, String> map = C0RBG.LIZIZ;
            if (map.get(effectId2) != null) {
                String effectId3 = effect.getEffectId();
                Intrinsics.checkNotNullParameter(effectId3, "effectId");
                faceStickerBean.setForceBindMusicPath(map.get(effectId3));
            }
        }
        faceStickerBean.setForceBind(C699860RQn.LJIL(effect));
        faceStickerBean.setDesignerId(effect.getDesignerId());
        faceStickerBean.setSource(effect.getSource());
        faceStickerBean.setSchema(effect.getSchema());
        faceStickerBean.setResourceID(effect.getResourceId());
        faceStickerBean.setEffectPublishTime(Long.valueOf(effect.getPublishTime()));
        if (TextUtils.isEmpty(effect.getRecId())) {
            faceStickerBean.setRecId("0");
        } else {
            faceStickerBean.setRecId(effect.getRecId());
        }
        faceStickerBean.setBusi(effect.isBusiness());
        faceStickerBean.setUseVoiceRecognizeSticker(C0RQX.LJJJI(effect));
        faceStickerBean.setAdRawData(effect.getAdRawData());
        faceStickerBean.setFaceStickerCommerceBean((FaceStickerCommerceBean) GsonProtectorUtils.fromJson(new Gson(), effect.getExtra(), FaceStickerCommerceBean.class));
        faceStickerBean.setIconUrl(C0RV1.LIZ(effect.getIconUrl()));
        faceStickerBean.setFileUrl(C0RV1.LIZ(effect.getFileUrl()));
        try {
            faceStickerBean.setStickerId(Long.parseLong(effect.getEffectId()));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ut.sti48", "cov1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            faceStickerBean.setStickerId(-1L);
        }
        faceStickerBean.setId(effect.getId());
        faceStickerBean.setMd5(EffectKt.expectedMd5(effect));
        if (!TextUtils.isEmpty(str)) {
            faceStickerBean.setPropSource(str);
        } else {
            faceStickerBean.setPropSource(FaceStickerBean.sCurPropSource);
        }
        if (!TextUtils.isEmpty(FaceStickerBean.sSlideCurrentEffectId) && TextUtils.equals(FaceStickerBean.sSlideCurrentEffectId, effect.getEffectId())) {
            faceStickerBean.setTabType("slide_bar");
        } else if (!TextUtils.isEmpty(FaceStickerBean.sDefaultCurrentEffectId) && TextUtils.equals(FaceStickerBean.sDefaultCurrentEffectId, effect.getEffectId())) {
            faceStickerBean.setTabType("");
        }
        faceStickerBean.setMusicIds(effect.getMusic());
        faceStickerBean.setName(effect.getName());
        faceStickerBean.setHint(effect.getHint());
        faceStickerBean.setHintIcon(C0RV1.LIZ(effect.getHintIcon()));
        faceStickerBean.setLocalPath(effect.getUnzipPath());
        if (effect.getTypes() == null) {
            types = new ArrayList<>();
        } else {
            types = effect.getTypes();
        }
        faceStickerBean.setTypes(types);
        faceStickerBean.setTags(effect.getTags());
        faceStickerBean.setChildren(effect.getChildren());
        faceStickerBean.setEffectType(effect.getEffectType());
        faceStickerBean.setParentId(effect.getParentId());
        faceStickerBean.setExtra(effect.getExtra());
        faceStickerBean.setSdkExtra(effect.getSdkExtra());
        faceStickerBean.setGradeKey(effect.getGradeKey());
        faceStickerBean.setRequirements(effect.getRequirements());
        EffectParamUtils effectParamUtils = EffectParamUtils.INSTANCE;
        faceStickerBean.setPropProvider(effectParamUtils.getPropProvider(effect));
        faceStickerBean.setPropZipSize(effectParamUtils.getPropZipSize(effect));
        faceStickerBean.setBizExtra(effect.getBiz_extra());
        return faceStickerBean;
    }
}
