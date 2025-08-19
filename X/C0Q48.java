package X;

import android.net.Uri;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q48, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q48 {
    @JvmStatic
    public static final String LIZ(int i, Long l, String url, boolean z) {
        String strLIZ;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        if (z) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            C0C6S.LIZ();
            builderBuildUpon.appendQueryParameter("show_from", String.valueOf(i));
            if (FoldScreenUtils.LJFF()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("is_android_fold", str);
            strLIZ = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "toString(...)");
        } else {
            strLIZ = C0Q47.LIZ(url, i, 4);
        }
        return C0Q47.LIZIZ(l, z, strLIZ, "");
    }

    public static Uri LIZIZ(String url, String schema, Long l, boolean z, int i, boolean z2, int i2) {
        if ((i2 & 4) != 0) {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                l = Long.valueOf(currentRoom.getRoomId());
            } else {
                l = null;
            }
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            i = -1;
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schema, "schema");
        String strLIZ = LIZ(i, l, url, z);
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        if (new SSettingKey<Boolean>() { // from class: X.0Q49
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            builderBuildUpon.appendQueryParameter("enable_canvas", ProfileManager.VERSION).appendQueryParameter("enable_canvas_optimize", ProfileManager.VERSION).appendQueryParameter("enable_dynamic_v8", ProfileManager.VERSION);
        } else {
            if (C0C6S.LIZLLL() || z2) {
                builderBuildUpon.appendQueryParameter("thread_strategy", String.valueOf(ThreadStrategyForRendering.MULTI_THREADS.id()));
            } else if (((Boolean) C668970Q5s.j2.getValue(null, C668970Q5s.LIZ[398])).booleanValue()) {
                builderBuildUpon.appendQueryParameter("thread_strategy", String.valueOf(ThreadStrategyForRendering.PART_ON_LAYOUT.id()));
            }
            if (new SSettingKey<Boolean>() { // from class: X.0OpH
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                builderBuildUpon.appendQueryParameter("enable_dynamic_v8", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(builderBuildUpon);
        Uri uriBuild = builderBuildUpon.appendQueryParameter("url", strLIZ).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
