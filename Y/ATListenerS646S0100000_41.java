package Y;

import X.AnonymousClass1595;
import X.C204924150l;
import X.C204926150n;
import X.C204928150p;
import X.C204986152v;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ATListenerS646S0100000_41 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS646S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$2(ATListenerS646S0100000_41 aTListenerS646S0100000_41, View view, MotionEvent motionEvent) {
        ((GestureDetector) aTListenerS646S0100000_41.l0).onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$0(ATListenerS646S0100000_41 aTListenerS646S0100000_41, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            AnonymousClass1595.LIZJ((View) aTListenerS646S0100000_41.l0, false);
            return false;
        }
        AnonymousClass1595.LIZJ((View) aTListenerS646S0100000_41.l0, true);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS646S0100000_41 aTListenerS646S0100000_41, View view, MotionEvent event) throws JSONException {
        boolean z;
        float width;
        Intrinsics.checkExpressionValueIsNotNull(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    ((C204926150n) aTListenerS646S0100000_41.l0).LIZ(event);
                }
            } else {
                float f = 5;
                if (Math.abs(event.getRawX() - ((C204926150n) aTListenerS646S0100000_41.l0).e) <= f && Math.abs(event.getRawY() - ((C204926150n) aTListenerS646S0100000_41.l0).f) <= f) {
                    z = false;
                } else {
                    z = true;
                }
                C204926150n c204926150n = (C204926150n) aTListenerS646S0100000_41.l0;
                if (event.getRawX() >= c204926150n.c) {
                    width = (c204926150n.a - c204926150n.getWidth()) - 2.0f;
                } else {
                    width = 0.0f;
                }
                c204926150n.animate().setDuration(400L).setInterpolator(new OvershootInterpolator()).x(width).start();
                if (!z) {
                    C204926150n c204926150n2 = (C204926150n) aTListenerS646S0100000_41.l0;
                    c204926150n2.getClass();
                    LuckyDogLogger.i("SideBarView", "click");
                    C204928150p c204928150p = c204926150n2.i;
                    if (c204928150p == null) {
                        Intrinsics.throwNpe();
                    }
                    C204986152v.LIZJ(c204928150p.LIZIZ());
                    C204924150l.c.LIZIZ();
                    C204928150p c204928150p2 = c204926150n2.i;
                    if (c204928150p2 == null) {
                        Intrinsics.throwNpe();
                    }
                    String strLJ = c204928150p2.LJ();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("sidebar_key", strLJ);
                        LuckyDogAppLog.onAppLogEvent("luckydog_task_sidebar_click", jSONObject);
                        return true;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendSideBarClickEvent", "org/json/JSONException", ProfileManager.VERSION);
                        LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
                        return true;
                    }
                }
            }
            return true;
        }
        C204926150n c204926150n3 = (C204926150n) aTListenerS646S0100000_41.l0;
        Context context = c204926150n3.h;
        c204926150n3.getClass();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            c204926150n3.a = displayMetrics.widthPixels;
            c204926150n3.b = displayMetrics.heightPixels;
            C204926150n c204926150n4 = (C204926150n) aTListenerS646S0100000_41.l0;
            c204926150n4.c = c204926150n4.a / 2;
            c204926150n4.d = event.getRawX() - event.getX();
            ((C204926150n) aTListenerS646S0100000_41.l0).e = event.getRawX();
            ((C204926150n) aTListenerS646S0100000_41.l0).f = event.getRawY();
            C204926150n c204926150n5 = (C204926150n) aTListenerS646S0100000_41.l0;
            c204926150n5.s = c204926150n5.getX();
            C204926150n c204926150n6 = (C204926150n) aTListenerS646S0100000_41.l0;
            c204926150n6.f4161t = c204926150n6.getY();
            return true;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
