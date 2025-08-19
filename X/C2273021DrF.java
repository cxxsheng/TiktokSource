package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.summer.AcceleratedService;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273021DrF implements IAcceleratedService {
    public static final C2273021DrF b = new C2273021DrF();
    public final /* synthetic */ IAcceleratedService a;

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final int attachTask(int i, C1120604Jt registry, Context context, int i2, String str) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.attachTask(i, registry, context, i2, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachTask(int i, C1120604Jt registry, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachTask(i, registry, str, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachTask(int i, C1120604Jt registry, String str, Function0<? extends R> action, Function1<? super R, Unit> recovery) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        return this.a.attachTask(i, registry, str, action, recovery);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachTask(C1120604Jt registry, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachTask(registry, str, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachToHost(int i, int i2, int i3, int i4, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachToHost(i, i2, i3, i4, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachToHost(int i, int i2, int i3, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachToHost(i, i2, i3, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final int attachToRoom(int i, Context context, int i2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.attachToRoom(i, context, i2, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachToRoom(int i, String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachToRoom(i, str, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachToRoom(int i, String str, Function0<? extends R> action, Function1<? super R, Unit> recovery) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        return this.a.attachToRoom(i, str, action, recovery);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <R> int attachToRoom(String str, Function0<? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return this.a.attachToRoom(str, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final C2273031DrG getGlobalLiveLifecycle(int i) {
        return this.a.getGlobalLiveLifecycle(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final int getLiveTheme() {
        return this.a.getLiveTheme();
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <T extends View> View lookup(int i, Class<T> clazz, Context context, ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.lookup(i, clazz, context, viewGroup, i2);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <T> T lookup(int i, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.lookup(i, clazz);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <T> T lookup(int i, Class<T> clazz, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) this.a.lookup(i, clazz, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <T> T lookup(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.lookup(clazz);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final <T> T lookup(Class<T> clazz, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(action, "action");
        return (T) this.a.lookup(clazz, action);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onEnter(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onEnter(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onExit(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onExit(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onInLive(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onInLive(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onLaunch(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onLaunch(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onPreload(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onPreload(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void onShutdown(C04MQ registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a.onShutdown(registry);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void release(int i) {
        this.a.release(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IAcceleratedService
    public final void setLiveTheme(int i) {
        this.a.setLiveTheme(i);
    }

    public C2273021DrF() {
        IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
        this.a = iAcceleratedService == null ? new AcceleratedService() : iAcceleratedService;
    }

    public static int LIZIZ(AbstractC2272821Dqv provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C2273031DrG globalLiveLifecycle = b.getGlobalLiveLifecycle(1);
        IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
        if (iAcceleratedService instanceof AcceleratedService) {
            return ((AcceleratedService) iAcceleratedService).attachTaskInternal(globalLiveLifecycle, provider);
        }
        return -1;
    }
}
