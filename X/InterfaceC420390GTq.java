package X;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.inspire.InspireLogicApi;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import java.util.List;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0GTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC420390GTq extends InspireLogicApi, InterfaceC383470Ety {
    boolean DY0();

    C0GWO Ea0();

    List<InspireCategory> F20();

    void MQ0();

    String X61();

    void Zv0(FetchPortraitScene fetchPortraitScene, CoroutineScope coroutineScope);

    LiveData<AiPortraitModelListResponse> gO0();

    String getCreationId();

    void hX0();

    LiveData<Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse>> i50();

    InspireRVFetcher lB();

    void v60();
}
