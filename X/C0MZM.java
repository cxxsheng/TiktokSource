package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImDoShineMsgSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.CaptionTextView;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0MZM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZM {
    public CaptionTextView LIZ;
    public View LIZIZ;
    public C0K4K LIZJ;
    public Message LIZLLL;
    public Object LJ;
    public TTVideoPlayerManager LJFF;
    public boolean LJI;

    public static String LIZIZ(String str) {
        if (str.length() > 0 && str.length() > 5) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final void LIZ(Message msg, BaseContent baseContent) {
        String memberDisplayName;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJI = false;
        this.LIZLLL = msg;
        this.LJ = baseContent;
        View view = this.LIZIZ;
        C0MZ5 c0mz5LIZ = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
            view = null;
        }
        view.setVisibility(8);
        if (!msg.isSelf()) {
            C0MZ4 c0mz4LIZ = ImDoShineMsgSettings.LIZ(msg.getMsgType());
            if (c0mz4LIZ != null) {
                c0mz5LIZ = c0mz4LIZ.LIZ();
            }
            if (msg.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                String conversationId = msg.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                long sender = msg.getSender();
                msg.getSecSender();
                IMMember iMMemberLJI = GroupMemberManager.LJI(sender, conversationId, "XMsgVideoViewHolder-FloatView");
                if (iMMemberLJI == null || (memberDisplayName = iMMemberLJI.getMemberDisplayName()) == null) {
                    memberDisplayName = "";
                }
                LIZJ(c0mz5LIZ, memberDisplayName);
                return;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(msg.getSender());
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "XMsgVideoViewHolder-FloatView";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, c0mz5LIZ, 107));
        }
    }

    public final void LIZJ(C0MZ5 c0mz5, String str) {
        String string;
        String strLIZ;
        String strLIZIZ;
        View view = null;
        if (c0mz5 == null || (strLIZIZ = c0mz5.LIZIZ()) == null || strLIZIZ.length() <= 0 || (string = StringsKt__StringsJVMKt.replace$default(strLIZIZ, "xxx", LIZIZ(str), false, 4, (Object) null)) == null) {
            View view2 = this.LIZIZ;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
                view2 = null;
            }
            string = view2.getResources().getString(R.string.__res_0x7f1144f1, LIZIZ(str));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        View view3 = this.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
            view3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.title)).setText(string);
        View view4 = this.LIZIZ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMsgVideoFloatView");
        } else {
            view = view4;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        if (c0mz5 == null || (strLIZ = c0mz5.LIZ()) == null) {
            strLIZ = "";
        }
        textView.setText(strLIZ);
    }
}
