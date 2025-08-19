package Y;

import X.AbstractC722690SGi;
import X.C08VT;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;

/* loaded from: classes10.dex */
public class AObjectS14S0310000_17 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS14S0310000_17 aObjectS14S0310000_17, Object obj) {
        InfiniMusicPreloadComponent infiniMusicPreloadComponent = (InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0;
        if (!infiniMusicPreloadComponent.C) {
            infiniMusicPreloadComponent.U0((AVMusic) aObjectS14S0310000_17.l1, aObjectS14S0310000_17.z3, (AbstractC722690SGi) aObjectS14S0310000_17.l2);
            ((InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0).C = true;
        }
    }

    public static final void onChanged$2(AObjectS14S0310000_17 aObjectS14S0310000_17, Object obj) {
        Status status;
        TaskStatus taskStatus = (TaskStatus) obj;
        if (taskStatus != null) {
            status = taskStatus.getStatus();
        } else {
            status = null;
        }
        if (status == Status.APPLY_SUCCESS) {
            ((InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0).U0((AVMusic) aObjectS14S0310000_17.l1, aObjectS14S0310000_17.z3, (AbstractC722690SGi) aObjectS14S0310000_17.l2);
        }
    }

    public static final void onChanged$0(AObjectS14S0310000_17 aObjectS14S0310000_17, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0).D0().HS().LIZLLL((InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0);
            ((InfiniMusicPreloadComponent) aObjectS14S0310000_17.l0).P0((AVMusic) aObjectS14S0310000_17.l1, aObjectS14S0310000_17.z3, (AbstractC722690SGi) aObjectS14S0310000_17.l2);
        }
    }

    public AObjectS14S0310000_17(InfiniMusicPreloadComponent infiniMusicPreloadComponent, AVMusic aVMusic, boolean z, AbstractC722690SGi abstractC722690SGi, int i) {
        this.$t = i;
        this.l0 = infiniMusicPreloadComponent;
        this.l1 = aVMusic;
        this.z3 = z;
        this.l2 = abstractC722690SGi;
    }
}
