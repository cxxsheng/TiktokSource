package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2210251BVs extends MainTab implements InterfaceC2209031BRa, InterfaceC2210271BVu, C1BW4, C1BUU, C1BUV, C1BWW, C1BW5 {
    public final InterfaceC2210261BVt h;
    public InterfaceC2307941FFl i;

    public Integer getTabStyle() {
        return null;
    }

    public final InterfaceC2307941FFl getOperator() {
        return this.i;
    }

    @Override // X.C1BW5
    public final void LIZ() {
        this.h.LIZ();
    }

    @Override // X.InterfaceC2210271BVu
    public final boolean LJFF() {
        return this.h.LJFF();
    }

    @Override // X.C1BW5
    public final C2307701FEn LJIIIZ() {
        return this.h.LJIIIZ();
    }

    @Override // X.InterfaceC2210271BVu
    public final boolean LJIIJJI() {
        return this.h.LJIIJJI();
    }

    @Override // X.C1BW5
    public final boolean LJIILIIL() {
        return this.h.LJIILIIL();
    }

    @Override // X.C1BW4
    public final boolean LJIJI() {
        return this.h.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIII() {
        this.h.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIIJ() {
        this.h.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIIJZLJL() {
        this.h.LJJIIJZLJL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIIZ() {
        this.h.LJJIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIJIL() {
        this.h.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJJIJLIJ() {
        this.h.LJJIJLIJ();
    }

    @Override // X.C1BW4
    public int getBadgeCount() {
        return this.h.getBadgeCount();
    }

    @Override // X.C1BW4
    public int getBadgeStyle() {
        return this.h.getBadgeStyle();
    }

    @Override // X.C1BW4
    public String getBadgeText() {
        return this.h.getBadgeText();
    }

    public final RelativeLayout getContentLayout() {
        return this.h.getContentLayout();
    }

    @Override // X.InterfaceC2209031BRa
    public String getCurrentTabId() {
        return this.h.getCurrentTabId();
    }

    @Override // X.InterfaceC2210271BVu
    public SimpleUser getCurrentUser() {
        return this.h.getCurrentUser();
    }

    public final int getNowImageRes() {
        return this.h.getNowImageRes();
    }

    public View getRefreshTab() {
        return this.h.getRefreshTab();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public TextView getTabCountDot() {
        return this.h.getTabCountDot();
    }

    public final String getTabDesc() {
        return this.h.getTabDesc();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public View getTabDot() {
        return this.h.getTabDot();
    }

    @Override // X.InterfaceC2210561BWx
    public ImageView getTabDotImage() {
        return this.h.getTabDotImage();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public TextView getTabTitle() {
        return this.h.getTabTitle();
    }

    public final View getView() {
        return this.h.getView();
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab, android.view.View
    public final boolean isSelected() {
        InterfaceC2307941FFl interfaceC2307941FFl = this.i;
        if (interfaceC2307941FFl != null && interfaceC2307941FFl.LIZJ()) {
            return true;
        }
        return this.c;
    }

    public final void setOperator(InterfaceC2307941FFl interfaceC2307941FFl) {
        this.i = interfaceC2307941FFl;
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJI(boolean z) {
        this.h.LJI(z);
    }

    @Override // X.C1BW4
    public final void LJIILL(int i) {
        this.h.LJIILL(i);
    }

    @Override // X.C1BWW
    public final void LJIJJ(Animation animation) {
        this.h.LJIJJ(animation);
    }

    @Override // X.C1BWW
    public final void LJJII(Animation animation) {
        this.h.LJJII(animation);
    }

    public final void setNowImageRes(int i) {
        this.h.setNowImageRes(i);
    }

    public final void setTabDesc(String str) {
        this.h.setTabDesc(str);
    }

    public final void setTabMaxAlpha(float f) {
        this.h.setTabMaxAlpha(f);
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public void setTabText(String str) {
        this.h.setTabText(str);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.h.onConfigurationChanged(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.BottomTab", "com_ss_android_ugc_aweme_homepage_tab_ui_bottom_BottomTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1BW4
    public final void LJII(String str, C1758680vl1 c1758680vl1) {
        this.h.LJII(str, c1758680vl1);
    }

    @Override // X.C1BW4
    public final void LJIIL(int i, C1758680vl1 c1758680vl1) {
        this.h.LJIIL(i, c1758680vl1);
    }

    @Override // X.C1BW5
    public final void LJIILJJIL(boolean z, boolean z2) {
        this.h.LJIILJJIL(z, z2);
    }

    @Override // X.C1BWW
    public final void LJIL(C1FJ0 c1fj0, int i) {
        this.h.LJIL(c1fj0, i);
    }

    @Override // X.C1BUU
    public final void LJJIIZI(boolean z, boolean z2) {
        this.h.LJJIIZI(z, z2);
    }

    @Override // X.C1BWW
    public final void LJJIJ(int i, int i2) {
        this.h.LJJIJ(i, i2);
    }

    @Override // X.InterfaceC2209031BRa
    public void LJJIJIIJI(C1BNM c1bnm, String str) {
        this.h.LJJIJIIJI(c1bnm, str);
    }

    @Override // X.C1BW5
    public final void LIZLLL(C2307681FEl params, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.h.LIZLLL(params, callBack);
    }

    @Override // X.C1BUV
    public void LJJIJL(String selectedTab, boolean z) {
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        this.h.LJJIJL(selectedTab, z);
    }

    @Override // X.C1BUU
    public final void LJ(int i, boolean z, boolean z2) {
        this.h.LJ(i, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.homepage.ui.view.MainTab
    public final void LJIJ(String str, boolean z, boolean z2) {
        this.h.LJIJ(str, z, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2210251BVs(Context context, String tabType, boolean z) {
        super(context, tabType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.h = C1BUX.LIZIZ.LJFF(this, tabType, z);
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJJI(SimpleUser simpleUser, C1761040vop c1761040vop, InterfaceC2308021FFt interfaceC2308021FFt, boolean z, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.h.LJJI(simpleUser, c1761040vop, interfaceC2308021FFt, z, callBack);
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJJIFFI(UrlModel urlModel, C1761040vop c1761040vop, InterfaceC2308021FFt interfaceC2308021FFt, boolean z, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.h.LJJIFFI(urlModel, c1761040vop, interfaceC2308021FFt, z, callBack);
    }
}
