package Y;

import X.C703670RcA;
import X.C703680RcB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class AObjectS2S0101001_16 implements Function1 {
    public final int $t;
    public float f2;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS2S0101001_16 aObjectS2S0101001_16, Object obj) {
        String str;
        C703670RcA c703670RcA = (C703670RcA) aObjectS2S0101001_16.l0;
        float f = aObjectS2S0101001_16.f2;
        int i = aObjectS2S0101001_16.i1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c703670RcA.getClass();
        eventMapBuilder.appendParam("zoom_size", Float.valueOf(f));
        eventMapBuilder.appendParam("camera_type", i);
        boolean z = c703670RcA.C4;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_front", str);
        if (!c703670RcA.B4) {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_gesture_zoom", str2);
        return null;
    }

    public static final Object invoke$1(AObjectS2S0101001_16 aObjectS2S0101001_16, Object obj) {
        String str;
        C703680RcB c703680RcB = (C703680RcB) aObjectS2S0101001_16.l0;
        float f = aObjectS2S0101001_16.f2;
        int i = aObjectS2S0101001_16.i1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c703680RcB.getClass();
        eventMapBuilder.appendParam("zoom_size", Float.valueOf(f));
        eventMapBuilder.appendParam("camera_type", i);
        boolean z = c703680RcB.x4;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_front", str);
        if (!c703680RcB.w4) {
            str2 = "0";
        }
        eventMapBuilder.appendParam("is_gesture_zoom", str2);
        return null;
    }

    public AObjectS2S0101001_16(Object obj, float f, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.f2 = f;
        this.i1 = i;
    }
}
