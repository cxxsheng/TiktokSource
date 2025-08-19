package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2320108wG extends RecyclerView.ViewHolder {
    public final View a;
    public final DuxTextView b;
    public final SmartImageView c;
    public C2306101F8j d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2320108wG(View view, InterfaceC2159208Rf callback) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = view;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_k_res_0x7f0ab7f8);
        this.b = duxTextView;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kxn);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode()) {
            duxTextView.setTextSize(1, 16.1f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(this, callback, 335));
    }
}
