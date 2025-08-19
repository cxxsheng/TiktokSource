package X;

import Y.ACallableS32S0201000_36;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825700xV7 implements InterfaceC709010Rkm<GenericEffectPanelModel> {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZJ = new HashMap<>();

    @Override // X.InterfaceC709010Rkm
    public final int Zg(GenericEffectPanelModel genericEffectPanelModel) {
        Integer num;
        GenericEffectPanelModel genericEffectPanelModel2 = genericEffectPanelModel;
        if (genericEffectPanelModel2 != null) {
            if (Intrinsics.areEqual(genericEffectPanelModel2.LJII, "used")) {
                Integer num2 = this.LIZ.get(genericEffectPanelModel2.getEffectId());
                if (num2 != null) {
                    return num2.intValue();
                }
            } else if (Intrinsics.areEqual(genericEffectPanelModel2.LJII, "favorite")) {
                Integer num3 = this.LIZIZ.get(genericEffectPanelModel2.getEffectId());
                if (num3 != null) {
                    return num3.intValue();
                }
            } else {
                Integer num4 = this.LIZ.get(genericEffectPanelModel2.getEffectId());
                if (num4 != null) {
                    return num4.intValue();
                }
                Integer num5 = this.LIZIZ.get(genericEffectPanelModel2.getEffectId());
                if (num5 != null) {
                    return num5.intValue();
                }
            }
            if (!TextUtils.isEmpty(genericEffectPanelModel2.LIZJ) && (num = this.LIZJ.get(genericEffectPanelModel2.LIZJ)) != null) {
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC709010Rkm
    public final void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (i == 0) {
            this.LIZIZ.clear();
            this.LIZJ.clear();
            this.LIZ.clear();
        }
        Task.callInBackground(new ACallableS32S0201000_36(i, list, this, 3));
    }
}
