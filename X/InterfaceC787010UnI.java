package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0UnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC787010UnI {
    boolean LIZ();

    @Deprecated(message = "推荐使用 checkSingleLiveStatus")
    Disposable LIZIZ(String str, int i, String str2, String str3, String str4, String str5, String str6, Function1<? super UserLiveStatus, Unit> function1, Function1<? super Throwable, Unit> function12, String str7, boolean z);

    void LIZJ(List<? extends Aweme> list);

    void LIZLLL(LiveStateRequest liveStateRequest);

    int LJ(Aweme aweme, String str);

    Disposable LJFF(String str, String str2, String str3, String str4, String str5, String str6, String str7, Function1 function1, Function1 function12, String str8);

    LiveStateApi LJI();

    Disposable LJII(C938770aQa c938770aQa, Function1<? super UserLiveStatus, Unit> function1, Function1<? super Throwable, Unit> function12);

    void LJIIJ(int i, long j);
}
