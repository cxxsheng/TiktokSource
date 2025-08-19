package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.StickerCircleProgressView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379320lt9 extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final StickerCircleProgressView c;
    public final /* synthetic */ IMStickerRecyclerViewContainer d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379320lt9(IMStickerRecyclerViewContainer iMStickerRecyclerViewContainer, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = iMStickerRecyclerViewContainer;
        this.a = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (StickerCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
