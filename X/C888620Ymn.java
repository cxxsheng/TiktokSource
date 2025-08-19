package X;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C888620Ymn implements InterfaceC1184650gpA {
    public final /* synthetic */ SearchDataHandleModule LIZ;

    @Override // X.InterfaceC1184650gpA
    public final Executor LIZ() {
        Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
        return UI_THREAD_EXECUTOR;
    }

    public C888620Ymn(SearchDataHandleModule searchDataHandleModule) {
        this.LIZ = searchDataHandleModule;
    }

    @Override // X.InterfaceC1184650gpA
    public void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (result instanceof C898510Z6o) {
            C898510Z6o c898510Z6o = (C898510Z6o) result;
            if (c898510Z6o != null) {
                c898510Z6o.f = requestParams;
            }
            this.LIZ.K0(requestType, responseType, (C898510Z6o) result);
        }
    }
}
