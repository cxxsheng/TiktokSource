package com.bytedance.android.livesdk.chatroom.roommanage.manage;

import X.C0XNL;
import X.C1880107Hw;
import X.C1881207Ih;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879707Hs;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveRoomManageListView2 extends FrameLayout implements InterfaceC1879707Hs {
    public final Room a;
    public final InterfaceC1878707Hi b;
    public final View c;
    public final LiveRoomTabLayout d;
    public final ViewPager e;
    public final C1881207Ih f;

    @Override // X.InterfaceC1879707Hs
    public final void unbind() throws Resources.NotFoundException {
        this.e.setAdapter(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    @Override // X.InterfaceC1879707Hs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            androidx.viewpager.widget.ViewPager r1 = r4.e
            X.07Ih r0 = r4.f
            r1.setAdapter(r0)
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout r1 = r4.d
            androidx.viewpager.widget.ViewPager r0 = r4.e
            r1.setViewPager(r0)
            com.bytedance.android.livesdk.chatroom.roommanage.common.LiveRoomTabLayout r1 = r4.d
            X.07Ij r0 = new X.07Ij
            r0.<init>()
            r1.setOnTabClickListener(r0)
            X.07Ih r0 = r4.f
            boolean r0 = r0.g
            if (r0 != 0) goto L51
            X.06rv r0 = X.C1783506ru.d
            r0.getClass()
            boolean r0 = X.C1783606rv.LIZ()
            if (r0 == 0) goto L51
            android.view.View r0 = r4.c
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L2e:
            androidx.viewpager.widget.ViewPager r1 = r4.e
            X.07Ii r0 = new X.07Ii
            r0.<init>()
            r1.addOnPageChangeListener(r0)
            X.07Ih r2 = r4.f
            java.util.List<android.view.View> r1 = r2.d
            r0 = 0
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            android.view.View r1 = (android.view.View) r1
            r2.f = r1
            boolean r0 = r1 instanceof X.InterfaceC1879207Hn
            if (r0 == 0) goto L50
            X.07Hn r1 = (X.InterfaceC1879207Hn) r1
            if (r1 == 0) goto L50
            r1.onPageSelected()
        L50:
            return
        L51:
            android.view.View r0 = r4.c
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            android.view.View r3 = r4.c
            kotlin.jvm.internal.ALambdaS887S0100000_3 r2 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 419(0x1a3, float:5.87E-43)
            r2.<init>(r4, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            X.04s1 r0 = X.C05F3.LIZ(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r0)
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.roommanage.manage.LiveRoomManageListView2.bind():void");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.man7.LiveRoomManageListView2", "com_bytedance_android_livesdk_chatroom_roommanage_manage_LiveRoomManageListView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRoomManageListView2(Context context, Room room, C1880107Hw panelHandle) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelHandle, "panelHandle");
        this.a = room;
        this.b = panelHandle;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e72, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LiveRoomTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wgg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = new C1881207Ih(this);
    }
}
