package X;

import android.net.Uri;
import com.bytedance.forest.utils.UriParserKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0pnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529450pnI extends C1529460pnJ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1529450pnI(String eventName, Uri uri) throws JSONException {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "group");
        C1529440pnH c1529440pnH = new C1529440pnH();
        c1529440pnH.LIZ(strSafeGetQueryParameter, "group");
        c1529440pnH.LIZ(uri.toString(), "url");
    }
}
