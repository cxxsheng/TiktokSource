package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0GLR, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GLR extends C0RVP {
    void changeSlipData(List<? extends SlipEffect> list);

    void closeSlideSlip(int i, SlipBottomStatus slipBottomStatus, Function0 function0, boolean z, boolean z2);

    void dealChooseEffect(SlipEffect slipEffect, Effect effect, String str, Function1<? super Boolean, Unit> function1, boolean z);

    int getCurrentChooseIndex();

    void hideCenterEffectTitle(int i, boolean z);

    void removeDownloadTaskStateCache(String str);

    void scrollGeneralEntrance(List<? extends SlipEffect> list, SlipEffect slipEffect, Effect effect, int i, boolean z, boolean z2, String str, boolean z3);

    void setCurrentChooseEffect(SlipEffect slipEffect);

    void showSlideSlip(boolean z, int i, SlipBottomStatus slipBottomStatus, boolean z2, boolean z3, Function0<Unit> function0);

    void updateIndexedData(SlipEffect slipEffect, int i);

    void updateSlideToolView(Effect effect, boolean z);
}
