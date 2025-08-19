package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0obT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483680obT implements InterfaceC1424960n4l, C07VH {
    public final PublishSubject<C903280ZOx> a;
    public C1483690obU b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1424960n4l
    public final Observable<C903280ZOx> m1() {
        return this.a;
    }

    public C1483680obT() {
        PublishSubject<C903280ZOx> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.a = publishSubjectCreate;
        this.c = new CompositeDisposable();
    }

    @Override // X.InterfaceC1424960n4l
    public final C1424950n4k j() {
        C1424950n4k c1424950n4k;
        Object objCreateFailure;
        C1424950n4k c1424950n4k2;
        C1483690obU c1483690obU = this.b;
        if (c1483690obU != null) {
            if (c1483690obU.b.isAnchor() && !c1483690obU.d.c.LIZ) {
                String idStr = c1483690obU.b.k6().getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                HashMap<String, C1424950n4k> map = C1483700obV.LIZIZ;
                if (map.containsKey(idStr)) {
                    c1424950n4k2 = map.get(idStr);
                } else {
                    String strLIZ = C1483700obV.LIZ.LIZ();
                    try {
                        objCreateFailure = new JSONObject(strLIZ);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.gi.gro6.com3.gro72", "glocsta1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    Intrinsics.checkNotNull(strLIZ);
                    boolean z = true;
                    if (strLIZ.length() != 0 && jSONObject != null && Intrinsics.areEqual(idStr, jSONObject.optString("room_id"))) {
                        String strOptString = jSONObject.optString("payload");
                        int iOptInt = jSONObject.optInt("type", -1);
                        if (iOptInt == -1) {
                            z = false;
                        }
                        c1424950n4k2 = new C1424950n4k(z, Integer.valueOf(iOptInt), strOptString);
                        C1483700obV.LIZIZ.put(idStr, c1424950n4k2);
                    }
                    c1424950n4k = c1483690obU.d.c;
                }
                if (c1424950n4k2 != null) {
                    return c1424950n4k2;
                }
                c1424950n4k = c1483690obU.d.c;
            } else {
                c1424950n4k = c1483690obU.d.c;
            }
            if (c1424950n4k != null) {
                return c1424950n4k;
            }
        }
        return new C1424950n4k(0);
    }
}
