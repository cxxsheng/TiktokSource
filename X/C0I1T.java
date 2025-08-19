package X;

import com.example.ug.explore.api.experiment.VivoSysVersionForWidgetSettingsKt;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Lazy;

/* renamed from: X.0I1T, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I1T {

    @SerializedName("white_list")
    public final HashMap<String, Long> LIZ;

    public final HashMap<String, Long> LIZ() {
        return this.LIZ;
    }

    public C0I1T() {
        long j;
        HashMap<String, Long> map = new HashMap<>();
        Lazy lazy = VivoSysVersionForWidgetSettingsKt.LIZIZ;
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            j = 141000130;
        } else {
            j = 141000170;
        }
        map.put(AppWidgetKey.SHOPPING_APP_WIDGET.getValue(), Long.valueOf(j));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            map.put(AppWidgetKey.TASK_PAGE_APP_WIDGET.getValue(), Long.valueOf(j));
        }
        if (((Boolean) VivoSysVersionForWidgetSettingsKt.LIZ.getValue()).booleanValue()) {
            map.put(AppWidgetKey.DESKTOP_WIDGET_HANGOUT_22.getValue(), 141000191L);
        }
        this.LIZ = map;
    }
}
