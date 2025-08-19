package X;

import Y.ACListenerS53S0100000_16;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Banner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRN extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final C0QPR a;
    public final SmartImageView b;
    public final int[] c;
    public int d;
    public Banner e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QRN(View itemView, C0QPR c0qpr) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c0qpr;
        int[] iArr = new int[2];
        this.c = iArr;
        C0QRO c0qro = new C0QRO(this);
        itemView.addOnAttachStateChangeListener(c0qro);
        if (ViewCompat.isAttachedToWindow(itemView)) {
            c0qro.run();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wzp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS53S0100000_16(this, 94));
        int screenWidth = UIUtils.getScreenWidth(itemView.getContext()) - ((int) (2 * UIUtils.dip2Px(itemView.getContext(), 16.0f)));
        iArr[0] = screenWidth;
        iArr[1] = (int) (screenWidth * 0.26239067f);
    }
}
