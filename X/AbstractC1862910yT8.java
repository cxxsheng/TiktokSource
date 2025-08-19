package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yT8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1862910yT8 implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    public abstract String LJII(InterfaceC1862950yTC interfaceC1862950yTC);

    public abstract String LJIIIIZZ(InterfaceC1862950yTC interfaceC1862950yTC);

    public abstract String LJIIIZ(InterfaceC1862950yTC interfaceC1862950yTC, int i);

    public abstract String LJIIJ(InterfaceC1862950yTC interfaceC1862950yTC);

    public abstract int LJIIJJI(InterfaceC1862950yTC interfaceC1862950yTC);

    public abstract boolean LJIIL(InterfaceC1862950yTC interfaceC1862950yTC, C1862060yRl c1862060yRl);

    public abstract boolean LJIILIIL(InterfaceC1862950yTC interfaceC1862950yTC, C1862060yRl c1862060yRl);

    public abstract void LJIILLIIL(InterfaceC1862950yTC interfaceC1862950yTC);

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    public final CharSequence LJIILL(InterfaceC1862950yTC hintContext) {
        String str;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Map<String, String> localExt = hintContext.getConversation().getLocalExt();
        String str2 = null;
        if (localExt != null) {
            str = localExt.get("a:s_milestone_hint_4_fans");
        } else {
            str = null;
        }
        Map<String, String> localKV = hintContext.getConversation().getLocalKV();
        if (localKV != null) {
            str2 = localKV.get("a:s_milestone_hint_4_fans");
        }
        if (str != null && str.length() > 0 && (str2 == null || str2.length() <= 0 || !Intrinsics.areEqual(str2, str))) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 3 && Intrinsics.areEqual(listSplit$default.get(0), LJII(hintContext))) {
                String str3 = (String) listSplit$default.get(1);
                if (System.currentTimeMillis() <= C522410KUa.LJ((String) listSplit$default.get(2))) {
                    return str3;
                }
            }
        }
        return "";
    }

    @Override // X.InterfaceC1863000yTH
    public boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        ConversationCoreInfo coreInfo = hintContext.getConversation().getCoreInfo();
        if (coreInfo != null && coreInfo.getOwner() == C568800MCl.LIZLLL()) {
            return LJIILIIL(hintContext, outResult);
        }
        return LJIIL(hintContext, outResult);
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }

    public static void LJI(String theme, String desc, int i, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (TextUtils.isEmpty(theme) && TextUtils.isEmpty(desc)) {
            return;
        }
        outResult.LIZIZ.add(new C1863050yTM(0, theme.length(), i));
        outResult.LIZ.append(theme);
        outResult.LIZ.append(desc);
    }

    public final boolean LJIILJJIL(InterfaceC1862950yTC hintContext, String key, int i, C1862060yRl outResult) {
        String str;
        List listSplit$default;
        Map<String, String> ext;
        String str2;
        List listSplit$default2;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        String conversationId = hintContext.getConversation().getConversationId();
        Map<String, String> localExt = hintContext.getConversation().getLocalExt();
        if (localExt != null) {
            str = localExt.get(key);
        } else {
            str = null;
        }
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if (listSplit$default == null || !(!listSplit$default.isEmpty()) || ((CharSequence) listSplit$default.get(0)).length() <= 0) {
            return true;
        }
        Message messageLJII = C1745320vPT.LIZ().LJII(conversationId, (String) listSplit$default.get(0));
        if (messageLJII != null && (ext = messageLJII.getExt()) != null && (str2 = ext.get("a:milestone_wish")) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() >= 3) {
            Conversation conversation = hintContext.getConversation();
            int iLIZIZ = C522410KUa.LIZIZ(-1, (String) listSplit$default2.get(0));
            long jLJ = C522410KUa.LJ((String) listSplit$default2.get(2));
            LJIIJJI(hintContext);
            if (C579210Mgu.LIZ(conversation, iLIZIZ, jLJ, "for_hint")) {
                LJFF(hintContext, C522410KUa.LIZIZ(-1, (String) listSplit$default2.get(1)), messageLJII, key, i, outResult);
            }
        }
        if (TextUtils.isEmpty(outResult.LIZ)) {
            return true;
        }
        LJIILLIIL(hintContext);
        return false;
    }

    public void LJFF(InterfaceC1862950yTC hintContext, int i, Message message, String key, int i2, C1862060yRl outResult) {
        boolean z;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        if (i != -1 && i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(LJIIJ(hintContext));
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            if (i < 10) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                strLJIIIZ = LJIIIIZZ(hintContext);
            } else if (i < 10) {
                strLJIIIZ = "";
            } else {
                strLJIIIZ = LJIIIZ(hintContext, i);
            }
            if (!message.isRecalled()) {
                LJI(strRelease, strLJIIIZ, i2, outResult);
            } else if (i == 1) {
                ConversationExtKt.LLLFZ(hintContext.getConversation(), key, "", null);
            } else {
                LJI(strRelease, strLJIIIZ, i2, outResult);
            }
        }
    }
}
