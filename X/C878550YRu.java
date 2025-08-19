package X;

import Y.ACListenerS34S0200000_21;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.widget.ShapedRemoteImageView;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878550YRu extends RecyclerView.ViewHolder {
    public final InterfaceC878570YRw a;
    public final View b;
    public final ShapedRemoteImageView c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public Music g;
    public final ViewOnClickListenerC878510YRq h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C878550YRu(View itemView, InterfaceC878570YRw musicListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(musicListener, "musicListener");
        this.a = musicListener;
        this.b = itemView;
        ShapedRemoteImageView shapedRemoteImageView = (ShapedRemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rqq);
        this.c = shapedRemoteImageView;
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.count);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbh);
        this.f = imageView;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.i = true;
        this.h = new ViewOnClickListenerC878510YRq(imageView, (FragmentActivity) context, new ALambdaS546S0200000_21(this, itemView, 20));
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shapedRemoteImageView, new ACListenerS40S0100000_2(this, 1840));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS34S0200000_21(itemView, this, 16));
    }
}
