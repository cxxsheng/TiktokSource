package X;

import android.app.Activity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.1Drs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273411Drs extends C2273441Drv {
    public final /* synthetic */ C2273371Dro LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ String[] LIZJ;
    public final /* synthetic */ C0WW4 LIZLLL;

    public final void LIZ(String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPermissions use ezpermission; onPermissionDenied called,grantedList=");
        sb.append(Arrays.toString(strArr));
        ALogger.i("PermissionFragment", StringBuilderCache.release(sb));
        this.LIZ.LIZJ();
    }

    public C2273411Drs(C2273371Dro c2273371Dro, Activity activity, String[] strArr, C0WW4 c0ww4) {
        this.LIZ = c2273371Dro;
        this.LIZIZ = activity;
        this.LIZJ = strArr;
        this.LIZLLL = c0ww4;
    }
}
