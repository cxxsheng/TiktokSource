package com.bytedance.android.live.broadcastgame.opengame.view;

import X.C1464470o6U;
import X.C1464500o6X;
import X.C1505605oB;
import X.C1621630sBy;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LandscapeOpPluginMoreDialog extends OPPluginMoreDialog {
    public final PluginContext pluginContext;

    @Override // com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3ffe;
    }

    public final PluginContext getPluginContext() {
        return this.pluginContext;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog
    public void initRv() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.cj2);
        if (recyclerView != null) {
            setMAdapter(getDialogAdapter(this, OPPluginMoreDialog.getItemList$default(this, false, false, 1, null)));
            recyclerView.setAdapter(getMAdapter());
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLu
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.top = C1621630sBy.LIZJ(20.0f);
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            UtilityKotlinExtentionsKt.LJIIZILJ(100L, false, false, new ALambdaS837S0100000_6(this, 63));
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog, com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(5);
        }
        Window window2 = getWindow();
        if (window2 != null && (attributes = window2.getAttributes()) != null) {
            attributes.width = C1621630sBy.LIZJ(395.0f);
        }
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            Context panelContext = this.pluginContext.getPanelContext();
            Intrinsics.checkNotNull(panelContext, "null cannot be cast to non-null type android.app.Activity");
            LayoutParamExtensionsKt.LJIIJ(viewFindViewById, C1621630sBy.LJIIZILJ((Activity) panelContext));
        }
        C1505605oB.LIZJ(getWindow());
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog
    public C1464470o6U getDialogAdapter(final OPPluginMoreDialog dialog, final List<C1464500o6X> items) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(items, "items");
        return new C1464470o6U(dialog, items) { // from class: X.0o6V
            @Override // X.C1464470o6U, androidx.recyclerview.widget.RecyclerView.Adapter
            public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                onBindViewHolder((C783830UiA) viewHolder, i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dialog, items);
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(items, "items");
            }

            @Override // X.C1464470o6U
            /* renamed from: LLLLIL */
            public final void onBindViewHolder(C783830UiA holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onBindViewHolder(holder, i);
                if (this.b.get(i).LIZ == 8) {
                    holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F7B500"));
                    holder.b.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F7B500"));
                    holder.b.setBackground(null);
                } else {
                    holder.a.setTextColor(-1);
                    holder.b.setColorFilter(-1);
                    holder.b.setBackground(null);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeOpPluginMoreDialog(Context context, PluginContext pluginContext, boolean z) {
        super(context, pluginContext, z, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.pluginContext = pluginContext;
    }
}
