package com.bytedance.android.bst.impl.boundview;

import X.C11J2;
import X.C11J3;
import X.C1F2C;
import X.C1F2D;
import X.C1F2N;
import X.C2304671F2w;
import android.app.Activity;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BSTNodeCreatorManager$searchPipeline$1 implements C1F2N {
    public boolean LIZ;
    public C1F2D LIZIZ;
    public C11J3 LIZJ;
    public final /* synthetic */ BSTNodeCreatorManager LIZLLL;
    public final /* synthetic */ C1F2C LJ;
    public final /* synthetic */ Function1 LJFF;
    public final /* synthetic */ Function1 LJI;

    public final void LIZ() {
        C11J3 c11j3;
        Activity activity = ExtKt.getActivity(this.LJ.LJI);
        if (activity != null && (c11j3 = this.LIZJ) != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(c11j3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11J3] */
    public final void LIZIZ() {
        C1F2D c1f2d;
        if (this.LIZ) {
            ExtKt.LIZJ("BSTModelManager", AFLambdaS348S0000000_50.get$arr$(33));
            return;
        }
        View view = this.LJ.LJI;
        if (ViewCompat.isAttachedToWindow(view)) {
            View view2 = this.LJ.LJI;
            TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
            if (ViewCompat.isAttachedToWindow(view2)) {
                Pipeline pipelineLJFF = this.LIZLLL.LIZIZ.LJFF(this.LJ.LJI);
                if (pipelineLJFF != null) {
                    this.LJFF.invoke(pipelineLJFF);
                    LIZ();
                } else {
                    this.LIZLLL.LIZIZ.LIZ(new C2304671F2w() { // from class: X.1F2G
                        @Override // X.C2304671F2w
                        public final void LIZIZ(Pipeline pipeline) {
                            if (this.LIZ.LJ.LJI.getWindowToken() != null && Intrinsics.areEqual(this.LIZ.LJ.LJI.getWindowToken(), pipeline.LIZ)) {
                                this.LIZ.LIZLLL.LIZIZ.LJIIIZ(this);
                                this.LIZ.LJFF.invoke(pipeline);
                                this.LIZ.LIZ();
                            }
                        }
                    });
                }
            }
            c1f2d = null;
        } else {
            c1f2d = new C1F2D(view, this);
            view.addOnAttachStateChangeListener(c1f2d);
        }
        this.LIZIZ = c1f2d;
        final Activity activity = ExtKt.getActivity(this.LJ.LJI);
        if (activity == null) {
            LIZJ(100);
        } else if (!activity.isFinishing() && !activity.isDestroyed()) {
            this.LIZJ = new C11J2() { // from class: X.11J3
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) throws JSONException {
                    if (Intrinsics.areEqual(activity, activity2)) {
                        this.a.LIZJ(104);
                        this.a.LIZ();
                    }
                }
            };
            activity.getApplication().registerActivityLifecycleCallbacks(this.LIZJ);
        } else {
            LIZJ(102);
        }
    }

    public final void LIZJ(int i) throws JSONException {
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(this.LJ.LJFF, Boolean.FALSE);
        btmItemBuilder.withView(this.LJ.LJI);
        String strObtainEventBtmParams = BtmSDK.INSTANCE.obtainEventBtmParams(btmItemBuilder.build());
        AppLogEmitter appLogEmitter = this.LIZLLL.LIZIZ.LIZ;
        String str = this.LJ.LJFF;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btm_id", strObtainEventBtmParams);
        jSONObject.put("exposure_step", i);
        appLogEmitter.getClass();
        AppLogEmitter.LIZ(str, "show_product_exposure_temp_bst", jSONObject);
    }

    @Override // X.C1F2N
    public final void cancel(String str) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        ExtKt.LIZJ("BSTModelManager", new ALambdaS221S1100000_47(this, str, 2));
        C1F2D c1f2d = this.LIZIZ;
        if (c1f2d != null) {
            this.LJ.LJI.removeOnAttachStateChangeListener(c1f2d);
        }
        this.LJI.invoke(str);
        LIZ();
    }

    public BSTNodeCreatorManager$searchPipeline$1(BSTNodeCreatorManager bSTNodeCreatorManager, C1F2C c1f2c, Function1 function1, Function1 function12) {
        this.LIZLLL = bSTNodeCreatorManager;
        this.LJ = c1f2c;
        this.LJFF = function1;
        this.LJI = function12;
    }
}
