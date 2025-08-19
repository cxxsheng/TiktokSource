package X;

import Y.AConsumerS114S0100000_27;
import Y.AFunctionS460S0100000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1268270j02 extends AbstractC1268240izz {
    public abstract JsonObject LIZJ();

    public abstract AbstractC1268410j0G LIZLLL(JsonObject jsonObject, String str);

    @Override // X.AbstractC1268240izz
    public void LIZIZ() {
        JsonObject jsonObjectLIZJ = LIZJ();
        try {
            Set<String> setKeySet = jsonObjectLIZJ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Intrinsics.checkNotNull(str);
                JsonObject asJsonObject = jsonObjectLIZJ.getAsJsonObject(str);
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                LJ(asJsonObject, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.mo.SignalDrivenSession", "st", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" registerSignals error, config = ");
            sb.append(jsonObjectLIZJ);
            Ensure.ensureNotReachHere(th, StringBuilderCache.release(sb));
        }
    }

    public void LJ(JsonObject value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"#"}, false, 0, 6, (Object) null);
        final ArrayList arrayList = new ArrayList();
        AbstractC1268410j0G abstractC1268410j0GLIZLLL = LIZLLL(value, key);
        if (value.has("signal_filter")) {
            C647802Xx c647802Xx = C647802Xx.LIZ;
            JsonObject asJsonObject = value.getAsJsonObject("signal_filter");
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
            c647802Xx.getClass();
            final Predicate predicateLIZ = C647802Xx.LIZ(asJsonObject);
            arrayList.add(new Predicate() { // from class: X.0j04
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    C0CYR signalWrapper = (C0CYR) obj;
                    Intrinsics.checkNotNullParameter(signalWrapper, "signalWrapper");
                    return predicateLIZ.test(new AFunctionS460S0100000_27(signalWrapper, 5));
                }
            });
        }
        if (value.has("state_filter")) {
            C647802Xx c647802Xx2 = C647802Xx.LIZ;
            JsonObject asJsonObject2 = value.getAsJsonObject("state_filter");
            Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
            final AFunctionS460S0100000_27 aFunctionS460S0100000_27 = new AFunctionS460S0100000_27(this, 0);
            c647802Xx2.getClass();
            final Predicate predicateLIZ2 = C647802Xx.LIZ(asJsonObject2);
            arrayList.add(new Predicate() { // from class: X.0j03
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    Intrinsics.checkNotNullParameter(obj, "<unused var>");
                    return predicateLIZ2.test(aFunctionS460S0100000_27);
                }
            });
        }
        this.a.add(LIZ().LJI(listSplit$default).filter(new Predicate() { // from class: X.02Xz
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Iterator<Predicate<C0CYR>> it2 = arrayList.iterator();
                while (true) {
                    boolean z = true;
                    while (it2.hasNext()) {
                        Predicate<C0CYR> next = it2.next();
                        if (!z || !next.test(it)) {
                            z = false;
                        }
                    }
                    return z;
                }
            }
        }).observeOn(AndroidSchedulers.from(LIZ().LIZIZ().getLooper())).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS250S0300000_27(this, abstractC1268410j0GLIZLLL, value, 1), 32), new AConsumerS114S0100000_27((Function1) new ALambdaS498S0200000_25(this, (AbstractC1268270j02) listSplit$default, (List<String>) 18), 32)));
    }
}
