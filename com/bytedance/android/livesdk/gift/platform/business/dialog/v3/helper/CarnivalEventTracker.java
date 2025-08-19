package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper;

import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C20936016pX;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642330sjM;
import X.InterfaceC1649530suy;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class CarnivalEventTracker implements C07VH {
    public final InterfaceC1642330sjM a;
    public final InterfaceC1649530suy b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.b.ou().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 316), 168)), this.c);
        RxUtilKt.LIZIZ(this.b.xv().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 317), 168)), this.c);
        RxUtilKt.LIZIZ(this.b.bw().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 318), 168)), this.c);
        RxUtilKt.LIZIZ(this.b.H01().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 319), 168)), this.c);
    }

    public static void LIZIZ(C1148680ft9 c1148680ft9) {
        c1148680ft9.LIZ("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
    }

    public final void LIZ(C1148680ft9 c1148680ft9) {
        String str;
        if (this.a.isAnchor()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1148680ft9.LIZ("is_anchor", str);
    }

    public final void LIZJ(C1148580fsz c1148580fsz) {
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.DRAWER_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
    }

    public CarnivalEventTracker(InterfaceC1642330sjM roomDataService, InterfaceC1649530suy carnivalInRoomMessageService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(carnivalInRoomMessageService, "carnivalInRoomMessageService");
        this.a = roomDataService;
        this.b = carnivalInRoomMessageService;
        this.c = new CompositeDisposable();
    }
}
