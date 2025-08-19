package X;

import Y.ACallableS29S0201000_1;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UP implements InterfaceC709010Rkm<Effect> {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();

    @Override // X.InterfaceC709010Rkm
    public final int Zg(Effect effect) {
        Effect effect2 = effect;
        if (effect2 != null) {
            Integer num = this.LIZ.get(effect2.getEffectId());
            if (num == null && (TextUtils.isEmpty(effect2.getResourceId()) || (num = this.LIZIZ.get(effect2.getResourceId())) == null)) {
                return -1;
            }
            return num.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC709010Rkm
    public final void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (i == 0) {
            this.LIZ.clear();
            this.LIZIZ.clear();
        }
        Task.callInBackground(new ACallableS29S0201000_1(list, i, this, 2));
    }
}
