package X;

import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatIconSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.NoticeReplaceIconSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.relations.UIManager;
import com.ss.android.ugc.aweme.im.sdk.setting.IMNoticeExposeHintSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ySe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862610ySe implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 55;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    public static boolean LJI(SystemContent.Key key) {
        Map<String, String> extra = key.getExtra();
        if (extra == null || key.getAction() != 22 || !UIManager.LIZ(extra.get("replace_drawable"))) {
            return false;
        }
        return true;
    }

    public static boolean LJII(SystemContent.Key key) {
        Map<String, String> extra = key.getExtra();
        if (extra == null || !Intrinsics.areEqual(ProfileManager.VERSION, extra.get("prefer_icon")) || extra.get("consecutive_chat_level") == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Message lastMessage;
        SystemContent systemContent;
        String hintTips;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (!((Boolean) IMNoticeExposeHintSettings.LIZ.getValue()).booleanValue()) {
            return true;
        }
        Conversation conversation = hintContext.getConversation();
        if (conversation.isLastHintMessageUpdated()) {
            lastMessage = conversation.getLastHintMessage();
        } else {
            lastMessage = conversation.getLastMessage();
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(lastMessage, true);
        if (!(baseContentLJLIL instanceof SystemContent) || (systemContent = (SystemContent) baseContentLJLIL) == null || (hintTips = systemContent.getHintTips()) == null) {
            return true;
        }
        C1845000y0F c1845000y0FLJFF = LJFF(hintTips, systemContent.getTemplate());
        boolean z = c1845000y0FLJFF.LIZ;
        String str = c1845000y0FLJFF.LIZIZ;
        List<AbstractC1860890yPs> list = c1845000y0FLJFF.LIZJ;
        if (!z) {
            return true;
        }
        outResult.LIZ.append(str);
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeExposeHintGenerator buildHint, text:");
        sb.append(str);
        sb.append(" # ");
        sb.append(conversation.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        outResult.LIZIZ.addAll(list);
        return false;
    }

    public static C1845000y0F LJFF(String str, SystemContent.Key[] keyArr) {
        SystemContent.Key[] keyArr2;
        Map<String, String> extra;
        String str2;
        int iIntValue;
        Integer intOrNull;
        Integer intOrNull2;
        String key;
        String name;
        String str3;
        Map<String, String> extra2;
        SystemContent.Key[] keyArr3 = keyArr;
        String rawStr = str;
        Intrinsics.checkNotNullParameter(rawStr, "rawStr");
        if (keyArr3 != null) {
            for (SystemContent.Key key2 : keyArr3) {
                if (key2 != null && (extra2 = key2.getExtra()) != null) {
                    str3 = extra2.get("disable_hint");
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                    return new C1845000y0F(false, rawStr, CollectionsKt__CollectionsKt.emptyList());
                }
            }
            keyArr2 = keyArr3;
        } else {
            keyArr2 = new SystemContent.Key[0];
        }
        for (SystemContent.Key key3 : keyArr2) {
            if (!LJII(key3) && !LJI(key3) && (key = key3.getKey()) != null && key.length() > 0 && (name = key3.getName()) != null) {
                String str4 = String.format("{{%s}}", Arrays.copyOf(new Object[]{key}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                rawStr = StringsKt__StringsJVMKt.replace$default(rawStr, str4, name, false, 4, (Object) null);
            }
        }
        SpannableString spannableString = new SpannableString(rawStr);
        if (keyArr3 == null) {
            keyArr3 = new SystemContent.Key[0];
        }
        ArrayList arrayList = new ArrayList();
        for (SystemContent.Key key4 : keyArr3) {
            String key5 = key4.getKey();
            if (key5 != null && key5.length() > 0 && (extra = key4.getExtra()) != null) {
                String str5 = String.format("{{%s}}", Arrays.copyOf(new Object[]{key5}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str5, "{", "\\{", false, 4, (Object) null), "}", "\\}", false, 4, (Object) null)).matcher(spannableString);
                if (LJII(key4)) {
                    Map<String, Object> map = ContinueChatIconSetting.LIZ;
                    String str6 = extra.get("consecutive_chat_level");
                    if (str6 == null) {
                        str6 = "";
                    }
                    String strLIZ = ContinueChatIconSetting.LIZ(str6);
                    if (strLIZ != null) {
                        Intrinsics.checkNotNull(matcher);
                        int iDp2px = DuxUnitExtensionKt.dp2px(14);
                        int iDp2px2 = DuxUnitExtensionKt.dp2px(18);
                        while (matcher.find()) {
                            arrayList.add(new C1860940yPx(matcher.start(), matcher.end(), strLIZ, iDp2px, iDp2px2));
                        }
                    }
                } else if (LJI(key4) && (str2 = extra.get("replace_drawable")) != null) {
                    String str7 = extra.get("icon_height");
                    int iIntValue2 = 12;
                    if (str7 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
                        iIntValue = intOrNull2.intValue();
                    } else {
                        iIntValue = 12;
                    }
                    String str8 = extra.get("icon_width");
                    if (str8 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
                        iIntValue2 = intOrNull.intValue();
                    }
                    String strLIZ2 = NoticeReplaceIconSetting.LIZ(str2);
                    if (strLIZ2 != null) {
                        Intrinsics.checkNotNull(matcher);
                        int iDp2px3 = DuxUnitExtensionKt.dp2px(iIntValue2);
                        int iDp2px4 = DuxUnitExtensionKt.dp2px(iIntValue);
                        while (matcher.find()) {
                            arrayList.add(new C1860940yPx(matcher.start(), matcher.end(), strLIZ2, iDp2px3, iDp2px4));
                        }
                    }
                }
            }
        }
        return new C1845000y0F(true, rawStr, arrayList);
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
