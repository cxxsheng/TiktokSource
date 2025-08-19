package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* renamed from: X.0ZW2, reason: invalid class name */
/* loaded from: classes16.dex */
public interface C0ZW2 {
    Observable<Unit> FE();

    InterfaceC1162204Zt<? extends Boolean> GR0();

    Observable<Unit> Ha0();

    FeedbackHideCode L11();

    void LA0();

    Observable<Integer> Mg0();

    InterfaceC1162204Zt<? extends Boolean> ND();

    void OA0();

    void UJ(FeedbackHideCode feedbackHideCode);

    List<Pair<String, BaseStatefulMethod.Provider>> ay();

    String getLynxUrl();

    String getWebUrl();

    void q40(DataCenter dataCenter);

    void ru(FeedItem feedItem);

    void s90(boolean z);

    Observable<Unit> vx();

    InterfaceC1162704Zy<? extends FeedItem> wM0();

    InterfaceC1702306eo<C0ZW3> xd0();
}
