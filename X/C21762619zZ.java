package X;

import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.callback.BDLocationCallback;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.19zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21762619zZ {
    public boolean LIZ;
    public LocationOption LIZIZ;
    public BDLocation LIZJ;
    public final List<BDLocationCallback> LIZLLL = new ArrayList();

    public final synchronized void LIZ() {
        String locateId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocateTrace.onLocateStop, locate id:");
        LocationOption locationOption = this.LIZIZ;
        if (locationOption == null) {
            locateId = "null";
        } else {
            locateId = locationOption.getLocateId();
        }
        sb.append(locateId);
        Logger.i(StringBuilderCache.release(sb));
        this.LIZIZ = null;
        this.LIZ = false;
        this.LIZJ = null;
    }
}
