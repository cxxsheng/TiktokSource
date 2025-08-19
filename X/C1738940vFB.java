package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EffectInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.DuetData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S3500000_34;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0vFB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738940vFB {
    public static final C1738940vFB LIZ = new C1738940vFB();

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String entrance, Context context, Message currentMessage, SessionInfo sessionInfo, BaseContent baseContent, String str, String str2) {
        Boolean boolValueOf;
        EffectInfo effectInfoLIZJ;
        boolean z;
        String str3 = str2;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = baseContent;
        if (baseContent == 0) {
            Object contentObj = currentMessage.getContentObj();
            Object objLJLIL = contentObj;
            if (contentObj == null) {
                objLJLIL = C1754270vdu.LIZIZ().LJLIL(currentMessage, true);
            }
            boolean z2 = objLJLIL instanceof BaseContent;
            T t2 = objLJLIL;
            if (!z2) {
                t2 = 0;
            }
            objectRef.element = t2;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterShootPageFromSticker start content ");
        sb.append(objectRef.element);
        sb.append(" isSocialEffect ");
        BaseContent baseContent2 = (BaseContent) objectRef.element;
        if (baseContent2 != null) {
            EffectInfo effectInfoLIZJ2 = C0MZZ.LIZJ(baseContent2);
            if (effectInfoLIZJ2 != null && effectInfoLIZJ2.isSocialEffect()) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        BaseContent baseContent3 = (BaseContent) objectRef.element;
        if (baseContent3 != null && (effectInfoLIZJ = C0MZZ.LIZJ(baseContent3)) != null && effectInfoLIZJ.isSocialEffect()) {
            EffectInfo effectInfoLIZJ3 = C0MZZ.LIZJ((BaseContent) objectRef.element);
            if (effectInfoLIZJ3 != null && effectInfoLIZJ3.canDuetTogether()) {
                DuetData duetData = new DuetData(-1, null, -1);
                duetData.setDuetRule(1);
                T t3 = objectRef.element;
                BaseContent baseContent4 = (BaseContent) t3;
                if (baseContent4 instanceof StoryPictureContent) {
                    StoryPictureContent storyPictureContent = (StoryPictureContent) t3;
                    C2344021GiT c2344021GiT = new C2344021GiT();
                    c2344021GiT.LJ = "";
                    ALambdaS2S3500000_34 aLambdaS2S3500000_34 = new ALambdaS2S3500000_34(duetData, context, entrance, sessionInfo, currentMessage, objectRef, str, str3, 0);
                    IMLog2.LJIIJ(iMModuleTag, "downloadStoryPicture start", null);
                    EffectInfo effectInfo = storyPictureContent.effectInfo;
                    if (effectInfo != null && effectInfo.canDuetTogether()) {
                        MediaProcessor.LIZJ(currentMessage, storyPictureContent, c2344021GiT, new ALambdaS896S0100000_12((Function1) aLambdaS2S3500000_34, (Function1<? super Long, Unit>) 372));
                        return;
                    } else {
                        IMLog2.LJIIJ(iMModuleTag, "downloadStoryPicture not duet type", null);
                        aLambdaS2S3500000_34.invoke(null);
                        return;
                    }
                }
                if (baseContent4 instanceof StoryVideoContent) {
                    StoryVideoContent storyVideoContent = (StoryVideoContent) t3;
                    C2344011GiS c2344011GiS = new C2344011GiS();
                    ALambdaS2S3500000_34 aLambdaS2S3500000_342 = new ALambdaS2S3500000_34(duetData, context, entrance, sessionInfo, currentMessage, objectRef, str, str3, 1);
                    IMLog2.LJIIJ(iMModuleTag, "downloadStoryVideo start", null);
                    EffectInfo effectInfo2 = storyVideoContent.getEffectInfo();
                    if (effectInfo2 != null && effectInfo2.canDuetTogether()) {
                        MediaProcessor.LIZLLL(currentMessage, storyVideoContent, c2344011GiS, new ALambdaS896S0100000_12((Function1) aLambdaS2S3500000_342, (Function1<? super Long, Unit>) 373));
                        return;
                    } else {
                        IMLog2.LJIIJ(iMModuleTag, "downloadStoryVideo not duet type", null);
                        aLambdaS2S3500000_342.invoke(null);
                        return;
                    }
                }
                EffectInfo effectInfoLIZJ4 = C0MZZ.LIZJ(baseContent4);
                getClass();
                LIZJ(context, entrance, sessionInfo, currentMessage, effectInfoLIZJ4, null, str, str3);
                return;
            }
            EffectInfo effectInfoLIZJ5 = C0MZZ.LIZJ((BaseContent) objectRef.element);
            getClass();
            LIZJ(context, entrance, sessionInfo, currentMessage, effectInfoLIZJ5, null, str, str3);
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "openNormalCamera start", null);
        String strLIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), currentMessage, null);
        if (str3 == null) {
            str3 = "sticker_shoot";
        }
        C1722460uob.LIZIZ(context, sessionInfo, strLIZ, entrance, str3, currentMessage, null, str, BalanceExecutionNormalLow.ID);
    }

    public static void LIZJ(Context context, String str, SessionInfo sessionInfo, Message message, EffectInfo effectInfo, DuetData duetData, String str2, String str3) {
        boolean zCanDuetTogether;
        String str4 = str3;
        if (effectInfo != null) {
            zCanDuetTogether = effectInfo.canDuetTogether();
        } else {
            zCanDuetTogether = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSocialEffectCamera start canDuetTogether ");
        sb.append(zCanDuetTogether);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openSocialEffectCamera duetData ");
        sb2.append(duetData);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        String strLIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), message, null);
        if (str4 == null) {
            str4 = "sticker_shoot";
        }
        C1732900v5R c1732900v5R = new C1732900v5R();
        c1732900v5R.LIZJ = true;
        c1732900v5R.LIZ = true;
        c1732900v5R.LIZIZ = C1731290v2q.LIZ(C1740710vI2.LIZJ(), message, null);
        c1732900v5R.LIZLLL = duetData;
        C1722460uob.LIZIZ(context, sessionInfo, strLIZ, str, str4, message, c1732900v5R, str2, 32);
    }
}
