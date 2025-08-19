package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.ability.AIDoubleShowModel;
import com.ss.android.ugc.aweme.im.group.api.ability.ActionType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXT {
    public final AIDoubleShowModel LIZ;
    public final String LIZIZ;
    public final ActionType LIZJ;
    public final Integer LIZLLL;
    public final C0FXU LJ;
    public HashMap<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FXT)) {
            return false;
        }
        C0FXT c0fxt = (C0FXT) obj;
        return Intrinsics.areEqual(this.LIZ, c0fxt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0fxt.LIZIZ) && this.LIZJ == c0fxt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0fxt.LIZLLL) && Intrinsics.areEqual(this.LJ, c0fxt.LJ) && Intrinsics.areEqual(this.LJFF, c0fxt.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C0FXU c0fxu = this.LJ;
        int iHashCode3 = (iHashCode2 + (c0fxu == null ? 0 : c0fxu.hashCode())) * 31;
        HashMap<String, String> map = this.LJFF;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIDetailDialogParam(aiUser=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", position=");
        sb.append(this.LIZLLL);
        sb.append(", listener=");
        sb.append(this.LJ);
        sb.append(", ext=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FXT(AIDoubleShowModel aiUser, String conversationId, ActionType actionType, Integer num, C0FXU c0fxu, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(aiUser, "aiUser");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = aiUser;
        this.LIZIZ = conversationId;
        this.LIZJ = actionType;
        this.LIZLLL = num;
        this.LJ = c0fxu;
        this.LJFF = map;
    }
}
