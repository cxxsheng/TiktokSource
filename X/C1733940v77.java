package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733940v77 extends BasicViewHolder<C1703790uKU> {
    public final int M4;
    public final int N4;
    public final int O4;
    public FrameLayout P4;
    public InterfaceC1733950v78 Q4;
    public int R4;
    public int S4;
    public String T4;
    public String U4;
    public final C1746220vQv V4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        IMLog.LIZJ("onAttachedToWindow");
        InterfaceC1733950v78 interfaceC1733950v78 = this.Q4;
        if (interfaceC1733950v78 != null) {
            interfaceC1733950v78.onResume();
        }
        EventCenter.registerJsEventSubscriber("half_input_overlay_state", this.V4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IMLog.LIZJ("onDetachedFromWindow");
        InterfaceC1733950v78 interfaceC1733950v78 = this.Q4;
        if (interfaceC1733950v78 != null) {
            interfaceC1733950v78.onPause();
        }
        EventCenter.unregisterJsEventSubscriber("half_input_overlay_state", this.V4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jp4);
        this.P4 = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, new View.OnLongClickListener() { // from class: X.051d
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13270051d.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13270051d viewOnLongClickListenerC13270051d, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13270051d.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.dy.IMDynamicCardViewHolder$initView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_dynamic_IMDynamicCardViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C1733940v77 c1733940v77 = viewOnLongClickListenerC13270051d.a;
                    Intrinsics.checkNotNull(view);
                    c1733940v77.handleContentLongClick(view);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0vQv] */
    public C1733940v77(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = 230;
        this.N4 = 10;
        this.O4 = 11;
        this.R4 = -1;
        this.S4 = -1;
        this.V4 = new JsEventSubscriber() { // from class: X.0vQv
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                boolean zAsBoolean;
                XDynamic xDynamic;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "half_input_overlay_state")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (xDynamic = params.get("is_open")) != null) {
                        zAsBoolean = xDynamic.asBoolean();
                    } else {
                        zAsBoolean = false;
                    }
                    EventBusWrapper.post(new C960640azr(zAsBoolean));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIV
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void o4(int i, int i2) {
        View view;
        InterfaceC1733950v78 interfaceC1733950v78 = this.Q4;
        if (interfaceC1733950v78 != null && (view = interfaceC1733950v78.getView()) != null) {
            view.getLayoutParams().width = (int) UIUtils.dip2Px(view.getContext(), i);
            view.getLayoutParams().height = (int) UIUtils.dip2Px(view.getContext(), i2);
            view.requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r7, int r8, java.util.List r9) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1733940v77.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
