package X;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;

/* renamed from: X.0nGf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1432340nGf {
    void A4(String str, InterfaceC415360GAh interfaceC415360GAh);

    void B4(String str, IFetchEffectListener iFetchEffectListener);

    void C4(String str);

    void D4(List<String> list, IFetchEffectListListener iFetchEffectListListener);

    void E4(InterfaceC1435540nLp interfaceC1435540nLp, Sticker sticker, String str);

    void F4(String str, InterfaceC1436400nND interfaceC1436400nND);

    void G4(String str, InterfaceC1436400nND interfaceC1436400nND, boolean z, boolean z2);

    boolean H4(Sticker sticker);

    void I4(boolean z, String str, Sticker sticker);

    void J4(String str, String str2, int i, C1432300nGb c1432300nGb);

    boolean K4(Sticker sticker, String str);

    void L4(String str);

    void LIZIZ(String str, String str2, IUpdateTagListener iUpdateTagListener);

    EffectCategoryResponse M4(String str);

    void N4(String str);

    boolean x4(Effect effect);

    void y4(String str, String str2, IIsTagNeedUpdatedListener iIsTagNeedUpdatedListener);

    void z4(String str, int i, C1432280nGZ c1432280nGZ);
}
