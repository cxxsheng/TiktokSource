package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031010cpM extends RecyclerView.ViewHolder {
    public final LogPbBean a;
    public User b;
    public final AvatarImageWithVerify c;
    public final DuxTextView d;
    public final DuxImageView e;
    public final DuxButton f;
    public final DuxButton g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031010cpM(View itemView, LogPbBean logPbBean) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = logPbBean;
        this.c = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a8z);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_c_res_0x7f0a0cc4);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_j_res_0x7f0a0ccb);
        this.f = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kh8);
        this.g = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jbt);
        this.h = "following";
    }
}
