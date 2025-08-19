package X;

import android.os.Message;
import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.LocationUploadCallback;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21760819zH implements LocationUploadCallback {
    public final ByteLocationClientOption LIZ;
    public final BDLocation LIZIZ;
    public final /* synthetic */ C21760619zF LIZJ;

    @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
    public final void onError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl: BatterySavingLocationCallback onError! The message is ");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb));
        this.LIZJ.getClass();
        this.LIZJ.LIZIZ.LIZLLL(new BDLocationException(str, "ByteLocation", "70"));
    }

    @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
    public final void onSuccess(LocationResp locationResp, boolean z) {
        BDLocation bDLocationLocationResultToBDLocation;
        if (locationResp == null) {
            Logger.i("ByteLocationManagerImpl: BatterySavingLocationCallback onError");
            this.LIZJ.getClass();
            this.LIZJ.LIZIZ.LIZLLL(new BDLocationException("analysis locInfoRsp error:resp is null", "ByteLocation", "70"));
            return;
        }
        Logger.i("BatterySavingLocationCallback onSuccess");
        LocInfoRspData locInfoRsp = LocationUtil.parseLocInfoRsp(locationResp);
        if (locInfoRsp != null) {
            bDLocationLocationResultToBDLocation = LocationUtil.locationResultToBDLocation(this.LIZIZ, locInfoRsp.location);
            if (bDLocationLocationResultToBDLocation != null) {
                bDLocationLocationResultToBDLocation.setLocInfoRsp(locInfoRsp);
                bDLocationLocationResultToBDLocation.setRecommendWifiResults(z);
            }
        } else {
            bDLocationLocationResultToBDLocation = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl: BatterySavingLocationCallback onSuccess. The geocodeLocation is ");
        sb.append(bDLocationLocationResultToBDLocation);
        Logger.i(StringBuilderCache.release(sb));
        this.LIZJ.LIZIZ.LIZJ(bDLocationLocationResultToBDLocation);
        if (!this.LIZ.LJIIJJI) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ByteLocationManagerImpl: BatterySavingLocationCallback is continuous location. The interval is ");
            sb2.append(this.LIZ.LIZ);
            Logger.i(StringBuilderCache.release(sb2));
            sendMessageDelayed(Message.obtain(this.LIZJ.LIZLLL, 1, this.LIZ), this.LIZ.LIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("performNextLocationIfNecessary interval:");
            sb3.append(this.LIZ.LIZ);
            Logger.i(StringBuilderCache.release(sb3));
        }
    }

    public C21760819zH(C21760619zF c21760619zF, ByteLocationClientOption byteLocationClientOption, BDLocation bDLocation) {
        this.LIZJ = c21760619zF;
        this.LIZ = byteLocationClientOption;
        this.LIZIZ = bDLocation;
    }
}
