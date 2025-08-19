package com.bytedance.android.livesdk.interactivity.zdanmaku;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.live.artist.render.RenderRequest;
import com.bytedance.live.zdanmaku.render.canvas.RenderEngineView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DanmakuRenderEngineView extends RenderEngineView {
    public RenderRequest h;
    public final boolean i;
    public final boolean j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f6667m;

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final boolean LJII() {
        return this.j;
    }

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.i) {
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            r8 = 1
            if (r10 == 0) goto L32
            int r0 = r10.getAction()
            if (r0 != 0) goto L32
            r0 = 1
        La:
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "c.b.a.li.int.zd.dan17"
            if (r0 == 0) goto L44
            float r7 = r10.getX()
            float r6 = r10.getY()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.bytedance.live.artist.render.RenderRequest r1 = r9.h
            if (r1 == 0) goto L2b
            com.bytedance.android.livesdk.interactivity.zdanmaku.DanmakuRenderEngineView$findClickableItem$1 r0 = new com.bytedance.android.livesdk.interactivity.zdanmaku.DanmakuRenderEngineView$findClickableItem$1
            r0.<init>()
            r1.LIZ(r0)
        L2b:
            T r0 = r2.element
            X.0rge r0 = (X.InterfaceC1602210rge) r0
            if (r0 == 0) goto L44
            goto L34
        L32:
            r0 = 0
            goto La
        L34:
            r0.onClick(r9)     // Catch: java.lang.Exception -> L38
            goto L48
        L38:
            r1 = move-exception
            java.lang.String r0 = "per1itcl"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
            java.lang.String r0 = "DanmakuRenderEngineView"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            goto L48
        L44:
            boolean r8 = super.onTouchEvent(r10)
        L48:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            if (r0 == 0) goto L6b
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L64
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L6a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L64
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L6a
            defpackage.v2.LIZJ(r2, r10, r9)     // Catch: java.lang.Exception -> L64
            return r2
        L64:
            r1 = move-exception
            java.lang.String r0 = "com_bytedance_android_livesdk_interactivity_zdanmaku_DanmakuRenderEngineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
        L6a:
            return r2
        L6b:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.zdanmaku.DanmakuRenderEngineView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuRenderEngineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean value = new SettingKey<Boolean>() { // from class: X.081P
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.i = value.booleanValue();
        Boolean value2 = new SettingKey<Boolean>() { // from class: X.081R
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.j = value2.booleanValue();
    }

    @Override // com.bytedance.live.zdanmaku.render.canvas.RenderEngineView
    public final void LJFF(Canvas canvas, RenderRequest request) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f6667m++;
        if (this.k > 0) {
            long jCurrentTimeMillis = this.l + (System.currentTimeMillis() - this.k);
            this.l = jCurrentTimeMillis;
            if (jCurrentTimeMillis >= 1000) {
                this.l = 0L;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("一秒刷新 ");
                sb.append(this.f6667m);
                sb.append(" 帧");
                String message = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message, "message");
                this.f6667m = 0;
            }
        }
        this.k = System.currentTimeMillis();
        request.LIZ(new ALambdaS505S0200000_32(canvas, this, 249));
        this.h = request;
    }
}
