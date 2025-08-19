package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import X.C646030PFm;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.list.UIList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamecpUIList extends UIList {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamecpUIList(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIList
    public RecyclerView createRecyclerView(Context context) {
        NestedChildRecyclerView nestedChildRecyclerViewZ;
        Intrinsics.checkNotNullParameter(context, "context");
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (nestedChildRecyclerViewZ = iGameCPService.z(context)) != null) {
            return nestedChildRecyclerViewZ;
        }
        RecyclerView recyclerViewCreateRecyclerView = super.createRecyclerView(context);
        Intrinsics.checkNotNullExpressionValue(recyclerViewCreateRecyclerView, "createRecyclerView(...)");
        return recyclerViewCreateRecyclerView;
    }
}
