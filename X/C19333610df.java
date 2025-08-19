package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19333610df extends ScrollView implements InterfaceC19333810dh {
    public InterfaceC19332310dS a;
    public C19333310dc b;
    public final boolean c;

    @Override // X.InterfaceC19333810dh
    public final void LLJL() {
    }

    @Override // X.InterfaceC19333810dh
    public final void w0() {
    }

    private final int getForcePlatformCount() {
        C19333310dc c19333310dc = this.b;
        if (c19333310dc != null && c19333310dc.LJ) {
            return 2;
        }
        return -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19333610df(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setFillViewport(true);
        View.inflate(context, R.layout.__res_0x7f0d10c6, this);
        this.c = C1025630cgg.LIZ();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (!ViewUtils.LJI(this) && i == 0) {
            TrackerAttributionWrapper.LIZLLL("familiar_empty_guide_show", "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarEmptyStatistics", "mobFamiliarEmptyGuidView", "()V", "0");
        }
        super.setVisibility(i);
    }

    @Override // android.widget.ScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.emp.FamiliarSearchEmptyAddFriendGuideView", "com_ss_android_ugc_aweme_feed_empty_FamiliarSearchEmptyAddFriendGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C19333310dc r8) {
        /*
            r7 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.b = r8
            r0 = 2131388269(0x7f0a676d, float:1.8397048E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            r4 = 0
            if (r5 == 0) goto L16
            r5.setVisibility(r4)
        L16:
            java.lang.String r1 = "friend_recommend_tab"
            java.lang.String r0 = "friends_list"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.Set r1 = kotlin.collections.SetsKt__SetsKt.setOf(r0)
            java.lang.String r0 = r8.LIZJ
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r8.LIZJ
        L2c:
            X.10dC r6 = new X.10dC
            r6.<init>(r0)
            int r0 = r7.getForcePlatformCount()
            if (r0 <= 0) goto L5c
            r6.LJ = r0
        L39:
            X.10fH r0 = X.C19343610fH.LIZIZ
            X.10dg r2 = r0.LIZ()
            android.content.Context r1 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.contact.ui.BigContactGuideView r2 = r2.LJFF(r1, r6)
            r7.a = r2
            if (r2 == 0) goto L5b
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            if (r5 == 0) goto L5b
            r5.addView(r2, r1)
        L5b:
            return
        L5c:
            boolean r0 = r7.c
            if (r0 == 0) goto Lb3
            android.content.Context r0 = r7.getContext()
            int r3 = com.ss.android.ugc.tools.utils.UIUtils.getScreenHeight(r0)
            int r0 = com.ss.android.ugc.aweme.utils.StatusBarUtil.getStatusBarHeight()
            int r3 = r3 - r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.relation.RelationDowngradeSettings.LIZ
            java.lang.Object r2 = r0.getValue()
            X.10de r2 = (X.C19333510de) r2
            if (r2 != 0) goto L79
            X.10de r2 = X.C19333510de.LJFF
        L79:
            int r0 = r2.LIZIZ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r2.LIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            double r0 = (double) r0
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            if (r3 >= r0) goto Lb3
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            double r0 = (double) r0
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            if (r3 < r0) goto Lb0
            r4 = 1
        Lb0:
            r6.LJ = r4
            goto L39
        Lb3:
            r4 = 2
            goto Lb0
        Lb5:
            java.lang.String r0 = "homepage_familiar"
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19333610df.LIZ(X.10dc):void");
    }
}
