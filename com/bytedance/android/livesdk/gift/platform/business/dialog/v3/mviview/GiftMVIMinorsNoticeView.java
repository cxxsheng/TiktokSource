package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21117617dj;
import X.C1621630sBy;
import X.C1638160scd;
import X.C1646450sq0;
import X.C1649330sue;
import X.C17Q7;
import X.C21100817b1;
import X.C21101917bC;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMinorsNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftMVIMinorsNoticeView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftMinorsNoticeState, GiftAction> {
    public View LJIIL;
    public ImageView LJIILIIL;
    public TextView LJIILJJIL;
    public View LJIILL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d438a;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() throws Resources.NotFoundException {
        String string;
        CharSequence text;
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.dw2);
        this.LJIILIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.cy4);
        View view = this.LJIIL;
        Resources resources = this.LJII.getResources();
        final String string2 = null;
        if (resources != null) {
            string = resources.getString(R.string.__res_0x7f119f3d);
        } else {
            string = null;
        }
        LiveAccessibilityHelper.LIZIZ(view, string, true);
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.sda);
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.ey4);
        C21101917bC c21101917bCLJIILJJIL = C1646450sq0.LJIILJJIL();
        TextView textView = this.LJIILJJIL;
        if (textView != null) {
            textView.setText(c21101917bCLJIILJJIL.LJ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIZILJ(), new View.OnClickListener() { // from class: X.04ep
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1192804ep.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1192804ep viewOnClickListenerC1192804ep, View view2) {
                String simpleName;
                viewOnClickListenerC1192804ep.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1192804ep.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.GiftMVIMinorsNoticeView$onAttach$1", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_mviview_GiftMVIMinorsNoticeView$onAttach$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View view2 = this.LJIIL;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS19S0200000_6(this, c21101917bCLJIILJJIL, 40));
        }
        View viewLJIIZILJ = LJIIZILJ();
        TextView textView2 = this.LJIILJJIL;
        if (textView2 != null && (text = textView2.getText()) != null) {
            string2 = text.toString();
        }
        if (viewLJIIZILJ != null && string2 != null) {
            ViewCompat.setAccessibilityDelegate(viewLJIIZILJ, new AccessibilityDelegateCompat() { // from class: X.0rTt
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (string2.length() > 0) {
                        info.setContentDescription(string2);
                    }
                    info.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                    info.setClickable(false);
                }
            });
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(32);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        CharSequence text;
        GiftMinorsNoticeState state = (GiftMinorsNoticeState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> shouldShow = state.getShouldShow();
        Object objLIZ = c21111217ch.LIZJ.LIZ(shouldShow);
        Object objLIZJ = null;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(shouldShow);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            C1638160scd.LJFF(LJIIZILJ(), zBooleanValue);
            if (zBooleanValue) {
                TextView textView = this.LJIILJJIL;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                String strValueOf = String.valueOf(text);
                KProperty<Object>[] kPropertyArr = C1649330sue.LIZ;
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                C1649330sue.LJLILLLLZI.setValue(null, C1649330sue.LIZ[79], strValueOf);
            }
        }
        InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> needChangeLayout = state.getNeedChangeLayout();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(needChangeLayout);
        boolean z = false;
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(needChangeLayout);
            boolean zBooleanValue2 = ((Boolean) objLIZ2).booleanValue();
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(this.LJIIIIZZ);
            Intrinsics.checkNotNull(viewGroupLJIILLIIL, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewGroupLJIILLIIL;
            if (zBooleanValue2 && C17Q7.LIZIZ(this.LJII)) {
                View view = this.LJIILL;
                if (view != null) {
                    view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086028));
                }
                View view2 = this.LJIILL;
                if (view2 != null) {
                    LayoutParamExtensionsKt.LJIIL(view2, C1621630sBy.LIZJ(8.0f));
                }
                View view3 = this.LJIILL;
                if (view3 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(view3, C1621630sBy.LIZJ(8.0f));
                }
                View view4 = this.LJIILL;
                if (view4 != null) {
                    C21100817b1.LIZ(view4, C1621630sBy.LIZJ(31.0f));
                }
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.constrainHeight(this.LJIIIIZZ.getId(), C1621630sBy.LIZJ(31.0f));
                constraintSet.connect(this.LJIIIIZZ.getId(), 6, 0, 6);
                constraintSet.connect(this.LJIIIIZZ.getId(), 7, 0, 7);
                constraintSet.connect(this.LJIIIIZZ.getId(), 4, R.id._0x8_res_0x7f0aaf46, 3);
                constraintSet.applyTo(constraintLayout);
            } else {
                View view5 = this.LJIILL;
                if (view5 != null) {
                    view5.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f3e));
                }
                ConstraintSet constraintSet2 = new ConstraintSet();
                constraintSet2.constrainHeight(this.LJIIIIZZ.getId(), C1621630sBy.LIZJ(44.0f));
                constraintSet2.constrainWidth(this.LJIIIIZZ.getId(), 0);
                constraintSet2.connect(this.LJIIIIZZ.getId(), 4, R.id.space, 3);
                constraintSet2.connect(this.LJIIIIZZ.getId(), 6, 0, 6);
                constraintSet2.connect(this.LJIIIIZZ.getId(), 7, 0, 7);
                constraintSet2.applyTo(constraintLayout);
            }
        }
        InterfaceC21117017dd showAnchorEffectCloseNotice = state.getShowAnchorEffectCloseNotice();
        InterfaceC21117017dd anchorEffectCloseNotice = state.getAnchorEffectCloseNotice();
        InterfaceC21117017dd shouldShow2 = state.getShouldShow();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(showAnchorEffectCloseNotice);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showAnchorEffectCloseNotice);
        } else {
            objLIZ3 = null;
        }
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(anchorEffectCloseNotice);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(anchorEffectCloseNotice);
        } else {
            objLIZ4 = null;
        }
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(shouldShow2);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(shouldShow2);
            objLIZJ = objLIZ5;
        }
        if (objLIZ3 == null) {
            if (objLIZ4 != null || objLIZJ != null) {
                objLIZ3 = ((AbstractC21117617dj) showAnchorEffectCloseNotice).LIZJ();
            } else {
                return;
            }
        }
        if (objLIZ4 == null) {
            objLIZ4 = ((AbstractC21117617dj) anchorEffectCloseNotice).LIZJ();
        }
        if (objLIZJ == null) {
            objLIZJ = ((AbstractC21117617dj) shouldShow2).LIZJ();
        }
        boolean zBooleanValue3 = ((Boolean) objLIZJ).booleanValue();
        String str = (String) objLIZ4;
        boolean zBooleanValue4 = ((Boolean) objLIZ3).booleanValue();
        View viewLJIIZILJ = LJIIZILJ();
        if (zBooleanValue4 || zBooleanValue3) {
            z = true;
        }
        C1638160scd.LJFF(viewLJIIZILJ, z);
        View view6 = this.LJIIL;
        if (view6 != null) {
            C1638160scd.LJFF(view6, !zBooleanValue4);
        }
        ImageView imageView = this.LJIILIIL;
        if (imageView != null) {
            C1638160scd.LJFF(imageView, !zBooleanValue4);
        }
        if (zBooleanValue4) {
            TextView textView2 = this.LJIILJJIL;
            if (textView2 != null) {
                textView2.setText(str);
                return;
            }
            return;
        }
        TextView textView3 = this.LJIILJJIL;
        if (textView3 == null) {
            return;
        }
        textView3.setText(C1646450sq0.LJIILJJIL().LJ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIMinorsNoticeView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }
}
