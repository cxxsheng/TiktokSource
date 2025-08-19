package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.C1289504uQ;
import X.C952940anR;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.roommanage.admin.AdminFaqDialog;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AdminFaqDialog extends CommonBottomDialog {
    public static final C1289504uQ Companion = new Object() { // from class: X.04uQ
    };
    public static final List<String> FAQS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"直播间管理员可协助你进行直播间人员生态管理和操作部分功能，具备一定特权，请合理添加", "管理员的每个权限支持独立设置，且至少拥有一项权限", "通用权限为管理员基本权限，不限人数；高级权限可使用对应功能完善直播内容，有人数限制，请谨慎添加", "主播的公会经纪人默认拥有高级权限“提词”，可自行修改；如果经纪人无提词权限，请查看提词功能授予人数、经纪人管理员身份和抖音账号绑定情况是否正常"});

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d390a;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        if (recyclerView != null) {
            RecyclerView.Adapter<C952940anR> adapter = new RecyclerView.Adapter<C952940anR>() { // from class: X.04uP
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return AdminFaqDialog.FAQS.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new C952940anR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3ca3, parent, false));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, android.R.id.text1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i + 1);
                    sb.append('.');
                    textView.setText(StringBuilderCache.release(sb));
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, android.R.id.text2)).setText(AdminFaqDialog.FAQS.get(i));
                }
            };
            adapter.notifyDataSetChanged();
            recyclerView.setAdapter(adapter);
        }
        View viewFindViewById = findViewById(R.id.anp);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 587));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdminFaqDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
