package com.bytedance.android.live.room.navi.userinfo_p.flipper;

import X.C0XNL;
import X.C1613840rzP;
import X.C1613880rzT;
import X.InterfaceC1612980ry1;
import X.InterfaceC1613460ryn;
import X.InterfaceC1613910rzW;
import X.InterfaceC1613920rzX;
import X.InterfaceC1614040rzj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.GlobalNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserInfoFlipperLayout extends BaseTabFlipper {

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1614040rzj f6166m;

    public final InterfaceC1614040rzj getTabFlipSynchronizer() {
        return this.f6166m;
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper
    public final void LIZLLL() {
        View view;
        int itemSize;
        C1613880rzT c1613880rzTLIZ;
        Object obj;
        InterfaceC1613920rzX interfaceC1613920rzX;
        WeakReference<View> displayView = getDisplayView();
        if (displayView != null) {
            view = displayView.get();
        } else {
            view = null;
        }
        InterfaceC1613460ryn<? extends Object, ? extends InterfaceC1613920rzX> adapter = getAdapter();
        if (adapter == null) {
            adapter = null;
            itemSize = 0;
        } else {
            itemSize = adapter.getItemSize();
        }
        setExpectAdapterCount(itemSize);
        if (view == null || (c1613880rzTLIZ = C1613840rzP.LIZ(view)) == null || (obj = c1613880rzTLIZ.LIZIZ) == 0 || (interfaceC1613920rzX = c1613880rzTLIZ.LIZ) == null) {
            return;
        }
        if (adapter == null || adapter.s(obj) < 0) {
            LIZJ();
            if (itemSize <= 0) {
                setDisplayView(null);
                setCurShowPos(-1);
                LIZIZ();
                LJII();
                return;
            }
            LJIIJJI(interfaceC1613920rzX);
        }
    }

    public final void setTabFlipSynchronizer(InterfaceC1614040rzj interfaceC1614040rzj) {
        this.f6166m = interfaceC1614040rzj;
    }

    public final void LJIIJJI(InterfaceC1613920rzX interfaceC1613920rzX) {
        InterfaceC1614040rzj interfaceC1614040rzj;
        if (interfaceC1613920rzX.LIZLLL(C1613840rzP.LIZJ(interfaceC1613920rzX)) && (interfaceC1614040rzj = this.f6166m) != null && interfaceC1614040rzj.LIZIZ(this)) {
            ALogger.i("UserInfoFlipperLayout", "execute：do sync");
            InterfaceC1614040rzj interfaceC1614040rzj2 = this.f6166m;
            if (interfaceC1614040rzj2 != null) {
                interfaceC1614040rzj2.LIZ(this);
                return;
            }
            return;
        }
        ALogger.i("UserInfoFlipperLayout", "execute：to show next");
        LJIIIIZZ();
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.fli.UserInfoFlipperLayout", "com_bytedance_android_live_room_navi_userinfo_p_flipper_UserInfoFlipperLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoFlipperLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.core.BaseTabFlipper
    public final void LJ(final InterfaceC1613920rzX enterHolder, final View enterView) {
        final InterfaceC1613910rzW interfaceC1613910rzWLJFF;
        Intrinsics.checkNotNullParameter(enterHolder, "enterHolder");
        Intrinsics.checkNotNullParameter(enterView, "enterView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start executeNextTabJob,the flipper data is:");
        sb.append(C1613840rzP.LIZIZ(enterView));
        ALogger.i("UserInfoFlipperLayout", StringBuilderCache.release(sb));
        LIZJ();
        if (getFlipping()) {
            C1613840rzP.LIZJ(enterHolder);
            if (enterHolder.LJ()) {
                interfaceC1613910rzWLJFF = GlobalNextTabExecutor.b;
            } else {
                interfaceC1613910rzWLJFF = enterHolder.LJFF();
            }
            InterfaceC1612980ry1 interfaceC1612980ry1 = new InterfaceC1612980ry1() { // from class: X.0rzQ
                @Override // X.InterfaceC1612980ry1
                public final void LIZ() {
                    View view;
                    interfaceC1613910rzWLJFF.LIZLLL();
                    InterfaceC1613350ryc interfaceC1613350rycLIZIZ = C1613840rzP.LIZIZ(enterView);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on execute done.the fliperData is :");
                    sb2.append(interfaceC1613350rycLIZIZ);
                    ALogger.i("UserInfoFlipperLayout", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(this.getNextTabExecutor(), interfaceC1613910rzWLJFF)) {
                        WeakReference<View> displayView = this.getDisplayView();
                        if (displayView != null) {
                            view = displayView.get();
                        } else {
                            view = null;
                        }
                        if (Intrinsics.areEqual(view, enterView)) {
                            this.LJIIJJI(enterHolder);
                            return;
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("don't execute next because the executor has changed.");
                    sb3.append(interfaceC1613350rycLIZIZ);
                    ALogger.i("UserInfoFlipperLayout", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("curPos:");
                    sb4.append(this.getCurShowPos());
                    sb4.append("\tthe fipperData");
                    sb4.append(interfaceC1613350rycLIZIZ);
                    sb4.append("\tisAutoFlip:");
                    sb4.append(this.getFlipping());
                    sb4.append("\tisExecutingNext:");
                    sb4.append(this.LJI());
                    ALogger.i("UserInfoFlipperLayout", StringBuilderCache.release(sb4));
                }
            };
            interfaceC1613910rzWLJFF.LIZIZ(interfaceC1612980ry1);
            setExecutorCallback(interfaceC1612980ry1);
            setNextTabExecutor(interfaceC1613910rzWLJFF);
            setNextTabDisposable(interfaceC1613910rzWLJFF.execute());
        }
    }
}
