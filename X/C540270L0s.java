package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540270L0s extends Fragment implements SceneInterface {
    public static final /* synthetic */ int h = 0;
    public final AtomicInteger c = new AtomicInteger(0);
    public final ConcurrentHashMap<Integer, InterfaceC538280Kx5<Pair<Integer, Intent>>> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, InterfaceC538280Kx5<String[]>> e = new ConcurrentHashMap<>();
    public final C540280L0t f = new C540280L0t();
    public boolean g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/timon/result/TimonResultFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TimonResultFragment";
    }

    public final int uV() {
        int andIncrement = this.c.getAndIncrement();
        while (this.d.containsKey(Integer.valueOf(andIncrement))) {
            andIncrement = this.c.getAndIncrement();
        }
        if (UserPublishActiveness.INVALID_VALUE - andIncrement < 10) {
            this.c.set(0);
        }
        return andIncrement;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C540280L0t c540280L0t = this.f;
        c540280L0t.getClass();
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS_EZ", new ArrayList<>(c540280L0t.LJ.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS_EZ", new ArrayList<>(c540280L0t.LJ.values()));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C540280L0t c540280L0t = this.f;
        boolean z = false;
        if (bundle != null) {
            c540280L0t.getClass();
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS_EZ");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS_EZ");
            if (stringArrayList != null && integerArrayList != null) {
                int size = stringArrayList.size();
                for (int i = 0; i < size; i++) {
                    ConcurrentHashMap<Integer, String> concurrentHashMap = c540280L0t.LJ;
                    Integer num = integerArrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(num, "rcs[i]");
                    String str = stringArrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(str, "keys[i]");
                    concurrentHashMap.put(num, str);
                    ConcurrentHashMap<String, Integer> concurrentHashMap2 = c540280L0t.LIZLLL;
                    String str2 = stringArrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(str2, "keys[i]");
                    Integer num2 = integerArrayList.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(num2, "rcs[i]");
                    concurrentHashMap2.put(str2, num2);
                }
            }
        } else {
            c540280L0t.LIZ = false;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("empty_permission_callback");
        }
        this.g = z;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Function2<Integer, Intent, Unit> function2Remove;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC538280Kx5<Pair<Integer, Intent>> interfaceC538280Kx5Remove = this.d.remove(Integer.valueOf(i));
        if (interfaceC538280Kx5Remove != null) {
            interfaceC538280Kx5Remove.invoke(new Pair<>(Integer.valueOf(i2), intent));
        } else {
            C540280L0t c540280L0t = this.f;
            if (c540280L0t.LIZ) {
                String str = c540280L0t.LJ.get(Integer.valueOf(i));
                if (str != null && (function2Remove = c540280L0t.LIZJ.remove(str)) != null && function2Remove.invoke(Integer.valueOf(i2), intent) != null) {
                    c540280L0t.LIZ(str);
                } else {
                    c540280L0t.LIZIZ.put(Integer.valueOf(i), new Pair<>(Integer.valueOf(i2), intent));
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
        InterfaceC538280Kx5 interfaceC538280Kx5Remove = this.e.remove(Integer.valueOf(i));
        if (interfaceC538280Kx5Remove != null) {
            if (strArr.length == 0) {
                if (this.g) {
                    interfaceC538280Kx5Remove.invoke(new String[0]);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (IndexedValue indexedValue : ArraysKt___ArraysKt.withIndex(strArr)) {
                if (iArr[indexedValue.getIndex()] == 0) {
                    arrayList.add(indexedValue.getValue());
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                interfaceC538280Kx5Remove.invoke(array);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }
}
