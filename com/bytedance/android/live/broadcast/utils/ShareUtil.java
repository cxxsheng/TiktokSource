package com.bytedance.android.live.broadcast.utils;

import X.C1463590o54;
import X.C1484690od6;
import X.C189F;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class ShareUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(C1484690od6 c1484690od6) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        if (c1484690od6 != null) {
            long j = c1484690od6.LIZLLL;
            C189F.LJII(10, String.valueOf(j), "share", c1484690od6.LIZIZ, Boolean.valueOf(c1484690od6.LJFF));
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(c1484690od6, 281);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                return ((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).sendLiveAppointment(j, currentUserIdStr).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(aLambdaS914S0100000_30, (Function1<? super C1463590o54, Unit>) 282), 161));
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1484160ocF LIZIZ(java.lang.String r16, X.C1484690od6 r17, int r18) {
        /*
            Method dump skipped, instructions count: 700
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.ShareUtil.LIZIZ(java.lang.String, X.0od6, int):X.0ocF");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C1430760nE7 r19, X.C289810BHk r20, java.util.ArrayList r21, android.content.Context r22, int r23) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.ShareUtil.LIZJ(X.0nE7, X.0BHk, java.util.ArrayList, android.content.Context, int):void");
    }
}
