package com.amap.api.services.geocoder;

/* loaded from: classes41.dex */
public class GeocodeQuery {
    public String a;
    public String b;
    public String c;

    public String getCity() {
        return this.b;
    }

    public String getCountry() {
        return this.c;
    }

    public String getLocationName() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.b;
        int iHashCode2 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        String str2 = this.a;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public void setCity(String str) {
        this.b = str;
    }

    public void setCountry(String str) {
        this.c = str;
    }

    public void setLocationName(String str) {
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeocodeQuery geocodeQuery = (GeocodeQuery) obj;
        String str = this.b;
        if (str == null) {
            if (geocodeQuery.b != null) {
                return false;
            }
        } else if (!str.equals(geocodeQuery.b)) {
            return false;
        }
        String str2 = this.a;
        if (str2 == null) {
            if (geocodeQuery.a != null) {
                return false;
            }
        } else if (!str2.equals(geocodeQuery.a)) {
            return false;
        }
        return true;
    }

    public GeocodeQuery(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
