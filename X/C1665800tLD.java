package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("aweme_familiar_slides_photos_width_height_ratio_config")
/* renamed from: X.0tLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665800tLD {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        C1665810tLE c1665810tLE;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        JsonElement jsonElement;
        Object valueSafely = SettingsManager.getInstance().getValueSafely("aweme_familiar_slides_photos_width_height_ratio_config", JsonObject.class, null);
        if ((valueSafely instanceof JsonObject) && (jsonElement = (JsonElement) valueSafely) != null) {
            try {
                Object objFromJson = GsonProvider.CC.get().getGson().fromJson(jsonElement, (Class<Object>) C1665810tLE.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                c1665810tLE = (C1665810tLE) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sli.ex.sli24", "g", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
                c1665810tLE = new C1665810tLE(3, 4, 16, 9);
            }
        } else {
            c1665810tLE = new C1665810tLE(3, 4, 16, 9);
        }
        Integer numLIZIZ = c1665810tLE.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 3;
        }
        LIZ = iIntValue;
        Integer numLIZ = c1665810tLE.LIZ();
        if (numLIZ != null) {
            iIntValue2 = numLIZ.intValue();
        } else {
            iIntValue2 = 4;
        }
        LIZIZ = iIntValue2;
        Integer numLIZLLL = c1665810tLE.LIZLLL();
        if (numLIZLLL != null) {
            iIntValue3 = numLIZLLL.intValue();
        } else {
            iIntValue3 = 9;
        }
        LIZJ = iIntValue3;
        Integer numLIZJ = c1665810tLE.LIZJ();
        if (numLIZJ != null) {
            iIntValue4 = numLIZJ.intValue();
        } else {
            iIntValue4 = 16;
        }
        LIZLLL = iIntValue4;
    }
}
