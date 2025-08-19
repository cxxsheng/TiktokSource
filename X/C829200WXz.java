package X;

import Y.ACListenerS33S0200000_20;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.sidebar.component.assetinfo.AssetInfoImgViewBinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829200WXz extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final SmartImageView b;
    public final FrameLayout c;
    public final DuxTextView d;
    public C0WY6 e;
    public final /* synthetic */ AssetInfoImgViewBinder f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829200WXz(AssetInfoImgViewBinder assetInfoImgViewBinder, View itemView) {
        C0WY0 c0wy0LJIL;
        C0WY0 c0wy0LJIL2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = assetInfoImgViewBinder;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dm);
        this.a = duxTextView;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fzw);
        this.b = smartImageView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fzx);
        this.c = frameLayout;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
        this.d = duxTextView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS33S0200000_20(this, assetInfoImgViewBinder, 83));
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC829820Wa9 homeSideBarAbility = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility != null && (c0wy0LJIL2 = homeSideBarAbility.LJIL()) != null) {
            c0wy0LJIL2.LIZJ(duxTextView);
            c0wy0LJIL2.LIZJ(duxTextView2);
            c0wy0LJIL2.LIZIZ(smartImageView);
        }
        InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
        if (homeSideBarAbility2 != null && (c0wy0LJIL = homeSideBarAbility2.LJIL()) != null) {
            float fLIZ = c0wy0LJIL.LIZ();
            if (fLIZ > 1.0f && frameLayout != null) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = C604202Hd.LIZ(fLIZ, layoutParams.height);
                }
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
                }
            }
        }
    }
}
