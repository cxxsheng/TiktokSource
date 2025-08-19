package X;

import Y.ACListenerS17S0300000_16;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685430Qnq extends RecyclerView.ViewHolder implements C0RDL {
    public final TextView a;
    public final ImageView b;
    public final boolean c;

    @Override // X.C0RDL
    public final boolean LLLLJ() {
        return this.c;
    }

    @Override // X.C0RDL
    public final View getIconView() {
        return this.b;
    }

    @Override // X.C0RDL
    public final View LLJLLL() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.C0RDL
    public final void LLLJIL(int i) {
        this.a.setVisibility(i);
    }

    @Override // X.C0RDL
    public final void q1(float f) {
        this.a.setAlpha(f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C685430Qnq(C685450Qns c685450Qns, View itemView) {
        boolean zLIZ;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2f7_res_0x7f0ab900);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = imageView;
        this.c = true;
        int size = ((ArrayList) c685450Qns.b).size();
        int position = getPosition();
        if (position >= 0 && position < size) {
            zLIZ = ((C685330Qng) ((ArrayList) c685450Qns.b).get(getPosition())).q;
        } else {
            int size2 = c685450Qns.a.getItems().size();
            int iBh = c685450Qns.a.bh();
            zLIZ = C677630QbG.LIZ(Math.min(size2, iBh), itemView.getContext());
        }
        if (!zLIZ) {
            textView.setVisibility(8);
        } else {
            textView.setText(R.string.__res_0x7f113083);
        }
        imageView.setImageResource(R.drawable.__res_0x7f08328c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0tt_res_0x7f0aae94), new ACListenerS17S0300000_16(c685450Qns, itemView, this, 19));
    }
}
