package com.bytedance.android.live.revlink.impl.pk.dialog.viewholder;

import X.C1621630sBy;
import X.C210225178i;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class PkReserveViewHolder$onBindViewHolder$3$1$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public PkReserveViewHolder$onBindViewHolder$3$1$1$1(Object obj) {
        super(1, obj, C210225178i.class, "notifyReplyReserveInfo", "notifyReplyReserveInfo(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((RecyclerView.ViewHolder) this.receiver).itemView, R.id.v1j);
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ecd));
            textView.setTextSize(11.0f);
            textView.setBackground(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
            if (i != 0) {
                if (i == 1) {
                    textView.setText("已拒绝");
                    return;
                }
                return;
            }
            textView.setText("已接受");
        }
    }
}
