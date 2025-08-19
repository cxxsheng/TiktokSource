package X;

import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20476714xe implements InterfaceC20483514yk, InterfaceC20478414xv, InterfaceC20479314y4 {
    public final C20476814xf a;
    public final C20481014yL b;
    public final C20477114xi c;
    public volatile LuckyCounterTimerStatus d;
    public final AtomicBoolean e;
    public final AtomicReference<String> f;
    public final AtomicReference<Float> g;
    public final AtomicBoolean h;
    public final String i;
    public final String j;
    public final C20473914xC k;
    public final JSONObject l;

    @Override // X.InterfaceC20478414xv
    public final void LIZJ(LuckyCounterTimerStatus luckyCounterTimerStatus) {
        this.d = luckyCounterTimerStatus;
    }

    @Override // X.InterfaceC20479314y4
    public final void LIZ(String str) {
        if (str == null) {
            this.g.set(Float.valueOf(0.0f));
            this.e.set(false);
            this.f.set("");
            return;
        }
        this.e.set(!Intrinsics.areEqual(this.f.get(), str));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    @Override // X.InterfaceC20483514yk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(float r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20476714xe.LIZLLL(float):void");
    }

    public C20476714xe(String str, String str2, C20473914xC c20473914xC, LuckyCounterTaskSourceType luckyCounterTaskSourceType, JSONObject jSONObject) {
        this.i = str;
        this.j = str2;
        this.k = c20473914xC;
        this.l = jSONObject;
        C20476814xf c20476814xf = new C20476814xf(c20473914xC, jSONObject);
        this.a = c20476814xf;
        this.e = new AtomicBoolean(false);
        this.f = new AtomicReference<>("");
        this.g = new AtomicReference<>(Float.valueOf(0.0f));
        this.h = new AtomicBoolean(true);
        new C20476314xa(this.j, this.k, this.a, this.i, this.l);
        LuckyDogLogger.i("LuckyCounterTaskItem", "LuckyCounterTaskItem init");
        synchronized (c20476814xf) {
            if (!c20476814xf.LJ.contains(this)) {
                c20476814xf.LJ.add(this);
            }
        }
        String strLIZIZ = c20473914xC.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.equals("time")) {
            C20482414yZ.LJFF.LIZ(this);
            c20476814xf.LIZIZ(this);
        }
        this.b = new C20481014yL(c20476814xf, luckyCounterTaskSourceType, jSONObject);
        this.c = new C20477114xi(c20473914xC, c20476814xf);
    }
}
