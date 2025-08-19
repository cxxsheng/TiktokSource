package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.EnterAiDoubleListPageParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394590FSk implements C0FSH {
    public final AIDoubleShowModel LIZ;
    public final EnterAiDoubleListPageParams LIZIZ;
    public final Conversation LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C394590FSk)) {
            return false;
        }
        C394590FSk c394590FSk = (C394590FSk) obj;
        return Intrinsics.areEqual(this.LIZ, c394590FSk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c394590FSk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c394590FSk.LIZJ) && this.LIZLLL == c394590FSk.LIZLLL && this.LJ == c394590FSk.LJ && this.LJFF == c394590FSk.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Conversation conversation = this.LIZJ;
        return ((((((iHashCode + (conversation == null ? 0 : conversation.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIMemberData(aiUser=");
        sb.append(this.LIZ);
        sb.append(", enterParam=");
        sb.append(this.LIZIZ);
        sb.append(", conversation=");
        sb.append(this.LIZJ);
        sb.append(", headerPosition=");
        sb.append(this.LIZLLL);
        sb.append(", footerPosition=");
        sb.append(this.LJ);
        sb.append(", showDivider=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0FSH
    public final String getId() {
        return this.LJI;
    }

    public C394590FSk(AIDoubleShowModel aiUser, EnterAiDoubleListPageParams enterParam, Conversation conversation, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(aiUser, "aiUser");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        this.LIZ = aiUser;
        this.LIZIZ = enterParam;
        this.LIZJ = conversation;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIMemberData_");
        sb.append(aiUser.getBotId());
        this.LJI = StringBuilderCache.release(sb);
    }
}
