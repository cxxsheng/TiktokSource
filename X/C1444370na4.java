package X;

import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;

/* renamed from: X.0na4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444370na4 implements InterfaceC1444380na5<AbstractC1444290nZw>, InterfaceC1445020nb7 {
    public final PreviewSourceParam a;
    public final PropertyOwner<AbstractC1444290nZw> b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1444380na5
    public final AbstractC1443810nZA LIZIZ() {
        return C1443820nZB.LIZ;
    }

    @Override // X.InterfaceC1444380na5
    public final Observable<AbstractC1444290nZw> LIZ() {
        return C0PBC.LIZJ(this.b);
    }

    @Override // X.InterfaceC1444380na5
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final AbstractC1444290nZw getValue() {
        return this.b.c;
    }

    public static boolean LIZJ(LiveMode liveMode) {
        if (!C1444620naT.LIZ.getValue().booleanValue() && liveMode == LiveMode.SCREEN_RECORD) {
            return true;
        }
        return false;
    }

    public static void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init with ");
        sb.append(str);
        ALogger.e("LiveModeManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.bytedance.android.livesdkapi.depend.model.live.LiveMode] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1444370na4(com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene r11, com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse r12, com.bytedance.android.live.broadcast.api.model.PreviewSourceParam r13) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1444370na4.<init>(com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene, com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse, com.bytedance.android.live.broadcast.api.model.PreviewSourceParam):void");
    }
}
