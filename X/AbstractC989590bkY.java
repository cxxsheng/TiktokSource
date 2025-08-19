package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.0bkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC989590bkY implements InterfaceC989710bkk {
    public final InterfaceC973680bKt LIZ;
    public final ConcurrentHashMap<Integer, C989680bkh> LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final NearbyPageType LJ;

    public boolean LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC989710bkk
    public final void LIZ() throws JSONException {
        for (Map.Entry<Integer, C989680bkh> entry : this.LIZIZ.entrySet()) {
            C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
            if (C989120bjn.LIZ(this.LJ) != null) {
                RefreshMonitor.LJII(entry.getValue().LIZJ, entry.getValue().LIZIZ, 203);
            }
        }
        this.LIZIZ.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x000a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC989590bkY.LIZLLL():void");
    }

    public AbstractC989590bkY(InterfaceC973680bKt nearbyContext) {
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        this.LIZ = nearbyContext;
        this.LIZIZ = new ConcurrentHashMap<>();
        NearbyPageType pageType = nearbyContext.getPageType();
        this.LJ = pageType;
        C1002590c5W.LIZ(pageType).register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSceneHide(C989780bkr scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene.LIZ != getSceneId()) {
            return;
        }
        this.LIZJ = false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSceneShow(C989790bks scene) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (scene.LIZ != getSceneId()) {
            return;
        }
        this.LIZJ = true;
        LIZLLL();
    }

    @Override // X.InterfaceC989710bkk
    public final void LIZIZ(C989680bkh refresh) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Integer numLIZIZ = refresh.LIZJ.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 3) {
            ((C980840bWR) this).LJ(refresh);
            return;
        }
        Integer numLIZJ = refresh.LIZJ.LIZJ();
        int i = 0;
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZIZ2 = refresh.LIZJ.LIZIZ();
        if (numLIZIZ2 != null && numLIZIZ2.intValue() == 1) {
            LIZ();
        } else {
            i = iIntValue;
        }
        if (this.LIZIZ.contains(Integer.valueOf(i))) {
            C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
            if (C989120bjn.LIZ(this.LJ) != null) {
                RefreshMonitor.LJII(refresh.LIZJ, refresh.LIZIZ, 203);
            }
        }
        this.LIZIZ.put(Integer.valueOf(i), refresh);
        Integer numLJ = refresh.LIZJ.LJ();
        if ((numLJ != null && numLJ.intValue() == 1) || LIZJ()) {
            LIZLLL();
        }
    }
}
