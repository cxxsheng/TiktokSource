package X;

import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.MainTabLiveSkylightCircleView;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291890BPk extends FrameLayout {
    public final CircleImageView a;
    public final MainTabLiveSkylightCircleView b;
    public final long c;
    public final Lazy d;

    private final ValueAnimator getAvatarAnim() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void LIZIZ() {
        if (!getAvatarAnim().isRunning()) {
            getAvatarAnim().start();
        }
    }

    public final void LIZJ() {
        if (getAvatarAnim().isRunning()) {
            getAvatarAnim().cancel();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.v.LiveChannelLiveHeadView", "com_ss_android_ugc_aweme_xtab_newtab_view_LiveChannelLiveHeadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291890BPk(FragmentActivity context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 1300L;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 351));
        setClipChildren(false);
        setClipToPadding(false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (layoutInflaterFrom != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d23a0, this, true);
        }
        this.a = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o6i);
        this.b = (MainTabLiveSkylightCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o6j);
    }

    public final void LIZ(FeedItem feedItem) {
        List<String> urls;
        GenericDraweeHierarchy hierarchy;
        User owner;
        ImageModel avatarMedium;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        UrlModel urlModel = new UrlModel();
        Room room = feedItem.getRoom();
        if (room != null && (owner = room.getOwner()) != null && (avatarMedium = owner.getAvatarMedium()) != null) {
            urls = avatarMedium.getUrls();
        } else {
            urls = null;
        }
        urlModel.setUrlList(urls);
        CircleImageView circleImageView = this.a;
        if (circleImageView != null && (hierarchy = circleImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081861);
        }
        FrescoHelper.LIZIZ(this.a, AppImageUri.LJ(urlModel), null);
    }
}
