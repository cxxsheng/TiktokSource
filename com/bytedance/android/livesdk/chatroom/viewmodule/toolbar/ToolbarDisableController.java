package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C078V;
import X.C1865107Cc;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarDisableController {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public final Lazy LIZIZ;

    public ToolbarDisableController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(201));
    }

    public final void LIZIZ(C078V manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        for (Map.Entry entry : ((Map) this.LIZIZ.getValue()).entrySet()) {
            if (((C1865107Cc) entry.getValue()).LIZ) {
                manager.LJIIIZ((ExtendedToolbarButton) entry.getKey(), ((C1865107Cc) entry.getValue()).LIZIZ);
            } else {
                manager.LJI((ExtendedToolbarButton) entry.getKey());
            }
        }
        ((Map) this.LIZIZ.getValue()).clear();
    }

    public final void LIZ(C078V manager, List buttons, Function1 condition) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (((Map) this.LIZIZ.getValue()).isEmpty()) {
            Iterator it = buttons.iterator();
            while (it.hasNext()) {
                ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) it.next();
                Map map = (Map) this.LIZIZ.getValue();
                boolean zLJIJ = manager.LJIJ(extendedToolbarButton);
                String strLJIILJJIL = manager.LJIILJJIL(extendedToolbarButton);
                Intrinsics.checkNotNullExpressionValue(strLJIILJJIL, "getDisablePromptContent(...)");
                map.put(extendedToolbarButton, new C1865107Cc(zLJIJ, strLJIILJJIL));
            }
        }
        Iterator it2 = buttons.iterator();
        while (it2.hasNext()) {
            ExtendedToolbarButton extendedToolbarButton2 = (ExtendedToolbarButton) it2.next();
            if (((Boolean) condition.invoke(extendedToolbarButton2)).booleanValue()) {
                manager.LJIIIZ(extendedToolbarButton2, this.LIZ.getString(R.string.__res_0x7f1191fe));
            }
        }
    }
}
