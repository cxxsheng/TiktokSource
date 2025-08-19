package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C0Q6W;
import X.C2035507rS;
import X.C293050BTw;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;

/* loaded from: classes52.dex */
public final class FirstDiscountAnim {
    public HSImageView LIZ;
    public Disposable LIZIZ;
    public boolean LIZLLL;
    public final String LJIIIIZZ;
    public boolean LIZJ = true;
    public String LJ = "";
    public String LJFF = "";
    public final CompositeDisposable LJI = new CompositeDisposable();
    public final long LJII = ((Number) C0Q6W.f3.getValue(null, C0Q6W.LIZ[444])).longValue();

    public final void LIZ() {
        this.LIZJ = false;
        HSImageView hSImageView = this.LIZ;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZ = null;
        if (!this.LJI.isDisposed()) {
            this.LJI.dispose();
        }
    }

    public FirstDiscountAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_toolbar_first_discount_anim.webp");
        this.LJIIIIZZ = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r8 = this;
            java.lang.String r0 = r8.LJIIIIZZ
            android.net.Uri r0 = android.net.Uri.parse(r0)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            r1.setUri(r0)
            r6 = 1
            r1.setAutoPlayAnimations(r6)
            X.0C6H r0 = new X.0C6H
            r0.<init>()
            r1.setControllerListener(r0)
            com.facebook.drawee.controller.AbstractDraweeController r4 = r1.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            java.lang.String r7 = r8.LJ
            java.lang.String r2 = r8.LJFF
            X.0BZ6 r0 = X.C297730Bey.h
            r0.getClass()
            X.0Bey r0 = X.C0BZ6.LIZ()
            r1 = 0
            if (r0 == 0) goto Lb9
            X.04Zt r0 = r0.Zk1()
            if (r0 == 0) goto Lb9
            java.lang.Object r3 = r0.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
        L3e:
            java.lang.String r0 = "anchorId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "roomId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.lang.String r0 = "anchor_id"
            r5.put(r0, r7)
            java.lang.String r0 = "room_id"
            r5.put(r0, r2)
            int r0 = X.C309430Bxq.LJ()
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLJLLL(r0, r5)
            int r0 = com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJIILL()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJLIIL(r0, r1, r5)
            java.lang.String r1 = "play_mode"
            java.lang.String r0 = "rechargeable_normal"
            r5.put(r1, r0)
            r2 = 2
            if (r3 == 0) goto Lb6
            int r0 = r3.intValue()
            if (r0 != r6) goto La3
            java.lang.String r1 = "vip"
        L7b:
            java.lang.String r0 = "discount_type"
            r5.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1 = 0
            r2[r1] = r0
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            r2[r6] = r0
            java.lang.String r0 = "livesdk_audience_rechargeable_discount_popup"
            r3.sendLog(r0, r5, r2)
            com.bytedance.android.live.core.widget.HSImageView r0 = r8.LIZ
            if (r0 == 0) goto L9b
            r0.setVisibility(r1)
        L9b:
            com.bytedance.android.live.core.widget.HSImageView r0 = r8.LIZ
            if (r0 == 0) goto La2
            r0.setController(r4)
        La2:
            return
        La3:
            int r0 = r3.intValue()
            if (r0 != r2) goto Lac
            java.lang.String r1 = "activity"
            goto L7b
        Lac:
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto Lb6
            java.lang.String r1 = "strategy"
            goto L7b
        Lb6:
            java.lang.String r1 = ""
            goto L7b
        Lb9:
            r3 = r1
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.FirstDiscountAnim.LIZJ():void");
    }

    public final void LIZIZ(HSImageView hSImageView, boolean z, String str, String str2) {
        if (str == null) {
            str = "";
        }
        this.LJ = str;
        if (str2 == null) {
            str2 = "";
        }
        this.LJFF = str2;
        this.LIZLLL = z;
        this.LIZ = hSImageView;
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C2035507rS.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 91), 42));
        if (disposableSubscribe != null) {
            this.LJI.add(disposableSubscribe);
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C293050BTw.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 92), 42));
        if (disposableSubscribe2 != null) {
            this.LJI.add(disposableSubscribe2);
        }
    }
}
