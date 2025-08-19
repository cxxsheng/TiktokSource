package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.group.GroupRecord;
import com.bytedance.scene.utlity.SceneInternalException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.1Dtv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2274681Dtv extends AbstractC2274791Du6 {
    public final int LJI;
    public final String LJII;
    public final State LJIIIIZZ;
    public final /* synthetic */ C2274661Dtt LJIIIZ;

    public abstract void LIZIZ(boolean z);

    public void LIZJ(boolean z) {
    }

    public final void LIZ(RunnableC2274871DuE runnableC2274871DuE) {
        HashMap<Scene, C2275201Dul> map = C2274661Dtt.LJIIIZ;
        C2275201Dul c2275201Dul = map.get(this.LIZ);
        if (c2275201Dul != null) {
            c2275201Dul.LIZ();
            if (map.get(this.LIZ) != null) {
                throw new SceneInternalException("CancellationSignal cancel callback should remove target Scene from CancellationSignal map");
            }
        }
        if (!this.LJIIIZ.LIZJ(this.LIZ)) {
            if (this.LIZ.getState() == State.NONE) {
                C2273811DsW.LJI(this.LJII, "tag can't be null");
                C2274731Du0 c2274731Du0 = this.LJIIIZ.LIZJ;
                int i = this.LJI;
                Scene scene = this.LIZ;
                String str = this.LJII;
                GroupRecord groupRecord = new GroupRecord();
                groupRecord.a = i;
                C2273811DsW.LJI(scene, "scene can't be null");
                groupRecord.b = scene;
                C2273811DsW.LJI(str, "tag can't be null");
                groupRecord.c = str;
                groupRecord.f = scene.getClass().getName();
                ((ArrayList) c2274731Du0.LIZ).add(groupRecord);
                ((HashMap) c2274731Du0.LIZIZ).put(groupRecord.b, groupRecord);
                ((HashMap) c2274731Du0.LIZJ).put(groupRecord.c, groupRecord);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Scene state is ");
                sb.append(this.LIZ.getState().name);
                sb.append(" but it is not added to record list");
                throw new SceneInternalException(StringBuilderCache.release(sb));
            }
        }
        boolean z = false;
        if (this.LIZJ) {
            this.LJIIIZ.LIZJ.LIZ(this.LIZ).d = false;
        }
        if (this.LIZLLL) {
            this.LJIIIZ.LIZJ.LIZ(this.LIZ).d = true;
        }
        if (this.LIZ.getState() != this.LJIIIIZZ) {
            z = true;
        }
        LIZJ(z);
        this.LJIIIZ.LIZ(this.LIZ);
        C2274661Dtt c2274661Dtt = this.LJIIIZ;
        c2274661Dtt.LJIIIZ(c2274661Dtt.LIZ, this.LIZ, this.LJIIIIZZ, this.LJ, new Runnable() { // from class: X.1Du7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC2274681Dtv abstractC2274681Dtv = this.a;
                abstractC2274681Dtv.LJIIIZ.LIZLLL(abstractC2274681Dtv.LIZ);
            }
        });
        if (this.LJ) {
            C2274731Du0 c2274731Du02 = this.LJIIIZ.LIZJ;
            GroupRecord groupRecordLIZ = c2274731Du02.LIZ(this.LIZ);
            ((ArrayList) c2274731Du02.LIZ).remove(groupRecordLIZ);
            ((HashMap) c2274731Du02.LIZIZ).remove(groupRecordLIZ.b);
            ((HashMap) c2274731Du02.LIZJ).remove(groupRecordLIZ.c);
        }
        LIZIZ(z);
        runnableC2274871DuE.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2274681Dtv(C2274661Dtt c2274661Dtt, Scene scene, int i, String str, State state, boolean z, boolean z2, boolean z3) {
        super(c2274661Dtt, scene, state, z, z2, z3);
        this.LJIIIZ = c2274661Dtt;
        if (z && z2) {
            throw new IllegalArgumentException("cant forceShow with forceHide");
        }
        this.LJI = i;
        this.LJII = str;
        this.LJIIIIZZ = state;
    }
}
