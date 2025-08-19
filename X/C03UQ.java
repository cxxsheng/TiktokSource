package X;

import Y.ACallableS29S0201000_1;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UQ implements InterfaceC709010Rkm<GenericEffectPanelModel> {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();

    @Override // X.InterfaceC709010Rkm
    public final int Zg(GenericEffectPanelModel genericEffectPanelModel) {
        GenericEffectPanelModel genericEffectPanelModel2 = genericEffectPanelModel;
        if (genericEffectPanelModel2 != null) {
            Integer num = this.LIZ.get(genericEffectPanelModel2.getEffectId());
            if (num == null && (TextUtils.isEmpty(genericEffectPanelModel2.LIZJ) || (num = this.LIZIZ.get(genericEffectPanelModel2.LIZJ)) == null)) {
                return -1;
            }
            return num.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC709010Rkm
    public final void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ.clear();
        this.LIZIZ.clear();
        Task.callInBackground(new ACallableS29S0201000_1(list, i, this, 0));
    }
}
