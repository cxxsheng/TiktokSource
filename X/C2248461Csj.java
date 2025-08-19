package X;

import Y.ACListenerS84S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.forward.editdialog.quick.QuickShareBubbleBeats;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248461Csj extends C2238531Cci {
    public TextView g;

    @Override // X.C2238531Cci
    public final void initView(View rootView) {
        Activity activityLIZ;
        Context context;
        String string;
        C763260Tq5 c763260Tq5;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.vam);
        this.g = textView;
        if (textView != null) {
            C1656140t5d c1656140t5d = this.c;
            if (c1656140t5d == null || (c763260Tq5 = c1656140t5d.b) == null || (string = c763260Tq5.LIZ) == null) {
                string = BrandService.INSTANCE.getString("转发到{social_brand}");
            }
            textView.setText(string);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lb7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS84S0100000_48(this, 4));
        }
        C19452010wl.LIZIZ.LIZIZ().LIZIZ(this.g, 17, LargeFontRule.MAX_115);
        if (PrivacyPermissionService.LIZIZ.LJJ() && QuickShareBubbleBeats.LJ.LIZIZ() && (activityLIZ = C0WV8.LIZ(this.d)) != null && (context = this.d) != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
            builder.setUseDefaultView(true);
            builder.setAutoDismissDelayMillis(SettingsManager.getInstance().getIntValue("quick_share_popover_dismiss_time", 5) * 1000);
            builder.setNeedArrow(true);
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse);
            String stringValue = SettingsManager.getInstance().getStringValue("quick_share_popover_text", "仅你互相关注的人可见");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            builder.setBubbleText(stringValue);
            builder.LIZIZ(40);
            builder.setTextSize(14.0f);
            builder.setNeedShadow(true);
            builder.LIZIZ = false;
            builder.setOutSideTouchable(true);
            builder.showAsDropDown(true);
            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.1Csk
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    QuickShareBubbleBeats.LJ.getClass();
                    ((C1D5L) QuickShareBubbleBeats.LJFF.getValue()).trigger();
                }
            };
            builder.getClass();
            builder.LJIJJLI = interfaceC1036180cxh;
            final DuxPopover duxPopoverBuild = builder.build();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "QuickShareTitlePresenter_showBubble");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0ho1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView2 = this.a.g;
                    if (textView2 != null) {
                        DuxPopover duxPopover = duxPopoverBuild;
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(textView2, iArr);
                        if (iArr[0] != 0 && iArr[1] != 0) {
                            PopoverHelperKt.showPopoverSmartly(duxPopover, textView2, 5, true, 0.0f, C1501905na.LIZIZ(14), 0, false);
                        }
                    }
                }
            }, 800L);
        }
    }
}
