package X;

import android.content.Context;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747190vSU extends GroupSession {
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3727J;
    public boolean K;
    public boolean L;
    public boolean M;

    /* renamed from: O, reason: collision with root package name */
    public boolean f3728O;
    public String G = "";
    public String N = "";

    public final boolean LJLIIIL() {
        if (!this.H && !this.C && !this.D && !this.F && !this.E && !this.f3727J && !this.I && !this.L && !this.M && !this.K && !this.f3728O) {
            return false;
        }
        return true;
    }

    public final void LJLI(boolean z) {
        Conversation conversationLJII;
        String str;
        String str2;
        String string;
        if (LJLIIIL() && (conversationLJII = C1723450uqC.LIZ().LJII(this.v)) != null) {
            String strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            HashMap map = new HashMap();
            String str3 = "";
            if (this.M) {
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo == null || (string = Long.valueOf(coreInfo.getOwner()).toString()) == null) {
                    string = "";
                }
                map.put("anchor_id", string);
                str = this.N;
            } else if (this.f3727J) {
                str = "host_birthday";
            } else if (this.L) {
                str = "anchor_day";
            } else if (this.I) {
                str = "fans_cnt";
            } else if (this.K) {
                str = "group_owner_certified";
            } else if (this.H) {
                str = "at_by_others";
            } else if (this.D) {
                str = "unread_coupon";
            } else if (this.C) {
                str = "unread_group_owner_msg";
            } else if (this.F) {
                str = "ask_for_update";
            } else if (this.E) {
                str = "poll";
            } else if (!this.f3728O) {
                str = "";
            } else {
                str = "top_message";
            }
            if (z) {
                String sessionID = this.v;
                Intrinsics.checkNotNullExpressionValue(sessionID, "sessionID");
                C1848800y6N.LJJJJLL(sessionID, strLJJJLZIJ, str, map, LJJLJ());
                return;
            }
            map.put("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
            if (ConversationExtKt.LLJJ(conversationLJII)) {
                str3 = "social_group";
            } else if (ConversationExtKt.LLILZ(conversationLJII)) {
                str3 = "public_group";
            }
            map.put("group_type_new", str3);
            if (!conversationLJII.isMute()) {
                str2 = "recieve_all_msg";
            } else if (ConversationExtKt.LLILIL(conversationLJII)) {
                str2 = "recieve_important_msg_only";
            } else {
                str2 = "mute_all_msg";
            }
            map.put("mute_status", str2);
            map.put("unread_msg_cnt", String.valueOf(conversationLJII.getUnreadCount()));
            String sessionID2 = this.v;
            Intrinsics.checkNotNullExpressionValue(sessionID2, "sessionID");
            C1848800y6N.LJJJJZ(sessionID2, strLJJJLZIJ, str, map, LJJLJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession
    public final void LJJLIIJ(int i, int i2, Context context, AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        super.LJJLIIJ(i, i2, context, session);
        if (i != 1) {
            if (i == 2) {
                LJLI(true);
                return;
            }
            return;
        }
        LJLI(true);
        Keva.getRepo("landing_ds_filter_user").storeLong("last_fans_group_click_time", System.currentTimeMillis());
        if (this.F) {
            String urgeId = this.G;
            String sessionID = this.v;
            Intrinsics.checkNotNullExpressionValue(sessionID, "sessionID");
            IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: X.0ufJ
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    C1747190vSU c1747190vSU = this.a;
                    c1747190vSU.getClass();
                    c1747190vSU.G = "";
                    this.a.F = false;
                }
            };
            Intrinsics.checkNotNullParameter(urgeId, "urgeId");
            C1754620veT.LIZ(sessionID).LJIJ("a:s_last_show_hint_urge_id", urgeId, iRequestListener, true);
        }
        if (this.f3727J) {
            this.f3727J = false;
        }
        if (this.I) {
            this.I = false;
        }
        if (this.L) {
            this.L = false;
        }
        if (!this.K) {
            return;
        }
        this.K = false;
    }
}
