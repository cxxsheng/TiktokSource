package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1130810fQK {
    public final String a;
    public final CopyOnWriteArrayList<InterfaceC1130900fQT> b;
    public final Map<InterfaceC1130900fQT, Boolean> c;
    public final List<String> d;
    public final List<String> e;

    public abstract String LLZLLLL();

    public void LLZZLLIL(View floatView) {
        Intrinsics.checkNotNullParameter(floatView, "floatView");
    }

    public void a(InterfaceC1130900fQT view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* renamed from: LLZZ */
    public InterfaceC1130900fQT getTopView() {
        if (this.b.size() == 0) {
            return null;
        }
        return this.b.get(r1.size() - 1);
    }

    public final String getCurFromPage() {
        if (!this.e.isEmpty()) {
            return (String) CollectionsKt___CollectionsKt.last((List) this.e);
        }
        return "";
    }

    public final String getCurShowScene() {
        if (!this.d.isEmpty()) {
            return (String) CollectionsKt___CollectionsKt.last((List) this.d);
        }
        return "";
    }

    public void LLZZJLIL() {
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (InterfaceC1130900fQT) it.next();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            ((View) obj).setVisibility(8);
        }
    }

    public void LLZZZZ() {
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (InterfaceC1130900fQT) it.next();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            ((View) obj).setVisibility(0);
        }
    }

    public final void updateFromPage(String fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.e);
        ((ArrayList) this.e).add(fromPage);
    }

    public final void updateShowScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.d);
        ((ArrayList) this.d).add(scene);
    }

    public AbstractC1130810fQK(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = "BaseFloatPendantPresenter";
        this.b = new CopyOnWriteArrayList<>();
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLZZZIL(String str, InterfaceC1130900fQT interfaceC1130900fQT) {
        String simpleName;
        View view;
        Context context;
        View view2;
        Context context2;
        Iterator<InterfaceC1130900fQT> it = this.b.iterator();
        String strRelease = "";
        while (true) {
            simpleName = null;
            if (!it.hasNext()) {
                break;
            }
            Object obj = (InterfaceC1130900fQT) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            if ((obj instanceof View) && (view2 = (View) obj) != null && (context2 = view2.getContext()) != null) {
                simpleName = context2.getClass().getSimpleName();
            }
            sb.append(simpleName);
            sb.append(", ");
            strRelease = StringBuilderCache.release(sb);
        }
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        if ((interfaceC1130900fQT instanceof View) && (view = (View) interfaceC1130900fQT) != null && (context = view.getContext()) != null) {
            simpleName = context.getClass().getSimpleName();
        }
        sb2.append(simpleName);
        sb2.append('_');
        sb2.append(LLZLLLL());
        sb2.append(' ');
        sb2.append(str);
        sb2.append(", viewStack: ");
        sb2.append(strRelease);
        C779860Ubl.LIZJ(str2, StringBuilderCache.release(sb2));
    }
}
