package X;

import com.ss.android.downloadad.api.download.AdDownloadModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.11ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19570811ap {
    public static final C19724211zZ LIZ = new C19724211zZ();

    @JvmStatic
    public static final void LIZ(InterfaceC19571411av interfaceC19571411av, AdDownloadModel downloadModel) {
        String strLIZJ;
        boolean zLIZLLL;
        long id;
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        String strLIZIZ = null;
        if (interfaceC19571411av != null) {
            strLIZJ = interfaceC19571411av.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (interfaceC19571411av != null) {
            zLIZLLL = interfaceC19571411av.LIZLLL();
            strLIZIZ = interfaceC19571411av.LIZIZ();
        } else {
            zLIZLLL = false;
        }
        if (!downloadModel.isAd() && strLIZIZ != null && strLIZIZ.length() > 0) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ);
            if (longOrNull != null) {
                id = longOrNull.longValue();
            } else {
                id = downloadModel.getId();
            }
            downloadModel.setId(id);
        }
        if (zLIZLLL) {
            downloadModel.setIgnoreIntercept(true);
        }
        if (strLIZJ != null && strLIZJ.length() > 0) {
            downloadModel.setComplianceData(strLIZJ);
        }
    }
}
