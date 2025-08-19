package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589140rLZ extends RecyclerView.ViewHolder {
    public final NoMoreSpaceTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589140rLZ(View msgView) {
        super(msgView);
        Intrinsics.checkNotNullParameter(msgView, "msgView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(msgView, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (NoMoreSpaceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
