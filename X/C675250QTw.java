package X;

import Y.ACListenerS53S0100000_16;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675250QTw extends RecyclerView.ViewHolder {
    public final InterfaceC1350070l7y a;
    public MDMediaStruct b;
    public final DuxTextView c;
    public final ImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C675250QTw(View itemView, InterfaceC1350070l7y mInteraction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mInteraction, "mInteraction");
        this.a = mInteraction;
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqj);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqi);
        this.d = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS53S0100000_16(this, 158));
        if (imageView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), imageView);
        }
    }
}
