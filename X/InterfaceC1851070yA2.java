package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import java.util.List;

/* renamed from: X.0yA2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1851070yA2 {
    List<BaseInfo> getAdapterData();

    List<BaseInfo> getData();

    RecommendUserResponse getResponse();

    void handleAction(int i, Object obj);

    void refresh(boolean z, String str);

    void refreshAdapter(List<? extends BaseInfo> list, BaseInfo baseInfo, int i, boolean z, String str, int i2);

    void sortAndUpdate(RecommendUserResponse recommendUserResponse, boolean z, String str, int i);
}
