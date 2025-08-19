package X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Window;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.view.AppWindows;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import com.heytap.mcssdk.constant.MessageConstant;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858410XfA extends AbstractC858420XfB {
    public static MotionEvent.PointerCoords[] i;
    public static MotionEvent.PointerProperties[] j;
    public static final C858450XfE k = new C858450XfE();
    public final MotionEvent e;
    public final String f;
    public int g;
    public int h;

    @Override // X.AbstractC858420XfB
    public final long LIZ() {
        return this.e.getEventTime();
    }

    @Override // X.AbstractC858420XfB
    public final boolean LJ() {
        if (this.e.getActionMasked() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC858420XfB
    public final JSONObject LJFF() throws JSONException {
        JSONObject jSONObjectLJFF = super.LJFF();
        MotionEvent motionEvent = this.e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("down_time", motionEvent.getDownTime());
        jSONObject.put("event_time", motionEvent.getEventTime());
        jSONObject.put("action", motionEvent.getAction());
        jSONObject.put("x", motionEvent.getX());
        jSONObject.put("y", motionEvent.getY());
        jSONObject.put("pressure", motionEvent.getPressure());
        jSONObject.put("meta_state", motionEvent.getMetaState());
        if (motionEvent.getPointerCount() > 1) {
            jSONObject.put("pointer_id", motionEvent.getPointerId(0));
            JSONArray jSONArray = new JSONArray();
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 1; i2 < pointerCount; i2++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("pointer_id", motionEvent.getPointerId(i2));
                jSONObject2.put("x", Float.valueOf(motionEvent.getX(i2)));
                jSONObject2.put("y", Float.valueOf(motionEvent.getY(i2)));
                jSONObject2.put("pressure", Float.valueOf(motionEvent.getPressure(i2)));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("pointers", jSONArray);
        }
        if (motionEvent.getHistorySize() > 0) {
            JSONArray jSONArray2 = new JSONArray();
            int historySize = motionEvent.getHistorySize();
            for (int i3 = 0; i3 < historySize; i3++) {
                JSONArray jSONArray3 = new JSONArray();
                long historicalEventTime = motionEvent.getHistoricalEventTime(i3);
                int pointerCount2 = motionEvent.getPointerCount();
                for (int i4 = 0; i4 < pointerCount2; i4++) {
                    float historicalX = motionEvent.getHistoricalX(i4, i3);
                    float historicalY = motionEvent.getHistoricalY(i4, i3);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("x", Float.valueOf(historicalX));
                    jSONObject3.put("y", Float.valueOf(historicalY));
                    jSONObject3.put("pressure", Float.valueOf(motionEvent.getHistoricalPressure(i3)));
                    jSONArray3.put(jSONObject3);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("event_time", historicalEventTime);
                jSONObject4.put("pointers", jSONArray3);
                jSONArray2.put(jSONObject4);
            }
            jSONObject.put("history", jSONArray2);
        }
        jSONObjectLJFF.put("event", jSONObject);
        jSONObjectLJFF.put("index", this.c);
        jSONObjectLJFF.put("activity", this.f);
        jSONObjectLJFF.put("velocity_x", this.g);
        jSONObjectLJFF.put("velocity_y", this.h);
        return jSONObjectLJFF;
    }

    @Override // X.AbstractC858420XfB
    public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
        MotionEvent motionEventObtain;
        int i2;
        String strValueOf;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEvent = this.e;
        if (motionEvent.getHistorySize() == 0) {
            int pointerCount = motionEvent.getPointerCount();
            if (pointerCount > 1) {
                k.getClass();
                C858450XfE.LIZ(pointerCount);
                MotionEvent.PointerCoords[] pointerCoordsArr = i;
                if (pointerCoordsArr == null) {
                    Intrinsics.throwNpe();
                }
                MotionEvent.PointerProperties[] pointerPropertiesArr = j;
                if (pointerPropertiesArr == null) {
                    Intrinsics.throwNpe();
                }
                int i3 = 0;
                do {
                    pointerPropertiesArr[i3].id = motionEvent.getPointerId(i3);
                    motionEvent.getPointerCoords(i3, pointerCoordsArr[i3]);
                    i3++;
                } while (i3 < pointerCount);
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, motionEvent.getAction(), pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), 0, 1.0f, 1.0f, 0, 0, MessageConstant.MessageType.MESSAGE_APP, 0);
                Intrinsics.checkExpressionValueIsNotNull(motionEventObtain, "obtain(\n                …          0\n            )");
            } else {
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, motionEvent.getAction(), motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState());
                Intrinsics.checkExpressionValueIsNotNull(motionEventObtain, "obtain(\n                …t.metaState\n            )");
            }
            i2 = 0;
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            k.getClass();
            C858450XfE.LIZ(pointerCount2);
            MotionEvent.PointerCoords[] pointerCoordsArr2 = i;
            if (pointerCoordsArr2 == null) {
                Intrinsics.throwNpe();
            }
            MotionEvent.PointerProperties[] pointerPropertiesArr2 = j;
            if (pointerPropertiesArr2 == null) {
                Intrinsics.throwNpe();
            }
            for (int i4 = 0; i4 < pointerCount2; i4++) {
                pointerPropertiesArr2[i4].id = motionEvent.getPointerId(i4);
                pointerCoordsArr2[i4].x = motionEvent.getHistoricalX(i4, 0);
                pointerCoordsArr2[i4].y = motionEvent.getHistoricalY(i4, 0);
            }
            motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis + (motionEvent.getHistoricalEventTime(0) - motionEvent.getEventTime()), motionEvent.getAction(), pointerCount2, pointerPropertiesArr2, pointerCoordsArr2, motionEvent.getMetaState(), 0, 1.0f, 1.0f, 0, 0, MessageConstant.MessageType.MESSAGE_APP, 0);
            int historySize = motionEvent.getHistorySize();
            for (int i5 = 1; i5 < historySize; i5++) {
                for (int i6 = 0; i6 < pointerCount2; i6++) {
                    pointerCoordsArr2[i6].x = motionEvent.getHistoricalX(i6, i5);
                    pointerCoordsArr2[i6].y = motionEvent.getHistoricalY(i6, i5);
                }
                motionEventObtain.addBatch((motionEvent.getHistoricalEventTime(i5) - motionEvent.getEventTime()) + jUptimeMillis, pointerCoordsArr2, 0);
            }
            i2 = 0;
            for (int i7 = 0; i7 < pointerCount2; i7++) {
                pointerCoordsArr2[i7].x = motionEvent.getX(i7);
                pointerCoordsArr2[i7].y = motionEvent.getY(i7);
            }
            motionEventObtain.addBatch(jUptimeMillis, pointerCoordsArr2, 0);
        }
        boolean zDispatchTouchEvent = windowCallbackC1907240zcd.a.dispatchTouchEvent(motionEventObtain);
        LLog lLog = LLog.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("第{");
        sb.append(this.c);
        sb.append("}手势:MotionAction ");
        int actionMasked = motionEventObtain.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        strValueOf = String.valueOf(actionMasked);
                    } else {
                        strValueOf = "ACTION_CANCEL";
                    }
                } else {
                    strValueOf = "ACTION_MOVE";
                }
            } else {
                strValueOf = "ACTION_UP";
            }
        } else {
            strValueOf = "ACTION_DOWN";
        }
        sb.append(strValueOf);
        sb.append('\n');
        sb.append("执行结果 ");
        sb.append(zDispatchTouchEvent);
        sb.append('\n');
        sb.append("点击坐标 ");
        sb.append(motionEventObtain.getX());
        sb.append(' ');
        sb.append(motionEventObtain.getY());
        sb.append('\n');
        sb.append("执行时间 ");
        sb.append(motionEventObtain.getEventTime());
        sb.append('\n');
        sb.append("执行window ");
        AppWindows appWindows = AppWindows.LJI;
        Window window = windowCallbackC1907240zcd.b;
        appWindows.getClass();
        sb.append(AppWindows.LIZIZ(window));
        sb.append('_');
        Window window2 = windowCallbackC1907240zcd.b;
        appWindows.getClass();
        sb.append(AppWindows.LIZLLL(window2));
        lLog.getClass();
        LLog.LJ("MotionAction", StringBuilderCache.release(sb), new Object[i2]);
        motionEventObtain.recycle();
    }

    public C858410XfA(TargetViewInfo targetViewInfo, MotionEvent motionEvent, String str, int i2, String str2, int i3, int i4) {
        super(targetViewInfo, str, i2);
        this.e = motionEvent;
        this.f = str2;
        this.g = i3;
        this.h = i4;
    }
}
