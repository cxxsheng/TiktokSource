package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeActivity;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859640yNr extends C1754790vek {
    public static long Q = -1;

    @SerializedName("last_msg_is_self")
    public boolean K;

    @SerializedName("last_conversationId")
    public String L;

    @SerializedName("last_strange_msg")
    public Message M;

    @SerializedName("can_show_high_prority_content")
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("hint_content")
    public String f3835O;
    public String P;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession, X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "stranger_1";
    }

    @Override // X.C1754790vek, com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession, X.AbstractC1859050yMu
    public final int LJJ() {
        return 2;
    }

    public final boolean LLFII() {
        return this.N;
    }

    public final String LLFZ() {
        return this.L;
    }

    public final Message LLIFFJFJJ() {
        return this.M;
    }

    @Override // X.C1754790vek, com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession, X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0yNs
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(final Context ctx, AbstractC1859050yMu abstractC1859050yMu, int i, final int i2, Map map) {
                final C1859640yNr c1859640yNr = this.LIZ;
                c1859640yNr.getClass();
                boolean z = true;
                if (i == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putString("page_entrance", c1859640yNr.P);
                    Bundle bundle2 = new Bundle();
                    bundle2.putAll(bundle);
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intent intent = new Intent(ctx, (Class<?>) StrangerListTabModeActivity.class);
                    intent.putExtras(bundle2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ctx, intent);
                    long jLJIL = c1859640yNr.LJIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("markRead:");
                    sb.append(C1859640yNr.Q);
                    sb.append(", ");
                    sb.append(jLJIL);
                    IMLog.i("StrangerCellSession", StringBuilderCache.release(sb));
                    if (jLJIL > C1859640yNr.Q) {
                        C1859640yNr.Q = jLJIL;
                        C1754050vdY.LJ().LIZ.storeLong("strange_cell_read_time", jLJIL);
                    }
                    DmtSameLogicProxy dmtSameLogicProxy = C1754270vdu.LIZ().getDmtSameLogicProxy();
                    if (dmtSameLogicProxy != null) {
                        dmtSameLogicProxy.strangerMarkRead("strangerCell markRead");
                    }
                    new C1854550yFe();
                    C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
                    c1854620yFl.LIZ.setEventName("message_click");
                    c1854620yFl.LIZ.setLabelName("stranger");
                    c1854620yFl.LIZ.setValue(null);
                    C1866710yZG.onEvent(c1854620yFl);
                    HashMap map2 = new HashMap();
                    map2.put("is_hint_show", "0");
                    C1866710yZG.LJFF("im_click_stranger_message", map2);
                    return;
                }
                if (i == 0) {
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    String string = ctx.getString(R.string.__res_0x7f113e57);
                    Function0 function0 = new Function0() { // from class: X.0yNu
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            C1859640yNr c1859640yNr2 = c1859640yNr;
                            int i3 = i2;
                            Context context = ctx;
                            c1859640yNr2.getClass();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(i3);
                            sb2.append(":actionType hit long_click,and click for:");
                            sb2.append(5);
                            C1858930yMi.LIZIZ(StringBuilderCache.release(sb2));
                            C1754740vef c1754740vef = C1754740vef.LIZ;
                            C1859660yNt c1859660yNt = new C1859660yNt(c1859640yNr2, false);
                            c1754740vef.getClass();
                            C1754740vef.LIZLLL(context, null, null, 2, c1859660yNt);
                            return null;
                        }
                    };
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, string, true, function0);
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                    c1859640yNr.LJLIIIL();
                    return;
                }
                if (i != 5) {
                    return;
                }
                C1754740vef c1754740vef = C1754740vef.LIZ;
                C1859660yNt c1859660yNt = new C1859660yNt(c1859640yNr, z);
                c1754740vef.getClass();
                C1754740vef.LIZLLL(ctx, null, null, 2, c1859660yNt);
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final int hashCode() {
        return super.hashCode();
    }

    @Override // X.C1754790vek, X.AbstractC1859050yMu
    public final String LJIIIZ() {
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f11499e);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession
    public final void LJLIIIL() {
        C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "inner_message", "", "陌生人消息", "", "", false, true, false, null));
    }

    public static C1859640yNr LLI() {
        C1859640yNr c1859640yNr = new C1859640yNr("");
        c1859640yNr.LJJJJI(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11499e));
        c1859640yNr.LJJJJL(System.currentTimeMillis());
        c1859640yNr.K = false;
        c1859640yNr.L = "";
        c1859640yNr.LJJIL(Integer.valueOf(R.drawable.im_session_stranger));
        c1859640yNr.M = null;
        c1859640yNr.LJJJ("暂无消息");
        c1859640yNr.LJJJJLL(0);
        return c1859640yNr;
    }

    public static boolean LLII() {
        for (Activity activity : ActivityStack.getActivityStack()) {
            if (activity instanceof StrangerListTabModeActivity) {
                C1754050vdY.LJ().LIZ.storeLong("strange_cell_read_time", System.currentTimeMillis());
                Q = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getLastReadTimeStamp is in stranger box:");
                sb.append(Q);
                IMLog.i("StrangerCellSession", StringBuilderCache.release(sb));
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC1859050yMu
    public final String LJFF() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        String strLIZIZ = C1850920y9n.LIZIZ(this, "session_box.content.stranger_v2", LLFZ());
        if (!TextUtils.isEmpty(strLIZIZ)) {
            if (!this.K) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11499f, LLIIII(strLIZIZ)));
                sb.append(super.LJFF());
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149a0, LLIIII(strLIZIZ), LLIIII(C0FQE.LIZIZ().getNickname())));
            sb2.append(super.LJFF());
            return StringBuilderCache.release(sb2);
        }
        return super.LJFF();
    }

    public C1859640yNr(String str) {
        super(str);
        this.P = "MESSAGE_TAG";
    }

    public static String LLIIII(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 6) {
            String strSubstring = str.substring(0, 6);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // X.AbstractC1859050yMu
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1859640yNr)) {
            return false;
        }
        C1859640yNr c1859640yNr = (C1859640yNr) obj;
        if (TextUtils.equals(this.L, c1859640yNr.L) && TextUtils.equals(LJIIIZ(), c1859640yNr.LJIIIZ()) && TextUtils.equals(LJFF(), c1859640yNr.LJFF()) && LJIL() == c1859640yNr.LJIL() && LJJII() == c1859640yNr.LJJII()) {
            return true;
        }
        return false;
    }

    public static C1859640yNr LLFFF(IMBaseSession iMBaseSession, StrangerBox strangerBox) {
        boolean zEquals;
        Conversation conversation = strangerBox.LIZIZ;
        String strLJIJ = ConversationExtKt.LJIJ(conversation);
        Message lastMessage = conversation.getLastMessage();
        if (TextUtils.isEmpty(strLJIJ) && lastMessage != null) {
            strLJIJ = lastMessage.getSecSender();
        }
        if (lastMessage != null) {
            zEquals = TextUtils.equals(lastMessage.getSecSender(), C0FQE.LIZIZ().getSecUid());
        } else {
            zEquals = false;
        }
        long jLJ = C1754620veT.LJ(iMBaseSession.LJIIZILJ());
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        String strValueOf = String.valueOf(jLJ);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJ;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "StrangerCellSession-convertToStrangerCellSession";
        IMUserRepository iMUserRepository = IMUserRepository.LIZ;
        IMUserRepository.LJIILJJIL(userRequestParam2, null);
        C1859640yNr c1859640yNr = new C1859640yNr(strLJIJ);
        c1859640yNr.LJJJJI(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11499e));
        long jLJIL = iMBaseSession.LJIL();
        long jLJLIL = ConversationExtKt.LJLIL(conversation);
        if (jLJLIL > 0 && jLJIL < jLJLIL) {
            jLJIL = jLJLIL;
        }
        c1859640yNr.LJJJJL(jLJIL);
        c1859640yNr.K = zEquals;
        c1859640yNr.L = iMBaseSession.LJIIZILJ();
        c1859640yNr.LJJIL(Integer.valueOf(R.drawable.im_session_stranger));
        c1859640yNr.M = conversation.getLastMessage();
        String strLJFF = iMBaseSession.LJFF();
        strLJFF.toString();
        c1859640yNr.LJJJ(strLJFF);
        if (LLII()) {
            c1859640yNr.LJJJJLL(0);
            return c1859640yNr;
        }
        if (Q <= 0) {
            Q = C1754050vdY.LJ().LIZ.getLong("strange_cell_read_time", 0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastReadTimeStamp:");
        sb.append(Q);
        IMLog.i("StrangerCellSession", StringBuilderCache.release(sb));
        if (Q < c1859640yNr.LJIL() && !C1859720yNz.LIZIZ(lastMessage)) {
            c1859640yNr.LJJJJLL(iMBaseSession.LJJII());
            return c1859640yNr;
        }
        c1859640yNr.LJJJJLL(0);
        return c1859640yNr;
    }
}
