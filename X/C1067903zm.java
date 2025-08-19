package X;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1067903zm extends AbstractC420980GVx {
    public final int a;
    public final MutableLiveData<Long> b;
    public final Function0<Unit> c;

    @Override // X.AbstractC420980GVx
    public final void LLJJIJIIJIL() {
    }

    public C1067903zm(int i, MutableLiveData<Long> recordUIRender, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(recordUIRender, "recordUIRender");
        this.a = i;
        this.b = recordUIRender;
        this.c = function0;
    }

    @Override // X.AbstractC420980GVx, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        final Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final MutableLiveData<Long> mutableLiveData = this.b;
        final Function0<Unit> function0 = this.c;
        FrameLayout frameLayout = new FrameLayout(context, mutableLiveData, function0) { // from class: X.03zl
            public final MutableLiveData<Long> a;
            public final Function0<Unit> b;
            public boolean c;

            @Override // android.view.ViewGroup, android.view.View
            public final void dispatchDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.dispatchDraw(canvas);
                if (!this.c) {
                    Function0<Unit> function02 = this.b;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    MutableLiveData<Long> mutableLiveData2 = this.a;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.postValue(Long.valueOf(System.currentTimeMillis()));
                    }
                    this.c = true;
                }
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.sub.rec.RecordUILogView", "com_ss_android_ugc_aweme_shortvideo_ui_camera_sub_record_RecordUILogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = mutableLiveData;
                this.b = function0;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setId(this.a);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.shortvideo.ui.camera.sub.record.RecordUIFrameScene.onCreateView()");
        return frameLayout;
    }
}
