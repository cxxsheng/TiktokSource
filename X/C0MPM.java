package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MPM {
    @JvmStatic
    public static SharePackage LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType(type);
        return new SharePackage(builder);
    }
}
