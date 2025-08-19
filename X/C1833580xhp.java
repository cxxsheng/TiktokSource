package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;

/* renamed from: X.0xhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833580xhp implements InterfaceC2201251Aym {
    public static final /* synthetic */ int f = 0;
    public final Activity a;
    public final Conversation b;
    public int d;
    public final String c = null;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS867S0100000_36(this, 443));

    @Override // X.InterfaceC2201251Aym
    public final void onUploadAvatar() {
        IMLog iMLog = IMLog.LIZ;
        if (this.a != null) {
            EventBusWrapper.post(new Object() { // from class: X.0xhq
            });
        }
    }

    @Override // X.InterfaceC2201251Aym
    public final void onChooseAvatar(String str) {
        String str2;
        int i = this.d;
        String conversationId = null;
        if (i == 10018) {
            str2 = "camera";
        } else if (i == 10017) {
            str2 = "album";
        } else {
            str2 = null;
        }
        if (!TextUtils.equals(this.c, "chat_setting") && !TextUtils.equals(this.c, "chat_more_setting")) {
            Conversation conversation = this.b;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("image_source", str2);
            C1866710yZG.LJFF("chat_logo_replace_submit", c1849320y7D.builder());
        } else {
            ChatProfileLogger.LIZ(this.b, str2, this.c);
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            return;
        }
        ((InterfaceC1833140xh7) this.e.getValue()).LJJIII(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChooseAvatar ");
        sb.append(str);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public C1833580xhp(Activity activity, Conversation conversation) {
        this.a = activity;
        this.b = conversation;
    }
}
