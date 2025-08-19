package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21240417xX extends RecyclerView.ViewHolder {
    public final LiveDoubleColorBallAnimationView a;
    public final TextView b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21240417xX(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4dq_res_0x7f0ac53f);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4dp_res_0x7f0ac53e);
        this.c = 1;
    }
}
