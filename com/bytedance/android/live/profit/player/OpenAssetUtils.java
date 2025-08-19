package com.bytedance.android.live.profit.player;

import X.C1486800ogV;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC1636030sZC;
import X.InterfaceC1636440sZr;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OpenAssetUtils {
    public final CompositeDisposable LIZ;
    public final long LIZIZ;

    public OpenAssetUtils(CompositeDisposable cd) {
        Intrinsics.checkNotNullParameter(cd, "cd");
        this.LIZ = cd;
        this.LIZIZ = 1L;
    }

    public static boolean LIZ(IBaseUser iBaseUser) {
        String idString = iBaseUser.getIdString();
        if (idString != null && idString.length() > 0 && Intrinsics.areEqual(iBaseUser.getIdString(), ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId())) {
            return true;
        }
        return false;
    }

    public final void LIZJ(IBaseUser triggerUser, String schema) {
        Intrinsics.checkNotNullParameter(triggerUser, "triggerUser");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.length() != 0 && LIZ(triggerUser)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preparing schema: schema=");
            sb.append(schema);
            ALogger.i("OpenAsset", StringBuilderCache.release(sb));
            String host = Uri.parse(schema).getHost();
            if (host != null && host.hashCode() == -98539011 && host.equals("webcast_profile")) {
                ALogger.i("OpenAsset", "is profile schema");
                ActivityUtil.LIZ.getClass();
                Activity activityLIZLLL = ActivityUtil.LIZLLL();
                if (activityLIZLLL == null) {
                    return;
                }
                RxUtilKt.LIZIZ(Observable.timer(this.LIZIZ, TimeUnit.SECONDS).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS157S1100000_32(activityLIZLLL, schema, 0), 49)), this.LIZ);
            }
        }
    }

    public final void LIZIZ(IBaseUser triggerUser, String schema) {
        Intrinsics.checkNotNullParameter(triggerUser, "triggerUser");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.length() != 0 && LIZ(triggerUser)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("opening schema: schema=");
            sb.append(schema);
            ALogger.i("OpenAsset", StringBuilderCache.release(sb));
            String host = Uri.parse(schema).getHost();
            if (host != null && host.hashCode() == -98539011 && host.equals("webcast_profile")) {
                ALogger.i("OpenAsset", "is profile schema");
                ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).ti1();
                return;
            }
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            if (activityLIZLLL == null || !((InterfaceC1636440sZr) C658270Pl8.LIZ(InterfaceC1636440sZr.class)).LLIIII(activityLIZLLL, schema)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("open schema failed: context=");
                sb2.append(activityLIZLLL);
                sb2.append(", schema=");
                sb2.append(schema);
                ALogger.e("OpenAsset", StringBuilderCache.release(sb2));
            }
        }
    }
}
