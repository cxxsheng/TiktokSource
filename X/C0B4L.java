package X;

import Y.ACListenerS19S0200000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;

/* renamed from: X.0B4L, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0B4L extends C0BF6<FeedItem> {
    public final HSImageView c;
    public final TextView d;
    public final View e;
    public C0B4N f;
    public final C0B4M g;
    public final /* synthetic */ C0B3L h;

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() {
        this.a = true;
        Object obj = this.f;
        if (obj != null) {
            ((C0YU2) obj).LJI();
        }
    }

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
        Object obj = this.f;
        if (obj != null) {
            ((C0YU2) obj).LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0B4M] */
    public C0B4L(C0B3L c0b3l, ViewGroup viewGroup) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b76, viewGroup, false));
        this.h = c0b3l;
        this.g = new View.OnAttachStateChangeListener() { // from class: X.0B4M
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                Object obj = this.a.f;
                if (obj != null) {
                    ((C0YU2) obj).LJI();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Object obj = this.a.f;
                if (obj != null) {
                    ((C0YU2) obj).LIZJ();
                }
            }
        };
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0_w_res_0x7f0ab194);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0_z_res_0x7f0ab197);
        Object objLiveCircleView = C1606010rmm.LIZIZ.LJ().liveCircleView(viewGroup.getContext());
        if (objLiveCircleView instanceof View) {
            View view = (View) objLiveCircleView;
            this.e = view;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0_x_res_0x7f0ab195).getLayoutParams());
            int iDip2Px = (int) UIUtils.dip2Px(viewGroup.getContext(), 3.0f);
            view.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._086_res_0x7f0ab0fe)).addView(view, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k10).setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        FeedItem feedItem2 = feedItem;
        if (feedItem2 != null) {
            C0B2E c0b2e = feedItem2.item;
            if (c0b2e instanceof Room) {
                User owner = ((Room) c0b2e).getOwner();
                if (owner != null) {
                    ImageModel avatarThumb = owner.getAvatarThumb();
                    if (avatarThumb != null && !Lists.isEmpty(avatarThumb.getUrls())) {
                        this.c.setImageURI(avatarThumb.getUrls().get(0));
                    }
                    this.d.setText(owner.getNickName());
                }
                this.c.setVisibility(8);
                this.c.setVisibility(0);
                C0B4N c0b4nAvatarBorderController = LiveFeedContext.hostService().LJ().avatarBorderController();
                this.f = c0b4nAvatarBorderController;
                if (c0b4nAvatarBorderController != 0) {
                    ((C0YU2) c0b4nAvatarBorderController).LIZIZ(this.c, this.e);
                    ((C0YU2) this.f).LIZLLL(0);
                    ((C0YU2) this.f).LJI();
                    this.c.addOnAttachStateChangeListener(this.g);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS19S0200000_6(this, feedItem2, BalanceExecutionNormalLow.ID));
            }
        }
    }
}
