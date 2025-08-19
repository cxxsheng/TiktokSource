package X;

import android.os.SystemClock;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265891Dfk extends ViewModel {
    public static final /* synthetic */ int w = 0;
    public boolean a;
    public boolean b;
    public boolean d;
    public int e;
    public boolean f;
    public long g;
    public long h;
    public boolean i;
    public long j;
    public boolean l;
    public int n;
    public int o;
    public float p;
    public long s;
    public boolean u;
    public int c = -1;
    public String k = "default";

    /* renamed from: m, reason: collision with root package name */
    public String f4744m = "default";
    public String q = "";
    public String r = "";

    /* renamed from: t, reason: collision with root package name */
    public long f4745t = -1;
    public boolean v = true;

    public final void fl1() {
        if (this.f4745t >= 0.0f) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f4745t;
            if (jElapsedRealtime > 0) {
                this.s += jElapsedRealtime;
            }
            this.f4745t = -1L;
        }
    }

    public final void cl1() {
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("multi_screen");
        fpsMonitorCreate.putExtra("multi_screen_type", "inside_split_slide");
        fpsMonitorCreate.putExtra("action", "slide");
        fpsMonitorCreate.putExtra("is_landscape", Boolean.valueOf(this.l));
        fpsMonitorCreate.putExtra("multi_screen_scene", this.f4744m);
        fpsMonitorCreate.start();
    }

    public final void dl1() {
        this.k = C2265941Dfp.LIZ(false);
        this.j = System.currentTimeMillis();
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("multi_screen");
        fpsMonitorCreate.putExtra("multi_screen_type", "inside_split_close");
        fpsMonitorCreate.putExtra("action", "close");
        fpsMonitorCreate.putExtra("close_method", this.k);
        fpsMonitorCreate.putExtra("is_landscape", Boolean.valueOf(this.l));
        fpsMonitorCreate.putExtra("multi_screen_scene", this.f4744m);
        fpsMonitorCreate.start();
    }

    public final void gl1() {
        if (this.v && !this.u) {
            String str = this.f4744m;
            if (str != null && str.equals("default")) {
                return;
            }
            this.v = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            Yk1(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_vertical_open", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "tryMobVerticalOpen", "()V", "0");
        }
    }

    public final void Zk1(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.f4744m = scene;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        Yk1(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_new", Boolean.FALSE);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "mobScreenClick", "(Ljava/lang/String;)V", "0");
    }

    public final void Yk1(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("session_id", this.q);
        eventMapBuilder.appendParam("is_landscape", Boolean.valueOf(this.l));
        eventMapBuilder.appendParam("vertical_type", this.e);
        eventMapBuilder.appendParam("open_state", this.n);
        eventMapBuilder.appendParam("drag_state", this.o);
        eventMapBuilder.appendParam("screen_offset", Float.valueOf(this.p));
        eventMapBuilder.appendParam("current_scene", this.f4744m);
        String str = this.r;
        if (str != null && str.length() != 0) {
            eventMapBuilder.appendParam("schema", this.r);
        }
    }

    public final void al1(long j, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.f4744m = scene;
        FpsMonitorFactory.Companion.create("multi_screen").stop();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        Yk1(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_new", Boolean.FALSE);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("close_method", this.k);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_closed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "mobScreenClosed", "(Ljava/lang/String;J)V", "0");
        this.q = "";
    }

    public final void el1(String scene, String action) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        sb.append(deviceId);
        this.q = StringBuilderCache.release(sb);
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("multi_screen");
        fpsMonitorCreate.putExtra("multi_screen_type", "inside_split_open");
        fpsMonitorCreate.putExtra("action", action);
        fpsMonitorCreate.putExtra("multi_screen_scene", scene);
        fpsMonitorCreate.putExtra("is_landscape", Boolean.valueOf(this.l));
        fpsMonitorCreate.start();
    }

    public final void bl1(long j, String scene, String action) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(action, "action");
        this.f4744m = scene;
        FpsMonitorFactory.Companion.create("multi_screen").stop();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        Yk1(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("action", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_screen_opened", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.mob.MultiMobVM", "mobScreenOpened", "(Ljava/lang/String;JLjava/lang/String;)V", "0");
    }
}
