package X;

import Y.ACListenerS48S0200000_36;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850660y9N extends C1850630y9K {
    public static final String k;
    public final CircleImageView c;
    public final AppCompatTextView d;
    public final ImageView e;
    public PromotInfo f;
    public final RemoteImageView g;
    public final RemoteImageView h;
    public final FrameLayout i;
    public C1849950y8E<?> j;

    static {
        DefaultFlavorService.LIZIZ().LJJJLL();
        k = "com.ss.android.sdk.snssdk1128";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850660y9N(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ACListenerS48S0200000_36 aCListenerS48S0200000_36 = new ACListenerS48S0200000_36(this, itemView, 22);
        this.c = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        this.d = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.e = imageView;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnj);
        this.h = remoteImageView;
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4u9_res_0x7f0ac800);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yiq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, aCListenerS48S0200000_36);
        if (imageView != null) {
            imageView.setImageDrawable(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bottom_tab_dot));
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(remoteImageView);
    }

    public final void i2(String str) {
        String str2;
        String strLIZLLL;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        PromotInfo promotInfo = this.f;
        String str3 = "";
        if (promotInfo == null || (str2 = promotInfo.e) == null) {
            str2 = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("request_id", str2);
        PromotInfo promotInfo2 = this.f;
        if (promotInfo2 != null && (strLIZLLL = promotInfo2.LIZLLL()) != null) {
            str3 = strLIZLLL;
        }
        c1849320y7D.LJJIFFI("activity_id", str3);
        c1849320y7D.LJJIFFI("type", "business");
        c1849320y7D.LJJIFFI("awe_type", "new_event");
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }
}
