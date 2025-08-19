package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.comp.impl.XmlIdLayoutManager;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QKJ extends C0QKC implements C0QKE {
    public final InterfaceC1445080nbD a;
    public DataCenter b;
    public WidgetManager c;
    public final HashMap<String, WeakReference<Widget>> d;
    public C0PH9 e;

    @Override // X.C0QKA
    public final void onDestroy() {
        this.d.clear();
    }

    @Override // X.C0QKA
    public final void onCreate() {
        DataCenter dataCenterLJFF;
        Integer numValueOf;
        C0QK6 c0qk6;
        if (NewShellFragmentConfig.LIZ()) {
            InterfaceC1445080nbD interfaceC1445080nbD = this.a;
            if ((interfaceC1445080nbD instanceof C0QK6) && (c0qk6 = (C0QK6) interfaceC1445080nbD) != null) {
                dataCenterLJFF = c0qk6.LJFF();
            } else {
                dataCenterLJFF = null;
            }
            this.b = dataCenterLJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream component datacenter is ");
            DataCenter dataCenter = this.b;
            if (dataCenter != null) {
                numValueOf = Integer.valueOf(dataCenter.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALogger.i("NewStreamFragmentTag", StringBuilderCache.release(sb));
        } else {
            this.b = DataCenter.create(ViewModelProviders.of(this.a.getFragment()), this.a.getFragment());
        }
        WidgetManager widgetManagerOf = WidgetManager.of(this.a.getFragment(), (View) null);
        Intrinsics.checkNotNullExpressionValue(widgetManagerOf, "of(...)");
        this.c = widgetManagerOf;
        widgetManagerOf.setDataCenter(this.b);
    }

    public C0QKJ(InterfaceC1445080nbD scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.d = new HashMap<>();
    }

    @Override // X.C0QKE
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        C0QKN c0qkn;
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
        this.e = roomDelegate;
        Iterator<Map.Entry<String, WeakReference<Widget>>> it = this.d.entrySet().iterator();
        while (it.hasNext()) {
            LifecycleOwner lifecycleOwner = it.next().getValue().get();
            if ((lifecycleOwner instanceof C0QKN) && (c0qkn = (C0QKN) lifecycleOwner) != null) {
                c0qkn.LJJLIIIJJIZ(roomDelegate);
            }
        }
    }

    public final void LJIIIIZZ(final C0QKM c0qkm) {
        int iIntValue;
        Integer id;
        C0QK6 c0qk6;
        if (!c0qkm.LIZIZ().LIZIZ()) {
            return;
        }
        Widget widgetLIZ = c0qkm.LIZIZ().LIZ(this.a);
        WidgetManager widgetManager = null;
        if (widgetLIZ instanceof C0QJM) {
            C0QJM c0qjm = (C0QJM) widgetLIZ;
            InterfaceC1445080nbD interfaceC1445080nbD = this.a;
            if (interfaceC1445080nbD instanceof C0QK6) {
                c0qk6 = (C0QK6) interfaceC1445080nbD;
            } else {
                c0qk6 = null;
            }
            c0qjm.a = c0qk6;
            c0qjm.b = new C0QJN() { // from class: X.0QKK
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0QJN
                public final void LIZ(LiveWidget widget) {
                    C0QKN c0qkn;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load finished = ");
                    sb.append(c0qkm.LIZ().LIZ());
                    ALogger.i("NewStreamFragmentTag", StringBuilderCache.release(sb));
                    C0PH9 c0ph9 = this.e;
                    if (c0ph9 != null && (widget instanceof C0QKN) && (c0qkn = (C0QKN) widget) != null) {
                        c0qkn.LJJLIIIJJIZ(c0ph9);
                    }
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load component ");
        sb.append(c0qkm.LIZ().LIZ());
        ALogger.i("NewStreamFragmentTag", StringBuilderCache.release(sb));
        XmlIdLayoutManager layoutManager = c0qkm.getLayoutManager();
        if ((layoutManager instanceof XmlIdLayoutManager) && layoutManager != null && (id = layoutManager.getId()) != null) {
            iIntValue = id.intValue();
        } else {
            iIntValue = -1;
        }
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
        this.d.put(c0qkm.LIZ().LIZ(), new WeakReference<>(widgetLIZ));
    }
}
