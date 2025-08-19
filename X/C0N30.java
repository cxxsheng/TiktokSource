package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.shopping.mall.homepage.tools.MallRouteManageProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N30, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N30 implements C0N31 {
    public static final C0N30 LIZIZ = new C0N30();
    public final /* synthetic */ MallRouteManageProxy LIZ = new MallRouteManageProxy();

    @Override // X.C0N31
    public final boolean LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.LIZ.LIZ(uri);
    }

    @Override // X.C0N31
    public final void LIZIZ(Context context, String str, Map<String, Object> map) {
        this.LIZ.LIZIZ(context, str, map);
    }

    @Override // X.C0N31
    public final boolean LIZJ(Context activity, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZJ(activity, uri, z);
    }

    @Override // X.C0N31
    public final void openSchemaWithAnimation(Context context, String str, Bundle animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.LIZ.openSchemaWithAnimation(context, str, animation);
    }
}
