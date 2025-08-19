package X;

import Y.ACallableS421S0100000_34;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatFpsThreshold;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0vDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738000vDf {
    public final C1281970jM8 LIZ;
    public final C1281950jM6 LIZIZ;
    public double LIZJ;
    public boolean LIZLLL;

    public C1738000vDf() {
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZJ = true;
        this.LIZ = c1281970jM8;
        C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(C1740710vI2.LIZJ());
        c1281950jM6LIZ.LJJI(c1281970jM8);
        this.LIZIZ = c1281950jM6LIZ;
        this.LIZJ = -1.0d;
        ImTask.callInBackground("ContactSelectFpsHelper_init", new ACallableS421S0100000_34(this, 44));
    }

    public static void LIZ(final C1738000vDf c1738000vDf, final JSONObject jsonObject, final String scene, boolean z, int i) {
        final boolean z2 = z;
        final boolean z3 = false;
        if ((i & 16) != 0) {
            z2 = false;
        }
        c1738000vDf.getClass();
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Observable.create(new ObservableOnSubscribe() { // from class: X.0G4F
            public final /* synthetic */ String LIZIZ = "contact_select_panel_fps";

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    this.LIZ.LIZIZ(this.LIZIZ, jsonObject, scene, z3, z2);
                    it.onComplete();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.new24.mon.ContactSelectFpsHelper$calculateAndMob$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    it.onError(th);
                }
            }
        }).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(258), 105), new AConsumerS121S0100000_34(AFLambdaS383S0000000_25.get$arr$(418), 105));
    }

    public final void LIZIZ(String str, JSONObject jSONObject, String str2, boolean z, boolean z2) {
        String str3;
        String strValueOf;
        int iOptInt;
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys == null) {
            return;
        }
        String strOptString = jSONObject.optString("new_panel");
        int i = 0;
        int i2 = 0;
        int iIntValue = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(next);
            if (intOrNull != null && (iOptInt = jSONObject.optInt(next)) > 0) {
                if (iIntValue < intOrNull.intValue()) {
                    iIntValue = intOrNull.intValue();
                }
                if (intOrNull.intValue() >= 3 && intOrNull.intValue() < 7) {
                    i5++;
                } else if (intOrNull.intValue() >= 7) {
                    i4++;
                }
                if (intOrNull.intValue() != 0) {
                    int iIntValue2 = intOrNull.intValue();
                    C961210b0m c961210b0m = (C961210b0m) ImChatFpsThreshold.LIZIZ.getValue();
                    if (c961210b0m == null) {
                        c961210b0m = ImChatFpsThreshold.LIZ;
                    }
                    if (iIntValue2 < c961210b0m.LIZIZ()) {
                        i += iOptInt;
                    } else {
                        i2 += iOptInt;
                    }
                }
                i3 += iOptInt;
            }
        }
        long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
        long j2 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
        int i6 = i + i2;
        if (i6 == 0) {
            i6 = 1;
        }
        this.LIZIZ.LJJI(this.LIZ);
        this.LIZIZ.LJIIJJI();
        HashMap map = new HashMap();
        map.put("new_panel", strOptString);
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_page_load_mode", str3);
        map.put("tech_scene_for_ab", jSONObject.optString("tech_scene_for_ab"));
        map.put(Scene.SCENE_SERVICE, str2);
        float f = i6;
        float f2 = i3;
        map.put("lost_rate", String.valueOf(f / f2));
        float f3 = i2;
        map.put("serious_rate", String.valueOf(f3 / f2));
        map.put("serious_prop", String.valueOf(f3 / f));
        map.put("drop_max", String.valueOf(iIntValue));
        map.put("cpu_rate", String.valueOf(this.LIZIZ.LJIIL()));
        map.put("memory_rate", String.valueOf((j2 - j) / j2));
        double d = this.LIZJ;
        PlatformAbility.LIZIZ.getPerfOpt().LJIIJJI();
        if (d > 60) {
            strValueOf = "60";
        } else {
            strValueOf = String.valueOf(((int) (this.LIZJ * 100)) / 100.0d);
        }
        map.put("ui_fps", strValueOf);
        map.put("drop7", String.valueOf(i4));
        map.put("drop3", String.valueOf(i5));
        C1866710yZG.LJFF(str, map);
        if (z) {
            this.LIZIZ.LJIILL();
        }
    }
}
