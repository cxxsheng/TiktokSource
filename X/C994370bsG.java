package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0bsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C994370bsG {

    @SerializedName("account")
    public String account;

    @SerializedName("cache_time")
    public long cacheTime;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName("location_permission")
    public boolean permission;

    public final String getAccount() {
        return this.account;
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final boolean getPermission() {
        return this.permission;
    }

    public final void setAccount(String str) {
        this.account = str;
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setPermission(boolean z) {
        this.permission = z;
    }
}
