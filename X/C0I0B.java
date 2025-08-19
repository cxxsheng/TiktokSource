package X;

import com.bytedance.user.engagement.sys.suggestion.helper.UgEvent;

/* renamed from: X.0I0B, reason: invalid class name */
/* loaded from: classes3.dex */
public /* synthetic */ class C0I0B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UgEvent.values().length];
        iArr[UgEvent.SwitchAccount.ordinal()] = 1;
        iArr[UgEvent.Login.ordinal()] = 2;
        iArr[UgEvent.Logout.ordinal()] = 3;
        LIZ = iArr;
    }
}
