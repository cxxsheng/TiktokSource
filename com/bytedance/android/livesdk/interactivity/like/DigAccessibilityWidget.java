package com.bytedance.android.livesdk.interactivity.like;

import X.C06O0;
import X.C1627510sLS;
import X.C183P;
import X.C1905007Rl;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1584170rDY;
import X.InterfaceC1709206fv;
import X.InterfaceC2291911Egc;
import Y.AActionS570S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DigAccessibilityWidget extends RoomRecyclableWidget implements InterfaceC2291911Egc {
    public View a;
    public int b;
    public MotionEvent c;
    public boolean d;
    public final PublishSubject<Integer> e;
    public Disposable f;
    public Disposable g;
    public Disposable h;
    public final long i;
    public final Long j;
    public final ACListenerS41S0100000_3 k;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e28;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Jg() {
        this.e.onNext(Integer.valueOf(this.b));
        this.b = 0;
    }

    public DigAccessibilityWidget() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        this.i = 1L;
        this.j = new SSettingKey<Long>() { // from class: X.04V6
        }.getValue();
        this.k = new ACListenerS41S0100000_3(this, 198);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LiveAccessibilityHelper.LJIIL(this.context, this);
        MotionEvent motionEvent = this.c;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.g = null;
        Disposable disposable3 = this.h;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.h = null;
        this.a = null;
        Jg();
    }

    public final boolean Ig() {
        Room room;
        RoomAuthStatus roomAuthStatus;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableDigg) {
            return true;
        }
        if ((InterfaceC1584170rDY.LJI.LIZ().booleanValue() || LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ().booleanValue()) && !isScreenPortrait() && !DataCenterExtensionsKt.isAnchor(this.dataCenter, false)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        View view;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C06O0.d.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("CommentContext");
        Disposable disposableSubscribe = null;
        if (!(c1627510sLSLJFF instanceof C06O0)) {
            c1627510sLSLJFF = null;
        }
        C06O0 c06o0 = (C06O0) c1627510sLSLJFF;
        if (c06o0 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c06o0.c.LIZ(c06o0, C06O0.e[1])) != null && (view = (View) interfaceC1162304Zu.getValue()) != null) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.k);
        } else {
            view = null;
        }
        this.a = view;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLJI = roomContext.LJI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJI.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 792), 520));
        }
        this.h = disposableSubscribe;
        UIUtils.setViewVisibility(findViewById(R.id.f54), 8);
        onTouchExplorationStateChanged(LiveAccessibilityHelper.LJIIIZ(this.context));
        this.c = MotionEvent.obtain(0L, 0L, 0, ScreenUtils.getScreenWidth() / 2, ScreenUtils.getScreenHeight() / 2, 0);
        LiveAccessibilityHelper.LJ(this.context, this);
        Completable completableComplete = C1905007Rl.LIZIZ;
        if (completableComplete == null) {
            completableComplete = Completable.complete();
            Intrinsics.checkNotNullExpressionValue(completableComplete, "complete(...)");
        }
        ((InterfaceC1709206fv) completableComplete.as(autoDispose())).LIZ(new AActionS570S0100000_2(this, 2));
        onTouchExplorationStateChanged(this.d);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    @Override // X.InterfaceC2291911Egc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTouchExplorationStateChanged(boolean r7) {
        /*
            r6 = this;
            r3 = 0
            r4 = 1
            r2 = 0
            if (r7 == 0) goto Lb0
            boolean r0 = r6.Ig()
            if (r0 != 0) goto Lb0
            android.view.View r1 = r6.a
            if (r1 == 0) goto L36
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r6.getRoomContext()
            if (r0 == 0) goto La1
            X.04Zt r0 = r0.LJI()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r4) goto La1
            r1.setImportantForAccessibility(r2)
            r1.setFocusable(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r3)
            r1.setClickable(r2)
            r1.clearFocus()
        L36:
            io.reactivex.subjects.PublishSubject<java.lang.Integer> r1 = r6.e
            X.0a2W r0 = new X.0a2W
            r0.<init>()
            java.lang.Object r3 = r1.as(r0)
            X.0sS2 r3 = (X.C1631590sS2) r3
            long r1 = r6.i
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r2 = r3.LIZ(r1, r0)
            com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget$onTouchExplorationStateChanged$2 r1 = new com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget$onTouchExplorationStateChanged$2
            r1.<init>()
            com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget$onTouchExplorationStateChanged$2 r1 = (com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget.AnonymousClass2) r1
            X.06fu r0 = new X.06fu
            r0.<init>(r1)
            io.reactivex.Observable r1 = r2.filter(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS886S0100000_2 r2 = new kotlin.jvm.internal.ALambdaS886S0100000_2
            r0 = 134(0x86, float:1.88E-43)
            r2.<init>(r6, r0)
            Y.AFunctionS439S0100000_3 r1 = new Y.AFunctionS439S0100000_3
            r0 = 31
            r1.<init>(r2, r0)
            io.reactivex.Observable r5 = r3.onErrorReturn(r1)
            kotlin.jvm.internal.ALambdaS887S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 793(0x319, float:1.111E-42)
            r1.<init>(r6, r0)
            Y.AConsumerS91S0100000_3 r3 = new Y.AConsumerS91S0100000_3
            r0 = 520(0x208, float:7.29E-43)
            r3.<init>(r1, r0)
            r0 = 493(0x1ed, float:6.91E-43)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r2 = kotlin.jvm.internal.AFLambdaS355S0000000_3.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS355S0000000_3 r2 = (kotlin.jvm.internal.AFLambdaS355S0000000_3) r2
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 520(0x208, float:7.29E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r5.subscribe(r3, r1)
            r6.g = r0
        L98:
            boolean r0 = r6.Ig()
            if (r0 != 0) goto Lcf
        L9e:
            r6.d = r4
            return
        La1:
            r1.setImportantForAccessibility(r4)
            r1.setFocusable(r4)
            Y.ACListenerS41S0100000_3 r0 = r6.k
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
            r1.setClickable(r4)
            goto L36
        Lb0:
            android.view.View r0 = r6.a
            if (r0 == 0) goto Lc3
            r0.setImportantForAccessibility(r2)
            r0.setFocusable(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r3)
            r0.clearFocus()
            r0.setClickable(r2)
        Lc3:
            io.reactivex.disposables.Disposable r0 = r6.g
            if (r0 == 0) goto Lca
            r0.dispose()
        Lca:
            r6.g = r3
            if (r7 == 0) goto Lcf
            goto L98
        Lcf:
            r4 = 0
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget.onTouchExplorationStateChanged(boolean):void");
    }
}
