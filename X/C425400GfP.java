package X;

import android.content.Context;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425400GfP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context context, String entry, final RecordConfig recordConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(recordConfig, "recordConfig");
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncServiceWithActivity(context, entry, new SimpleServiceLoadCallback() { // from class: X.0GfO
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().startRecord(context, recordConfig);
            }
        });
    }
}
