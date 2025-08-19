package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341930kuq extends SimpleServiceLoadCallback {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ Bundle LIZIZ;

    public C1341930kuq(Context context, Bundle bundle) {
        this.LIZ = context;
        this.LIZIZ = bundle;
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService service, long j) {
        Intrinsics.checkNotNullParameter(service, "service");
        service.uiService().recordService().startXEmojiFaceRecord(this.LIZ, this.LIZIZ);
    }
}
