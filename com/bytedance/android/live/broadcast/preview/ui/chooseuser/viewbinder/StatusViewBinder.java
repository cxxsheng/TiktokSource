package com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder;

import X.C0XF0;
import X.C1441100nUn;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class StatusViewBinder extends C0XF0<C1441100nUn, StatusViewHolder> {
    public final String b;
    public Function0<Unit> c;

    public StatusViewBinder() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatusViewBinder[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = AFLambdaS317S0000000_19.get$arr$(74);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4337, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new StatusViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1441100nUn c1441100nUn) {
        StatusViewHolder holder = (StatusViewHolder) viewHolder;
        C1441100nUn item = c1441100nUn;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder for status:");
        sb.append(item.LIZ);
        ALogger.d(str, StringBuilderCache.release(sb));
        int i = item.LIZ;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        UtilityKotlinExtentionsKt.LJIJI(holder.i2());
                        UtilityKotlinExtentionsKt.LJIJI(holder.j2());
                        UtilityKotlinExtentionsKt.LJIL(holder.h2());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS40S0100000_2(this, 237));
                        return;
                    }
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(holder.i2());
                UtilityKotlinExtentionsKt.LJIJI(holder.h2());
                UtilityKotlinExtentionsKt.LJIL(holder.j2());
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(holder.h2());
            UtilityKotlinExtentionsKt.LJIJI(holder.j2());
            UtilityKotlinExtentionsKt.LJIL(holder.i2());
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(holder.h2());
        UtilityKotlinExtentionsKt.LJIJI(holder.j2());
        UtilityKotlinExtentionsKt.LJIJI(holder.i2());
        this.c.invoke();
    }
}
