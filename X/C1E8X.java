package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* renamed from: X.1E8X, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E8X {
    public Random LIZ = new Random();
    public final Map<Integer, String> LIZIZ = new HashMap();
    public final Map<String, Integer> LIZJ = new HashMap();
    public final Map<String, C1E8U> LIZLLL = new HashMap();
    public ArrayList<String> LJ = new ArrayList<>();
    public final transient Map<String, C2280591E8g<?>> LJFF = new HashMap();
    public final Map<String, Object> LJI = new HashMap();
    public final Bundle LJII = new Bundle();

    public abstract void LIZJ(int i, ActivityResultContract activityResultContract, Object obj);

    public final void LJFF(String str) {
        if (((HashMap) this.LIZJ).get(str) != null) {
            return;
        }
        int iNextInt = this.LIZ.nextInt(2147418112);
        while (true) {
            int i = iNextInt + LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
            if (((HashMap) this.LIZIZ).containsKey(Integer.valueOf(i))) {
                iNextInt = this.LIZ.nextInt(2147418112);
            } else {
                ((HashMap) this.LIZIZ).put(Integer.valueOf(i), str);
                ((HashMap) this.LIZJ).put(str, Integer.valueOf(i));
                return;
            }
        }
    }

    public final void LJI(String str) {
        Object objRemove;
        if (!this.LJ.contains(str) && (objRemove = ((HashMap) this.LIZJ).remove(str)) != null) {
            ((HashMap) this.LIZIZ).remove(objRemove);
        }
        ((HashMap) this.LJFF).remove(str);
        if (((HashMap) this.LJI).containsKey(str)) {
            ((HashMap) this.LJI).remove(str);
        }
        if (this.LJII.containsKey(str)) {
            this.LJII.remove(str);
        }
        C1E8U c1e8u = (C1E8U) ((HashMap) this.LIZLLL).get(str);
        if (c1e8u != null) {
            Iterator<LifecycleEventObserver> it = c1e8u.LIZIZ.iterator();
            while (it.hasNext()) {
                c1e8u.LIZ.removeObserver(it.next());
            }
            c1e8u.LIZIZ.clear();
            ((HashMap) this.LIZLLL).remove(str);
        }
    }

    public final void LIZ(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList != null && integerArrayList != null) {
            this.LJ = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            this.LIZ = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
            this.LJII.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i = 0; i < stringArrayList.size(); i++) {
                String str = stringArrayList.get(i);
                if (((HashMap) this.LIZJ).containsKey(str)) {
                    Object objRemove = ((HashMap) this.LIZJ).remove(str);
                    if (!this.LJII.containsKey(str)) {
                        ((HashMap) this.LIZIZ).remove(objRemove);
                    }
                }
                int iIntValue = integerArrayList.get(i).intValue();
                String str2 = stringArrayList.get(i);
                ((HashMap) this.LIZIZ).put(Integer.valueOf(iIntValue), str2);
                ((HashMap) this.LIZJ).put(str2, Integer.valueOf(iIntValue));
            }
        }
    }

    public final boolean LIZIZ(int i, int i2, Intent intent) {
        String str = (String) ((HashMap) this.LIZIZ).get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C2280591E8g c2280591E8g = (C2280591E8g) ((HashMap) this.LJFF).get(str);
        if (c2280591E8g != null && c2280591E8g.LIZ != null && this.LJ.contains(str)) {
            c2280591E8g.LIZ.onActivityResult(c2280591E8g.LIZIZ.LIZJ(i2, intent));
            this.LJ.remove(str);
            return true;
        }
        ((HashMap) this.LJI).remove(str);
        this.LJII.putParcelable(str, new ActivityResult(i2, intent));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1E8c] */
    public final C2280551E8c LJ(final String str, final ActivityResultContract activityResultContract, ActivityResultCallback activityResultCallback) {
        LJFF(str);
        ((HashMap) this.LJFF).put(str, new C2280591E8g(activityResultContract, activityResultCallback));
        if (((HashMap) this.LJI).containsKey(str)) {
            Object obj = ((HashMap) this.LJI).get(str);
            ((HashMap) this.LJI).remove(str);
            activityResultCallback.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.LJII.getParcelable(str);
        if (activityResult != null) {
            this.LJII.remove(str);
            activityResultCallback.onActivityResult(activityResultContract.LIZJ(activityResult.getResultCode(), activityResult.getData()));
        }
        return new ActivityResultLauncher<Object>() { // from class: X.1E8c
            @Override // androidx.activity.result.ActivityResultLauncher
            public final void unregister() {
                this.LIZJ.LJI(str);
            }

            @Override // androidx.activity.result.ActivityResultLauncher
            public final void LIZ(Object obj2) {
                Integer num = (Integer) ((HashMap) this.LIZJ.LIZJ).get(str);
                if (num != null) {
                    this.LIZJ.LJ.add(str);
                    this.LIZJ.LIZJ(num.intValue(), activityResultContract, obj2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                sb.append(activityResultContract);
                sb.append(" and input ");
                sb.append(obj2);
                sb.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1E8b] */
    public final C2280541E8b LIZLLL(final String str, LifecycleOwner lifecycleOwner, final ActivityResultContract activityResultContract, final ActivityResultCallback activityResultCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            LJFF(str);
            C1E8U c1e8u = (C1E8U) ((HashMap) this.LIZLLL).get(str);
            if (c1e8u == null) {
                c1e8u = new C1E8U(lifecycle);
            }
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: X.1E8Z
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (Lifecycle.Event.ON_START.equals(event)) {
                        Map<String, C2280591E8g<?>> map = this.d.LJFF;
                        HashMap map2 = (HashMap) map;
                        map2.put(str, new C2280591E8g(activityResultContract, activityResultCallback));
                        if (((HashMap) this.d.LJI).containsKey(str)) {
                            Object obj = ((HashMap) this.d.LJI).get(str);
                            ((HashMap) this.d.LJI).remove(str);
                            activityResultCallback.onActivityResult(obj);
                        }
                        ActivityResult activityResult = (ActivityResult) this.d.LJII.getParcelable(str);
                        if (activityResult != null) {
                            this.d.LJII.remove(str);
                            activityResultCallback.onActivityResult(activityResultContract.LIZJ(activityResult.getResultCode(), activityResult.getData()));
                            return;
                        }
                        return;
                    }
                    if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ((HashMap) this.d.LJFF).remove(str);
                    } else {
                        if (!Lifecycle.Event.ON_DESTROY.equals(event)) {
                            return;
                        }
                        this.d.LJI(str);
                    }
                }
            };
            c1e8u.LIZ.addObserver(lifecycleEventObserver);
            c1e8u.LIZIZ.add(lifecycleEventObserver);
            ((HashMap) this.LIZLLL).put(str, c1e8u);
            return new ActivityResultLauncher<Object>() { // from class: X.1E8b
                @Override // androidx.activity.result.ActivityResultLauncher
                public final void unregister() {
                    this.LIZJ.LJI(str);
                }

                @Override // androidx.activity.result.ActivityResultLauncher
                public final void LIZ(Object obj) throws Exception {
                    Integer num = (Integer) ((HashMap) this.LIZJ.LIZJ).get(str);
                    if (num != null) {
                        this.LIZJ.LJ.add(str);
                        try {
                            this.LIZJ.LIZJ(num.intValue(), activityResultContract, obj);
                            return;
                        } catch (Exception e) {
                            this.LIZJ.LJ.remove(str);
                            throw e;
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Attempting to launch an unregistered ActivityResultLauncher with contract ");
                    sb.append(activityResultContract);
                    sb.append(" and input ");
                    sb.append(obj);
                    sb.append(". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifecycleOwner ");
        sb.append(lifecycleOwner);
        sb.append(" is attempting to register while current state is ");
        sb.append(lifecycle.getCurrentState());
        sb.append(". LifecycleOwners must call register before they are STARTED.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
