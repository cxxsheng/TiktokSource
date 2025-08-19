package Y;

import X.C0RZ0;
import X.C1289670jYY;
import X.C2317371Fga;
import X.C702060RYz;
import X.InterfaceC685810QoS;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AObjectS110S0000000_16 implements Function1 {
    public final int $t;

    public static final Object invoke$0(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    public AObjectS110S0000000_16(int i) {
        this.$t = i;
    }

    public static final Object invoke$3(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((EventMapBuilder) obj).appendParam(Scene.SCENE_SERVICE, "scan");
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("open_camera", null);
        return null;
    }

    public static final Object invoke$14(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_start", null);
        return null;
    }

    public static final Object invoke$15(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_start", null);
        return null;
    }

    public static final Object invoke$16(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_start", null);
        return null;
    }

    public static final Object invoke$17(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_resume", null);
        return null;
    }

    public static final Object invoke$18(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_resume", null);
        return null;
    }

    public static final Object invoke$19(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_resume", null);
        return null;
    }

    public static final Object invoke$20(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        int i = VideoPublishActivity.f12579t;
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_create", null);
        return null;
    }

    public static final Object invoke$21(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        IPerfStepMonitor.IBuilder iBuilder = (IPerfStepMonitor.IBuilder) obj;
        int i = VideoPublishActivity.f12579t;
        iBuilder.step("first_do_frame_end", null);
        iBuilder.pathEnd();
        return null;
    }

    public static final Object invoke$5(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_resume_end", null);
        return null;
    }

    public static final Object invoke$6(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("open_camera", null);
        return null;
    }

    public static final Object invoke$7(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((EventMapBuilder) obj).appendParam(Scene.SCENE_SERVICE, "direct_shot");
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("open_camera", null);
        return null;
    }

    public static final Object invoke$9(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        int i = VideoPublishActivity.f12579t;
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_resume", null);
        return null;
    }

    public static final Object invoke$1(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        boolean z;
        TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) obj;
        if (timeSpeedModelExtension != null && timeSpeedModelExtension.getBackgroundVideo() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$11(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("event", "isPublishing");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid59", "lam10chaflog20", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$2(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        boolean z;
        TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) obj;
        if (timeSpeedModelExtension != null && timeSpeedModelExtension.getLibraryVideo() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$23(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("event", "isPublishing");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "lam8toopeact14", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$24(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("event", "isPublishing");
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.sca3", "lam8scapeact11", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$30(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        ((InterfaceC685810QoS) obj).IH0().za(1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("event", "isRecording");
            jSONObject.put("user_info", C2317371Fga.LIZIZ());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid59", "lam10chaflog21", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$22(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("event", "isRecording");
            jSONObject.put("user_info", C2317371Fga.LIZIZ());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "lam8toopeact11", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$25(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("enter_from", C702060RYz.LJII.LIZ);
        eventMapBuilder.appendParam("shoot_way", C702060RYz.LJII.LIZIZ);
        eventMapBuilder.appendParam("group_id", C1289670jYY.LIZIZ());
        eventMapBuilder.appendParam("music_id", C702060RYz.LJII.LIZLLL);
        eventMapBuilder.appendParam("prop_id", C702060RYz.LJII.LIZJ);
        return null;
    }

    public static final Object invoke$26(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("enter_from", C702060RYz.LJII.LIZ);
        eventMapBuilder.appendParam("shoot_way", C702060RYz.LJII.LIZIZ);
        eventMapBuilder.appendParam("enter_method", "click_icon");
        eventMapBuilder.appendParam("duration", System.currentTimeMillis() - C702060RYz.LJI.longValue());
        return null;
    }

    public static final Object invoke$27(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("event", "isRecording");
            jSONObject.put("user_info", C2317371Fga.LIZIZ());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.sca3", "lam8scapeact18", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$28(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("enter_from", C0RZ0.LJ.LIZ);
        eventMapBuilder.appendParam("shoot_way", C0RZ0.LJ.LIZIZ);
        eventMapBuilder.appendParam("group_id", C1289670jYY.LIZIZ());
        eventMapBuilder.appendParam("music_id", C0RZ0.LJ.LIZLLL);
        eventMapBuilder.appendParam("prop_id", C0RZ0.LJ.LIZJ);
        return null;
    }

    public static final Object invoke$29(AObjectS110S0000000_16 aObjectS110S0000000_16, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("enter_from", C0RZ0.LJ.LIZ);
        eventMapBuilder.appendParam("shoot_way", C0RZ0.LJ.LIZIZ);
        eventMapBuilder.appendParam("enter_method", "click_icon");
        eventMapBuilder.appendParam("duration", System.currentTimeMillis() - C0RZ0.LIZLLL.longValue());
        return null;
    }
}
