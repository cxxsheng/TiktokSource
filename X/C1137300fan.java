package X;

import Y.AConsumerS112S0100000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent;
import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate.UPDATE_TYPE;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler.TaskDispatcher;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fan, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137300fan implements InterfaceC1134780fWj, InterfaceC1137480fb5, InterfaceC1137570fbE {
    public InterfaceC1137590fbG LIZ;
    public InterfaceC1137380fav<C1135780fYL> LIZIZ;
    public IBaseTask LIZJ;
    public C1135780fYL LIZLLL;
    public C1136090fYq LJ;
    public ILuckyBirdComponent.ComponentState LJFF = ILuckyBirdComponent.ComponentState.IDLE;
    public boolean LJI = true;

    @Override // X.InterfaceC1134780fWj, com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent
    public void onReceiveComponentEvent(ILuckyBirdComponent.ComponentName from, boolean z, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC1134780fWj
    public final IBaseTask LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent
    public final ILuckyBirdComponent.ComponentState getState() {
        return this.LJFF;
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent
    public final void release() {
        IBaseTask iBaseTask = this.LIZJ;
        if (iBaseTask != null) {
            iBaseTask.release();
        }
        InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav = this.LIZIZ;
        if (interfaceC1137380fav != null) {
            interfaceC1137380fav.LJI(this.LJ);
        }
        this.LJFF = ILuckyBirdComponent.ComponentState.DIED;
        this.LIZJ = null;
        this.LJI = true;
        this.LJ = null;
    }

    public final void LJII() {
        this.LIZLLL = null;
        if (this.LJI) {
            this.LJFF = ILuckyBirdComponent.ComponentState.ACTIVE;
            if (this.LJ == null) {
                this.LJ = new C1136090fYq();
            }
            InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav = this.LIZIZ;
            if (interfaceC1137380fav != null) {
                interfaceC1137380fav.LIZJ(this.LJ);
            }
            InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav2 = this.LIZIZ;
            if (interfaceC1137380fav2 != null) {
                interfaceC1137380fav2.LJFF(LJI(UPDATE_TYPE.UPDATE_TYPE_PENDANT_COLD_START));
            }
        } else {
            InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav3 = this.LIZIZ;
            if (interfaceC1137380fav3 != null) {
                interfaceC1137380fav3.LJ(LJI(UPDATE_TYPE.UPDATE_TYPE_PENDANT_DONE_READ));
            }
        }
        this.LJI = false;
    }

    public C1137300fan() {
        C1137170faa.LIZ(3, " ", "LuckyPendantComponent init1");
        C1137400fax.LIZ("NORMAL_PLAY").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 31), 20));
        C1137400fax.LIZ("SLIDE_UP").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 34), 20));
        C1137400fax.LIZ("SLIDE_AND_PLAY").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 33), 20));
        C1137400fax.LIZ("PLAY_COMPLETED").subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 32), 20));
    }

    @Override // X.InterfaceC1134780fWj
    public final void LIZJ(IncentivePendantPresenter pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.LIZIZ = pendantView;
    }

    @Override // X.InterfaceC1137480fb5
    public final void LIZIZ(C1137290fam c1137290fam) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataChanged");
        sb.append(c1137290fam);
        C1137170faa.LIZ(3, " ", StringBuilderCache.release(sb));
        LJII();
    }

    @Override // X.InterfaceC1134780fWj
    public final void LIZLLL(String scene) {
        IBaseTask.STATUS status;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pausePendant ");
        sb.append(scene);
        C1137170faa.LIZ(4, " ", StringBuilderCache.release(sb));
        if (scene.length() == 0) {
            C1137170faa.LIZ(4, " ", "pausePendant scene is empty return ");
            return;
        }
        IBaseTask iBaseTask = this.LIZJ;
        if (iBaseTask != null) {
            status = iBaseTask.getStatus();
        } else {
            status = null;
        }
        IBaseTask.STATUS status2 = IBaseTask.STATUS.IDLE;
        if (status == status2) {
            C1137170faa.LIZ(4, " ", "pausePendant status is idle return ");
            return;
        }
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
        IBaseTask iBaseTask2 = this.LIZJ;
        if (iBaseTask2 != null) {
            iBaseTask2.LJFF(status2);
        }
    }

    @Override // X.InterfaceC1134780fWj
    public final void LJ(String scene) {
        IBaseTask.STATUS status;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePendant ");
        sb.append(scene);
        C1137170faa.LIZ(4, " ", StringBuilderCache.release(sb));
        if (scene.length() == 0) {
            C1137170faa.LIZ(4, " ", "resumePendant scene is empty return ");
            return;
        }
        IBaseTask iBaseTask = this.LIZJ;
        if (iBaseTask != null) {
            status = iBaseTask.getStatus();
        } else {
            status = null;
        }
        IBaseTask.STATUS status2 = IBaseTask.STATUS.RUNNING;
        if (status == status2) {
            C1137170faa.LIZ(4, " ", "resumePendant status is running return ");
            return;
        }
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
        IBaseTask iBaseTask2 = this.LIZJ;
        if (iBaseTask2 != null) {
            iBaseTask2.LJFF(status2);
        }
    }

    @Override // X.InterfaceC1137480fb5
    public final void LJIIIIZZ(IBaseTask.STATUS status) {
        InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav;
        Intrinsics.checkNotNullParameter(status, "status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStatusChanged");
        sb.append(status);
        C1137170faa.LIZ(3, " ", StringBuilderCache.release(sb));
        int i = C1137360fat.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (interfaceC1137380fav = this.LIZIZ) != null) {
                    interfaceC1137380fav.LIZLLL(this.LJ);
                    return;
                }
                return;
            }
            InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav2 = this.LIZIZ;
            if (interfaceC1137380fav2 == null) {
                return;
            }
            interfaceC1137380fav2.LIZIZ(this.LJ);
            return;
        }
        LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1135780fYL LJI(com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate.UPDATE_TYPE r7) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1137300fan.LJI(com.bytedance.ug.sdk.luckybird.incentive.component.pendant.delegate.UPDATE_TYPE):X.0fYL");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIZ(IBaseTask iBaseTask) {
        AbstractC1137430fb0 abstractC1137430fb0;
        InterfaceC1137470fb4 interfaceC1137470fb4;
        if (Intrinsics.areEqual(iBaseTask, this.LIZJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" task is same not replace ");
            sb.append(iBaseTask);
            C1137170faa.LIZ(4, " ", StringBuilderCache.release(sb));
            return;
        }
        IBaseTask iBaseTask2 = this.LIZJ;
        if (iBaseTask2 != null) {
            iBaseTask2.release();
        }
        IBaseTask iBaseTask3 = this.LIZJ;
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
        if (iBaseTask3 != null) {
            TaskDispatcher.LIZLLL.remove(C1137440fb1.LIZIZ(iBaseTask3.LIZJ()));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("1111111111current task changed current: ");
        sb2.append(iBaseTask);
        sb2.append(", last:");
        sb2.append(this.LIZJ);
        C1137170faa.LIZ(3, " ", StringBuilderCache.release(sb2));
        this.LIZJ = iBaseTask;
        if (iBaseTask != null) {
            iBaseTask.LJ(this);
        }
        this.LIZLLL = null;
        IBaseTask iBaseTask4 = this.LIZJ;
        if ((iBaseTask4 instanceof AbstractC1137430fb0) && (abstractC1137430fb0 = (AbstractC1137430fb0) iBaseTask4) != 0) {
            C1137170faa.LIZ(3, " ", "设置监听进度");
            if ((abstractC1137430fb0 instanceof InterfaceC1137470fb4) && (interfaceC1137470fb4 = (InterfaceC1137470fb4) abstractC1137430fb0) != null) {
                interfaceC1137470fb4.LJI(this);
                interfaceC1137470fb4.LJII(this.LIZ);
            }
            abstractC1137430fb0.LJ(abstractC1137430fb0);
        }
    }

    @Override // X.InterfaceC1134780fWj
    public final void LJFF(C1135740fYH countDownInterceptor, final C1135770fYK displayInterceptor) {
        Intrinsics.checkNotNullParameter(countDownInterceptor, "countDownInterceptor");
        Intrinsics.checkNotNullParameter(displayInterceptor, "displayInterceptor");
        this.LIZ = countDownInterceptor;
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
        InterfaceC1137500fb7 interfaceC1137500fb7 = new InterfaceC1137500fb7() { // from class: X.0fay
            @Override // X.InterfaceC1137500fb7
            public final boolean LIZ(IBaseTask task, String scene, boolean z) {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (Intrinsics.areEqual(task, this.LIZ.LIZJ)) {
                    return displayInterceptor.LIZ(scene, z);
                }
                return z;
            }
        };
        CopyOnWriteArrayList<InterfaceC1137500fb7> copyOnWriteArrayList = TaskDispatcher.LIZJ;
        if (!copyOnWriteArrayList.contains(interfaceC1137500fb7)) {
            copyOnWriteArrayList.add(interfaceC1137500fb7);
        }
    }

    @Override // X.InterfaceC1137570fbE
    public final void onProgressUpdate(int i, int i2) {
        C1135780fYL c1135780fYLLJI = LJI(UPDATE_TYPE.UPDATE_TYPE_PROGRESS);
        if (c1135780fYLLJI != null) {
            c1135780fYLLJI.LJII = i / (i2 * 1.0f);
            InterfaceC1137380fav<C1135780fYL> interfaceC1137380fav = this.LIZIZ;
            if (interfaceC1137380fav != null) {
                interfaceC1137380fav.LJ(c1135780fYLLJI);
            }
        }
    }
}
