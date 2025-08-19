package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1422205aj extends AbstractC1422305ak {
    public final InterfaceC1422005ah a;
    public C2189341AfZ b;

    @Override // X.AbstractC1422305ak
    public final void h2(C2189341AfZ showInfo) {
        String str;
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tpj);
        if (simpleDraweeView != null) {
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            InterfaceC1422005ah interfaceC1422005ah = this.a;
            if (interfaceC1422005ah != null && interfaceC1422005ah.useMiniLuna()) {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084508);
                hierarchy.setFailureImage(R.drawable.__res_0x7f084508);
            } else {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084514);
                hierarchy.setFailureImage(R.drawable.__res_0x7f084514);
            }
            List<String> urlList = showInfo.LIZ.getPicUrl().getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
            } else {
                str = null;
            }
            simpleDraweeView.setImageURI(str);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tpl)).setText(showInfo.LIZ.getTitle());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tpi)).setText(this.itemView.getResources().getString(R.string.__res_0x7f11604c, Long.valueOf(showInfo.LIZ.getSongCount())));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tpk);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08453a);
            imageView.setVisibility(0);
        }
        this.b = showInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422205aj(View itemView, InterfaceC1422005ah interfaceC1422005ah) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1422005ah;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 1930));
    }
}
