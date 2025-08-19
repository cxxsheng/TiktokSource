package com.bytedance.android.format.ui;

import X.C1263004q9;
import X.C1263204qB;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FormatListPopupWindow {
    public final View LIZ;
    public final List<C1263204qB> LIZIZ;
    public final Function1<C1263204qB, Unit> LIZJ;
    public final PopupWindow LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public FormatListPopupWindow(Context context, View anchor, List<C1263204qB> items, Function1<? super C1263204qB, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.LIZ = anchor;
        this.LIZIZ = items;
        this.LIZJ = onItemClick;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1251, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(new C1263004q9(items, new ALambdaS886S0100000_2(this, 5)));
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.LIZLLL = popupWindow;
    }
}
