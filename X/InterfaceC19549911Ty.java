package X;

import android.content.Context;
import org.json.JSONObject;

/* renamed from: X.11Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19549911Ty {
    C19560511Ya LIZ(C11UM c11um, int i);

    void cancelDownload(boolean z, JSONObject jSONObject);

    long getDownloadAdId();

    String getDownloadTaskKey();

    long getLastWorkTime();

    boolean isBind();

    boolean isDownloadStarted();

    boolean onUnbind(int i);

    void resetHandlerInfo();

    C19560511Ya setContext(Context context);

    C19560511Ya setModelId(long j);
}
