package X;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectSource;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.functions.Function5;

/* renamed from: X.0xVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1826070xVi extends InterfaceC383470Ety {
    void Df0(Function5<? super Long, ? super Long, ? super String, ? super Effect, ? super Boolean, Integer> function5);

    IGenericEffectRepository Il0();

    BaseStickerModule RM();

    C431750Gpe Vk();

    List<Effect> WQ(C709000Rkl<GenericEffectPanelModel> c709000Rkl);

    IGenericEffectDataManager fp0();

    C0GU1 getEffectPlatform();

    IGenericEffectSource getEffectSource();

    boolean nC0(GenericEffectPanelModel genericEffectPanelModel);

    C0RWK vQ0();

    InterfaceC708950Rkg wd0();

    boolean x4(Effect effect);

    InterfaceC691960QyN z();
}
