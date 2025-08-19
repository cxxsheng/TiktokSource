package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842750Wv0 implements InterfaceC842860WvB {
    @Override // X.InterfaceC842860WvB
    public final String LIZ(String str) {
        if (str == null || TextUtils.isEmpty(str) || Intrinsics.areEqual("null", str) || Intrinsics.areEqual("0", str)) {
            return "";
        }
        return str;
    }
}
