package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0no7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453080no7 extends C0QKC {
    public final C1453030no2 a;
    public DataCenter b;
    public WidgetManager c;
    public final HashMap<String, WeakReference<Widget>> d;

    @Override // X.C0QKA
    public final void onCreate() {
        ALogger.d("BroadcastShellComponentSystem", "created");
        DataCenter dataCenter = null;
        WidgetManager widgetManagerOf = WidgetManager.of(this.a.a, (View) null);
        Intrinsics.checkNotNullExpressionValue(widgetManagerOf, "of(...)");
        this.c = widgetManagerOf;
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_dataCenter");
        } else {
            dataCenter = dataCenter2;
        }
        widgetManagerOf.setDataCenter(dataCenter);
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        ALogger.i("BroadcastShellComponentSystem", "onDestroy");
        Iterator<Map.Entry<String, WeakReference<Widget>>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            Widget widget = it.next().getValue().get();
            if (widget != null) {
                widget.onDestroy();
            }
        }
        this.d.clear();
    }

    public C1453080no7(C1453030no2 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.d = new HashMap<>();
    }

    public final void LJIIIIZZ(C0QKM c0qkm) {
        int iIntValue;
        C1453120noB c1453120noB = (C1453120noB) c0qkm;
        c1453120noB.LIZIZ();
        Widget widgetLIZ = ((C1453110noA) c1453120noB.LIZIZ()).LIZ(this.a);
        if (widgetLIZ instanceof C0BUW) {
            ((C0BUW) widgetLIZ).a = this.a;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load component ");
        AbstractC1444980nb3 abstractC1444980nb3 = (AbstractC1444980nb3) c0qkm;
        sb.append(new C1444990nb4(abstractC1444980nb3).LIZ());
        ALogger.i("BroadcastShellComponentSystem", StringBuilderCache.release(sb));
        Integer id = abstractC1444980nb3.getLayoutManager().getId();
        if (id != null) {
            iIntValue = id.intValue();
        } else {
            iIntValue = -1;
        }
        WidgetManager widgetManager = null;
        if (iIntValue > 0) {
            WidgetManager widgetManager2 = this.c;
            if (widgetManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                widgetManager = widgetManager2;
            }
            widgetManager.load(iIntValue, widgetLIZ, true);
        } else {
            WidgetManager widgetManager3 = this.c;
            if (widgetManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            } else {
                widgetManager = widgetManager3;
            }
            widgetManager.load(widgetLIZ, false);
        }
        this.d.put(new C1444990nb4(abstractC1444980nb3).LIZ(), new WeakReference<>(widgetLIZ));
    }
}
