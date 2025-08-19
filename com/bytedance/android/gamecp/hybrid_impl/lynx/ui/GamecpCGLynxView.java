package com.bytedance.android.gamecp.hybrid_impl.lynx.ui;

import X.C1904840zYl;
import X.C2144808Lr;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.gamecp.common.utils.ViewDrawUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIView;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS2S2110000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class GamecpCGLynxView extends UIView {
    public final /* synthetic */ C1904840zYl $$delegate_0;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamecpCGLynxView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0 = new C1904840zYl();
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        C1904840zYl c1904840zYl = this.$$delegate_0;
        c1904840zYl.getClass();
        c1904840zYl.LIZ.remove(d);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.08Lr] */
    @Override // com.lynx.tasm.behavior.ui.view.UIView, com.lynx.tasm.behavior.ui.LynxUI
    public C2144808Lr createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidView(context) { // from class: X.08Lr
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.GamecpCGView", "com_bytedance_android_gamecp_hybrid_impl_lynx_ui_GamecpCGView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
    @LynxUIMethod
    public final void snapshot(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String string = params.getString("savePath", "");
        boolean z = params.getBoolean("saveToAlbum", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snapshot");
        sb.append(System.currentTimeMillis());
        String string2 = params.getString("fileName", StringBuilderCache.release(sb));
        View view = getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        Observable observableFlatMap = ViewDrawUtils.LIZ(view).flatMap(new AFunctionS452S0100000_19((Function1) new ALambdaS2S2110000_12(this, string, string2, z, 0), 0));
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        ?? element = observableFlatMap.subscribeOn(schedulerIo).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(callback, (Callback) objectRef, (Ref.ObjectRef<Disposable>) this, (GamecpCGLynxView) 0), 1), new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(callback, 24), 1));
        objectRef.element = element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        autoDispose(element);
    }
}
