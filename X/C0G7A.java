package X;

import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7A implements InterfaceC709010Rkm<Effect> {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZJ = new HashMap<>();

    @Override // X.InterfaceC709010Rkm
    public final int Zg(Effect effect) {
        Integer num;
        Effect effect2 = effect;
        if (effect2 != null) {
            if (C425010Gem.LIZLLL(effect2)) {
                Integer num2 = this.LIZ.get(effect2.getEffectId());
                if (num2 != null) {
                    return num2.intValue();
                }
            } else if (effect2.getTypes().contains("my_collection")) {
                Integer num3 = this.LIZIZ.get(effect2.getEffectId());
                if (num3 != null) {
                    return num3.intValue();
                }
            } else {
                Integer num4 = this.LIZ.get(effect2.getEffectId());
                if (num4 != null) {
                    return num4.intValue();
                }
                Integer num5 = this.LIZIZ.get(effect2.getEffectId());
                if (num5 != null) {
                    return num5.intValue();
                }
            }
            if (!TextUtils.isEmpty(effect2.getResourceId()) && (num = this.LIZJ.get(effect2.getResourceId())) != null) {
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC709010Rkm
    public final void LIZ(final int i, final List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZIZ.clear();
        this.LIZJ.clear();
        this.LIZ.clear();
        Task.callInBackground(new Callable() { // from class: X.0G79
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<Effect> list2 = list;
                int i2 = i;
                C0G7A c0g7a = this;
                int i3 = 0;
                for (Object obj : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Effect effect = (Effect) obj;
                    if (effect != null) {
                        String effectId = effect.getEffectId();
                        int i5 = i3 + i2;
                        if (!TextUtils.isEmpty(effectId)) {
                            if (C425010Gem.LIZLLL(effect)) {
                                c0g7a.LIZ.put(effectId, Integer.valueOf(i5));
                            } else {
                                c0g7a.LIZIZ.put(effectId, Integer.valueOf(i5));
                            }
                        }
                        String resourceId = effect.getResourceId();
                        if (!TextUtils.isEmpty(resourceId)) {
                            c0g7a.LIZJ.put(resourceId, Integer.valueOf(i5));
                        }
                    }
                    i3 = i4;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
