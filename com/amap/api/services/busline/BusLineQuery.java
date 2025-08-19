package com.amap.api.services.busline;

/* loaded from: classes41.dex */
public class BusLineQuery implements Cloneable {
    public String a;
    public String b;
    public SearchType e;
    public int c = 20;
    public int d = 1;
    public String f = "base";

    /* loaded from: classes37.dex */
    public enum SearchType {
        BY_LINE_ID,
        BY_LINE_NAME
    }

    public SearchType getCategory() {
        return this.e;
    }

    public String getCity() {
        return this.b;
    }

    public String getExtensions() {
        return this.f;
    }

    public int getPageNumber() {
        return this.d;
    }

    public int getPageSize() {
        return this.c;
    }

    public String getQueryString() {
        return this.a;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public BusLineQuery m194clone() {
        BusLineQuery busLineQuery = new BusLineQuery(this.a, this.e, this.b);
        busLineQuery.setPageNumber(this.d);
        busLineQuery.setPageSize(this.c);
        busLineQuery.setExtensions(this.f);
        return busLineQuery;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        SearchType searchType = this.e;
        int iHashCode4 = 0;
        if (searchType == null) {
            iHashCode = 0;
        } else {
            iHashCode = searchType.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        String str = this.b;
        if (str == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        int i2 = (((((i + iHashCode2) * 31) + this.d) * 31) + this.c) * 31;
        String str2 = this.a;
        if (str2 == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = str2.hashCode();
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.f;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return i3 + iHashCode4;
    }

    public void setCategory(SearchType searchType) {
        this.e = searchType;
    }

    public void setCity(String str) {
        this.b = str;
    }

    public void setExtensions(String str) {
        this.f = str;
    }

    public void setPageSize(int i) {
        this.c = i;
    }

    public void setQueryString(String str) {
        this.a = str;
    }

    public void setPageNumber(int i) {
        if (i <= 0) {
            i = 1;
        }
        this.d = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusLineQuery busLineQuery = (BusLineQuery) obj;
        if (this.e != busLineQuery.e) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (busLineQuery.b != null) {
                return false;
            }
        } else if (!str.equals(busLineQuery.b)) {
            return false;
        }
        if (this.d != busLineQuery.d || this.c != busLineQuery.c) {
            return false;
        }
        String str2 = this.a;
        if (str2 == null) {
            if (busLineQuery.a != null) {
                return false;
            }
        } else if (!str2.equals(busLineQuery.a)) {
            return false;
        }
        String str3 = this.f;
        if (str3 == null) {
            if (busLineQuery.f != null) {
                return false;
            }
        } else if (!str3.equals(busLineQuery.f)) {
            return false;
        }
        return true;
    }

    public boolean weakEquals(BusLineQuery busLineQuery) {
        if (this == busLineQuery) {
            return true;
        }
        if (busLineQuery == null) {
            return false;
        }
        if (this.a == null) {
            if (busLineQuery.getQueryString() != null) {
                return false;
            }
        } else if (!busLineQuery.getQueryString().equals(this.a)) {
            return false;
        }
        if (this.b == null) {
            if (busLineQuery.getCity() != null) {
                return false;
            }
        } else if (!busLineQuery.getCity().equals(this.b)) {
            return false;
        }
        if (this.c == busLineQuery.getPageSize() && busLineQuery.getCategory().compareTo(this.e) == 0) {
            return true;
        }
        return false;
    }

    public BusLineQuery(String str, SearchType searchType, String str2) {
        this.a = str;
        this.e = searchType;
        this.b = str2;
    }
}
