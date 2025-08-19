package X;

import android.content.Context;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.EcImgDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540160L0h {
    public static final /* synthetic */ int LIZ = 0;

    public static EcImgDescriptor LIZ(Context context, C528780Khl asset) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(asset, "asset");
        String strLIZLLL = asset.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            String str = asset.LIZIZ;
            String strLIZLLL2 = asset.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL2);
            return new EcImgDescriptor(context, str, strLIZLLL2);
        }
        return null;
    }

    public static EcImgDescriptor LIZIZ(Context context, String assetId, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        if (str != null && str.length() != 0) {
            return new EcImgDescriptor(context, assetId, str);
        }
        return null;
    }
}
