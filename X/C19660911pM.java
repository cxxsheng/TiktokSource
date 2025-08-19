package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.11pM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19660911pM {
    public static final /* synthetic */ int LJI = 0;
    public FragmentManager LIZ;
    public final Map<Integer, GameDetailComponent<? extends DetailPageViewItemProps>> LIZIZ;
    public final Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> LIZJ;
    public final Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> LIZLLL;
    public final Map<String, Class<? extends AbstractC19659211p5<?>>> LJ;
    public C19664911q0 LJFF;

    public C19660911pM() {
        this(null);
    }

    @Deprecated(message = "存在单例问题，使用createWidget(type)")
    public final GameDetailComponent<DetailPageViewItemProps> LJ(String str) {
        if (str == null) {
            return null;
        }
        Object obj = ((LinkedHashMap) this.LIZJ).get(str);
        if (!(obj instanceof GameDetailComponent)) {
            return null;
        }
        return (GameDetailComponent) obj;
    }

    public C19660911pM(FragmentManager fragmentManager) {
        this.LIZ = fragmentManager;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PureWidget<DetailPageViewItemProps> LIZ(int i) {
        GameDetailComponent gameDetailComponent = (GameDetailComponent) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        PureWidget<DetailPageViewItemProps> pureWidgetLIZIZ = null;
        if (gameDetailComponent != null) {
            pureWidgetLIZIZ = gameDetailComponent.LIZIZ(this.LJFF, null, this.LIZ, null);
        }
        Intrinsics.checkNotNull(pureWidgetLIZIZ, "null cannot be cast to non-null type com.bytedance.ies.sve_core.PureWidget<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps>");
        String simpleName = Reflection.getOrCreateKotlinClass(pureWidgetLIZIZ.getClass()).getSimpleName();
        if (simpleName != null) {
            Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> map = this.LIZLLL;
            Object obj = ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            map.put(simpleName, obj);
        }
        return pureWidgetLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "存在单例问题，使用createWidget(type)")
    public final PureWidget<DetailPageViewItemProps> LIZJ(String clazz) {
        PureWidget<DetailPageViewItemProps> pureWidgetLIZIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        GameDetailComponent gameDetailComponent = (GameDetailComponent) ((LinkedHashMap) this.LIZJ).get(clazz);
        if (gameDetailComponent != null) {
            pureWidgetLIZIZ = gameDetailComponent.LIZIZ(this.LJFF, null, this.LIZ, null);
        } else {
            pureWidgetLIZIZ = null;
        }
        if (!(pureWidgetLIZIZ instanceof PureWidget) || pureWidgetLIZIZ == null) {
            return null;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(pureWidgetLIZIZ.getClass()).getSimpleName();
        if (simpleName != null) {
            Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> map = this.LIZLLL;
            Object obj = ((LinkedHashMap) this.LIZJ).get(clazz);
            Intrinsics.checkNotNull(obj);
            map.put(simpleName, obj);
        }
        return pureWidgetLIZIZ;
    }

    public final void LJI(int i, GameDetailComponent<? extends DetailPageViewItemProps> gameDetailComponent) {
        if (!this.LIZIZ.containsKey(Integer.valueOf(i))) {
            this.LIZIZ.put(Integer.valueOf(i), gameDetailComponent);
        }
        if (!this.LIZJ.containsKey(gameDetailComponent.LIZ)) {
            this.LIZJ.put(gameDetailComponent.LIZ, gameDetailComponent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecyclerViewItemWidget<? extends DetailPageViewItemProps> LIZLLL(int i, SVEAdapter<DetailPageViewItemProps, ?> adapter) {
        PureWidget pureWidgetLIZIZ;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        GameDetailComponent gameDetailComponent = (GameDetailComponent) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        if (gameDetailComponent != null) {
            pureWidgetLIZIZ = gameDetailComponent.LIZIZ(this.LJFF, adapter, this.LIZ, null);
        } else {
            pureWidgetLIZIZ = null;
        }
        Intrinsics.checkNotNull(pureWidgetLIZIZ, "null cannot be cast to non-null type com.bytedance.ies.sve_list.RecyclerViewItemWidget<out com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps>");
        RecyclerViewItemWidget<? extends DetailPageViewItemProps> recyclerViewItemWidget = (RecyclerViewItemWidget) pureWidgetLIZIZ;
        String simpleName = Reflection.getOrCreateKotlinClass(recyclerViewItemWidget.getClass()).getSimpleName();
        if (simpleName != null) {
            Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> map = this.LIZLLL;
            Object obj = ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            map.put(simpleName, obj);
        }
        return recyclerViewItemWidget;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final PureWidget<DetailPageViewItemProps> LIZIZ(int i, C19664911q0 c19664911q0, Function1<? super PureWidget<?>, Unit> function1) {
        GameDetailComponent gameDetailComponent = (GameDetailComponent) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        PureWidget<DetailPageViewItemProps> pureWidgetLIZIZ = null;
        if (gameDetailComponent != null) {
            pureWidgetLIZIZ = gameDetailComponent.LIZIZ(c19664911q0, null, this.LIZ, function1);
        }
        Intrinsics.checkNotNull(pureWidgetLIZIZ, "null cannot be cast to non-null type com.bytedance.ies.sve_core.PureWidget<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps>");
        String simpleName = Reflection.getOrCreateKotlinClass(pureWidgetLIZIZ.getClass()).getSimpleName();
        if (simpleName != null) {
            Map<String, GameDetailComponent<? extends DetailPageViewItemProps>> map = this.LIZLLL;
            Object obj = ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            map.put(simpleName, obj);
        }
        return pureWidgetLIZIZ;
    }

    public final DetailPageViewItemProps LJFF(String componentClass, JSONObject jSONObject, C19619511ig c19619511ig, C19626811jr c19626811jr, boolean z, int i) {
        boolean z2;
        String strLIZJ;
        int iHashCode;
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        if (!Intrinsics.areEqual("lynx_card", componentClass) && !Intrinsics.areEqual("row", componentClass) && !Intrinsics.areEqual("col", componentClass) && !Intrinsics.areEqual("col_v5", componentClass)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (jSONObject != null) {
                strLIZJ = C19643411mX.LIZJ(jSONObject);
            } else {
                strLIZJ = null;
            }
            if (TextUtils.isEmpty(strLIZJ)) {
                GameDetailComponent gameDetailComponent = (GameDetailComponent) ((LinkedHashMap) this.LIZJ).get(componentClass);
                if (gameDetailComponent == null) {
                    return null;
                }
                return (DetailPageViewItemProps) gameDetailComponent.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
            }
            if (strLIZJ != null) {
                iHashCode = strLIZJ.hashCode();
            } else {
                iHashCode = 0;
            }
            GameDetailComponent gameDetailComponent2 = (GameDetailComponent) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(iHashCode));
            if (gameDetailComponent2 != null) {
                return (DetailPageViewItemProps) gameDetailComponent2.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
            }
            Class cls = (Class) ((LinkedHashMap) this.LJ).get(componentClass);
            if (cls == null) {
                GameDetailComponent gameDetailComponent3 = (GameDetailComponent) ((LinkedHashMap) this.LIZJ).get(componentClass);
                if (gameDetailComponent3 == null) {
                    return null;
                }
                return (DetailPageViewItemProps) gameDetailComponent3.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
            }
            try {
                Object objNewInstanceOrThrow = JavaCalls.newInstanceOrThrow((Class<?>) cls, this);
                Intrinsics.checkNotNullExpressionValue(objNewInstanceOrThrow, "newInstanceOrThrow(...)");
                GameDetailComponent<? extends DetailPageViewItemProps> gameDetailComponent4 = (GameDetailComponent) objNewInstanceOrThrow;
                LJI(iHashCode, gameDetailComponent4);
                return (DetailPageViewItemProps) gameDetailComponent4.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.ComponentFactory", "getPropsAndRegisterComponent", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                GameCPLogger.LIZIZ("ComponentFactory", message);
                GameDetailComponent gameDetailComponent5 = (GameDetailComponent) ((LinkedHashMap) this.LIZJ).get(componentClass);
                if (gameDetailComponent5 == null) {
                    return null;
                }
                return (DetailPageViewItemProps) gameDetailComponent5.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
            }
        }
        GameDetailComponent gameDetailComponent6 = (GameDetailComponent) ((LinkedHashMap) this.LIZJ).get(componentClass);
        if (gameDetailComponent6 == null) {
            return null;
        }
        return (DetailPageViewItemProps) gameDetailComponent6.LJ(jSONObject, c19619511ig, c19626811jr, z, i);
    }
}
