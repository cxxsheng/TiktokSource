package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog;

import X.C05F3;
import X.C0C72;
import X.InterfaceC312560C6x;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SelfDisciplineTargetAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<String> b;
    public String c;
    public final InterfaceC312560C6x d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3d33, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0C72(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C0C72) {
            C0C72 c0c72 = (C0C72) viewHolder;
            TextView textView = c0c72.a;
            List<String> list = this.b;
            if (list != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i);
            } else {
                str = null;
            }
            textView.setText(str);
            if (c0c72.a.getText() != null && Intrinsics.areEqual(c0c72.a.getText().toString(), this.c)) {
                z = true;
            } else {
                z = false;
            }
            c0c72.a.setSelected(z);
            c0c72.b.setSelected(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0c72.b, C05F3.LIZ(500L, new ALambdaS479S0200000_6(viewHolder, this, 42)));
        }
    }

    public SelfDisciplineTargetAdapterV2(Context context, List<String> list, String str, InterfaceC312560C6x callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = context;
        this.b = list;
        this.c = str;
        this.d = callback;
    }
}
