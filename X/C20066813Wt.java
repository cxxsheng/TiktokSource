package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.13Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20066813Wt {
    public static int LIZJ(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 4;
            if (i != 2) {
                if (i != 3) {
                    return i != 4 ? 0 : 2;
                }
                return 3;
            }
        }
        return i2;
    }

    public static void LIZ(C13XJ c13xj) {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 19);
        bundle.putInt("effect_type", 8);
        bundle.putInt("int_value", 0);
        c13xj.setEffect(bundle);
    }

    public static void LIZLLL(InterfaceC20049613Qd interfaceC20049613Qd, C13XJ c13xj, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("action", 21);
        bundle2.putInt("effect_type", 8);
        bundle2.putInt("pano_mode", 1);
        bundle2.putInt("use_effect", 1);
        bundle2.putInt("direct_mode", 3);
        bundle2.putInt("handle_device_orientation_enabled", 1);
        bundle2.putFloat("perspective_view", PlayerSettingCenter.INSTANCE.getVrPerspectiveView());
        bundle2.putAll(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VRUtil: setEffect: ");
        sb.append(c13xj);
        SimRadar.keyScan(interfaceC20049613Qd, "EngineDataSourceHelper", StringBuilderCache.release(sb));
        c13xj.setEffect(bundle2);
    }

    public static Bundle LIZIZ(int i, int i2, int i3, int i4) {
        Bundle bundle = new Bundle();
        bundle.putInt("view_size", i2);
        int i5 = 1;
        if (i3 != 0 && i3 == 1) {
            i5 = i4 != 1 ? i4 != 2 ? 2 : 4 : 3;
        }
        bundle.putInt("video_style", i5);
        bundle.putInt("vr_model", LIZJ(i));
        if (LIZJ(i) == 3) {
            bundle.putFloat("z_offset", -0.4f);
            bundle.putInt("yaw", 90);
            bundle.putInt("pitch", 0);
        }
        bundle.putFloat("expand_coef", 1.01f);
        if (LIZJ(i) == 2) {
            bundle.putFloat("max_scale", 4.0f);
            bundle.putFloat("min_scale", 0.4f);
            return bundle;
        }
        bundle.putFloat("max_scale", 4.0f);
        bundle.putFloat("min_scale", 0.2f);
        return bundle;
    }
}
