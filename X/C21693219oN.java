package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693219oN extends C21712719rW {
    public static final C21693219oN LIZIZ = new C21693219oN();

    public C21693219oN() {
        super("luna");
    }

    public final void LJ(String dialogClass, String page, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(dialogClass, "dialogClass");
        Intrinsics.checkNotNullParameter(page, "page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dialogClass);
        sb.append(" - DialogCrash");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", page);
        LIZIZ(strRelease, jSONObject, th);
    }
}
