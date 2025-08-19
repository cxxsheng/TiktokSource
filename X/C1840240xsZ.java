package X;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840240xsZ {
    public static final boolean LIZ(SharePackage sharePackage) {
        String itemType;
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        return Intrinsics.areEqual(itemType, "share_by_single");
    }
}
