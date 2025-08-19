package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079610e5k extends MultiTypeViewHolder<CommentEmoji> {
    public final RemoteImageView a;
    public Function3<? super View, ? super CommentEmoji, ? super Integer, Unit> b;
    public CommentEmoji c;
    public final Drawable d;

    @Override // com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void bind(CommentEmoji commentEmoji, int i) {
        CommentEmoji item = commentEmoji;
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = item;
        Drawable drawableLIZJ = item.LIZJ();
        if (drawableLIZJ != null) {
            this.a.setImageDrawable(drawableLIZJ);
        } else {
            this.a.setImageDrawable(this.d);
        }
    }

    public final void h2(View view, boolean z) {
        float f;
        view.animate().cancel();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        float f2 = 1.2f;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f);
        if (!z) {
            f2 = 1.0f;
        }
        viewPropertyAnimatorScaleX.scaleY(f2).setDuration(100L).start();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1079610e5k(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iag);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = remoteImageView;
        this.d = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(context, "[赞]");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS40S0100000_2(this, 1604));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(remoteImageView, new ATListenerS630S0100000_24(this, 7));
    }
}
