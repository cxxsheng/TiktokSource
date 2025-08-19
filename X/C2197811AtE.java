package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.view.CommentTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197811AtE extends RecyclerView.ViewHolder {
    public final Function2<DialogTouchArea, String, Unit> a;
    public final View b;
    public final SmartAvatarImageView c;
    public final TextView d;
    public final TextView e;
    public final CommentTextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2197811AtE(View itemView, Function2 function2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = function2;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        this.c = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ns__res_0x7f0a5c81);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3i0_res_0x7f0abfc2);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3it_res_0x7f0abfba);
        this.f = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3is_res_0x7f0abfb9);
    }
}
