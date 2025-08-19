package X;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.livesdk.dsl.util.DSLActionEnum;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956040asR {
    public final Activity LIZ;
    public final InterfaceC956410at2 LIZIZ;
    public final InterfaceC956160asd LIZJ;
    public final Map<String, ? extends Object> LIZLLL;
    public final HashMap<String, InterfaceC956380asz> LJ;
    public Function1<? super Function0<Unit>, Unit> LJFF;
    public final ArrayList<InterfaceC956240asl> LJI;

    public C956040asR(Activity activity, RecyclerView recycler, C956170ase adapter, InterfaceC956410at2 triangleManager, InterfaceC956160asd templateStore) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(triangleManager, "triangleManager");
        Intrinsics.checkNotNullParameter(templateStore, "templateStore");
        this.LIZ = activity;
        this.LIZIZ = triangleManager;
        this.LIZJ = templateStore;
        this.LIZLLL = null;
        HashMap<String, InterfaceC956380asz> map = new HashMap<>();
        this.LJ = map;
        this.LJI = new ArrayList<>();
        InterfaceC956380asz interfaceC956380asz = new InterfaceC956380asz() { // from class: X.0asy
            @Override // X.InterfaceC956380asz
            public final void LIZ(C956180asf c956180asf, IAction action, View targetView, InterfaceC1510010pHw curTemplateHolder) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(curTemplateHolder, "curTemplateHolder");
                Map<String, Object> params = action.getParams();
                if (params != null && c956180asf != null) {
                    c956180asf.LIZIZ(params);
                }
            }
        };
        String key = DSLActionEnum.ListItemRefresh.getText();
        Intrinsics.checkNotNullParameter(key, "key");
        map.put(key, interfaceC956380asz);
    }
}
