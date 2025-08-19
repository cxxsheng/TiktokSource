package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.experiment.MiPadContinuePlayExperiment;
import com.xiaomi.dist.handoff.sdk.Handoff;
import com.xiaomi.dist.handoff.sdk.HandoffSession;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11KT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11KT {
    public static final HashMap<String, WeakReference<HandoffSession.Builder>> LIZ = new HashMap<>();

    public static void LIZ(Activity activity, final Function0 function0, final Function0 function02, int i) {
        HandoffSession.Builder builder;
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function02 = null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            if ((function0 == null && function02 == null) || ((Number) MiPadContinuePlayExperiment.LIZ.getValue()).intValue() != 1 || PadCommonServiceImpl.LIZJ().isPad()) {
                return;
            }
            String name = activity.getClass().getName();
            HashMap<String, WeakReference<HandoffSession.Builder>> map = LIZ;
            WeakReference<HandoffSession.Builder> weakReference = map.get(name);
            if (weakReference != null && (builder = weakReference.get()) != null) {
                if (function0 != null) {
                    builder.setAppLink(new Supplier(function0) { // from class: X.11KU
                        public final /* synthetic */ Function0 LIZ;

                        {
                            Intrinsics.checkNotNullParameter(function0, "function");
                            this.LIZ = function0;
                        }

                        @Override // java.util.function.Supplier
                        public final /* synthetic */ Object get() {
                            return this.LIZ.invoke();
                        }
                    });
                }
                if (function02 == null) {
                    return;
                }
                builder.setDeepLink(new Supplier(function02) { // from class: X.11KU
                    public final /* synthetic */ Function0 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function02, "function");
                        this.LIZ = function02;
                    }

                    @Override // java.util.function.Supplier
                    public final /* synthetic */ Object get() {
                        return this.LIZ.invoke();
                    }
                });
                return;
            }
            HandoffSession.Builder builderFrom = Handoff.from(activity);
            map.put(name, new WeakReference<>(builderFrom));
            HandoffCallback handoffCallback = new HandoffCallback() { // from class: X.0KYB
                @Override // com.xiaomi.dist.handoff.sdk.callback.HandoffCallback
                public final void onHandoffDone() {
                    ALog.i("MuiHandoHelper", "handover: onHandoffDone");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "pitaya24");
                    eventMapBuilderNewBuilder.appendParam("from_device_type", "phone");
                    eventMapBuilderNewBuilder.appendParam("to_device_type", "pad");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dock_connected_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.device_connect.MuiHandoHelper", "com.ss.android.ugc.aweme.pad_impl.device_connect.MuiHandoHelper$handleHandOver$2$1$handoffCallback$1", "onHandoffDone", "()V", "0");
                }

                @Override // com.xiaomi.dist.handoff.sdk.callback.HandoffCallback
                public final void onError(int i2, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handover: onError p0=");
                    sb.append(i2);
                    sb.append(", p1=");
                    sb.append(str);
                    ALog.i("MuiHandoHelper", StringBuilderCache.release(sb));
                }
            };
            if (function0 != null) {
                builderFrom.setAppLink(new Supplier(function0) { // from class: X.11KU
                    public final /* synthetic */ Function0 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function0, "function");
                        this.LIZ = function0;
                    }

                    @Override // java.util.function.Supplier
                    public final /* synthetic */ Object get() {
                        return this.LIZ.invoke();
                    }
                });
            }
            if (function02 != null) {
                builderFrom.setDeepLink(new Supplier(function02) { // from class: X.11KU
                    public final /* synthetic */ Function0 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function02, "function");
                        this.LIZ = function02;
                    }

                    @Override // java.util.function.Supplier
                    public final /* synthetic */ Object get() {
                        return this.LIZ.invoke();
                    }
                });
            }
            builderFrom.build().publish(handoffCallback);
            ALog.i("MuiHandoHelper", "handover: publish");
        }
    }
}
