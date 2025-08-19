package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0seQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639270seQ {
    public static final String LIZ(IBaseUser iBaseUser) {
        String idString;
        if (iBaseUser != null && (idString = iBaseUser.getIdString()) != null && idString.length() > 0 && !Intrinsics.areEqual(idString, "0")) {
            return idString;
        }
        return null;
    }
}
