package Y;

import X.C1909260zft;
import X.C1909270zfu;
import X.C945003fx;
import X.C977100bQP;
import X.InterfaceC1897460zMr;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.ies.ugc.aweme.dito.view.GeneralPlaceHolderDitoView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ATListenerS643S0100000_37 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS643S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$3(ATListenerS643S0100000_37 aTListenerS643S0100000_37, View view, MotionEvent motionEvent) {
        if (((InterfaceC1897460zMr) aTListenerS643S0100000_37.l0).isPlaying()) {
            ((InterfaceC1897460zMr) aTListenerS643S0100000_37.l0).pause();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS643S0100000_37 aTListenerS643S0100000_37, View view, MotionEvent motionEvent) {
        if (((InterfaceC1897460zMr) aTListenerS643S0100000_37.l0).isPlaying()) {
            ((InterfaceC1897460zMr) aTListenerS643S0100000_37.l0).pause();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS643S0100000_37 aTListenerS643S0100000_37, View view, MotionEvent motionEvent) {
        IAction iActionAsSlcAction;
        BaseSlcViewManager baseSlcViewManager;
        Object action$slice_render_release;
        IAction iActionAsSlcAction2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && (action$slice_render_release = (baseSlcViewManager = (BaseSlcViewManager) aTListenerS643S0100000_37.l0).getAction$slice_render_release("on_touchup")) != null && (iActionAsSlcAction2 = IActionKt.asSlcAction(action$slice_render_release)) != null) {
                baseSlcViewManager.getTemplateContext().dispatchAction(iActionAsSlcAction2, view, baseSlcViewManager.getDataCtx(), null);
                return false;
            }
            return false;
        }
        BaseSlcViewManager baseSlcViewManager2 = (BaseSlcViewManager) aTListenerS643S0100000_37.l0;
        Object action$slice_render_release2 = baseSlcViewManager2.getAction$slice_render_release("on_touchdown");
        if (action$slice_render_release2 == null || (iActionAsSlcAction = IActionKt.asSlcAction(action$slice_render_release2)) == null) {
            return false;
        }
        baseSlcViewManager2.getTemplateContext().dispatchAction(iActionAsSlcAction, view, baseSlcViewManager2.getDataCtx(), null);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS643S0100000_37 aTListenerS643S0100000_37, View view, MotionEvent motionEvent) throws JSONException {
        C1909270zfu c1909270zfuLIZJ;
        String strLIZLLL;
        C1909270zfu c1909270zfuLIZJ2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ((GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).y = motionEvent.getRawX();
                ((GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).z = motionEvent.getRawY();
                C945003fx model = ((GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).getModel();
                if (model != null && (c1909270zfuLIZJ = model.LIZJ()) != null && Intrinsics.areEqual(c1909270zfuLIZJ.LIZ(), Boolean.TRUE)) {
                    GeneralPlaceHolderDitoView generalPlaceHolderDitoView = (GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0;
                    if (generalPlaceHolderDitoView.w == generalPlaceHolderDitoView.y && generalPlaceHolderDitoView.x == generalPlaceHolderDitoView.z) {
                        MutableLiveData mutableLiveDataLJJJJZ = generalPlaceHolderDitoView.getDataCenter().LJJJJZ(1, "click_placeholder_trans");
                        JSONObject jSONObject = new JSONObject();
                        GeneralPlaceHolderDitoView generalPlaceHolderDitoView2 = (GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0;
                        C945003fx model2 = generalPlaceHolderDitoView2.getModel();
                        if (model2 != null && (c1909270zfuLIZJ2 = model2.LIZJ()) != null) {
                            strLIZLLL = c1909270zfuLIZJ2.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        jSONObject.put("node_tag", strLIZLLL);
                        jSONObject.put("rawX", Float.valueOf(generalPlaceHolderDitoView2.y));
                        jSONObject.put("rawY", Float.valueOf(generalPlaceHolderDitoView2.z));
                        mutableLiveDataLJJJJZ.setValue(jSONObject);
                    }
                }
            }
            return true;
        }
        ((GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).w = motionEvent.getRawX();
        ((GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).x = motionEvent.getRawY();
        return true;
    }

    public static final boolean onTouch$2(ATListenerS643S0100000_37 aTListenerS643S0100000_37, View view, MotionEvent motionEvent) throws JSONException {
        C1909260zft c1909260zftLIZJ;
        String strLIZLLL;
        C1909260zft c1909260zftLIZJ2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ((com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).y = motionEvent.getRawX();
                ((com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).z = motionEvent.getRawY();
                C977100bQP model = ((com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).getModel();
                if (model != null && (c1909260zftLIZJ = model.LIZJ()) != null && Intrinsics.areEqual(c1909260zftLIZJ.LIZ(), Boolean.TRUE)) {
                    com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView generalPlaceHolderDitoView = (com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0;
                    if (generalPlaceHolderDitoView.w == generalPlaceHolderDitoView.y && generalPlaceHolderDitoView.x == generalPlaceHolderDitoView.z) {
                        MutableLiveData mutableLiveDataLJJJJZI = generalPlaceHolderDitoView.getDataCenter().LJJJJZI(1, "click_placeholder_trans");
                        JSONObject jSONObject = new JSONObject();
                        com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView generalPlaceHolderDitoView2 = (com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0;
                        C977100bQP model2 = generalPlaceHolderDitoView2.getModel();
                        if (model2 != null && (c1909260zftLIZJ2 = model2.LIZJ()) != null) {
                            strLIZLLL = c1909260zftLIZJ2.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        jSONObject.put("node_tag", strLIZLLL);
                        jSONObject.put("rawX", Float.valueOf(generalPlaceHolderDitoView2.y));
                        jSONObject.put("rawY", Float.valueOf(generalPlaceHolderDitoView2.z));
                        mutableLiveDataLJJJJZI.setValue(jSONObject);
                    }
                }
            }
            return true;
        }
        ((com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).w = motionEvent.getRawX();
        ((com.bytedance.locallife.dito.common.view.GeneralPlaceHolderDitoView) aTListenerS643S0100000_37.l0).x = motionEvent.getRawY();
        return true;
    }
}
