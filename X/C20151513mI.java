package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import org.json.JSONException;

/* renamed from: X.13mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20151513mI implements InterfaceC20151613mJ {
    public final void LIZ(int i, int i2, boolean z) throws JSONException {
        C20123313hk.LJFF(3);
        Bundle bundle = new Bundle();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("弱网信息更改信号接收：enterType：");
        sb.append(z ? 1 : 0);
        sb.append("enteringTime：");
        sb.append(i2);
        sb.append("leavingTime：");
        sb.append(i);
        C20123313hk.LJI(StringBuilderCache.release(sb));
        bundle.putInt("type", z ? 1 : 0);
        bundle.putInt("enteringTime", i2);
        bundle.putInt("leavingTime", i);
        NetworkDancer.LIZIZ().LJ(bundle);
    }
}
