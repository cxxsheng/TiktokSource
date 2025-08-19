package com.amap.api.services.cloud;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.col.s.aa;
import com.amap.api.col.s.ax;
import com.amap.api.col.s.i;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class CloudSearch {
    public ICloudSearch a;

    public interface OnCloudSearchListener {
        void onCloudItemDetailSearched(CloudItemDetail cloudItemDetail, int i);

        void onCloudSearched(CloudResult cloudResult, int i);
    }

    public static class Query implements Cloneable {
        public String a;
        public String d;
        public SearchBound e;
        public Sortingrules f;
        public int b = 1;
        public int c = 20;
        public ArrayList<aa> g = new ArrayList<>();
        public List<String> h = new ArrayList();

        public SearchBound getBound() {
            return this.e;
        }

        public int getPageNum() {
            return this.b;
        }

        public int getPageSize() {
            return this.c;
        }

        public String getQueryString() {
            return this.a;
        }

        public Sortingrules getSortingrules() {
            return this.f;
        }

        public String getTableID() {
            return this.d;
        }

        public Query() {
        }

        private ArrayList<String> b() {
            if (this.h == null) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.addAll(this.h);
            return arrayList;
        }

        private ArrayList<aa> a() {
            if (this.g == null) {
                return null;
            }
            ArrayList<aa> arrayList = new ArrayList<>();
            arrayList.addAll(this.g);
            return arrayList;
        }

        public String getFilterString() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.h.size();
                for (int i = 0; i < size; i++) {
                    stringBuffer.append(this.h.get(i));
                    if (i != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return stringBuffer.toString();
        }

        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public Query m196clone() throws CloneNotSupportedException {
            Query query;
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                query = new Query(this.d, this.a, this.e);
                try {
                    query.setPageNum(this.b);
                    query.setPageSize(this.c);
                    query.setSortingrules(getSortingrules());
                    query.g = a();
                    query.h = b();
                    return query;
                } catch (AMapException e2) {
                    e = e2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (query == null) {
                        return new Query();
                    }
                    return query;
                }
            } catch (AMapException e3) {
                e = e3;
                query = null;
            }
        }

        public String getFilterNumString() {
            StringBuffer stringBuffer = new StringBuffer();
            try {
                int size = this.g.size();
                for (int i = 0; i < size; i++) {
                    aa aaVar = this.g.get(i);
                    stringBuffer.append(aaVar.a());
                    stringBuffer.append(">=");
                    stringBuffer.append(aaVar.b());
                    stringBuffer.append("&&");
                    stringBuffer.append(aaVar.a());
                    stringBuffer.append("<=");
                    stringBuffer.append(aaVar.c());
                    if (i != size - 1) {
                        stringBuffer.append("&&");
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            return stringBuffer.toString();
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2;
            int iHashCode3;
            int iHashCode4;
            int iHashCode5;
            ArrayList<aa> arrayList = this.g;
            int iHashCode6 = 0;
            if (arrayList == null) {
                iHashCode = 0;
            } else {
                iHashCode = arrayList.hashCode();
            }
            int i = (iHashCode + 31) * 31;
            List<String> list = this.h;
            if (list == null) {
                iHashCode2 = 0;
            } else {
                iHashCode2 = list.hashCode();
            }
            int i2 = (i + iHashCode2) * 31;
            SearchBound searchBound = this.e;
            if (searchBound == null) {
                iHashCode3 = 0;
            } else {
                iHashCode3 = searchBound.hashCode();
            }
            int i3 = (((((i2 + iHashCode3) * 31) + this.b) * 31) + this.c) * 31;
            String str = this.a;
            if (str == null) {
                iHashCode4 = 0;
            } else {
                iHashCode4 = str.hashCode();
            }
            int i4 = (i3 + iHashCode4) * 31;
            Sortingrules sortingrules = this.f;
            if (sortingrules == null) {
                iHashCode5 = 0;
            } else {
                iHashCode5 = sortingrules.hashCode();
            }
            int i5 = (i4 + iHashCode5) * 31;
            String str2 = this.d;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            }
            return i5 + iHashCode6;
        }

        public void setBound(SearchBound searchBound) {
            this.e = searchBound;
        }

        public void setPageNum(int i) {
            this.b = i;
        }

        public void setSortingrules(Sortingrules sortingrules) {
            this.f = sortingrules;
        }

        public void setTableID(String str) {
            this.d = str;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof Query)) {
                if (obj == this) {
                    return true;
                }
                Query query = (Query) obj;
                if (queryEquals(query) && query.b == this.b) {
                    return true;
                }
            }
            return false;
        }

        public void setPageSize(int i) {
            if (i <= 0) {
                this.c = 20;
            } else if (i > 100) {
                this.c = 100;
            } else {
                this.c = i;
            }
        }

        public boolean queryEquals(Query query) {
            if (query == null) {
                return false;
            }
            if (query == this) {
                return true;
            }
            if (!CloudSearch.b(query.a, this.a) || !CloudSearch.b(query.getTableID(), getTableID()) || !CloudSearch.b(query.getFilterString(), getFilterString()) || !CloudSearch.b(query.getFilterNumString(), getFilterNumString()) || query.c != this.c || !a(query.getBound(), getBound()) || !a(query.getSortingrules(), getSortingrules())) {
                return false;
            }
            return true;
        }

        public static boolean a(SearchBound searchBound, SearchBound searchBound2) {
            if (searchBound == null) {
                if (searchBound2 == null) {
                    return true;
                }
                return false;
            }
            if (searchBound2 != null) {
                return searchBound.equals(searchBound2);
            }
            return false;
        }

        public static boolean a(Sortingrules sortingrules, Sortingrules sortingrules2) {
            if (sortingrules == null) {
                if (sortingrules2 == null) {
                    return true;
                }
                return false;
            }
            if (sortingrules2 != null) {
                return sortingrules.equals(sortingrules2);
            }
            return false;
        }

        public void addFilterString(String str, String str2) {
            if (str != null && str2 != null) {
                List<String> list = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                list.add(StringBuilderCache.release(sb));
            }
        }

        public void addFilterNum(String str, String str2, String str3) {
            this.g.add(new aa(str, str2, str3));
        }

        public Query(String str, String str2, SearchBound searchBound) throws AMapException {
            if (!i.a(str) && searchBound != null) {
                this.d = str;
                this.a = str2;
                this.e = searchBound;
                return;
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
    }

    public static class SearchBound implements Cloneable {
        public LatLonPoint a;
        public LatLonPoint b;
        public int c;
        public LatLonPoint d;
        public String e;
        public List<LatLonPoint> f;
        public String g;

        public LatLonPoint getCenter() {
            return this.d;
        }

        public String getCity() {
            return this.g;
        }

        public LatLonPoint getLowerLeft() {
            return this.a;
        }

        public List<LatLonPoint> getPolyGonList() {
            return this.f;
        }

        public int getRange() {
            return this.c;
        }

        public String getShape() {
            return this.e;
        }

        public LatLonPoint getUpperRight() {
            return this.b;
        }

        private List<LatLonPoint> a() {
            if (this.f == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (LatLonPoint latLonPoint : this.f) {
                arrayList.add(new LatLonPoint(latLonPoint.getLatitude(), latLonPoint.getLongitude()));
            }
            return arrayList;
        }

        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public SearchBound m197clone() throws CloneNotSupportedException {
            try {
                super.clone();
            } catch (CloneNotSupportedException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (getShape().equals("Bound")) {
                return new SearchBound(this.d, this.c);
            }
            if (getShape().equals("Polygon")) {
                return new SearchBound(a());
            }
            if (getShape().equals("Local")) {
                return new SearchBound(this.g);
            }
            return new SearchBound(this.a, this.b);
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2;
            int iHashCode3;
            int iHashCode4;
            int iHashCode5;
            LatLonPoint latLonPoint = this.d;
            int iHashCode6 = 0;
            if (latLonPoint == null) {
                iHashCode = 0;
            } else {
                iHashCode = latLonPoint.hashCode();
            }
            int i = (iHashCode + 31) * 31;
            LatLonPoint latLonPoint2 = this.a;
            if (latLonPoint2 == null) {
                iHashCode2 = 0;
            } else {
                iHashCode2 = latLonPoint2.hashCode();
            }
            int i2 = (i + iHashCode2) * 31;
            LatLonPoint latLonPoint3 = this.b;
            if (latLonPoint3 == null) {
                iHashCode3 = 0;
            } else {
                iHashCode3 = latLonPoint3.hashCode();
            }
            int i3 = (i2 + iHashCode3) * 31;
            List<LatLonPoint> list = this.f;
            if (list == null) {
                iHashCode4 = 0;
            } else {
                iHashCode4 = list.hashCode();
            }
            int i4 = (((i3 + iHashCode4) * 31) + this.c) * 31;
            String str = this.e;
            if (str == null) {
                iHashCode5 = 0;
            } else {
                iHashCode5 = str.hashCode();
            }
            int i5 = (i4 + iHashCode5) * 31;
            String str2 = this.g;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            }
            return i5 + iHashCode6;
        }

        public SearchBound(String str) {
            this.e = "Local";
            this.g = str;
        }

        public SearchBound(List<LatLonPoint> list) {
            this.e = "Polygon";
            this.f = list;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof SearchBound)) {
                SearchBound searchBound = (SearchBound) obj;
                if (!getShape().equalsIgnoreCase(searchBound.getShape())) {
                    return false;
                }
                if (getShape().equals("Bound")) {
                    if (!searchBound.d.equals(this.d) || searchBound.c != this.c) {
                        return false;
                    }
                    return true;
                }
                if (getShape().equals("Polygon")) {
                    return a(searchBound.f, this.f);
                }
                if (getShape().equals("Local")) {
                    return searchBound.g.equals(this.g);
                }
                if (searchBound.a.equals(this.a) && searchBound.b.equals(this.b)) {
                    return true;
                }
            }
            return false;
        }

        public SearchBound(LatLonPoint latLonPoint, int i) {
            this.e = "Bound";
            this.c = i;
            this.d = latLonPoint;
        }

        public SearchBound(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.e = "Rectangle";
            if (!a(latLonPoint, latLonPoint2)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new IllegalArgumentException("invalid rect "));
            }
        }

        private boolean a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.a = latLonPoint;
            this.b = latLonPoint2;
            if (latLonPoint == null || latLonPoint2 == null || latLonPoint.getLatitude() >= this.b.getLatitude() || this.a.getLongitude() >= this.b.getLongitude()) {
                return false;
            }
            return true;
        }

        public static boolean a(List<LatLonPoint> list, List<LatLonPoint> list2) {
            if (list == null && list2 == null) {
                return true;
            }
            if (list == null || list2 == null || list.size() != list2.size()) {
                return false;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!list.get(i).equals(list2.get(i))) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class Sortingrules {
        public int a;
        public String b;
        public boolean c;

        public int hashCode() {
            int i;
            int iHashCode;
            if (this.c) {
                i = 1231;
            } else {
                i = 1237;
            }
            int i2 = (i + 31) * 31;
            String str = this.b;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            return ((i2 + iHashCode) * 31) + this.a;
        }

        public String toString() {
            if (i.a(this.b)) {
                int i = this.a;
                if (i == 0) {
                    return "_weight:desc";
                }
                if (i == 1) {
                    return "_distance:asc";
                }
                return "";
            }
            if (this.c) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append(":asc");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(":desc");
            return StringBuilderCache.release(sb2);
        }

        public Sortingrules(int i) {
            this.c = true;
            this.a = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Sortingrules sortingrules = (Sortingrules) obj;
            if (this.c != sortingrules.c) {
                return false;
            }
            String str = this.b;
            if (str == null) {
                if (sortingrules.b != null) {
                    return false;
                }
            } else if (!str.equals(sortingrules.b)) {
                return false;
            }
            if (this.a == sortingrules.a) {
                return true;
            }
            return false;
        }

        public Sortingrules(String str, boolean z) {
            this.b = str;
            this.c = z;
        }
    }

    public void searchCloudAsyn(Query query) {
        ICloudSearch iCloudSearch = this.a;
        if (iCloudSearch != null) {
            iCloudSearch.searchCloudAsyn(query);
        }
    }

    public void setOnCloudSearchListener(OnCloudSearchListener onCloudSearchListener) {
        ICloudSearch iCloudSearch = this.a;
        if (iCloudSearch != null) {
            iCloudSearch.setOnCloudSearchListener(onCloudSearchListener);
        }
    }

    public CloudSearch(Context context) throws Exception {
        if (this.a == null) {
            try {
                this.a = new ax(context);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (e instanceof AMapException) {
                    throw e;
                }
            }
        }
    }

    public void searchCloudDetailAsyn(String str, String str2) {
        ICloudSearch iCloudSearch = this.a;
        if (iCloudSearch != null) {
            iCloudSearch.searchCloudDetailAsyn(str, str2);
        }
    }

    public static boolean b(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        if (str2 != null) {
            return str.equals(str2);
        }
        return false;
    }
}
