package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCardUser;
import com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343030DQc extends FeedLiveVH {
    public static final /* synthetic */ int h = 0;
    public FeedCard e;
    public final SimpleDraweeView f;
    public final TextView g;

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(FeedCard feedCard) {
        onBind(feedCard);
    }

    public C343030DQc(View view) {
        super(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gph);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xob);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 46));
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH
    /* renamed from: j2 */
    public final void onBind(FeedCard item) {
        String name;
        C342200DMx c342200DMxAl1;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item);
        this.e = item;
        C342200DMx c342200DMxAl12 = i2().al1();
        if (c342200DMxAl12 != null && c342200DMxAl12.LJ(this.e) && (c342200DMxAl1 = i2().al1()) != null) {
            c342200DMxAl1.LJIJ(this.e, this.c);
        }
        SimpleDraweeView simpleDraweeView = this.f;
        FeedCardUser user = item.getUser();
        ECUrlModel avatar = null;
        if (user != null) {
            avatar = user.getAvatar();
        }
        ECFrescoHelper.bindImage(simpleDraweeView, avatar);
        TextView textView = this.g;
        FeedCardUser user2 = item.getUser();
        if (user2 == null || (name = user2.getName()) == null) {
            name = "";
        }
        textView.setText(name);
    }
}
