package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZZ {
    public static final EffectInfo LIZJ(BaseContent baseContent) {
        if (baseContent instanceof StoryPictureContent) {
            return ((StoryPictureContent) baseContent).effectInfo;
        }
        if (baseContent instanceof StoryVideoContent) {
            return ((StoryVideoContent) baseContent).getEffectInfo();
        }
        return null;
    }

    public static final boolean LIZ(Message message, BaseContent baseContent) {
        EffectInfo effectInfoLIZJ;
        if (baseContent != null) {
            effectInfoLIZJ = LIZJ(baseContent);
        } else {
            effectInfoLIZJ = null;
        }
        if (effectInfoLIZJ != null && effectInfoLIZJ.isSocialEffect()) {
            if (ImSocialEffectSetting.LIZ().LJJIJIIJI()) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "isForceCloseSocialEffectUi", null);
                return false;
            }
            if (effectInfoLIZJ.isDuetType() && (ImSocialEffectSetting.LIZ().LJJIJIIJIL() || effectInfoLIZJ.isDuetFinish())) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "isForceCloseSocialEffectUiDuet or isDuetFinish", null);
                return false;
            }
            if (message != null) {
                String strLIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), message, null);
                if (strLIZ != null && strLIZ.length() != 0) {
                    if (C20456814uR.LIZIZ(message)) {
                        if (!effectInfoLIZJ.canSupportInGroupChat()) {
                            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "!canSupportInGroupChat", null);
                            return false;
                        }
                    } else if (!effectInfoLIZJ.canSupportInPrivateChat()) {
                        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "!canSupportInPrivateChat", null);
                        return false;
                    }
                } else {
                    IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "getStickerId isNullOrEmpty", null);
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LIZIZ(Message message, BaseContent baseContent) {
        boolean zLIZLLL;
        boolean z = true;
        if (message != null) {
            zLIZLLL = LIZLLL(message, baseContent, true);
        } else {
            zLIZLLL = true;
        }
        EffectInfo effectInfoLIZJ = LIZJ(baseContent);
        if (ImSocialEffectSetting.LIZ().LJIIZILJ() || !zLIZLLL || baseContent == null || !LIZ(message, baseContent) || effectInfoLIZJ == null || !effectInfoLIZJ.canDuetTogether()) {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowWaitCollUi isEffectCanShow ");
        sb.append(zLIZLLL);
        sb.append(" canShow ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return z;
    }

    public static final boolean LIZLLL(Message message, BaseContent baseContent, boolean z) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (baseContent == null) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
            baseContent = (BaseContent) contentObj;
        }
        String strLIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), message, null);
        Boolean boolIsConsultChat = message.isConsultChat();
        boolean zLIZ = LIZ(message, baseContent);
        boolean zLIZ2 = C1731300v2r.LIZ(message, strLIZ);
        boolean zLJII = LightCameraInteractiveHelper.LJII(message);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEffectCanShow stickerId=");
        sb.append(strLIZ);
        sb.append(", consultChat=");
        sb.append(boolIsConsultChat);
        sb.append(", canShowSocialEffectSame=");
        sb.append(zLIZ);
        sb.append(", stickerIdInBlockList=");
        sb.append(zLIZ2);
        sb.append(", lightCameraReply=");
        sb.append(zLJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!zLJII && strLIZ != null && strLIZ.length() != 0 && !boolIsConsultChat.booleanValue() && ((!message.isSelf() || z) && !MsgExtKt.LIZIZ(message) && zLIZ && !zLIZ2 && !CommonExtKt.LJJJLL(message))) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isEffectCanShow false stickerId ");
        sb2.append(strLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        return false;
    }
}
