package X;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Build;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C463040Hz1 extends AbstractC463020Hyz {

    /* renamed from: m, reason: collision with root package name */
    public final String f1600m;

    @Override // X.AbstractC463020Hyz
    public String LJ() {
        return "WithOutUserAgree";
    }

    @Override // X.AbstractC463020Hyz
    public String LJFF() {
        return "no_dialog";
    }

    @Override // X.AbstractC463020Hyz
    public final String LJI() {
        return this.f1600m;
    }

    @Override // X.AbstractC463020Hyz
    public WidgetAddAbilityType LJII() {
        return WidgetAddAbilityType.WITHOUT_USER_AGREE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C463040Hz1(C453060Hiv addConfig) {
        super(addConfig);
        Intrinsics.checkNotNullParameter(addConfig, "addConfig");
        this.f1600m = "WithOutUserAgreeAbility";
    }

    public final void LJIILJJIL(ComponentName widgetComponent, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        this.k = System.currentTimeMillis();
        LJIIJ(widgetComponent, function3, true);
        AppWidgetManager.getInstance(C463110Hz8.LIZIZ()).requestPinAppWidget(widgetComponent, null, null);
    }

    @Override // X.AbstractC463020Hyz
    public boolean LJIIL(String widgetType, ComponentName widgetComponent, String str, JSONObject jSONObject, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        this.j = j;
        if (Build.VERSION.SDK_INT < 26) {
            C463080Hz5.LIZ(this.f1600m, "[requestAddWidget]cur ability only support after Android O");
            LIZJ(widgetComponent, 1, "os api too low", function3);
            return false;
        }
        if (!AppWidgetManager.getInstance(C463110Hz8.LIZIZ().getApplicationContext()).isRequestPinAppWidgetSupported()) {
            C463080Hz5.LIZ(this.f1600m, "[requestAddWidget]isRequestPinAppWidgetSupported is false");
            LIZJ(widgetComponent, 1, "isRequestPinAppWidgetSupported is false", function3);
            return false;
        }
        if (this.h) {
            C463080Hz5.LJ(this.f1600m, "[requestAddWidget]cur is busy,please wait");
            LIZJ(widgetComponent, 6, "cur is busy,please wait", function3);
            return false;
        }
        LJIILIIL(widgetType, str, jSONObject, widgetComponent);
        LJIILJJIL(widgetComponent, function3);
        return true;
    }
}
