package X;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a2A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923630a2A {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Pair<Float, Float> LJ;
    public float LJFF;
    public float LJI;
    public int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final HashMap<String, String> LJIIJ;
    public boolean LJIIJJI;
    public final long LJIIL;
    public final VelocityTracker LJIILIIL;
    public final String[] LJIILJJIL;
    public boolean LJIILL;

    public final String toString() {
        Object objCreateFailure;
        try {
            objCreateFailure = new Gson().toJson(this.LJIIJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.beh.liv503", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "{}";
        }
        return str;
    }

    public final void LIZ(int i) {
        this.LJIIJ.put("respond", String.valueOf(i));
        this.LJIIJ.put("actionDuration", String.valueOf(System.currentTimeMillis() - this.LJIIL));
    }

    public final void LIZJ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.LJIILIIL.addMovement(ev);
        float y = ev.getY() - this.LJ.getSecond().floatValue();
        float x = ev.getX() - this.LJ.getFirst().floatValue();
        if (this.LJII == -1 && (Math.abs(x) >= this.LIZIZ || Math.abs(y) >= this.LIZIZ)) {
            int degrees = (int) Math.toDegrees(Math.atan2(y, x));
            this.LJII = degrees;
            if (degrees < 0) {
                this.LJII = degrees + 360;
            }
            this.LJIIJ.put("angle", String.valueOf(this.LJII));
        }
        this.LJFF = ev.getX();
        this.LJI = ev.getY();
    }

    public final void LIZIZ(MotionEvent ev) throws JSONException {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 3) {
            if (this.LJII == -1) {
                int degrees = (int) Math.toDegrees(Math.atan2(this.LJI - this.LJ.getSecond().floatValue(), this.LJFF - this.LJ.getFirst().floatValue()));
                this.LJII = degrees;
                if (degrees < 0) {
                    this.LJII = degrees + 360;
                }
                this.LJIIJ.put("angle", String.valueOf(this.LJII));
            }
        } else {
            this.LJIILIIL.addMovement(ev);
            this.LJI = ev.getY();
            this.LJFF = ev.getX();
        }
        this.LJIILIIL.computeCurrentVelocity(1000);
        this.LJIIJ.put("duration", String.valueOf(System.currentTimeMillis() - this.LJIIL));
        HashMap<String, String> map = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append(';');
        sb.append(this.LJI);
        map.put("upEv", StringBuilderCache.release(sb));
        this.LJIILIIL.getXVelocity();
        this.LJIIJ.put("xVelocity", String.valueOf(this.LJIILIIL.getXVelocity()));
        this.LJIIIZ = this.LJIILIIL.getYVelocity();
        this.LJIIJ.put("yVelocity", String.valueOf(this.LJIILIIL.getYVelocity()));
        this.LJ.getFirst().floatValue();
        this.LJIIJ.put("drayX", String.valueOf(this.LJFF - this.LJ.getFirst().floatValue()));
        this.LJIIIIZZ = this.LJI - this.LJ.getSecond().floatValue();
        this.LJIIJ.put("drayY", String.valueOf(this.LJI - this.LJ.getSecond().floatValue()));
        this.LJIILIIL.recycle();
        if (this.LJIILL) {
            JSONObject jSONObject = new JSONObject();
            String[] strArr = this.LJIILJJIL;
            int length = strArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                String str = strArr[i];
                int i3 = i2 + 1;
                if (StringsKt__StringsJVMKt.endsWith$default(str, Constants.COLON_SEPARATOR, false, 2, null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pointer_");
                    sb2.append(i2);
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(this.LJFF);
                    sb3.append(';');
                    sb3.append(this.LJI);
                    jSONObject.put(strRelease, StringBuilderCache.release(sb3));
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("pointer_");
                    sb4.append(i2);
                    jSONObject.put(StringBuilderCache.release(sb4), str);
                }
                i++;
                i2 = i3;
            }
            this.LJIIJ.put("multPointer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    public final void LJ(float f, float f2, int i) {
        if (i < 3) {
            String[] strArr = this.LJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJIILJJIL[i]);
            sb.append(f);
            sb.append(';');
            sb.append(f2);
            strArr[i] = StringBuilderCache.release(sb);
        }
    }

    public final void LIZLLL(float f, float f2, int i) {
        this.LJIILL = true;
        if (i == 1) {
            String[] strArr = this.LJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ.getFirst().floatValue());
            sb.append(';');
            sb.append(this.LJ.getSecond().floatValue());
            sb.append(':');
            strArr[0] = StringBuilderCache.release(sb);
        } else if (i >= 3) {
            return;
        }
        String[] strArr2 = this.LJIILJJIL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(f);
        sb2.append(';');
        sb2.append(f2);
        sb2.append(':');
        strArr2[i] = StringBuilderCache.release(sb2);
    }

    public C923630a2A(MotionEvent ev, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = new Pair<>(Float.valueOf(ev.getX()), Float.valueOf(ev.getY()));
        this.LJFF = ev.getX();
        this.LJI = ev.getY();
        this.LJII = -1;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = -1.0f;
        this.LJIIJ = new HashMap<>();
        this.LJIIL = System.currentTimeMillis();
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        Intrinsics.checkNotNullExpressionValue(velocityTrackerObtain, "obtain(...)");
        this.LJIILIIL = velocityTrackerObtain;
        String[] strArr = new String[3];
        int i5 = 0;
        do {
            strArr[i5] = "";
            i5++;
        } while (i5 < 3);
        this.LJIILJJIL = strArr;
        this.LJIILIIL.addMovement(ev);
        this.LJIIJ.put("respond", ProfileManager.VERSION);
        this.LJIIJ.put("timestamp", String.valueOf(this.LJIIL));
        this.LJIIJ.put("respond", ProfileManager.VERSION);
        HashMap<String, String> map = this.LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ev.getX());
        sb.append(';');
        sb.append(ev.getY());
        map.put("downEv", StringBuilderCache.release(sb));
        if (this.LIZJ > 3 && this.LIZLLL > 6 && ev.getX() < this.LIZJ) {
            if (ev.getY() < this.LIZLLL) {
                int y = (((int) (ev.getY() / (r2 / 6))) * 3) + ((int) (ev.getX() / (this.LIZJ / 3))) + 1;
                if (1 <= y && y < 19) {
                    this.LJIIJ.put("downArea", String.valueOf(y));
                    return;
                } else {
                    this.LJIIJ.put("downArea", "0");
                    return;
                }
            }
        }
        this.LJIIJ.put("downArea", "0");
    }
}
