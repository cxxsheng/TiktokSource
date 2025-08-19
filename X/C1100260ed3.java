package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ed3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100260ed3 implements IMParticipant {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getAlias() {
        return this.LJFF;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getBizConversationId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getBizRole() {
        return this.LJ;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getConversationId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final int getConversationType() {
        return this.LJII;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getGroupSymbol() {
        return this.LJI;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final Integer getRoleId() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant
    public final String getUid() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMParticipantImpl(uid='");
        sb.append(this.LIZ);
        sb.append("', bizConversationId='");
        sb.append(this.LIZIZ);
        sb.append("', conversationId='");
        sb.append(this.LIZJ);
        sb.append("', roleId=");
        sb.append(this.LIZLLL);
        sb.append(", bizRole='");
        sb.append(this.LJ);
        sb.append("', alias='");
        sb.append(this.LJFF);
        sb.append("', groupSymbol='");
        sb.append(this.LJI);
        sb.append("', conversationType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1100260ed3(int i, Integer num, String uid, String bizConversationId, String conversationId, String bizRole, String alias, String groupSymbol) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(bizRole, "bizRole");
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(groupSymbol, "groupSymbol");
        this.LIZ = uid;
        this.LIZIZ = bizConversationId;
        this.LIZJ = conversationId;
        this.LIZLLL = num;
        this.LJ = bizRole;
        this.LJFF = alias;
        this.LJI = groupSymbol;
        this.LJII = i;
    }
}
