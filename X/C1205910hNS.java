package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.AiQueryCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205910hNS {
    public static final /* synthetic */ int LIZ = 0;

    public static AiQueryCardState LIZ(boolean z, SearchAiQueryData searchAiQueryData) {
        AiCardClientDataHolder localData;
        if (searchAiQueryData != null && (localData = searchAiQueryData.getLocalData()) != null && z) {
            QueryState queryState = localData.n;
            if (queryState == QueryState.LOADING) {
                return AiQueryCardState.LOADING;
            }
            if (queryState == QueryState.ERROR && Intrinsics.areEqual(localData.s, Boolean.TRUE)) {
                return AiQueryCardState.ERROR;
            }
            if (Intrinsics.areEqual(localData.s, Boolean.TRUE) && localData.n != QueryState.STREAMING) {
                return AiQueryCardState.EMPTY;
            }
            return AiQueryCardState.SUCCESS;
        }
        return AiQueryCardState.SUCCESS;
    }
}
