package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMExternalRefMinVersionSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717080ufv {
    public static MsgRefInfoWrapper LIZJ(ReferenceInfo referenceInfo) {
        if (referenceInfo == null) {
            return null;
        }
        return new MsgRefInfoWrapper(referenceInfo);
    }

    public static MsgRefInfoWrapper LIZLLL(ExternalRefInfo externalRefInfo) {
        if (externalRefInfo == null) {
            return null;
        }
        return new MsgRefInfoWrapper(externalRefInfo);
    }

    public static void LIZ(Map map) {
        if (map == null) {
            return;
        }
        Lazy lazy = IMExternalRefMinVersionSetting.LIZIZ;
        map.put("a:android_min_version", String.valueOf(((C1717090ufw) lazy.getValue()).LIZ()));
        map.put("a:ios_min_version", String.valueOf(((C1717090ufw) lazy.getValue()).LIZIZ()));
    }

    public static void LJFF(InterfaceC580460Miv interfaceC580460Miv, MsgRefInfoWrapper msgRefInfoWrapper) {
        ReferenceInfo referenceInfo;
        Intrinsics.checkNotNullParameter(interfaceC580460Miv, "<this>");
        if (msgRefInfoWrapper != null && (referenceInfo = msgRefInfoWrapper.msgRef) != null) {
            interfaceC580460Miv.LJIIIIZZ(referenceInfo);
        }
    }

    public static boolean LIZIZ(Message msg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getReferenceInfo() != null) {
            return true;
        }
        if ((baseContent != null || (baseContent = C1754270vdu.LIZIZ().LJLIL(msg, true)) != null) && baseContent.hasExternalRef()) {
            return true;
        }
        return false;
    }

    public static void LJ(BaseContent baseContent, MsgRefInfoWrapper msgRefInfoWrapper) {
        ExternalRefInfo externalRefInfo;
        Intrinsics.checkNotNullParameter(baseContent, "<this>");
        if (msgRefInfoWrapper != null && (externalRefInfo = msgRefInfoWrapper.externalRef) != null) {
            MsgRefInfoWrapper.Companion.getClass();
            if (!(baseContent instanceof ExchangePictureContent) && !(baseContent instanceof ExchangeVideoContent) && !(baseContent instanceof ExchangeAnswerContent) && ((baseContent instanceof TextContent) || (baseContent instanceof EmojiContent) || (baseContent instanceof AudioContent) || (baseContent instanceof StoryPictureContent) || (baseContent instanceof StoryVideoContent))) {
                baseContent.setExternalRefInfo(externalRefInfo);
                return;
            }
            IMModuleTag iMModuleTag = IMModuleTag.FAST_REPLY;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("withExternalRef not support, content=");
            sb.append(baseContent);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
    }
}
