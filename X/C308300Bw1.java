package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308300Bw1 {
    public static final C308300Bw1 LIZ = new C308300Bw1();

    public final void LIZIZ(Context context, ILinkPlayerInfoBridge userInfo, IRoom room, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(room, "room");
        IBaseUser user = userInfo.getUser();
        Intrinsics.checkNotNull(user);
        HashMap map = new HashMap();
        getClass();
        LIZ(context, user, room, z, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r12, com.bytedance.android.live.base.model.user.IBaseUser r13, com.bytedance.android.livesdkapi.depend.model.live.IRoom r14, boolean r15, java.util.Map r16) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C308300Bw1.LIZ(android.content.Context, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean, java.util.Map):void");
    }
}
