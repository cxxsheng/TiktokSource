package X;

import Y.ACListenerS12S0300000_11;
import android.app.Activity;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.item.MenuItemOrder;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489240J0l extends AbstractC489280J0p<BdpAppContext> {
    public C0JJY a;

    @Override // com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final String getId() {
        return "paidouyin";
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final boolean isInteractOperation() {
        return true;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final BdpMenuItem.ItemCategory getCategory() {
        return BdpMenuItem.ItemCategory.SHARE;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final float getOrderId() {
        return MenuItemOrder.PaiDouyinMenuItem.ordinal();
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final C0JJY getView() {
        C0JJY c0jjy = this.a;
        Intrinsics.checkNotNull(c0jjy);
        return c0jjy;
    }

    @Override // X.AbstractC489280J0p, com.minigame.merge.miniapp.titlemenu.BdpMenuItem
    public final View getView() {
        C0JJY c0jjy = this.a;
        Intrinsics.checkNotNull(c0jjy);
        return c0jjy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C489240J0l(BdpAppContext bdpAppContext, MenuItemStyle style) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(style, "style");
        initView(bdpAppContext, style);
    }

    @Override // X.AbstractC489280J0p
    public final void initView(BdpAppContext bdpAppContext, MenuItemStyle style) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(style, "style");
        if (bdpAppContext != null && (currentActivity = bdpAppContext.getCurrentActivity()) != null) {
            C0JJY c0jjy = new C0JJY(currentActivity, style);
            this.a = c0jjy;
            c0jjy.setIcon(ContextCompat.getDrawable(currentActivity, R.drawable.__res_0x7f083e6c));
            C0JJY c0jjy2 = this.a;
            if (c0jjy2 != null) {
                c0jjy2.setLabel("拍抖音");
            }
            C0JJY c0jjy3 = this.a;
            if (c0jjy3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0jjy3, new ACListenerS12S0300000_11(bdpAppContext, this, currentActivity, 8));
            }
            addEvent(this.a, "mp_more_selected_btn_show", MenuItemEventType.CAMERA.getTypeName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C489240J0l(BdpAppContext bdpAppContext, MenuItemStyle style, boolean z) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(style, "style");
        initView(bdpAppContext, style);
        this.isReady = z;
    }
}
