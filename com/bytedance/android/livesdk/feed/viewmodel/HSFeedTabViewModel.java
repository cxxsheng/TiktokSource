package com.bytedance.android.livesdk.feed.viewmodel;

import X.C0BJH;
import X.C2284211EMe;
import X.C2284771EOi;
import X.InterfaceC2284591ENq;
import X.InterfaceC2284741EOf;
import X.InterfaceC805830VcY;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class HSFeedTabViewModel extends C0BJH {
    public final InterfaceC2284741EOf d;
    public final InterfaceC805830VcY<C2284211EMe> e;
    public final InterfaceC2284591ENq f;
    public final BehaviorSubject<List<C2284211EMe>> g;

    public HSFeedTabViewModel(InterfaceC2284741EOf feedTabRepository, InterfaceC805830VcY<C2284211EMe> tabListDiff, InterfaceC2284591ENq userCenter) {
        Intrinsics.checkNotNullParameter(feedTabRepository, "feedTabRepository");
        Intrinsics.checkNotNullParameter(tabListDiff, "tabListDiff");
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.d = feedTabRepository;
        this.e = tabListDiff;
        this.f = userCenter;
        BehaviorSubject<List<C2284211EMe>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.g = behaviorSubjectCreate;
        Yk1(userCenter.currentUserStateChange().map(new AFunctionS480S0100000_49(AFLambdaS390S0000000_32.get$arr$(114), 7)).LJIILJJIL(new C2284771EOi(AFLambdaS390S0000000_32.get$arr$(115))).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 116), 66), new AConsumerS136S0100000_49((Function1) AFLambdaS358S0000000_6.get$arr$(215), 66)));
        if (TabRequestOptHelper.canRequestTabForEnterTabPage()) {
            Yk1(feedTabRepository.LIZIZ(FeedTabMonitor.Action.TRIGGER_ACTION_OPEN_TAB_PAGE).subscribe(new AConsumerS136S0100000_49((Function1) AFLambdaS388S0000000_30.get$arr$(294), 66), new AConsumerS136S0100000_49((Function1) AFLambdaS401S0000000_42.get$arr$(8), 66)));
        }
        TabRequestOptHelper.hasOpenedTabPageForSession = true;
    }
}
