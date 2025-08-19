package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.AvAdjustTemplate;
import com.bytedance.android.live.effect.avadjust.AvAdjustViewModel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437490nOy {
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Map<Long, Float> LJFF = new LinkedHashMap();
    public final AvAdjustViewModel LIZ;
    public final List<AvAdjustTemplate.AvAdjustContentType> LIZIZ;
    public final List<C1437410nOq> LIZJ;

    public final void LIZIZ() {
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).add(AvAdjustTemplate.AvAdjustContentType.COLOR_ADJUST);
        if (LJ || (!this.LIZJ.isEmpty())) {
            ((ArrayList) this.LIZIZ).add(AvAdjustTemplate.AvAdjustContentType.LENS);
        }
        this.LIZ.a.setValue(new AvAdjustTemplate(this.LIZIZ));
    }

    public final void LIZ(List<Sticker> list) {
        float fFloatValue;
        float f;
        ((ArrayList) this.LIZJ).clear();
        if (LJ) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1437470nOw("关闭", 0.0f));
            arrayList.add(new C1437470nOw("开启", 1.0f));
            if (C629380Ofd.LIZ) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ((ArrayList) this.LIZJ).add(new C1437410nOq(0, null, new C1484910odS(), "防抖", arrayList, f));
        }
        if (list != null) {
            for (Sticker sticker : list) {
                ArrayList arrayList2 = new ArrayList();
                Float f2 = (Float) ((LinkedHashMap) LJFF).get(Long.valueOf(sticker.getId()));
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                ((ArrayList) this.LIZJ).add(new C1437410nOq(1, sticker, sticker.getIcon(), sticker.getName(), arrayList2, fFloatValue));
            }
        }
        ((LiveData) this.LIZ.b.getValue()).setValue(this.LIZJ);
    }

    public C1437490nOy(AvAdjustViewModel avAdjustViewModel, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(avAdjustViewModel, "avAdjustViewModel");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = avAdjustViewModel;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }
}
