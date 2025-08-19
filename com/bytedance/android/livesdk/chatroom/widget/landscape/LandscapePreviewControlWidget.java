package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C063Y;
import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.os.Handler;
import android.util.SparseArray;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapePreviewControlWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapePreviewControlWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public final View a;
    public final Lazy b;
    public boolean c;
    public boolean d;
    public final Set<Integer> e;
    public final SparseArray<View> f;
    public Room g;
    public final C063Y h;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.b.getValue(), null);
    }

    public final void Ig() {
        if (!this.d) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("need_hide_landscape_in_live_widget", Boolean.TRUE);
        }
        Jg(true);
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_is_hiding_landscape_buttons_in_preview", Boolean.TRUE);
        }
        this.c = true;
    }

    public final void onEvent(WannaSendGiftEvent wannaSendGiftEvent) {
        if (wannaSendGiftEvent == null) {
            return;
        }
        Ig();
    }

    public final void onEvent(UserProfileEvent userProfileEvent) {
        if (userProfileEvent == null) {
            return;
        }
        Ig();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && (key = kVData.getKey()) != null && key.length() != 0 && kVData != null && (key2 = kVData.getKey()) != null && key2.hashCode() == -2059899161 && key2.equals("cmd_show_landscape_rank_info_dialog")) {
            Ig();
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.063Y] */
    public LandscapePreviewControlWidget(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Handler>() { // from class: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapePreviewControlWidget$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LandscapePreviewControlWidget$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.d = true;
        this.e = SetsKt__SetsKt.mutableSetOf(Integer.valueOf(R.id.n87), Integer.valueOf(R.id._0sd_res_0x7f0aae5c), Integer.valueOf(R.id.n8r), Integer.valueOf(R.id._1ew_res_0x7f0ab284), Integer.valueOf(R.id._1ez_res_0x7f0ab287), Integer.valueOf(R.id.k0o));
        this.f = new SparseArray<>();
        this.h = new Runnable() { // from class: X.063Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LandscapePreviewControlWidget landscapePreviewControlWidget = this.a;
                if (landscapePreviewControlWidget.d) {
                    landscapePreviewControlWidget.Ig();
                }
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DataCenter dataCenter = this.dataCenter;
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        this.g = room;
        Iterator<T> it = this.e.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            this.f.put(iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, iIntValue));
        }
        registerRxBus(UserProfileEvent.class, new AConsumerS91S0100000_3(this, 467));
        registerRxBus(WannaSendGiftEvent.class, new AConsumerS91S0100000_3(this, 468));
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_show_landscape_rank_info_dialog", this);
        }
        ((Handler) this.b.getValue()).postDelayed(this.h, 5000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:17:0x0037, B:19:0x003f, B:21:0x0047), top: B:38:0x0037 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jg(boolean r9) {
        /*
            r8 = this;
            boolean r0 = r8.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r8.g
            if (r0 == 0) goto L80
            boolean r1 = r0.isMediaRoom()
            r0 = 1
            if (r1 != r0) goto L80
            r0 = 100
            int r5 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
        L18:
            boolean r0 = r8.c
            if (r0 == r9) goto L87
            java.util.Set<java.lang.Integer> r0 = r8.e
            java.util.Iterator r7 = r0.iterator()
        L22:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r7.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            android.util.SparseArray<android.view.View> r1 = r8.f
            r6 = 0
            if (r1 == 0) goto L3f
            java.lang.Object r0 = r1.get(r2)     // Catch: java.lang.Throwable -> L4b
            android.view.View r0 = (android.view.View) r0     // Catch: java.lang.Throwable -> L4b
            if (r0 != 0) goto L5f
        L3f:
            android.view.View r0 = r8.a     // Catch: java.lang.Throwable -> L4b
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r2)     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L5f
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L4b
            goto L5f
        L4b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.w.lan.lan29"
            java.lang.String r2 = "gvbid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto L60
        L5f:
            r6 = r0
        L60:
            if (r9 == 0) goto L7e
            int r3 = -r5
        L63:
            if (r6 == 0) goto L22
            android.view.ViewPropertyAnimator r2 = r6.animate()
            if (r2 == 0) goto L22
            r0 = 200(0xc8, double:9.9E-322)
            android.view.ViewPropertyAnimator r1 = r2.setDuration(r0)
            if (r1 == 0) goto L22
            float r0 = (float) r3
            android.view.ViewPropertyAnimator r0 = r1.translationY(r0)
            if (r0 == 0) goto L22
            r0.start()
            goto L22
        L7e:
            r3 = 0
            goto L63
        L80:
            r0 = 92
            int r5 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            goto L18
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapePreviewControlWidget.Jg(boolean):void");
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
