package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TR3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TR3 extends AbstractC761120Tmd {
    public final CreationData LIZJ;
    public final Function0<InfiniPackData> LIZLLL;
    public final String LJ;

    @Override // X.AbstractC761120Tmd
    public final EditPageSlideEffectMobModel LIZIZ() {
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null) {
            return infiniEditEffectDataLIZ.getEditPageSlideEffectMobModel();
        }
        return null;
    }

    @Override // X.AbstractC761120Tmd
    public final SlideGenericTemplateModel LIZJ() {
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null) {
            return infiniEditEffectDataLIZ.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // X.AbstractC761120Tmd
    public final InfiniEditEffectData LIZ() {
        InfiniPackData infiniPackDataInvoke = this.LIZLLL.invoke();
        if (infiniPackDataInvoke != null) {
            return infiniPackDataInvoke.getEditPageEffectData();
        }
        return null;
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LIZLLL() {
        String imprPosition;
        StickerInfo stickerInfo;
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null && (stickerInfo = infiniEditEffectDataLIZ.getStickerInfo()) != null) {
            imprPosition = stickerInfo.getImprPosition();
        } else {
            imprPosition = null;
        }
        return LJIIJJI(imprPosition);
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJ() {
        String recId;
        StickerInfo stickerInfo;
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null && (stickerInfo = infiniEditEffectDataLIZ.getStickerInfo()) != null) {
            recId = stickerInfo.getRecId();
        } else {
            recId = null;
        }
        return LJIIJJI(recId);
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJFF() {
        String propSource;
        StickerInfo stickerInfo;
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null && (stickerInfo = infiniEditEffectDataLIZ.getStickerInfo()) != null) {
            propSource = stickerInfo.getPropSource();
        } else {
            propSource = null;
        }
        return LJIIJJI(propSource);
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJI() {
        String mStickerID;
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null) {
            mStickerID = infiniEditEffectDataLIZ.getMStickerID();
        } else {
            mStickerID = null;
        }
        return LJIIJJI(mStickerID);
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJII() {
        String mStickerTabTypes;
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null) {
            mStickerTabTypes = infiniEditEffectDataLIZ.getMStickerTabTypes();
        } else {
            mStickerTabTypes = null;
        }
        return LJIIJJI(mStickerTabTypes);
    }

    public static List LJIIJJI(String str) {
        List listSplit$default;
        List mutableList;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final boolean LJIIJ(Effect effect) {
        String effectId;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLIZIZ;
        if (!CreationReviewerExtKt.LLLL(this.LIZJ)) {
            return false;
        }
        if (Intrinsics.areEqual(this.LJ, ProfileManager.VERSION) && (editPageSlideEffectMobModelLIZIZ = LIZIZ()) != null && !editPageSlideEffectMobModelLIZIZ.isEditChangeDefaultProp()) {
            return false;
        }
        CreationData creationData = this.LIZJ;
        String propId = null;
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            if (effect == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                effectId = "";
            }
        } else if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (CreationReviewerExtKt.LLLLII(creationData) && StringExtKt.isNotNullOrEmpty(effectId)) {
            EditInsertPropParam editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam();
            if (editInsertPropParam != null) {
                propId = editInsertPropParam.getPropId();
            }
            if (Intrinsics.areEqual(effectId, propId)) {
                creationData.getRecordPropModel().setDefaultProp(ProfileManager.VERSION);
                return true;
            }
        }
        creationData.getRecordPropModel().setDefaultProp("0");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TR3(CreationData creationData, Effect effect, Function0<InfiniPackData> currentPackData) {
        super(effect);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(currentPackData, "currentPackData");
        this.LIZJ = creationData;
        this.LIZLLL = currentPackData;
        this.LJ = creationData.getRecordPropModel().isDefaultProp();
    }

    @Override // X.AbstractC761120Tmd
    public final void LJIIIZ(String stickerId, String propSelectFrom, String imprPosition, String recId, String stikerTabTypes) {
        String str;
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(propSelectFrom, "propSelectFrom");
        Intrinsics.checkNotNullParameter(imprPosition, "imprPosition");
        Intrinsics.checkNotNullParameter(recId, "recId");
        Intrinsics.checkNotNullParameter(stikerTabTypes, "stikerTabTypes");
        InfiniEditEffectData infiniEditEffectDataLIZ = LIZ();
        if (infiniEditEffectDataLIZ != null) {
            infiniEditEffectDataLIZ.setMStickerID(stickerId);
            StickerInfo stickerInfo = infiniEditEffectDataLIZ.getStickerInfo();
            if (stickerInfo != null) {
                if (CreationReviewerExtKt.z(this.LIZJ)) {
                    str = "";
                } else {
                    str = propSelectFrom;
                }
                stickerInfo.setPropSource(str);
            }
            StickerInfo stickerInfo2 = infiniEditEffectDataLIZ.getStickerInfo();
            if (stickerInfo2 != null) {
                stickerInfo2.setImprPosition(imprPosition);
            }
            StickerInfo stickerInfo3 = infiniEditEffectDataLIZ.getStickerInfo();
            if (stickerInfo3 != null) {
                stickerInfo3.setRecId(recId);
            }
            infiniEditEffectDataLIZ.setMStickerTabTypes(stikerTabTypes);
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = infiniEditEffectDataLIZ.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel != null) {
                editPageSlideEffectMobModel.setEffectListString(stickerId);
            }
            EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = infiniEditEffectDataLIZ.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel2 != null) {
                editPageSlideEffectMobModel2.setPropSelectedFrom(propSelectFrom);
            }
        }
    }
}
