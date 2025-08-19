package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.view.WorkAroundAvatarImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FX0, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FX0 extends RecyclerView.ViewHolder {
    public final WorkAroundAvatarImageView a;
    public final DuxTextView b;
    public final View c;

    public abstract void h2(IMMember iMMember, boolean z, boolean z2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FX0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (WorkAroundAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.si5);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
    }
}
