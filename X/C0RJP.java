package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RJP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJP {
    public static final String LIZIZ(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ImSocialEffectModel imSocialEffectModel;
        String conversationId;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if (!(composerPassData2 instanceof InfiniIMShareModel) || (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) == null || (imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel()) == null || (conversationId = imSocialEffectModel.getConversationId()) == null) {
            return "";
        }
        return conversationId;
    }

    public static final String LIZJ(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ImSocialEffectModel imSocialEffectModel;
        String groupCategory;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if (!(composerPassData2 instanceof InfiniIMShareModel) || (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) == null || (imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel()) == null || (groupCategory = imSocialEffectModel.getGroupCategory()) == null) {
            return "";
        }
        return groupCategory;
    }

    public static final int LIZLLL(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ImSocialEffectModel imSocialEffectModel;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if ((composerPassData2 instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) != null && (imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel()) != null) {
            return imSocialEffectModel.getGroupMemberCount();
        }
        return 0;
    }

    public static final String LJ(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ImSocialEffectModel imSocialEffectModel;
        String senderUid;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if (!(composerPassData2 instanceof InfiniIMShareModel) || (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) == null || (imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel()) == null || (senderUid = imSocialEffectModel.getSenderUid()) == null) {
            return "";
        }
        return senderUid;
    }

    public static final boolean LJI(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if ((composerPassData2 instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) != null) {
            return infiniIMShareModel.isOnlyShowCurrentSocialEffect();
        }
        return false;
    }

    public static final String LIZ(ShortVideoContext shortVideoContext) {
        BizData bizData;
        InfiniIMShareModel infiniIMShareModel;
        ImSocialEffectModel imSocialEffectModel;
        Integer conversationType;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        ComposerPassData composerPassData2 = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData.get(PassDataType.IM_SHARE);
        }
        if ((composerPassData2 instanceof InfiniIMShareModel) && (infiniIMShareModel = (InfiniIMShareModel) composerPassData2) != null && (imSocialEffectModel = infiniIMShareModel.getImSocialEffectModel()) != null && (conversationType = imSocialEffectModel.getConversationType()) != null) {
            conversationType.intValue();
            return IMProxy.get().getShootPublishShare().LJFF(conversationType.intValue());
        }
        return "";
    }

    public static final boolean LJFF(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (TextUtils.isEmpty(effect.getSdkExtra())) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(effect.getSdkExtra()).optJSONObject("im_social_effect");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.optInt("duet_type") == 1) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.IMSocialEffectExtKt", "isIMDuet", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C970550bFq.LIZIZ, O.C("getIMDuetInfo receive exception ", e.getMessage()));
        }
        return false;
    }
}
