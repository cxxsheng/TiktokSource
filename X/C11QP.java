package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11QP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11QP {
    public final Context LIZ;
    public final C19545211Sd LIZIZ;
    public final JSONObject LIZJ;

    public C11QP(Context context, C19545211Sd downloadInfo, JSONObject downloadInfoParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(downloadInfoParams, "downloadInfoParams");
        this.LIZ = context;
        this.LIZIZ = downloadInfo;
        this.LIZJ = downloadInfoParams;
    }
}
