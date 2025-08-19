package X;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241771Chw implements InterfaceC2241831Ci2 {
    public final View LIZ;
    public final InterfaceC2241791Chy LIZIZ;
    public final AppCompatImageView LIZJ;
    public final DuxTextView LIZLLL;

    @Override // X.InterfaceC2241831Ci2
    public final void onHide() {
    }

    @Override // X.InterfaceC2241831Ci2
    public final View getContentView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2241831Ci2
    public final void onShow() {
        Keva keva = C19918912ps.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comment_delete_floater");
        sb.append(curUserId);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public C2241771Chw(View contentView, C2241781Chx host) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = contentView;
        this.LIZIZ = host;
        this.LIZJ = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.dx1);
        this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.d_o);
    }
}
