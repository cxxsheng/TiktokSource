package com.bytedance.android.livesdk.dislike.sharefans.widget;

import X.C1545505uc;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final class ShareFansWidget extends LiveRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
    }

    /* renamed from: com.bytedance.android.livesdk.dislike.sharefans.widget.ShareFansWidget$onLoad$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C1545505uc, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ShareFansWidget.class, "onDislikeMenuEvent", "onDislikeMenuEvent(Lcom/bytedance/android/livesdk/dislike/event/DislikeMenuEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1545505uc c1545505uc) {
            invoke2(c1545505uc);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1545505uc c1545505uc) {
            ((ShareFansWidget) this.receiver).onDislikeMenuEvent(c1545505uc);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1545505uc.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new AnonymousClass1(this), LivePhotoEditExperiments.DEFAULT)), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[PHI: r8
      0x0051: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:28:0x004f, B:26:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDislikeMenuEvent(X.C1545505uc r12) {
        /*
            r11 = this;
            if (r12 == 0) goto Lbd
            int r1 = r12.LIZ
            r0 = 5
            if (r1 != r0) goto Lbd
            X.06py r3 = r12.LIZLLL
            if (r3 == 0) goto Lbd
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.LIZ
            if (r0 == 0) goto L1f
            java.lang.String r4 = r0.getOwnerUserIdString()
            if (r4 != 0) goto L21
        L1f:
            java.lang.String r4 = "0"
        L21:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.LIZ
            java.lang.String r9 = ""
            if (r0 == 0) goto L33
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L33
            java.lang.String r7 = r0.getSecUid()
            if (r7 != 0) goto L34
        L33:
            r7 = r9
        L34:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.LIZ
            if (r0 == 0) goto Lbe
            long r5 = r0.getRoomId()
        L3c:
            if (r2 == 0) goto L4e
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L4e
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r8 = r1.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L51
        L4e:
            r8 = r9
            if (r2 == 0) goto L62
        L51:
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L62
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L62
            r9 = r0
        L62:
            r3 = 1
            X.069b r2 = new X.069b
            r2.<init>(r3, r4, r5, r7, r8, r9)
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.livesdk.dislike.sharefans.api.ShareFansRoom> r0 = com.bytedance.android.livesdk.dislike.sharefans.api.ShareFansRoom.class
            java.lang.Object r3 = r1.getService(r0)
            com.bytedance.android.livesdk.dislike.sharefans.api.ShareFansRoom r3 = (com.bytedance.android.livesdk.dislike.sharefans.api.ShareFansRoom) r3
            if (r3 == 0) goto Lbd
            java.lang.String r4 = r2.LIZ
            java.lang.String r5 = r2.LIZIZ
            long r6 = r2.LIZJ
            java.lang.String r8 = r2.LIZLLL
            java.lang.String r9 = r2.LJ
            int r10 = r2.LJFF
            io.reactivex.Observable r1 = r3.shareFansRoom(r4, r5, r6, r8, r9, r10)
            if (r1 == 0) goto Lbd
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r4 = r1.compose(r0)
            if (r4 == 0) goto Lbd
            kotlin.jvm.internal.ALambdaS887S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 763(0x2fb, float:1.069E-42)
            r1.<init>(r12, r0)
            Y.AConsumerS91S0100000_3 r3 = new Y.AConsumerS91S0100000_3
            r0 = 500(0x1f4, float:7.0E-43)
            r3.<init>(r1, r0)
            r0 = 54
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r2 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r2
            Y.AConsumerS91S0100000_3 r1 = new Y.AConsumerS91S0100000_3
            r0 = 500(0x1f4, float:7.0E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r4.subscribe(r3, r1)
            if (r1 == 0) goto Lbd
            io.reactivex.disposables.CompositeDisposable r0 = r11.a
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
        Lbd:
            return
        Lbe:
            r5 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.sharefans.widget.ShareFansWidget.onDislikeMenuEvent(X.05uc):void");
    }
}
