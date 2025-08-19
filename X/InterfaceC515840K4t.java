package X;

import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0K4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC515840K4t {
    void insertOrUpdateSessionData(AbstractC1860600yPP abstractC1860600yPP, UpdateConversationInfo updateConversationInfo, TraceLog traceLog);

    void onDeleteExternalInteract(String str, TraceLog traceLog);

    void onDeleteSessionData(AbstractC1860600yPP abstractC1860600yPP, TraceLog traceLog);

    void onQuerySessionData(Map<String, AbstractC1860600yPP> map, TraceLog traceLog);

    void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog);

    void onUpdateExternalInteract(AbstractC1861480yQp abstractC1861480yQp, TraceLog traceLog);
}
