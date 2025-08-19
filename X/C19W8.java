package X;

import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeMemberManager;
import com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy;

/* renamed from: X.19W8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19W8 implements IPlayStrategy {
    public static final C19W8 LIZ = new C19W8();

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean shouldPlay(boolean z) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public final boolean canHandle() {
        boolean z;
        synchronized (FreeMemberManager.a) {
            z = FreeMemberManager.b;
        }
        return z;
    }
}
