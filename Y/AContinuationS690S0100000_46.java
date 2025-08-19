package Y;

import X.C0XF7;
import X.C1AQB;
import X.C2179241AAl;
import X.C2179251AAm;
import X.C2182511ANa;
import X.C2187481AcZ;
import X.C713310Rri;
import X.C714970RuO;
import X.InterfaceC828980WXd;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.VideoPreloadComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance.VideoPreloadComponentV2;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import kotlin.Unit;

/* loaded from: classes42.dex */
public class AContinuationS690S0100000_46 implements Continuation {
    public final int $t;
    public Object l0;

    public static final Object then$3(AContinuationS690S0100000_46 aContinuationS690S0100000_46, Task task) {
        return MvChooseCoverBitmapCreator.lambda$getCoverWithoutSeek$2((C1AQB) aContinuationS690S0100000_46.l0, task);
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            default:
                return null;
        }
    }

    public AContinuationS690S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$4(AContinuationS690S0100000_46 aContinuationS690S0100000_46, Task task) {
        C2187481AcZ c2187481AcZ = (C2187481AcZ) aContinuationS690S0100000_46.l0;
        int i = c2187481AcZ.q.LIZ;
        if (i > 0) {
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd = c2187481AcZ.p;
            if (interfaceC828980WXd != null) {
                interfaceC828980WXd.LLI(i, null);
            }
        } else {
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd2 = c2187481AcZ.p;
            if (interfaceC828980WXd2 != null) {
                interfaceC828980WXd2.LLI(0, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS690S0100000_46 aContinuationS690S0100000_46, Task task) {
        int i = C2179241AAl.LIZ[((VideoPreloadComponent) aContinuationS690S0100000_46.l0).LJIILIIL().getArguments().LIZ.LIZIZ.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C2Feed c2FeedLJJIIJZLJL = ((VideoPreloadComponent) aContinuationS690S0100000_46.l0).LJJIIJZLJL();
                if (c2FeedLJJIIJZLJL != null) {
                    c2FeedLJJIIJZLJL.LJIJ();
                } else {
                    return null;
                }
            }
            return Unit.INSTANCE;
        }
        C2Feed c2FeedLJJIIJZLJL2 = ((VideoPreloadComponent) aContinuationS690S0100000_46.l0).LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL2 != null) {
            RecyclerView recyclerView = c2FeedLJJIIJZLJL2.e;
            if (recyclerView != null) {
                c2FeedLJJIIJZLJL2.LJIILLIIL(recyclerView, true);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$1(AContinuationS690S0100000_46 aContinuationS690S0100000_46, Task task) {
        int i = C2179251AAm.LIZ[((VideoPreloadComponentV2) aContinuationS690S0100000_46.l0).LJIILIIL().getArguments().LIZ.LIZIZ.LIZIZ.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C2Feed c2FeedLJJIIJZLJL = ((VideoPreloadComponentV2) aContinuationS690S0100000_46.l0).LJJIIJZLJL();
                if (c2FeedLJJIIJZLJL != null) {
                    c2FeedLJJIIJZLJL.LJIJ();
                } else {
                    return null;
                }
            }
            return Unit.INSTANCE;
        }
        C2Feed c2FeedLJJIIJZLJL2 = ((VideoPreloadComponentV2) aContinuationS690S0100000_46.l0).LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL2 != null) {
            RecyclerView recyclerView = c2FeedLJJIIJZLJL2.e;
            if (recyclerView != null) {
                c2FeedLJJIIJZLJL2.LJIILLIIL(recyclerView, true);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$2(AContinuationS690S0100000_46 aContinuationS690S0100000_46, Task task) {
        C2182511ANa c2182511ANa = (C2182511ANa) aContinuationS690S0100000_46.l0;
        c2182511ANa.getClass();
        if (task.isCompleted() && ((Boolean) task.getResult()).booleanValue()) {
            c2182511ANa.LJFF.setValue(Boolean.TRUE);
            EffectPointModel effectPointModel = c2182511ANa.LJJIL;
            if (effectPointModel != null && TextUtils.equals(ProfileManager.VERSION, effectPointModel.getKey()) && c2182511ANa.LJJIJIIJIL) {
                C713310Rri c713310Rri = (C713310Rri) c2182511ANa.LIZJ.getValue();
                if (c713310Rri != null && c713310Rri.LJI == 0) {
                    C713310Rri c713310RriLIZIZ = C713310Rri.LIZIZ(c2182511ANa.LJJIFFI.getCurPosition());
                    c713310RriLIZIZ.LJII = c2182511ANa.LJJII.LIZ;
                    c2182511ANa.LIZJ.setValue(c713310RriLIZIZ);
                }
                c2182511ANa.LJIIJ();
                C714970RuO c714970RuO = new C714970RuO(ProfileManager.VERSION);
                c2182511ANa.LJIIIIZZ.setOverlayColor(c2182511ANa.LJJIIJZLJL);
                c2182511ANa.LJ.setValue(c714970RuO);
                c2182511ANa.LJIIJJI();
                return null;
            }
            return null;
        }
        c2182511ANa.LJFF.setValue(Boolean.FALSE);
        return null;
    }
}
