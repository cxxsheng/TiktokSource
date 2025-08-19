package X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.edit.ImAbMessageModifyCodeSettings;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Md5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576840Md5 {
    public static boolean LIZJ(Context context, Conversation conversation) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (conversation == null) {
            return false;
        }
        if (!conversation.isGroupChat()) {
            return true;
        }
        GroupSilentServiceLogic groupSilentServiceLogic = (GroupSilentServiceLogic) RipsDslKt.getRipsService(context, GroupSilentServiceLogic.class, RipsScene.ChatRoom);
        Boolean boolValueOf = null;
        Member member = null;
        if (groupSilentServiceLogic != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(groupSilentServiceLogic.LJIIZILJ());
            if (conversationLJII != null) {
                member = conversationLJII.getMember();
            }
            boolValueOf = Boolean.valueOf(C1711230uWU.LIZLLL(member));
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113e8e, 0, 12);
            return false;
        }
        if (conversation.isDissolved()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1144c7, 0, 12);
            return false;
        }
        if (!conversation.isMember()) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1144c8, 0, 12);
            return false;
        }
        if (!C1838840xqJ.LIZIZ.LIZJ().LJII(conversation)) {
            return true;
        }
        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f1144c9, 0, 12);
        return false;
    }

    public static CharSequence LIZ(Context context, CharSequence charSequence, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        String string = context.getString(R.string.__res_0x7f1144cf);
        if (z) {
            i = R.style.__res_0x7f1208ce;
        } else {
            i = R.style.__res_0x7f1208cd;
        }
        return new SpannableString(spannableStringBuilder.append(string, new TextAppearanceSpan(context, i), 33));
    }

    public static CharSequence LIZIZ(Context context, Message message, CharSequence charSequence, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ImAbMessageModifyCodeSettings.LIZ() || message == null || !CommonExtKt.LJIILJJIL(message)) {
            return charSequence;
        }
        return LIZ(context, charSequence, z);
    }
}
