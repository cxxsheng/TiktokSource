package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.annie.Annie;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Wp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839040Wp1 implements InterfaceC839050Wp2 {
    public static final C839040Wp1 LIZ = new C839040Wp1();

    @Override // X.InterfaceC839050Wp2
    public final boolean LJLJL(Context context, Uri uri, View view, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return ((InterfaceC839050Wp2) Annie.LJIIIZ(InterfaceC839050Wp2.class, "host")).LJLJL(context, uri, view, jSONObject);
    }
}
