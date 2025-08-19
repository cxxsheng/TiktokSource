package X;

import O.O;
import Y.AObjectS52S0000000_50;
import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1FiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318361FiB {
    public static final C2318371FiC LIZ = new Object() { // from class: X.1FiC
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FiC] */
    static {
        new C385940Exx(new AObjectS52S0000000_50(33));
    }

    public static final Object LIZ(String path) throws IOException {
        if (!StringsKt__StringsJVMKt.startsWith$default(path, "files", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(path, "font", false, 2, null)) {
            throw new IllegalArgumentException(O.C("Invalid resource path: ", path, ", only files and font resources are supported"));
        }
        Context context = C803400VWt.LIZ;
        if (context != null) {
            AssetManager assets = context.getAssets();
            Intrinsics.checkNotNullParameter(path, "path");
            InputStream inputStreamOpen = assets.open(O.C("composeResources/", path));
            try {
                Intrinsics.checkNotNull(inputStreamOpen);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpen);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return bytes;
            } finally {
            }
        } else {
            throw new IllegalStateException("Make sure call org.jetbrains.compose.resources.initResourceContext to init compose resource context");
        }
    }
}
