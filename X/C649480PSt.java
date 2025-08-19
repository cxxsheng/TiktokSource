package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeProgressView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649480PSt extends LinearLayout {
    public final KtvContext a;
    public final KtvRoomViewModel b;
    public final LifecycleOwner c;
    public final InterfaceC649440PSp d;
    public final KtvOpusSingerInfoView e;
    public final KtvRoomChallengeProgressView f;
    public final CompositeDisposable g;
    public final boolean h;
    public final int i;
    public final int j;
    public final View k;
    public ArrayList<? extends View> l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1947m;
    public final View n;
    public final View o;
    public final View p;
    public final View q;
    public final ArrayList<View> r;
    public final ArrayList<View> s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<View> f1948t;
    public final ArrayList<View> u;
    public final ArrayList<KtvRoomChallengeProgressView> v;
    public final ArrayList<View> w;
    public final ArrayList<View> x;
    public final ArrayList<View> y;

    public final KtvContext getKtvContext() {
        return this.a;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.c;
    }

    public static boolean LIZJ() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        List<Integer> adminPrivileges;
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            return true;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && iMiddlewareUserCenterUser.isAdmin() && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null) {
            LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJII;
            if (adminPrivileges.contains(7)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZLLL(boolean z) {
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        if (z) {
            this.e.setSingingInfoVisibility(false);
        } else {
            this.e.setSingingInfoVisibility(true);
        }
        C0PV9.LIZ.getClass();
        LIZ(zFl1, z, true ^ C0PV9.LIZ());
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvControlArea", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvControlArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r9) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C649480PSt.LIZIZ(X.0ZfY):void");
    }

    public final void LIZ(boolean z, boolean z2, boolean z3) {
        ArrayList<? extends View> arrayList;
        if (z2) {
            if (this.h || (z3 && LIZJ())) {
                if (z) {
                    arrayList = this.x;
                } else {
                    arrayList = this.y;
                }
            } else if (z) {
                arrayList = this.w;
            } else {
                arrayList = this.v;
            }
        } else if (this.h || (z3 && LIZJ())) {
            if (z) {
                arrayList = this.r;
            } else {
                arrayList = this.s;
            }
        } else if (z) {
            arrayList = this.f1948t;
        } else {
            arrayList = this.u;
        }
        if (!Intrinsics.areEqual(this.l, arrayList)) {
            this.l = arrayList;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            addView(this.e);
            Iterator<? extends View> it = arrayList.iterator();
            while (it.hasNext()) {
                addView(it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0254  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0PSu] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.0PSu] */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.0PSu] */
    /* JADX WARN: Type inference failed for: r8v6, types: [X.0PSu] */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.0PSu] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C649480PSt(android.content.Context r19, com.bytedance.android.livesdk.ktvimpl.base.KtvContext r20, com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel r21, androidx.lifecycle.LifecycleOwner r22, com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper r23) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C649480PSt.<init>(android.content.Context, com.bytedance.android.livesdk.ktvimpl.base.KtvContext, com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel, androidx.lifecycle.LifecycleOwner, com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui.KtvRoomChallengeViewWrapper):void");
    }
}
