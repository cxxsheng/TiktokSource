package X;

import com.bytedance.android.live.broadcast.api.model.component.BaseComponentModel;
import com.bytedance.android.live.broadcast.api.model.component.CreateModeComponent;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetPriority;
import com.bytedance.android.live.broadcast.widget.SelectLiveTypeRadicalWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442950nXm implements InterfaceC1444970nb2, InterfaceC1444540naL<C1442940nXl> {
    @Override // X.InterfaceC1444970nb2
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1444970nb2
    public final String getIdentity() {
        return "SelectLiveTypeCompanionWidget";
    }

    public C1442950nXm() {
        PreviewWidgetPriority previewWidgetPriority = PreviewWidgetPriority.P0;
    }

    @Override // X.InterfaceC1444970nb2
    public final Widget LIZJ() {
        return new SelectLiveTypeRadicalWidget();
    }

    @Override // X.InterfaceC1444970nb2
    public final Integer getContainerId() {
        return Integer.valueOf(R.id.xo5);
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        ArrayList arrayList;
        BaseComponentModel baseComponentModel;
        List<C2580609xB> list;
        Intrinsics.checkNotNullParameter(env, "env");
        CreateModeComponent createModeComponentLJ = env.LJ();
        String str = null;
        if (createModeComponentLJ != null && (list = createModeComponentLJ.b) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C2580609xB c2580609xB : list) {
                arrayList.add(new Pair(C1134804Pf.LIZIZ(Integer.valueOf(c2580609xB.a)), c2580609xB.b));
            }
        } else {
            arrayList = new ArrayList();
        }
        CreateModeComponent createModeComponentLJ2 = env.LJ();
        if (createModeComponentLJ2 != null && (baseComponentModel = createModeComponentLJ2.a) != null) {
            str = baseComponentModel.key;
        }
        return new C1442940nXl(arrayList, C0AY3.LIZ(str, env.getComponentConfig()));
    }
}
