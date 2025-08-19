package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageSnapshot;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.coroutines.Continuation;

/* renamed from: X.0GQV, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GQV extends InterfaceC383470Ety {
    void Ik0(AIGCUgcFusionToolsPageSnapshot aIGCUgcFusionToolsPageSnapshot);

    void Lz();

    MutableLiveData MD0();

    void Ok0();

    MutableLiveData T3();

    Object YY0(IMediaItem iMediaItem, Continuation<? super String> continuation);

    MutableLiveData cA();

    void dA(InspirationRecommendRequest inspirationRecommendRequest);

    Effect findEffectById(String str);

    void js(InterfaceC419650GQu interfaceC419650GQu, List<AigcPromptStruct> list);

    MutableLiveData rA0();

    MutableLiveData vf1();

    MutableLiveData zN();
}
