package com.bytedance.android.live.broadcastgame.opengame.debug.dialog;

import X.C04YG;
import X.C056Q;
import X.C056R;
import X.C1431120nEh;
import X.C1462970o44;
import X.C1465190o7e;
import X.C1929407aL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1298404vr;
import X.InterfaceC1702306eo;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DebugMenuDialog extends CommonBottomDialog {
    public final InterfaceC1298404vr executor;
    public boolean isAnchor;
    public LinkedList<C056R> menuList;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fec;
    }

    private final LinkedList<C056R> getLocalTestDebugMenu() {
        LinkedList<C056R> linkedList = new LinkedList<>();
        linkedList.add(new C056R("扫描", new ACListenerS40S0100000_2(this, 263)));
        return linkedList;
    }

    private final LinkedList<C056R> getMiniAppDebugMenu() {
        LinkedList<C056R> linkedList = new LinkedList<>();
        linkedList.add(new C056R("扫描", new ACListenerS40S0100000_2(this, 267)));
        return linkedList;
    }

    private final LinkedList<C056R> getDebugMenuItemList() {
        int i = C1431120nEh.LIZ[this.executor.getPluginType().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (this.executor instanceof C1465190o7e) {
                    return getLocalTestDebugMenu();
                }
                return new LinkedList<>();
            }
            return getMiniAppDebugMenu();
        }
        return getLynxDebugMenu();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        RecyclerView.Adapter adapter;
        super.onAttachedToWindow();
        this.menuList.clear();
        this.menuList.addAll(getDebugMenuItemList());
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rou);
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private final LinkedList<C056R> getLynxDebugMenu() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyDl1;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        C1462970o44 c1462970o44LIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOl1;
        LinkedList<C056R> linkedList = new LinkedList<>();
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyDl1 = interactGameContextLIZJ.dl1()) != null && Intrinsics.areEqual(interfaceC1162704ZyDl1.getValue(), Boolean.TRUE)) {
            linkedList.add(new C056R("弹起小插件", new ACListenerS40S0100000_2(this, 265)));
            if (this.isAnchor) {
                C1462970o44.P.getClass();
                C1462970o44 c1462970o44LIZ2 = C1929407aL.LIZ();
                if (c1462970o44LIZ2 != null && (interfaceC1162204ZtOl1 = c1462970o44LIZ2.ol1()) != null) {
                    zBooleanValue = interfaceC1162204ZtOl1.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                linkedList.add(new C056R(zBooleanValue));
                C1462970o44 c1462970o44LIZ3 = C1929407aL.LIZ();
                if (c1462970o44LIZ3 != null && (interfaceC1162204ZtTl1 = c1462970o44LIZ3.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue() && (c1462970o44LIZ = C1929407aL.LIZ()) != null && (interfaceC1162204ZtPl1 = c1462970o44LIZ.pl1()) != null && interfaceC1162204ZtPl1.getValue().booleanValue()) {
                    linkedList.add(new C056R("停止性能数据上报", new ACListenerS40S0100000_2(this, 266)));
                }
            }
            return linkedList;
        }
        linkedList.add(new C056R("扫描", new ACListenerS40S0100000_2(this, 264)));
        return linkedList;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onCreate(bundle);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isAnchor = zBooleanValue;
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rou);
        if (recyclerView != null) {
            final LinkedList<C056R> linkedList = this.menuList;
            recyclerView.setAdapter(new RecyclerView.Adapter<C056Q>(linkedList) { // from class: X.056P
                public final List<C056R> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(linkedList, "items");
                    this.a = linkedList;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3fed, viewGroup, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C056Q(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C056Q holder = (C056Q) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C056R c056r = this.a.get(i);
                    holder.a.setText(c056r.LIZ);
                    View.OnClickListener onClickListener = c056r.LIZIZ;
                    if (onClickListener != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, onClickListener);
                    }
                    if (c056r.LIZJ != null) {
                        holder.b.setVisibility(0);
                        holder.b.setChecked(c056r.LIZLLL);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(holder.b, null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(holder.b, c056r.LIZJ);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(holder.b, null);
                    holder.b.setVisibility(8);
                }
            });
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), 1));
        }
        View viewFindViewById = findViewById(R.id.b5b);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 268));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugMenuDialog(Context context, InterfaceC1298404vr executor) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.executor = executor;
        this.menuList = getDebugMenuItemList();
    }
}
