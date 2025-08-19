package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdkapi.model.DSConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303320Bnz {
    public static final DSConfig LIZ = new SSettingKey<DSConfig>() { // from class: X.0Bo0
        {
            new DSConfig();
            new DSConfig();
        }
    }.getValue();
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy-MM-dd");

    @JvmStatic
    public static final boolean LIZ() {
        DSConfig dSConfig = LIZ;
        if (dSConfig == null || !dSConfig.getDsEnable()) {
            return false;
        }
        int count = dSConfig.getCount();
        String str = LIZIZ.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (SPHelper.getSp().getInt(str, 0) >= count) {
            return false;
        }
        return true;
    }
}
