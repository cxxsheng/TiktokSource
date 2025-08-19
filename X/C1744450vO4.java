package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744450vO4 extends C1744380vNx {
    public static final C1744450vO4 LJFF = new C1744450vO4();

    public final boolean LJIIIIZZ(Message message) {
        String str;
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null && (str = localExt.get("uniqueTaskId")) != null && LJFF.LIZJ.containsKey(str)) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(Message message) {
        String str;
        C1744820vOf c1744820vOf;
        if (message == null || (str = message.getLocalExt().get("uniqueTaskId")) == null) {
            return;
        }
        RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(str);
        if ((runnableC1744890vOm instanceof C1744790vOc) && (c1744820vOf = (C1744820vOf) runnableC1744890vOm) != null) {
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCallbackInternal uniqueTaskId ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            c1744820vOf.f = null;
        }
    }

    public final void LJ(Message message, InterfaceC558370LoO interfaceC558370LoO) {
        String str;
        C1744820vOf c1744820vOf;
        if (message == null || (str = message.getLocalExt().get("uniqueTaskId")) == null) {
            return;
        }
        RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(str);
        if ((runnableC1744890vOm instanceof C1744790vOc) && (c1744820vOf = (C1744820vOf) runnableC1744890vOm) != null) {
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCallbackInternal uniqueTaskId ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            c1744820vOf.f = interfaceC558370LoO;
        }
    }

    public static String LJI(PhotoParam photoParam, StoryPictureContent content, C1724620us5 c1724620us5) {
        Map<String, String> map;
        String str;
        ImageUploadLogParams imageUploadLogParams;
        String uploadMethod;
        Intrinsics.checkNotNullParameter(content, "content");
        if (photoParam == null || (imageUploadLogParams = photoParam.logParams) == null || (uploadMethod = imageUploadLogParams.getUploadMethod()) == null) {
            HashMap<String, String> map2 = content.logParams;
            if (map2 == null || (str = map2.get("upload_method")) == null) {
                if (c1724620us5 == null || (map = c1724620us5.LJIJI) == null) {
                    return null;
                }
                return map.get("upload_method");
            }
            return str;
        }
        return uploadMethod;
    }

    public static String LJII(ImageUploadLogParams imageUploadLogParams, StoryVideoContent content, C1724620us5 c1724620us5) {
        Map<String, String> map;
        String str;
        String uploadMethod;
        Intrinsics.checkNotNullParameter(content, "content");
        if (imageUploadLogParams == null || (uploadMethod = imageUploadLogParams.getUploadMethod()) == null) {
            HashMap<String, String> map2 = content.logParams;
            if (map2 == null || (str = map2.get("upload_method")) == null) {
                if (c1724620us5 == null || (map = c1724620us5.LJIJI) == null) {
                    return null;
                }
                return map.get("upload_method");
            }
            return str;
        }
        return uploadMethod;
    }

    public static C1736830vBm LJFF(String str, ChangeMediaParam changeMediaParam, C1736830vBm c1736830vBm, C1744490vO8 c1744490vO8) {
        String effectExtraInfo;
        String effectExtraInfo2;
        String effectExtraInfo3;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (c1736830vBm == null) {
            c1736830vBm = new C1736830vBm();
        }
        Map<String, String> linkedHashMap = c1736830vBm.LIZIZ;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            linkedHashMap.put("a:robot_query_scene", "2");
            c1736830vBm.LIZIZ = linkedHashMap;
        }
        if (changeMediaParam != null) {
            effectExtraInfo = changeMediaParam.getEffectExtraInfo();
        } else {
            effectExtraInfo = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(effectExtraInfo)) {
            if (changeMediaParam == null || (effectExtraInfo2 = changeMediaParam.getEffectExtraInfo()) == null) {
                effectExtraInfo2 = "";
            }
            linkedHashMap.put("a:effect_extra_info", effectExtraInfo2);
            IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommonMediaMessageSender im_media fillMessageExtInfo ");
            if (changeMediaParam != null) {
                effectExtraInfo3 = changeMediaParam.getEffectExtraInfo();
            } else {
                effectExtraInfo3 = null;
            }
            sb.append(effectExtraInfo3);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            c1736830vBm.LIZIZ = linkedHashMap;
        }
        if (c1744490vO8.LIZIZ) {
            linkedHashMap.putAll(ChatBubbleHelper.LJIIIZ());
            c1736830vBm.LIZIZ = linkedHashMap;
        }
        return c1736830vBm;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(java.lang.String r13, com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r14, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r15, long r16, com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams r18, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper r19, X.InterfaceC1709990uUU r20, X.C1736830vBm r21, X.C1724620us5 r22, java.util.Map r23, X.C1736880vBr r24) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1744450vO4.LJIIJJI(java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent, long, com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper, X.0uUU, X.0vBm, X.0us5, java.util.Map, X.0vBr):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0355  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(java.lang.String r20, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r21, com.ss.android.ugc.aweme.im.service.model.PhotoParam r22, boolean r23, long r24, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper r26, X.InterfaceC1709990uUU r27, X.C1736830vBm r28, X.C1724620us5 r29, java.util.Map r30, X.C1736880vBr r31) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1744450vO4.LJIIJ(java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent, com.ss.android.ugc.aweme.im.service.model.PhotoParam, boolean, long, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper, X.0uUU, X.0vBm, X.0us5, java.util.Map, X.0vBr):void");
    }
}
