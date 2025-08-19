package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.IndexType;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1711610uX6 implements InterfaceC1725130usu {
    public final SessionInfo LIZ;

    @Override // X.InterfaceC1725130usu
    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
    }

    @Override // X.InterfaceC1725130usu
    public final int LIZJ() {
        return C1725190ut0.LIZ();
    }

    public C1711610uX6(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    @Override // X.InterfaceC1725130usu
    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
        C1725210ut2 c1725210ut2;
        List<Message> list;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
        String strLJIIIIZZ = null;
        if ((resourceTrigger instanceof C1725210ut2) && (c1725210ut2 = (C1725210ut2) resourceTrigger) != null && (list = c1725210ut2.LIZ) != null) {
            for (Message message : list) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.getOrderIndex() <= C1711700uXF.LIZ(message.getConversationId(), IndexType.CHECKED_INDEX)) {
                    return null;
                }
                if (LJFF(message) && ((str = message.getExt().get("a:alpha_video_can_show_user")) == null || str.length() == 0 || Intrinsics.areEqual(str, PlatformAbility.LIZIZ.getAccount().getCurUserId()))) {
                    String str3 = message.getExt().get("a:alpha_video_res_name");
                    if (str3 != null && str3.length() != 0 && (str2 = message.getExt().get("a:alpha_video_res_type")) != null) {
                        if (Intrinsics.areEqual(str2, "common")) {
                            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
                            strLJIIIIZZ = CommonResourceManager.LIZ(str3, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue());
                        } else if (Intrinsics.areEqual(str2, "lite_emoji")) {
                            EmojiServiceProxy.get().LJJIL();
                            strLJIIIIZZ = C1737240vCR.LIZ.LJIIIIZZ(str3, ABImDiskOptimize.LIZIZ, true);
                        }
                        C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                        return new C1711690uXE(message, str2, str3, strLJIIIIZZ);
                    }
                }
            }
        }
        return null;
    }

    public boolean LJFF(Message message) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        String str2 = message.getExt().get("a:alpha_video_res_name");
        if (str2 == null || str2.length() == 0 || (str = message.getExt().get("a:alpha_video_match_type")) == null) {
            return false;
        }
        if (Intrinsics.areEqual(message.getLocalExt().get("ext_anim_played"), ProfileManager.VERSION)) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "MsgExtAnimHandler msg already played");
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1875157183) {
            if (iHashCode != 96673) {
                if (iHashCode == 1829476991 && str.equals("bot_exist")) {
                    IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cant show caishen anim, cause MangoAIEntranceExp is ");
                    sb.append(false);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return false;
                }
                return false;
            }
            if (!str.equals("all")) {
                return false;
            }
            IMLog2.LJIIJ(IMModuleTag.MANGO_AI, "MsgExtAnimHandler matchRule match ALL", null);
            return true;
        }
        str.equals("caishen_exist");
        return false;
    }

    @Override // X.InterfaceC1725130usu
    public final boolean LIZIZ(final Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (interfaceC1725230ut4 instanceof C1711690uXE) {
            C1711690uXE c1711690uXE = (C1711690uXE) interfaceC1725230ut4;
            String str = c1711690uXE.LIZIZ;
            if (Intrinsics.areEqual(str, "common")) {
                C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
                CommonResourceManager.LIZIZ(c1711690uXE.LIZJ, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText.MsgExtAnimHandler$tryDownloadPlaySource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2) {
                        boolean zBooleanValue = bool.booleanValue();
                        String str3 = str2;
                        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("magicmsganim tryDownloadPlaySource ,success=");
                        sb.append(zBooleanValue);
                        sb.append(", path=");
                        sb.append(str3);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        callback.invoke(Boolean.valueOf(zBooleanValue), str3);
                        return Unit.INSTANCE;
                    }
                });
                return true;
            }
            if (!Intrinsics.areEqual(str, "lite_emoji")) {
                return true;
            }
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.LIZ(c1711690uXE.LIZIZ(), new ALambdaS507S0200000_34(callback, (Function2<? super Boolean, ? super String, Unit>) interfaceC1725230ut4, (InterfaceC1725230ut4) 38));
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1725130usu
    public void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
        String str;
        String strLJJJI;
        String strLJJJJ;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof C1711690uXE) {
            C1711690uXE c1711690uXE = (C1711690uXE) source;
            Map<String, String> ext = c1711690uXE.LIZ.getExt();
            String strLJJLIIIJLLLLLLLZ = null;
            if (ext != null) {
                str = ext.get("a:alpha_video_match_type");
            } else {
                str = null;
            }
            c1711690uXE.LIZ.addLocalExt("ext_anim_played", ProfileManager.VERSION);
            C1736770vBg.LJJII(c1711690uXE.LIZ);
            IMModuleTag iMModuleTag = IMModuleTag.MANGO_AI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msgExthandler onPlayerStart,matchType=");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (Intrinsics.areEqual(str, "caishen_exist")) {
                return;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("conversation_id", this.LIZ.getConversationId());
            linkedHashMap.put("chat_type", "group");
            if (conversationLJII != null) {
                strLJJJI = ConversationExtKt.LJJJI(conversationLJII);
            } else {
                strLJJJI = null;
            }
            linkedHashMap.put("group_category", strLJJJI);
            if (conversationLJII != null) {
                strLJJJJ = ConversationExtKt.LJJJJ(conversationLJII);
            } else {
                strLJJJJ = null;
            }
            linkedHashMap.put("group_create_type", strLJJJJ);
            if (conversationLJII != null) {
                strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII);
            }
            linkedHashMap.put("group_create_type_new", strLJJLIIIJLLLLLLLZ);
            linkedHashMap.put("effect", c1711690uXE.LIZJ);
            C1866710yZG.LJFF("effects_show", linkedHashMap);
        }
    }
}
