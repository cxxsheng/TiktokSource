package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC307990BvW implements InterfaceC307540Bun {
    public final DataCenter LIZ;
    public C307970BvU LIZIZ;
    public C308000BvX LIZJ = new C308000BvX();
    public C308010BvY LIZLLL = new C308010BvY(this);
    public boolean LJ;
    public AbstractC307990BvW LJFF;
    public Map<String, InterfaceC307540Bun> LJI;

    public abstract void LIZ();

    @Override // X.InterfaceC307540Bun
    public final C307970BvU LJLZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC307540Bun
    public final void onDestory() {
        this.LJ = true;
        Map<String, InterfaceC307540Bun> map = this.LJI;
        if (map != null) {
            ((HashMap) map).clear();
        }
        C308000BvX c308000BvX = this.LIZJ;
        if (c308000BvX != null && (true ^ c308000BvX.LIZ.isEmpty())) {
            c308000BvX.LIZ.clear();
        }
    }

    @Override // X.InterfaceC307540Bun
    public final void LJLLLLLL(AbstractC307990BvW abstractC307990BvW) {
        this.LJFF = abstractC307990BvW;
    }

    @Override // X.InterfaceC307540Bun
    public final AbstractC307990BvW LJZI(C0CAT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C308000BvX c308000BvX = this.LIZJ;
        if (c308000BvX != null) {
            c308000BvX.LIZ.remove(action);
        }
        return this;
    }

    public AbstractC307990BvW(LifecycleOwner lifecycleOwner) {
        DataCenter dataCenter = new DataCenter();
        this.LIZ = dataCenter;
        dataCenter.lifecycleOwner = lifecycleOwner;
        LIZ();
        this.LIZIZ = new C307970BvU(this);
    }

    @Override // X.InterfaceC307540Bun
    public final void LJZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.lambda$put$1(key, obj);
    }

    @Override // X.InterfaceC307540Bun
    public final AbstractC307990BvW LJLLLL(C0CAT action, InterfaceC308020BvZ effect) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(effect, "effect");
        C308000BvX c308000BvX = this.LIZJ;
        if (c308000BvX != null) {
            c308000BvX.LIZ.put(action, effect);
        }
        return this;
    }

    @Override // X.InterfaceC307540Bun
    public final void LJLLL(C0CAT action, Object obj) {
        C308010BvY c308010BvY;
        Map<String, InterfaceC307540Bun> map;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.LJ && (c308010BvY = this.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effect action is <");
            sb.append(action.LIZ);
            ALogger.d("Live_Redux_Action", StringBuilderCache.release(sb));
            AbstractC307990BvW abstractC307990BvW = c308010BvY.LIZ;
            C308000BvX c308000BvX = abstractC307990BvW.LIZJ;
            if (c308000BvX != null) {
                c308000BvX.LIZ(action, abstractC307990BvW, obj);
            }
            AbstractC307990BvW abstractC307990BvW2 = c308010BvY.LIZ;
            if (!abstractC307990BvW2.LJ && (map = abstractC307990BvW2.LJI) != null && (!((HashMap) map).isEmpty())) {
                Map<String, InterfaceC307540Bun> map2 = abstractC307990BvW2.LJI;
                Intrinsics.checkNotNull(map2);
                for (InterfaceC307540Bun interfaceC307540Bun : ((HashMap) map2).values()) {
                    if (interfaceC307540Bun != null) {
                        interfaceC307540Bun.LJLLL(action, obj);
                    }
                }
            }
        }
    }
}
