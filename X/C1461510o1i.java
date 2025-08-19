package X;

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
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461510o1i extends C040O {
    public InterfaceC1469380oEP a;
    public LiveSwitchButton b;

    @Override // X.C040O
    public String getDescription() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a922);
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
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d42b2, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton");
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.b = liveSwitchButton;
        if (liveSwitchButton != null) {
            if (getMiniAppAnchorService().getMemoryStatus().d == 1) {
                z = true;
            }
            liveSwitchButton.setChecked(z);
        }
        LiveSwitchButton liveSwitchButton2 = this.b;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0o1m
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z2) {
                    String str;
                    ShelfMicroAppInfo shelfMicroAppInfo;
                    if (z2) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a924);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f11a923);
                        OpenPlatformContext openPlatformContextLIZ = this.a.getMiniAppAnchorService().LIZ();
                        if (openPlatformContextLIZ != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            AbstractC1461890o2K.d.getClass();
                            ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
                            if (shelfInfoLIZIZ == null || (shelfMicroAppInfo = shelfInfoLIZIZ.a) == null || (str = shelfMicroAppInfo.a) == null) {
                                str = "";
                            }
                            anchorMiniAppAppLogContextService.reportShowImportantCardClose(str);
                        }
                    }
                    this.a.getMiniAppAnchorService().updateMemoryStatus(4, z2);
                }
            });
        }
        LiveSwitchButton liveSwitchButton3 = this.b;
        Intrinsics.checkNotNull(liveSwitchButton3);
        return liveSwitchButton3;
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.a = interfaceC1469380oEP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461510o1i(Context context) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.v.ShowImportantCardView", "com_bytedance_android_live_openplatform_impl_miniappanchor_view_ShowImportantCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
