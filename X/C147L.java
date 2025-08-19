package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feedliveshare.api.viewmodel.IFeedVoipShareViewModel;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedVoipShareViewModel$startSyncAwemeActivityInfo$2;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.147L, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147L extends ViewModel implements IFeedVoipShareViewModel {
    public static final /* synthetic */ int h = 0;
    public final CompositeDisposable a = new CompositeDisposable();
    public String b = "";
    public String c = "";
    public String d = "";
    public PthreadHandlerThreadV2 e;
    public TransmitHandler f;
    public FeedVoipShareViewModel$startSyncAwemeActivityInfo$2 g;

    public final Long Yk1() {
        String roomId;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && (roomId = anonymousClass1478.getRoomId()) != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(roomId);
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        TransmitHandler transmitHandler;
        super.onCleared();
        this.a.dispose();
        this.a.clear();
        FeedVoipShareViewModel$startSyncAwemeActivityInfo$2 feedVoipShareViewModel$startSyncAwemeActivityInfo$2 = this.g;
        if (feedVoipShareViewModel$startSyncAwemeActivityInfo$2 != null && (transmitHandler = this.f) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, feedVoipShareViewModel$startSyncAwemeActivityInfo$2);
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.e;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
        this.e = null;
        this.f = null;
        this.g = null;
    }

    public final boolean Zk1(String str) {
        List<String> listEmptyList;
        if (str != null) {
            AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
            if (anonymousClass1478 == null || (listEmptyList = anonymousClass1478.LJIILL()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (CollectionsKt___CollectionsKt.contains(listEmptyList, str) && !Intrinsics.areEqual(this.d, str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
