package X;

import android.view.View;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0hNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1206070hNi {
    SearchAiQueryData LIZ();

    C1200530hEm LIZLLL();

    InterfaceC1208200hR9 LJII();

    boolean LJIJJ(boolean z);

    ICachalotCard LJJIII(FeedStructModel feedStructModel);

    C1201570hGS LJJIIJZLJL();

    FeedStructModel LJJIJL(Function1<? super FeedStructModel, Boolean> function1);

    C1203130hIy LJJIJLIJ();

    AiQueryCardState LJJIL();

    @Deprecated(message = "仅 AI 搜主 bot 老框架可使用")
    SearchAiViewModel LJJJ();

    @Deprecated(message = "目前是通过 Activity 获取，仅 AI 搜主 bot 可使用，详见 [AiCommonAbilityViewModel.getViewModel(activity)]")
    C1205140hMD LJJJJIZL();

    void LJJL(View view);
}
