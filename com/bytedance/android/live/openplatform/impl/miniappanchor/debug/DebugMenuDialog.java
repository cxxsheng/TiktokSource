package com.bytedance.android.live.openplatform.impl.miniappanchor.debug;

import X.C04YG;
import X.C056L;
import X.C056N;
import X.C056O;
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
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DebugMenuDialog extends CommonBottomDialog {
    public boolean isAnchor;
    public LinkedList<C056O> menuList;
    public final C056L scanResultListener;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3fec;
    }

    private final LinkedList<C056O> getDebugMenuItemList() {
        LinkedList<C056O> linkedList = new LinkedList<>();
        linkedList.add(new C056O(new ACListenerS40S0100000_2(this, 460)));
        return linkedList;
    }

    public final void scanQRCode() {
        IQRCodeService iQRCodeService = (IQRCodeService) ServiceManager.getService(IQRCodeService.class);
        if (iQRCodeService != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iQRCodeService.startScanQRCode(context, new C056L() { // from class: X.056K
                @Override // X.C056L
                public final boolean LIZ(int i) {
                    return this.a.scanResultListener.LIZ(i);
                }

                @Override // X.C056L
                public final boolean LIZIZ(String str) {
                    return this.a.scanResultListener.LIZIZ(str);
                }
            });
        }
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
            final LinkedList<C056O> linkedList = this.menuList;
            recyclerView.setAdapter(new RecyclerView.Adapter<C056N>(linkedList) { // from class: X.056M
                public final List<C056O> a;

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
                    return new C056N(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C056N holder = (C056N) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    C056O c056o = this.a.get(i);
                    holder.a.setText(c056o.LIZ);
                    View.OnClickListener onClickListener = c056o.LIZIZ;
                    if (onClickListener != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, onClickListener);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 461));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugMenuDialog(Context context, C056L scanResultListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scanResultListener, "scanResultListener");
        this.scanResultListener = scanResultListener;
        this.menuList = getDebugMenuItemList();
    }
}
