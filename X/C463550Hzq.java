package X;

import com.bytedance.user.engagement.hw.search.donate.model.ServerCommandType;

/* renamed from: X.0Hzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C463550Hzq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ServerCommandType.values().length];
        iArr[ServerCommandType.RequestServer.ordinal()] = 1;
        iArr[ServerCommandType.DeleteAll.ordinal()] = 2;
        iArr[ServerCommandType.DeleteItem.ordinal()] = 3;
        LIZ = iArr;
    }
}
