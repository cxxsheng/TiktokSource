package X;

import Y.ARunnableS149S0200000_10;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC463020Hyz {
    public final C453060Hiv a;
    public final Map<String, Function3<WidgetAddAbilityType, Integer, String, Unit>> b;
    public String c;
    public String d;
    public JSONObject e;
    public ComponentName f;
    public boolean g;
    public boolean h;
    public int i;
    public long j;
    public long k;
    public boolean l;

    public abstract String LJ();

    public abstract String LJFF();

    public abstract String LJI();

    public abstract WidgetAddAbilityType LJII();

    public abstract boolean LJIIL(String str, ComponentName componentName, String str2, JSONObject jSONObject, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, long j);

    public void LJIIIZ() {
        ComponentName componentName = this.f;
        if (componentName != null) {
            LIZ(componentName, 0, "success", true);
        }
    }

    public void LJIIJJI() {
        this.c = "";
        this.d = null;
        this.e = null;
        this.g = false;
        this.f = null;
        this.h = false;
        this.k = -1L;
        this.j = -1L;
    }

    public final boolean LIZLLL() {
        int length;
        ComponentName componentName = this.f;
        if (componentName == null) {
            length = -1;
        } else {
            length = AppWidgetManager.getInstance(C463110Hz8.LIZIZ().getApplicationContext()).getAppWidgetIds(componentName).length;
        }
        C463080Hz5.LIZ("BaseWidgetAddAbility", "[checkIsWidgetInstall]curComponentName is " + this.f + " lastWidgetInstallCnt is " + this.i + " curWidgetInstallSize is " + length);
        if (length > this.i) {
            return true;
        }
        return false;
    }

    public AbstractC463020Hyz(C453060Hiv addWidgetConfig) {
        Intrinsics.checkNotNullParameter(addWidgetConfig, "addWidgetConfig");
        this.a = addWidgetConfig;
        this.b = new ConcurrentHashMap();
        this.c = "";
    }

    public final boolean LIZIZ(ComponentName component, boolean z) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (LIZLLL()) {
            LIZ(component, 0, "add success by active detect", z);
            return true;
        }
        LIZ(component, 3, "add widget timeout", z);
        return false;
    }

    public final void LJIIJ(ComponentName widgetComponent, Function3<? super WidgetAddAbilityType, ? super Integer, ? super String, Unit> function3, boolean z) {
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        if (function3 != null) {
            Map<String, Function3<WidgetAddAbilityType, Integer, String, Unit>> map = this.b;
            String strFlattenToString = widgetComponent.flattenToString();
            Intrinsics.checkNotNullExpressionValue(strFlattenToString, "widgetComponent.flattenToString()");
            ((ConcurrentHashMap) map).put(strFlattenToString, function3);
            if (z) {
                LJIIIIZZ(widgetComponent, 0L, new ALambdaS535S0200000_10(this, widgetComponent, 10));
                C440780HAb.LIZIZ().LIZJ(new ARunnableS149S0200000_10(this, widgetComponent, 2), this.a.LJII());
            }
        }
    }

    public final void LJIIIIZZ(final ComponentName widgetComponent, final long j, final Function0<Unit> detectWidgetInstallSuccess) {
        Intrinsics.checkNotNullParameter(widgetComponent, "widgetComponent");
        Intrinsics.checkNotNullParameter(detectWidgetInstallSuccess, "detectWidgetInstallSuccess");
        if (this.a.LJ() + j < this.a.LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loopDetectInstallResult]loopTimeCost:");
            sb.append(j);
            sb.append(",checkIsWidgetInstall after ");
            sb.append(this.a.LJ());
            C463080Hz5.LIZ("BaseWidgetAddAbility", StringBuilderCache.release(sb));
            C440780HAb.LIZIZ().LIZJ(new Runnable() { // from class: X.0Hz0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC463020Hyz this$0 = this.a;
                    Function0<Unit> detectWidgetInstallSuccess2 = detectWidgetInstallSuccess;
                    ComponentName widgetComponent2 = widgetComponent;
                    long j2 = j;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(detectWidgetInstallSuccess2, "$detectWidgetInstallSuccess");
                    Intrinsics.checkNotNullParameter(widgetComponent2, "$widgetComponent");
                    if (this$0.LIZLLL()) {
                        C463080Hz5.LIZ("BaseWidgetAddAbility", "[loopDetectInstallResult]checkIsWidgetInstall is true,callback now");
                        detectWidgetInstallSuccess2.invoke();
                    } else {
                        C463080Hz5.LIZ("BaseWidgetAddAbility", "[loopDetectInstallResult]checkIsWidgetInstall is false,try start next detect");
                        this$0.LJIIIIZZ(widgetComponent2, j2 + this$0.a.LJ(), detectWidgetInstallSuccess2);
                    }
                }
            }, this.a.LJ());
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[loopDetectInstallResult]loopTimeCost:");
        sb2.append(j);
        sb2.append(",finished loop");
        C463080Hz5.LIZ("BaseWidgetAddAbility", StringBuilderCache.release(sb2));
    }

    public final void LIZJ(ComponentName component, int i, String str, Function3 function3) throws JSONException {
        Intrinsics.checkNotNullParameter(component, "component");
        C462880Hyl.a.LJJ(i, this.j, this.k, str);
        if (function3 != null) {
            function3.invoke(LJII(), Integer.valueOf(i), str);
        }
    }

    public final void LJIILIIL(String widgetType, String str, JSONObject jSONObject, ComponentName curComponentName) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(curComponentName, "curComponentName");
        this.c = widgetType;
        this.d = str;
        this.e = jSONObject;
        this.f = curComponentName;
        this.i = AppWidgetManager.getInstance(C463110Hz8.LIZIZ().getApplicationContext()).getAppWidgetIds(curComponentName).length;
        this.h = true;
    }

    public final void LIZ(ComponentName component, int i, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(component, "component");
        if (!this.l) {
            C462880Hyl c462880Hyl = C462880Hyl.a;
            if (str == null) {
                str2 = "null";
            } else {
                str2 = str;
            }
            c462880Hyl.LJJ(i, this.j, this.k, str2);
        }
        this.l = true;
        synchronized (this.b) {
            Function3 function3 = (Function3) ((ConcurrentHashMap) this.b).get(component.flattenToString());
            if (function3 != null) {
                ((ConcurrentHashMap) this.b).remove(component.flattenToString());
                function3.invoke(LJII(), Integer.valueOf(i), str);
            }
        }
        if (z) {
            LJIIJJI();
        }
    }
}
