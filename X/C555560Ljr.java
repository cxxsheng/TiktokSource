package X;

import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0Ljr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555560Ljr implements C0LU9<IMMember> {
    public final Set<Long> LIZ;
    public final Set<Integer> LIZIZ;

    @Override // X.C0LU9
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public C555560Ljr(Set<Long> set, Set<Integer> set2) {
        this.LIZ = set;
        this.LIZIZ = set2;
    }

    @Override // X.C0LU9
    public final Object LIZJ(C0LUJ c0luj, List<? extends IMMember> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZ(C0LUJ c0luj, IMMember iMMember, Continuation continuation) {
        Integer numBoxInt;
        IMMember iMMember2 = iMMember;
        Set<Long> set = this.LIZ;
        if (set != null && set.contains(Boxing.boxLong(iMMember2.getUid()))) {
            return Boxing.boxBoolean(false);
        }
        Set<Integer> set2 = this.LIZIZ;
        if (set2 != null) {
            Member member = iMMember2.getMember();
            if (member != null) {
                numBoxInt = Boxing.boxInt(member.getRole());
            } else {
                numBoxInt = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(set2, numBoxInt)) {
                return Boxing.boxBoolean(false);
            }
        }
        return Boxing.boxBoolean(true);
    }
}
