package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.190G, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190G {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(InterfaceC877700YOn interfaceC877700YOn, String downloadStatus) {
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        if (interfaceC877700YOn != null) {
            interfaceC877700YOn.sendEvent("mannor.onDownloadStatus", new JSONObject().put("downloadStatus", downloadStatus));
        }
    }
}
