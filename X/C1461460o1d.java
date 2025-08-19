package X;

import Y.ACListenerS15S0001000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461460o1d extends C040O {
    public InterfaceC1469380oEP a;

    @Override // X.C040O
    public String getDescription() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a919);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.a;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    @Override // X.C040O
    public View getRightView() throws Throwable {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42b2, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton");
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        liveSwitchButton.setChecked(getMiniAppAnchorService().getMemoryStatus().LIZJ());
        int coexistComponent = getMiniAppAnchorService().getCoexistComponent();
        if (coexistComponent != 0) {
            setAlpha(0.4f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS15S0001000_2(coexistComponent, 0));
            liveSwitchButton.setEnabled(false);
        }
        liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0o1n
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z) {
                String str;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                ShelfMicroAppInfo shelfMicroAppInfo;
                OpenPlatformContext openPlatformContextLIZ;
                if (z) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a91c);
                    RxBus.LIZJ().LIZ(new Object() { // from class: X.0o1o
                    });
                    OpenPlatformContext openPlatformContextLIZ2 = this.a.getMiniAppAnchorService().LIZ();
                    if (openPlatformContextLIZ2 != null && openPlatformContextLIZ2.LJ() && (openPlatformContextLIZ = this.a.getMiniAppAnchorService().LIZ()) != null) {
                        ((LiveAnchorShelfContextService) openPlatformContextLIZ.LIZIZ(LiveAnchorShelfContextService.class)).startFirstCardExplain();
                    }
                    C1462200o2p.o.getClass();
                    C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                    if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                        str = "";
                    }
                    OpenPlatformContext openPlatformContextLIZ3 = this.a.getMiniAppAnchorService().LIZ();
                    if (openPlatformContextLIZ3 != null) {
                        ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportDefaultOpenFirstExplainCardOn(str, "shelf_page_setting");
                    }
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a91b);
                }
                this.a.getMiniAppAnchorService().updateMemoryStatus(2, z);
            }
        });
        return liveSwitchButton;
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.a = interfaceC1469380oEP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461460o1d(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C040O, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.DefaultOpenFirstExplainCardSettingItemView", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_DefaultOpenFirstExplainCardSettingItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
