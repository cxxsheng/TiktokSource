package X;

import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.16oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20930516oe {
    public final C20912516lk LIZ;
    public final PkBaseStateMachine.Source LIZIZ;
    public final String LIZJ;

    public final String toString() {
        return this.LIZJ;
    }

    public final boolean LIZ() {
        if (!(this instanceof C20958016t5) && !(this instanceof C20959516tK)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        if (!(this instanceof C20930716og) && !(this instanceof C20959416tJ)) {
            return false;
        }
        return true;
    }

    public final RevPkState LIZJ() {
        if (this instanceof C20930716og) {
            return RevPkState.DISABLE;
        }
        if (this instanceof C20958016t5) {
            return RevPkState.PK;
        }
        if (this instanceof C20959516tK) {
            return RevPkState.PENAL;
        }
        if (this instanceof C20959416tJ) {
            return RevPkState.FINISHED;
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC20930516oe(C20912516lk c20912516lk, PkBaseStateMachine.Source source, String str) {
        this.LIZ = c20912516lk;
        this.LIZIZ = source;
        this.LIZJ = str;
    }
}
