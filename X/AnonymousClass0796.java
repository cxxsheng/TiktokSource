package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.graphics.drawable.Animatable;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0796, reason: invalid class name */
/* loaded from: classes34.dex */
public class AnonymousClass0796 extends BaseAnimationListener {
    public int a = -1;
    public final /* synthetic */ Animatable b;
    public final /* synthetic */ AnonymousClass0797 c;

    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
        Disposable disposable = this.c.LIZ.V;
        if (disposable != null) {
            disposable.dispose();
            this.c.LIZ.V = null;
        }
        C1862007Ax c1862007Ax = this.c.LIZ;
        C1820706xu c1820706xu = C1820706xu.LIZ;
        c1862007Ax.V = Observable.timer(c1820706xu.getValue().getShareAnimationInterval(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 421), new AConsumerS174S0000000_3(21));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_quickshareicon_show");
        if (LivePluginProperties.LIVE_FANS_GROUP_SHARE_BUBBLE_IS_EVER_CLICKED.LIZ().booleanValue()) {
            return;
        }
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_FANS_GROUP_SHARE_WITHOUT_CLICK_COUNT;
        if (pluginProperty.LIZ().intValue() >= c1820706xu.getValue().getBubbleShowMaxCount()) {
            return;
        }
        this.c.LIZ.getClass();
        C078V c078vLJFF = C1673506aA.LJFF();
        ToolbarButton toolbarButton = ToolbarButton.MORE;
        IconBubbleCommand.LJIILJJIL.getClass();
        c078vLJFF.LIZLLL(toolbarButton, IconBubbleCommand.Companion.LIZ("一键召唤粉丝助力"));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_quicksharebubble_show");
        C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
    }

    public AnonymousClass0796(AnonymousClass0797 anonymousClass0797, Animatable animatable) {
        this.c = anonymousClass0797;
        this.b = animatable;
    }

    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
        if (i < this.a) {
            this.b.stop();
        }
        this.a = i;
    }
}
