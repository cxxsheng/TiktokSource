package com.byted.mgl.merge.service.model;

import android.location.Location;
import android.os.Build;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpLocation extends Location implements Cloneable {
    public final String TAG;
    public String address;
    public String city;
    public String cityCode;
    public String country;
    public String countryCode;
    public String district;
    public String districtCode;
    public String errorCode;
    public String errorMsg;
    public int mLocType;
    public int mRawImplStatusCode;
    public int mStatusCode;
    public String name;
    public String province;
    public String provinceCode;

    public String getAddress() {
        return this.address;
    }

    public String getCity() {
        return this.city;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getCountry() {
        return this.country;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getDistrict() {
        return this.district;
    }

    public String getDistrictCode() {
        return this.districtCode;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public int getLocType() {
        return this.mLocType;
    }

    public String getName() {
        return this.name;
    }

    public String getProvince() {
        return this.province;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public int getRawImplStatusCode() {
        return this.mRawImplStatusCode;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public float getHorizontalAccuracy() {
        return getAccuracy();
    }

    @Override // android.location.Location
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TMALocation{mStatusCode=");
        sb.append(this.mStatusCode);
        sb.append(", mRawImplStatusCode=");
        sb.append(this.mRawImplStatusCode);
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", address='");
        sb.append(this.address);
        sb.append('\'');
        sb.append(", country='");
        sb.append(this.country);
        sb.append('\'');
        sb.append(", countryCode='");
        sb.append(this.countryCode);
        sb.append('\'');
        sb.append(", province='");
        sb.append(this.province);
        sb.append('\'');
        sb.append(", provinceCode='");
        sb.append(this.provinceCode);
        sb.append('\'');
        sb.append(", city='");
        sb.append(this.city);
        sb.append('\'');
        sb.append(", cityCode='");
        sb.append(this.cityCode);
        sb.append('\'');
        sb.append(", district='");
        sb.append(this.district);
        sb.append('\'');
        sb.append(", districtCode='");
        sb.append(this.districtCode);
        sb.append('\'');
        sb.append(", mLocType=");
        sb.append(this.mLocType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public JSONObject toJson() throws JSONException {
        float verticalAccuracyMeters;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("provider", getProvider());
            jSONObject.putOpt("latitude", Double.valueOf(getLatitude()));
            jSONObject.putOpt("longitude", Double.valueOf(getLongitude()));
            jSONObject.putOpt("loc_time", Long.valueOf(getTime()));
            jSONObject.putOpt("speed", Float.valueOf(getSpeed()));
            jSONObject.putOpt("accuracy", Float.valueOf(getAccuracy()));
            jSONObject.putOpt("altitude", Double.valueOf(getAltitude()));
            jSONObject.putOpt("statusCode", Integer.valueOf(getStatusCode()));
            jSONObject.putOpt("rawImplStatusCode", Integer.valueOf(getRawImplStatusCode()));
            jSONObject.putOpt("name", getName());
            jSONObject.putOpt("address", getAddress());
            jSONObject.putOpt("country", getCountry());
            jSONObject.putOpt("province", getProvince());
            jSONObject.putOpt("city", getCity());
            jSONObject.putOpt("district", getDistrict());
            jSONObject.putOpt("loctype", Integer.valueOf(getLocType()));
            jSONObject.putOpt("countryCode", getCountryCode());
            jSONObject.putOpt("provinceCode", getProvinceCode());
            jSONObject.putOpt("cityCode", getCityCode());
            jSONObject.putOpt("districtCode", getDistrictCode());
            jSONObject.putOpt("errorMsg", getErrorMsg());
            jSONObject.putOpt("errorCode", getErrorCode());
            if (Build.VERSION.SDK_INT >= 26) {
                verticalAccuracyMeters = getVerticalAccuracyMeters();
            } else {
                verticalAccuracyMeters = 0.0f;
            }
            jSONObject.put("verticalAccuracy", verticalAccuracyMeters);
            return jSONObject;
        } catch (JSONException e) {
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("bdp_BdpLocation", e.getMessage());
            return jSONObject;
        }
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setDistrict(String str) {
        this.district = str;
    }

    public void setDistrictCode(String str) {
        this.districtCode = str;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setLocType(int i) {
        this.mLocType = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProvince(String str) {
        this.province = str;
    }

    public void setProvinceCode(String str) {
        this.provinceCode = str;
    }

    public void setRawImplStatusCode(int i) {
        this.mRawImplStatusCode = i;
    }

    public void setStatusCode(int i) {
        this.mStatusCode = i;
    }

    public BdpLocation(String str) {
        super(str);
        this.TAG = "bdp_BdpLocation";
    }

    public BdpLocation(int i) {
        super("");
        this.TAG = "bdp_BdpLocation";
        this.mStatusCode = i;
    }

    public static boolean isSuccess(BdpLocation bdpLocation) {
        if (bdpLocation != null && bdpLocation.getStatusCode() == 0) {
            return true;
        }
        return false;
    }

    public BdpLocation(Location location) {
        super(location);
        this.TAG = "bdp_BdpLocation";
    }

    public BdpLocation(BdpLocation bdpLocation) {
        super(bdpLocation);
        this.TAG = "bdp_BdpLocation";
        setStatusCode(bdpLocation.getStatusCode());
        setName(bdpLocation.getName());
        setAddress(bdpLocation.getAddress());
        setCountry(bdpLocation.getCountry());
        setProvider(bdpLocation.getProvince());
        setCity(bdpLocation.getCity());
        setDistrict(bdpLocation.getDistrict());
        setLocType(bdpLocation.getLocType());
        setCityCode(bdpLocation.getCountryCode());
        setProvinceCode(bdpLocation.getProvinceCode());
        setCityCode(bdpLocation.getCityCode());
        setDistrictCode(bdpLocation.getDistrictCode());
        setErrorMsg(bdpLocation.getErrorMsg());
    }

    public static BdpLocation fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        BdpLocation bdpLocation = new BdpLocation(jSONObject.optString("provider"));
        bdpLocation.setLatitude(jSONObject.optDouble("latitude"));
        bdpLocation.setLongitude(jSONObject.optDouble("longitude"));
        bdpLocation.setTime(jSONObject.optLong("loc_time"));
        bdpLocation.setSpeed((float) jSONObject.optDouble("speed", 0.0d));
        bdpLocation.setAccuracy((float) jSONObject.optDouble("accuracy"));
        bdpLocation.setAltitude(jSONObject.optDouble("altitude"));
        bdpLocation.setStatusCode(jSONObject.optInt("statusCode"));
        bdpLocation.setRawImplStatusCode(jSONObject.optInt("rawImplStatusCode"));
        bdpLocation.setName(jSONObject.optString("name"));
        bdpLocation.setAddress(jSONObject.optString("address"));
        bdpLocation.setCountry(jSONObject.optString("country"));
        bdpLocation.setProvince(jSONObject.optString("province"));
        bdpLocation.setCity(jSONObject.optString("city"));
        bdpLocation.setDistrict(jSONObject.optString("district"));
        bdpLocation.setLocType(jSONObject.optInt("loctype"));
        bdpLocation.setCityCode(jSONObject.optString("countryCode"));
        bdpLocation.setProvinceCode(jSONObject.optString("provinceCode"));
        bdpLocation.setCityCode(jSONObject.optString("cityCode"));
        bdpLocation.setDistrictCode(jSONObject.optString("districtCode"));
        bdpLocation.setErrorMsg(jSONObject.optString("errorMsg"));
        bdpLocation.setErrorCode(jSONObject.optString("errorCode"));
        if (Build.VERSION.SDK_INT >= 26) {
            bdpLocation.setVerticalAccuracyMeters(0.0f);
        }
        return bdpLocation;
    }
}
