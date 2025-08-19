package X;

import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.callback.LocationUploadCallback;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21760919zI implements LocationUploadCallback {
    public final ByteLocationClientOption LIZ;
    public final long LIZIZ = System.currentTimeMillis();
    public final /* synthetic */ C21760619zF LIZJ;

    @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
    public final void onError(String str) {
        int i = this.LIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl WifiCellLocationCallback onError status:");
        sb.append(i);
        sb.append("--errorMsg:");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb));
        if (i != 3 && i != 1) {
            Logger.i("ByteLocationManagerImpl: WifiCellLocationCallback onError! The status is %s ", this.LIZ.LIZ());
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ByteLocationManagerImpl: WifiCellLocationCallback onError! The status is：");
        sb2.append(this.LIZ.LIZ());
        sb2.append("--the message is：");
        sb2.append(str);
        Logger.i(StringBuilderCache.release(sb2));
        this.LIZJ.getClass();
        this.LIZJ.LIZIZ.LIZLLL(new BDLocationException(str, "ByteLocation", "70"));
        this.LIZJ.LIZIZ(this.LIZ);
    }

    public C21760919zI(C21760619zF c21760619zF, ByteLocationClientOption byteLocationClientOption) {
        this.LIZJ = c21760619zF;
        this.LIZ = byteLocationClientOption;
    }

    @Override // com.bytedance.bdlocation.callback.LocationUploadCallback
    public final void onSuccess(LocationResp locationResp, boolean z) {
        BDLocation bDLocationLocationResultToBDLocation;
        String address;
        if (locationResp == null) {
            Logger.i("ByteLocationManagerImpl: WifiCellLocationCallback onError");
            this.LIZJ.getClass();
            this.LIZJ.LIZIZ.LIZLLL(new BDLocationException("analysis locInfoRsp error:resp is null", "ByteLocation", "70"));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteLocationManagerImpl getLocation intervalTime:");
        sb.append(System.currentTimeMillis() - this.LIZIZ);
        Logger.i(StringBuilderCache.release(sb));
        int i = this.LIZ.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ByteLocationManagerImpl WifiCellLocationCallback onSuccess:");
        sb2.append(i);
        Logger.i(StringBuilderCache.release(sb2));
        if (i != 3 && i != 1 && i != 2) {
            Logger.i("ByteLocationManagerImpl: WifiCellLocationCallback onSuccess. The status is %s ", this.LIZ.LIZ());
            return;
        }
        this.LIZ.LIZJ = 6;
        Logger.i("ByteLocationManagerImpl: WifiCellLocationCallback onSuccess. The status is %s ", this.LIZ.LIZ());
        LocInfoRspData locInfoRsp = LocationUtil.parseLocInfoRsp(locationResp);
        if (locInfoRsp != null) {
            this.LIZJ.getClass();
            bDLocationLocationResultToBDLocation = LocationUtil.locationResultToBDLocation(new BDLocation("network", "ByteLocation"), locInfoRsp.location);
            if (bDLocationLocationResultToBDLocation != null) {
                bDLocationLocationResultToBDLocation.setLocInfoRsp(locInfoRsp);
                bDLocationLocationResultToBDLocation.setRecommendWifiResults(z);
            }
        } else {
            bDLocationLocationResultToBDLocation = null;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ByteLocationManagerImpl: WifiCellLocationCallback onSuccess. The geocodeLocation is ");
        if (bDLocationLocationResultToBDLocation == null) {
            address = "";
        } else {
            address = bDLocationLocationResultToBDLocation.getAddress();
        }
        sb3.append(address);
        Logger.i(StringBuilderCache.release(sb3));
        if (bDLocationLocationResultToBDLocation != null) {
            this.LIZJ.LIZIZ.LIZJ(bDLocationLocationResultToBDLocation);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ByteLocationManagerImpl: WifiCellLocationCallback onError:");
            sb4.append(locationResp.toString());
            Logger.i(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("analysis locInfoRsp error:");
            sb5.append(locationResp.toString());
            String strRelease = StringBuilderCache.release(sb5);
            this.LIZJ.getClass();
            this.LIZJ.LIZIZ.LIZLLL(new BDLocationException(strRelease, "ByteLocation", "70"));
        }
        this.LIZJ.LIZIZ(this.LIZ);
    }
}
