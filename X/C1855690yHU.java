package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855690yHU {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("last_show_time")
    public final long LIZ;

    @SerializedName("show_days")
    public final int LIZIZ;

    @SerializedName("group_on_tag")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855690yHU)) {
            return false;
        }
        C1855690yHU c1855690yHU = (C1855690yHU) obj;
        return this.LIZ == c1855690yHU.LIZ && this.LIZIZ == c1855690yHU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1855690yHU.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatGroupIndicatorShowData(indicatorLastShowTime=");
        sb.append(this.LIZ);
        sb.append(", indicatorShowDays=");
        sb.append(this.LIZIZ);
        sb.append(", groupOnTag=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1855690yHU() {
        this(0L, 0, null);
    }

    public final void LIZLLL(String str, boolean z) {
        Conversation conversationLJII;
        if (str == null || !IncentiveChatEntranceSetting.LIZ().LJ()) {
            return;
        }
        if ((z || C970350bFW.LIZ(str) != null) && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null) {
            ConversationExtKt.LLLII(conversationLJII, "incentive_chat_group_indicator_show_data", GsonUtil.LJIIL(this), true);
        }
    }

    public C1855690yHU(long j, int i, String str) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
