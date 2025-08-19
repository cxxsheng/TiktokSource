package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TR2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TR2 extends AbstractC761120Tmd {
    public final VideoPublishEditModel LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC761120Tmd
    public final InfiniEditEffectData LIZ() {
        return null;
    }

    @Override // X.AbstractC761120Tmd
    public final EditPageSlideEffectMobModel LIZIZ() {
        return this.LIZJ.getEditPageSlideEffectMobModel();
    }

    @Override // X.AbstractC761120Tmd
    public final SlideGenericTemplateModel LIZJ() {
        return this.LIZJ.getSlideGenericTemplateModel();
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LIZLLL() {
        List listSplit$default;
        List<String> mutableList;
        String imprPosition = this.LIZJ.getStickerInfo().getImprPosition();
        if (imprPosition == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) imprPosition, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJ() {
        List listSplit$default;
        List<String> mutableList;
        String recId = this.LIZJ.getStickerInfo().getRecId();
        if (recId == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) recId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJFF() {
        List listSplit$default;
        List<String> mutableList;
        String propSource = this.LIZJ.getStickerInfo().getPropSource();
        if (propSource == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) propSource, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJI() {
        List listSplit$default;
        List<String> mutableList;
        String stickers = this.LIZJ.getStickers();
        if (stickers == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final List<String> LJII() {
        List listSplit$default;
        List<String> mutableList;
        String str = this.LIZJ.mStickerTabTypes;
        if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    @Override // X.AbstractC761120Tmd
    public final boolean LJIIJ(Effect effect) {
        String effectId;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLIZIZ;
        if (!VideoPublishEditModelExtKt.LJJLJLI(this.LIZJ)) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZLLL, ProfileManager.VERSION) && (editPageSlideEffectMobModelLIZIZ = LIZIZ()) != null && !editPageSlideEffectMobModelLIZIZ.isEditChangeDefaultProp()) {
            return false;
        }
        if (VideoPublishEditModelExtKt.LJJLJLI(this.LIZJ)) {
            String propId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            EditInsertPropParam editInsertPropParam = this.LIZJ.getEditInsertPropParam();
            if (editInsertPropParam != null) {
                propId = editInsertPropParam.getPropId();
            }
            if (Intrinsics.areEqual(effectId, propId)) {
                this.LIZJ.isDefaultProp = ProfileManager.VERSION;
                return true;
            }
        }
        this.LIZJ.isDefaultProp = "0";
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TR2(VideoPublishEditModel editModel, Effect effect) {
        super(effect);
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZJ = editModel;
        String isDefaultProp = editModel.isDefaultProp;
        Intrinsics.checkNotNullExpressionValue(isDefaultProp, "isDefaultProp");
        this.LIZLLL = isDefaultProp;
    }

    @Override // X.AbstractC761120Tmd
    public final void LJIIIZ(String stickerId, String propSelectFrom, String imprPosition, String recId, String stikerTabTypes) {
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(propSelectFrom, "propSelectFrom");
        Intrinsics.checkNotNullParameter(imprPosition, "imprPosition");
        Intrinsics.checkNotNullParameter(recId, "recId");
        Intrinsics.checkNotNullParameter(stikerTabTypes, "stikerTabTypes");
        VideoPublishEditModel videoPublishEditModel = this.LIZJ;
        videoPublishEditModel.mStickerID = stickerId;
        videoPublishEditModel.getStickerInfo().setPropSource(propSelectFrom);
        this.LIZJ.getStickerInfo().setImprPosition(imprPosition);
        this.LIZJ.getStickerInfo().setRecId(recId);
        this.LIZJ.mStickerTabTypes = stikerTabTypes;
    }
}
