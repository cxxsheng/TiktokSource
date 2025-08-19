package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.im.abtest.ABIMContinuesRecoverHint;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yTD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862960yTD implements InterfaceC1863000yTH {
    public static final C1862980yTF LIZIZ = new C1862980yTF();
    public static final String LIZJ = "StreakHintGenerator";
    public static HashMap<String, HashMap<String, Boolean>> LIZLLL = new HashMap<>();
    public static final HashSet<String> LJ = new HashSet<>();
    public static final HashSet<String> LJFF = new HashSet<>();
    public final int LIZ = 46;

    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    public static boolean LJFF(Conversation conversation) {
        if (conversation.getConversationId() == null) {
            return false;
        }
        if (conversation.isGroupChat()) {
            return LJFF.contains(conversation.getConversationId());
        }
        return LJ.contains(conversation.getConversationId());
    }

    @Override // X.InterfaceC1863000yTH
    public final boolean LJ(InterfaceC1862950yTC hintContext, C1862060yRl outResult) {
        HashSet<String> hashSet;
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        Conversation conversation = hintContext.getConversation();
        String conversationId = hintContext.getConversation().getConversationId();
        if (conversationId == null) {
            return true;
        }
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        if (!c20553215Nv.LJJIIZ().LJII(conversation, hintContext.getExt().LIZ)) {
            C1862980yTF c1862980yTF = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append("resetIfNeedAndShouldShow is not should show");
            C1862980yTF.LIZ(c1862980yTF, StringBuilderCache.release(sb), conversationId, 4);
            return true;
        }
        String conversationId2 = conversation.getConversationId();
        if (conversationId2 != null) {
            Set<String> setLIZLLL = c20553215Nv.LJJIIZ().LIZLLL(conversation);
            if (conversation.isGroupChat()) {
                hashSet = LJFF;
            } else {
                hashSet = LJ;
            }
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(setLIZLLL);
            hashSet2.addAll(hashSet);
            if (hashSet2.contains(conversationId2) || hashSet2.size() < c20553215Nv.LJJIIZ().LIZ(conversation)) {
                if (c20553215Nv.LJJIIZ().LJI(conversation)) {
                    return true;
                }
                Conversation conversation2 = hintContext.getConversation();
                String strLJIIIIZZ = c20553215Nv.LJJIIZ().LJIIIIZZ(hintContext.getContext(), conversation2);
                if (strLJIIIIZZ != null) {
                    ABIMContinuesRecoverHint.LIZ.getClass();
                    if (((Boolean) ABIMContinuesRecoverHint.LIZIZ.getValue()).booleanValue()) {
                        outResult.LIZ.append(strLJIIIIZZ);
                        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("improved hint show: ");
                        sb2.append(strLJIIIIZZ);
                        sb2.append(" ## ");
                        sb2.append(conversation2.getConversationId());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    } else {
                        String strLIZ = c20553215Nv.LJIIJJI().LIZ();
                        String strLJIIJJI = c20553215Nv.LJJIIZ().LJIIJJI(hintContext.getContext());
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJIIIIZZ, strLJIIJJI, 0, false, 6, (Object) null);
                        if (iIndexOf$default != -1) {
                            int length = iIndexOf$default + strLJIIJJI.length();
                            if (strLIZ != null) {
                                outResult.LIZIZ.add(new C1860940yPx(iIndexOf$default, length, strLIZ, DuxUnitExtensionKt.dp2px(14), DuxUnitExtensionKt.dp2px(18)));
                            }
                            outResult.LIZ.append(strLJIIIIZZ);
                            IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("improved hint show: ");
                            sb3.append(strLJIIIIZZ);
                            sb3.append(" ## ");
                            sb3.append(conversation2.getConversationId());
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                        }
                    }
                    if (!LJFF(hintContext.getConversation())) {
                        C1862980yTF c1862980yTF2 = LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        String str = LIZJ;
                        sb4.append(str);
                        sb4.append("onLastShow hint showed");
                        C1862980yTF.LIZ(c1862980yTF2, StringBuilderCache.release(sb4), hintContext.getConversation().getConversationId(), 4);
                        c20553215Nv.LJJIIZ().LIZJ(hintContext.getConversation());
                        Conversation conversation3 = hintContext.getConversation();
                        c20553215Nv.LJJIIZ().LIZIZ(conversation3);
                        if (conversation3.isGroupChat()) {
                            LJFF.add(conversation3.getConversationId());
                        } else {
                            LJ.add(conversation3.getConversationId());
                        }
                        outResult.LIZLLL = true;
                        if (hintContext.getConversation().getConversationId() == null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(str);
                            sb5.append("observeHiddenPageOnce hintContext.conversation.conversationId is null");
                            C1862980yTF.LIZ(c1862980yTF2, StringBuilderCache.release(sb5), null, 6);
                            return false;
                        }
                        String conversationId3 = hintContext.getConversation().getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                        hintContext.LIZJ(conversationId3, new ALambdaS509S0200000_36(hintContext, this, 50));
                        return false;
                    }
                    return false;
                }
                C1862980yTF c1862980yTF3 = LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(LIZJ);
                sb6.append("Hint可以展示，但是text为null");
                C1862980yTF.LIZ(c1862980yTF3, StringBuilderCache.release(sb6), conversation2.getConversationId(), 4);
                C1862980yTF c1862980yTF4 = LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(LIZJ);
                sb7.append("append text fail");
                C1862980yTF.LIZ(c1862980yTF4, StringBuilderCache.release(sb7), conversationId, 4);
                return true;
            }
        }
        C1862980yTF c1862980yTF5 = LIZIZ;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(LIZJ);
        sb8.append("not withinShowCountLimitByCache");
        C1862980yTF.LIZ(c1862980yTF5, StringBuilderCache.release(sb8), conversationId, 4);
        return true;
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC hintContext, InterfaceC1863000yTH lastGenerator, C1862060yRl outResult) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
        Intrinsics.checkNotNullParameter(outResult, "outResult");
        Intrinsics.checkNotNullParameter(lastGenerator, "lastGenerator");
        if (!Intrinsics.areEqual(lastGenerator, this) && LJFF(hintContext.getConversation())) {
            C1862980yTF c1862980yTF = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            String str = LIZJ;
            sb.append(str);
            sb.append("onLastShow hint not showed");
            C1862980yTF.LIZ(c1862980yTF, StringBuilderCache.release(sb), hintContext.getConversation().getConversationId(), 4);
            Conversation conversation = hintContext.getConversation();
            C20553215Nv.LIZIZ.LJJIIZ().LJFF(conversation);
            if (conversation.isGroupChat()) {
                LJFF.remove(conversation.getConversationId());
            } else {
                LJ.remove(conversation.getConversationId());
            }
            if (hintContext.getConversation().getConversationId() == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("removeObserver hintContext.conversation.conversationId is null");
                C1862980yTF.LIZ(c1862980yTF, StringBuilderCache.release(sb2), null, 6);
            }
            String conversationId = hintContext.getConversation().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            hintContext.LIZLLL(conversationId);
            outResult.LIZLLL = true;
        }
    }
}
