package X;

import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;

/* renamed from: X.0bYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982360bYt {
    public static ICommonResourceAbility.DialogVoidType LIZ(int i) {
        ICommonResourceAbility.DialogVoidType dialogVoidType = ICommonResourceAbility.DialogVoidType.COLD_START;
        if (i != dialogVoidType.getCode()) {
            ICommonResourceAbility.DialogVoidType dialogVoidType2 = ICommonResourceAbility.DialogVoidType.NONE;
            if (i != dialogVoidType2.getCode()) {
                return ICommonResourceAbility.DialogVoidType.NORMAL;
            }
            return dialogVoidType2;
        }
        return dialogVoidType;
    }
}
