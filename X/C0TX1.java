package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TX1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TX1 implements C0T73 {
    public final Object LIZ;
    public final Object LIZIZ;
    public final PublishCallback LIZJ;
    public C0T50 LIZLLL;
    public boolean LJ;
    public C0TX6 LJFF;
    public boolean LJI;

    public final void LIZ(C0TX4 c0tx4) {
        String strRelease;
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        if (Intrinsics.areEqual(c0tx4, new C0TX4() { // from class: X.0TX5
        })) {
            strRelease = "";
        } else if (c0tx4 instanceof C0TX2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed:");
            sb.append(((C0TX2) c0tx4).LIZ.getMessage());
            strRelease = StringBuilderCache.release(sb);
        } else if (c0tx4 instanceof C0TX3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Success:");
            sb2.append(((C0TX3) c0tx4).LIZ);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onStageUpdate | publish_cancel_finish msg:");
        sb3.append(strRelease);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb3));
        PublishCallback publishCallback = this.LIZJ;
        if (publishCallback != null) {
            C0TLM c0tlm = new C0TLM(c0tx4);
            C0T50 c0t50 = this.LIZLLL;
            if (c0t50 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                c0t50 = null;
            }
            publishCallback.onStageUpdate("publish_cancel_finish", c0tlm, c0t50.LIZ, null);
        }
    }

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        C0TX4 c0tx3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.LIZ)) {
            if (event instanceof C0T6X) {
                this.LJ = true;
                return;
            } else {
                if (!(event instanceof C0T6Y)) {
                    return;
                }
                Object obj = ((AbstractC745490T6a) event).LIZJ;
                if (!(obj instanceof C0TX6)) {
                    return;
                }
                this.LJFF = (C0TX6) obj;
                return;
            }
        }
        if (!Intrinsics.areEqual(event.LIZ, this.LIZIZ)) {
            return;
        }
        if (event instanceof C0T6X) {
            Iterator<T> it = ((C0T6X) event).LIZLLL.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next instanceof C0T50) {
                    if (next != null) {
                        this.LIZLLL = (C0T50) next;
                        return;
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
        }
        if (event instanceof C0T6W) {
            if (this.LJ) {
                return;
            }
            LIZ(new C0TX3("not_start_end_node"));
        } else {
            if (!(event instanceof C0T6Y) || !this.LJ) {
                return;
            }
            C0TX6 c0tx6 = this.LJFF;
            if (c0tx6 == null) {
                LIZ(new C0TX2(new RuntimeException("fatal_no_cancel_result_info")));
                return;
            }
            if (c0tx6 instanceof C0TX8) {
                c0tx3 = new C0TX2(new RuntimeException("end_node_success"));
            } else if (c0tx6 instanceof C0TX7) {
                c0tx3 = new C0TX3("end_node_failed");
            } else {
                throw new NoWhenBranchMatchedException();
            }
            LIZ(c0tx3);
        }
    }

    public C0TX1(PublishNodeTag endNodeTag, Object netTag, PublishCallback publishCallback) {
        Intrinsics.checkNotNullParameter(endNodeTag, "endNodeTag");
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        this.LIZ = endNodeTag;
        this.LIZIZ = netTag;
        this.LIZJ = publishCallback;
    }
}
