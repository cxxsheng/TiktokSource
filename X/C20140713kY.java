package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeHideSkyLightExperiment;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20140713kY {
    @JvmStatic
    public static EntranceParam LIZ(Bundle bundle) {
        boolean zAreEqual;
        if (bundle == null) {
            return new EntranceParam("", "", (String) null, 0, 0.0f, 0L, (String) null, (String) null, (String) null, (String) null, false, (String) null, 0, 0L, (String) null, (String) null, false, (String) null, (String) null, (String) null, 2097148);
        }
        EntranceParam entranceParam = (EntranceParam) bundle.getParcelable("listen_aweme_entrance_param");
        if (entranceParam == null) {
            String string = bundle.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = bundle.getString("enter_method");
            String string3 = bundle.getString("selected_aid");
            int i = bundle.getInt("selected_index");
            float f = bundle.getFloat("speed", 1.0f);
            long j = bundle.getLong("current_playing_position", 0L);
            String string4 = bundle.getString("entrance_aid");
            String string5 = bundle.getString("entrance_author_id");
            String string6 = bundle.getString("aids");
            String string7 = bundle.getString(MiPushMessage.KEY_TITLE);
            if (((Boolean) ListenAwemeHideSkyLightExperiment.LIZ.getValue()).booleanValue()) {
                zAreEqual = true;
                if (bundle.get("show_skylight") != null) {
                    Object obj = bundle.get("show_skylight");
                    if (obj instanceof Boolean) {
                        zAreEqual = bundle.getBoolean("show_skylight", true);
                    } else if (obj instanceof String) {
                        zAreEqual = Intrinsics.areEqual(obj, "true");
                    }
                }
            } else {
                zAreEqual = false;
            }
            entranceParam = new EntranceParam(string, string2, string3, i, f, j, string4, string5, string6, string7, zAreEqual, (String) null, 0, bundle.getLong("timestamp", -1L), bundle.getString("enter_tab_name", null), bundle.getString("trace_info", null), bundle.getBoolean("show_play_mode_tips", false), (String) null, (String) null, bundle.getString("from_mix_id", null), 800768);
        }
        return entranceParam;
    }
}
