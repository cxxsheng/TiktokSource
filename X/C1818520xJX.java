package X;

import com.bytedance.android.xrsdk.api.model.XrFromPage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818520xJX {
    public static final XrFromPage LIZ(String str) {
        XrFromPage xrFromPage = XrFromPage.PERSONAL;
        if (!Intrinsics.areEqual(str, xrFromPage.getValue())) {
            XrFromPage xrFromPage2 = XrFromPage.GROUP;
            if (!Intrinsics.areEqual(str, xrFromPage2.getValue())) {
                return XrFromPage.FEED;
            }
            return xrFromPage2;
        }
        return xrFromPage;
    }
}
