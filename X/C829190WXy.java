package X;

import Y.ACListenerS33S0200000_20;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829190WXy extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public C0WY4 f;
    public final /* synthetic */ C0WY3 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829190WXy(C0WY3 c0wy3, View itemView) {
        C0WY0 c0wy0LJIL;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = c0wy3;
        this.a = itemView;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc__res_0x7f0a2733);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dm);
        this.d = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uvg);
        this.e = duxTextView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS33S0200000_20(this, c0wy3, 87));
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null && (c0wy0LJIL = homeSideBarAbility.LJIL()) != null) {
            c0wy0LJIL.LIZJ(duxTextView);
            c0wy0LJIL.LIZJ(duxTextView2);
        }
    }
}
