package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.124X, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124X extends C197378124f {
    public final C124W LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public volatile boolean LJ;
    public long LJFF;
    public int LJI;
    public C197377124e LJII;
    public final RunnableC197373124a LJIIIIZZ;
    public final RunnableC197374124b LJIIIZ;

    @Override // X.C197378124f
    public final void LIZ() {
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LJI = 0;
        this.LIZLLL = false;
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIIZZ);
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIZ);
    }

    @Override // X.C197378124f
    public final void LIZIZ() {
        LJI("destroy");
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIIZZ);
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIZ);
    }

    public final long LIZJ() {
        if (this.LIZIZ > 0) {
            return System.currentTimeMillis() - this.LIZIZ;
        }
        return -1L;
    }

    public final void LJ() {
        String str;
        if (this.LIZJ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        C124W c124w = this.LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
        if (this.LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("first_frame_received", str);
        pairArr[2] = TuplesKt.to("login_status", String.valueOf(this.LIZ.h.LIZIZ));
        pairArr[3] = TuplesKt.to("play_resume_count", String.valueOf(this.LJI));
        c124w.LJL("livesdk_cg_duration", MapsKt__MapsKt.mapOf(pairArr));
        this.LIZJ = 0L;
    }

    public final void LJFF() {
        if (this.LJ) {
            LJI("unknown");
        }
        this.LJFF = System.currentTimeMillis();
        this.LIZ.LJL("livesdk_cg_start", MapsKt__MapsKt.emptyMap());
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIIZZ);
        QmiHandler.removeCallbacks2(transmitHandler, this.LJIIIZ);
        transmitHandler.postDelayed(this.LJIIIIZZ, LIZLLL().LIZ());
        transmitHandler.postDelayed(this.LJIIIZ, LIZLLL().LIZIZ());
        this.LJ = true;
    }

    public final void LJII() {
        String str;
        this.LJI++;
        C124W c124w = this.LIZ;
        Pair[] pairArr = new Pair[3];
        if (this.LIZLLL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("first_frame_received", str);
        pairArr[1] = TuplesKt.to("login_status", String.valueOf(this.LIZ.h.LIZIZ));
        pairArr[2] = TuplesKt.to("play_resume_count", String.valueOf(this.LJI));
        c124w.LJL("livesdk_cg_play_resume", MapsKt__MapsKt.mapOf(pairArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    public final C197377124e LIZLLL() {
        T t2;
        T next;
        String str;
        if (this.LJII == null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                String value = new SettingKey<String>() { // from class: X.0FqX
                }.getValue();
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(value)) {
                    Iterator<JsonElement> it = GsonProtectorUtils.parse(C19776212Iz.LIZLLL, value).getAsJsonArray().iterator();
                    while (it.hasNext()) {
                        arrayList.add(GsonProtectorUtils.fromJson(C19776212Iz.LIZJ, it.next(), C197377124e.class));
                    }
                }
                Intrinsics.checkNotNull(arrayList);
                Iterator it2 = arrayList.iterator();
                while (true) {
                    t2 = 0;
                    if (it2.hasNext()) {
                        next = it2.next();
                        String strLIZJ = ((C197377124e) next).LIZJ();
                        CloudGameInternalDataProvider cloudGameInternalDataProvider = this.LIZ.d;
                        if (cloudGameInternalDataProvider == null || (str = (String) cloudGameInternalDataProvider.k.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[8])) == null) {
                            str = "";
                        }
                        if (Intrinsics.areEqual(strLIZJ, str)) {
                            break;
                        }
                    } else {
                        next = 0;
                        break;
                    }
                }
                objectRef.element = next;
                if (next == 0) {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        if (Intrinsics.areEqual(((C197377124e) next2).LIZJ(), "default")) {
                            t2 = next2;
                            break;
                        }
                    }
                    objectRef.element = t2;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.tra8.cgc1", "gtim2con", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            C197377124e c197377124e = (C197377124e) objectRef.element;
            if (c197377124e == null) {
                c197377124e = new C197377124e();
            }
            this.LJII = c197377124e;
        }
        C197377124e c197377124e2 = this.LJII;
        Intrinsics.checkNotNull(c197377124e2);
        return c197377124e2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.124a] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.124b] */
    public C124X(C124W cgTracker) {
        super(cgTracker);
        Intrinsics.checkNotNullParameter(cgTracker, "cgTracker");
        this.LIZ = cgTracker;
        this.LJIIIIZZ = new Runnable() { // from class: X.124a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LJL("dygame_tech_osdk_init_timeout", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration_cg_start", String.valueOf(System.currentTimeMillis() - this.a.LJFF))));
            }
        };
        this.LJIIIZ = new Runnable() { // from class: X.124b
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LJL("dygame_tech_osdk_login_timeout", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration_cg_start", String.valueOf(System.currentTimeMillis() - this.a.LJFF))));
            }
        };
    }

    public final void LJI(String str) {
        String str2;
        if (!this.LJ) {
            return;
        }
        C124W c124w = this.LIZ;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("quit_type", String.valueOf(str));
        if (this.LIZLLL) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[1] = TuplesKt.to("first_frame_received", str2);
        pairArr[2] = TuplesKt.to("login_status", String.valueOf(this.LIZ.h.LIZIZ));
        pairArr[3] = TuplesKt.to("duration", String.valueOf(LIZJ()));
        pairArr[4] = TuplesKt.to("play_resume_count", String.valueOf(this.LJI));
        c124w.LJL("livesdk_cg_quit", MapsKt__MapsKt.mapOf(pairArr));
        this.LJ = false;
    }
}
