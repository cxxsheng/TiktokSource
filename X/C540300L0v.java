package X;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540300L0v {
    public boolean LIZ = true;
    public final ConcurrentHashMap<Integer, Pair<Integer, Intent>> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Function2<Integer, Intent, Unit>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Integer> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, String> LJ = new ConcurrentHashMap<>();

    public final void LIZ(String str) {
        Integer num = this.LIZLLL.get(str);
        this.LIZJ.remove(str);
        this.LIZLLL.remove(str);
        if (num != null) {
            int iIntValue = num.intValue();
            this.LIZIZ.remove(Integer.valueOf(iIntValue));
            this.LJ.remove(Integer.valueOf(iIntValue));
        }
    }

    public final void LIZJ(Bundle bundle) {
        if (bundle == null) {
            this.LIZ = false;
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS_EZ");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS_EZ");
        if (stringArrayList != null && integerArrayList != null) {
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                this.LJ.put(integerArrayList.get(i), stringArrayList.get(i));
                this.LIZLLL.put(stringArrayList.get(i), integerArrayList.get(i));
            }
        }
    }

    public final void LIZLLL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS_EZ", new ArrayList<>(this.LJ.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS_EZ", new ArrayList<>(this.LJ.values()));
    }

    public final void LIZIZ(int i, int i2, Intent intent) {
        Function2<Integer, Intent, Unit> function2Remove;
        if (!this.LIZ) {
            return;
        }
        String str = this.LJ.get(Integer.valueOf(i));
        if (str != null && (function2Remove = this.LIZJ.remove(str)) != null) {
            function2Remove.invoke(Integer.valueOf(i2), intent);
            LIZ(str);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        this.LIZIZ.put(Integer.valueOf(i), new Pair<>(Integer.valueOf(i2), intent));
    }
}
