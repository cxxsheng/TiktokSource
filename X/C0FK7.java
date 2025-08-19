package X;

import androidx.compose.ui.ModifierNodeDetachedCancellationException;
import androidx.compose.ui.draw.PainterNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* renamed from: X.0FK7, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FK7 implements InterfaceC390020FAv {
    public CoroutineScope b;
    public int c;
    public C0FK7 e;
    public C0FK7 f;
    public ObserverNodeOwnerScope g;
    public NodeCoordinator h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1548m;
    public C0FK7 a = this;
    public int d = -1;

    public boolean LJLLL() {
        return !(this instanceof PainterNode);
    }

    public void LJLZ() {
    }

    public void LJZ() {
    }

    public void LJZI() {
    }

    @Override // X.InterfaceC390020FAv
    public final C0FK7 getNode() {
        return this.a;
    }

    public void LJZL() {
        if (this.f1548m) {
            LJZI();
        } else {
            "reset() called on an unattached node".toString();
            throw new IllegalStateException("reset() called on an unattached node");
        }
    }

    public final CoroutineScope LJLLJ() {
        CoroutineScope coroutineScope = this.b;
        if (coroutineScope == null) {
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(C0FK2.LJFF(this).getCoroutineContext().plus(JobKt.Job((Job) C0FK2.LJFF(this).getCoroutineContext().get(Job.Key))));
            this.b = CoroutineScope;
            return CoroutineScope;
        }
        return coroutineScope;
    }

    public void LJLLLL() {
        if (!this.f1548m) {
            if (this.h != null) {
                this.f1548m = true;
                this.k = true;
                return;
            } else {
                "attach invoked on a node without a coordinator".toString();
                throw new IllegalStateException("attach invoked on a node without a coordinator");
            }
        }
        "node attached multiple times".toString();
        throw new IllegalStateException("node attached multiple times");
    }

    public void LL() {
        if (this.f1548m) {
            if (this.k) {
                this.k = false;
                LJLZ();
                this.l = true;
                return;
            }
            "Must run runAttachLifecycle() only once after markAsAttached()".toString();
            throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        "Must run markAsAttached() prior to runAttachLifecycle".toString();
        throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
    }

    public void LLD() {
        if (this.f1548m) {
            if (this.h != null) {
                if (this.l) {
                    this.l = false;
                    LJZ();
                    return;
                } else {
                    "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()".toString();
                    throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
                }
            }
            "detach invoked on a node without a coordinator".toString();
            throw new IllegalStateException("detach invoked on a node without a coordinator");
        }
        "node detached multiple times".toString();
        throw new IllegalStateException("node detached multiple times");
    }

    public void LJLLLLLL() {
        if (this.f1548m) {
            if (!this.k) {
                if (!this.l) {
                    this.f1548m = false;
                    CoroutineScope coroutineScope = this.b;
                    if (coroutineScope != null) {
                        CoroutineScopeKt.cancel(coroutineScope, new ModifierNodeDetachedCancellationException());
                        this.b = null;
                        return;
                    }
                    return;
                }
                "Must run runDetachLifecycle() before markAsDetached()".toString();
                throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
            }
            "Must run runAttachLifecycle() before markAsDetached()".toString();
            throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
        }
        "Cannot detach a node that is not attached".toString();
        throw new IllegalStateException("Cannot detach a node that is not attached");
    }

    public void LLF(NodeCoordinator nodeCoordinator) {
        this.h = nodeCoordinator;
    }
}
