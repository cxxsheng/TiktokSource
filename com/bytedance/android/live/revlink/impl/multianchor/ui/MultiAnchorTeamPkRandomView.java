package com.bytedance.android.live.revlink.impl.multianchor.ui;

import X.AbstractC20964916uC;
import X.C0XNL;
import X.C1295704vQ;
import X.C173R;
import X.C176G;
import X.C20881916go;
import X.C20901916k2;
import X.C210030170v;
import X.C210031170w;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import Y.AObjectS134S0000000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkRandomView extends ConstraintLayout {
    public static final /* synthetic */ int c = 0;
    public Map<Integer, View> a;
    public final View b;

    private final C20881916go getMatchContext() {
        return C20901916k2.LJJIJIIJI();
    }

    private final InterfaceC20964616u9 getMatchService() {
        return C20901916k2.LJJIJIL();
    }

    private final AbstractC20964916uC getMatchStatus() {
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtCl1 = matchContext.cl1()) != null) {
            return interfaceC1162204ZtCl1.getValue();
        }
        return null;
    }

    private final InterfaceC20984416xL getSelfAutoMatchInfo() {
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162704ZyFl1 = matchContext.fl1()) != null) {
            return interfaceC1162704ZyFl1.getValue();
        }
        return null;
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.ui.MultiAnchorTeamPkRandomView", "com_bytedance_android_live_revlink_impl_multianchor_ui_MultiAnchorTeamPkRandomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiAnchorTeamPkRandomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiAnchorTeamPkRandomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3cee, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
    }

    public static Unit E1(MultiAnchorTeamPkRandomView multiAnchorTeamPkRandomView, C173R c173r, View it) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC20964916uC matchStatus = multiAnchorTeamPkRandomView.getMatchStatus();
        if (matchStatus != null && matchStatus.LIZ) {
            return Unit.INSTANCE;
        }
        C210030170v.d.getClass();
        if (!C210031170w.LIZIZ()) {
            C176G c176g = RandomPKCheckFragment.Companion;
            RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.MultiPKUserListFragment;
            Boolean bool = Boolean.FALSE;
            c176g.getClass();
            RandomPKCheckFragment randomPKCheckFragmentLIZ = C176G.LIZ(randomMatchCheckSource, null, bool, "");
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(multiAnchorTeamPkRandomView.b.getContext());
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                randomPKCheckFragmentLIZ.show(supportFragmentManager, "random_pk_check_fragment");
            }
            return Unit.INSTANCE;
        }
        InterfaceC20964616u9 matchService = multiAnchorTeamPkRandomView.getMatchService();
        if (matchService != null) {
            InterfaceC20984416xL selfAutoMatchInfo = multiAnchorTeamPkRandomView.getSelfAutoMatchInfo();
            if (selfAutoMatchInfo == null) {
                selfAutoMatchInfo = c173r.LIZ;
            }
            matchService.sg(selfAutoMatchInfo, 6, false, 0, "", new AObjectS134S0000000_43(167));
        }
        return Unit.INSTANCE;
    }
}
