package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bt;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;
import com.amap.api.services.share.ShareSearch;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public final class bh implements IShareSearch {
    public static String b = "http://wb.amap.com/?r=%f,%f,%s,%f,%f,%s,%d,%d,%d,%s,%s,%s&sourceapplication=openapi/0";
    public static String c = "http://wb.amap.com/?q=%f,%f,%s&sourceapplication=openapi/0";
    public static String d = "http://wb.amap.com/?n=%f,%f,%f,%f,%d&sourceapplication=openapi/0";
    public static String e = "http://wb.amap.com/?p=%s,%f,%f,%s,%s&sourceapplication=openapi/0";
    public static final String f = "";
    public Context a;
    public ShareSearch.OnShareSearchListener g;

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void setOnShareSearchListener(ShareSearch.OnShareSearchListener onShareSearchListener) {
        this.g = onShareSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchBusRouteShareUrlAsyn(final ShareSearch.ShareBusRouteQuery shareBusRouteQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1103;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchBusRouteShareUrl = bh.this.searchBusRouteShareUrl(shareBusRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchBusRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchDrivingRouteShareUrlAsyn(final ShareSearch.ShareDrivingRouteQuery shareDrivingRouteQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1104;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchDrivingRouteShareUrl = bh.this.searchDrivingRouteShareUrl(shareDrivingRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchDrivingRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchLocationShareUrlAsyn(final LatLonSharePoint latLonSharePoint) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1101;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchLocationShareUrl = bh.this.searchLocationShareUrl(latLonSharePoint);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchLocationShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchNaviShareUrlAsyn(final ShareSearch.ShareNaviQuery shareNaviQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1102;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchNaviShareUrl = bh.this.searchNaviShareUrl(shareNaviQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchNaviShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchPoiShareUrlAsyn(final PoiItem poiItem) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1100;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchPoiShareUrl = bh.this.searchPoiShareUrl(poiItem);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchPoiShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchWalkRouteShareUrlAsyn(final ShareSearch.ShareWalkRouteQuery shareWalkRouteQuery) {
        try {
            ao.a().a(new Runnable() { // from class: com.amap.api.col.s.bh.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (bh.this.g == null) {
                        return;
                    }
                    Message messageObtainMessage = t.a().obtainMessage();
                    messageObtainMessage.arg1 = 11;
                    messageObtainMessage.what = 1105;
                    messageObtainMessage.obj = bh.this.g;
                    try {
                        try {
                            String strSearchWalkRouteShareUrl = bh.this.searchWalkRouteShareUrl(shareWalkRouteQuery);
                            Bundle bundle = new Bundle();
                            bundle.putString("shareurlkey", strSearchWalkRouteShareUrl);
                            messageObtainMessage.setData(bundle);
                            messageObtainMessage.arg2 = 1000;
                        } catch (AMapException e2) {
                            messageObtainMessage.arg2 = e2.getErrorCode();
                        }
                    } finally {
                        t.a().sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public bh(Context context) throws AMapException {
        bu buVarA = bt.a(context, h.a(false));
        if (buVarA.a == bt.c.SuccessCode) {
            this.a = context;
        } else {
            String str = buVarA.b;
            throw new AMapException(str, 1, str, buVarA.a.a());
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchLocationShareUrl(LatLonSharePoint latLonSharePoint) throws AMapException {
        try {
            if (latLonSharePoint != null) {
                return new al(this.a, String.format(c, Double.valueOf(latLonSharePoint.getLatitude()), Double.valueOf(latLonSharePoint.getLongitude()), latLonSharePoint.getSharePointName())).b();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            i.a(e2, "ShareSearch", "searchLocationShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchPoiShareUrl(PoiItem poiItem) throws AMapException {
        if (poiItem != null) {
            try {
                if (poiItem.getLatLonPoint() != null) {
                    LatLonPoint latLonPoint = poiItem.getLatLonPoint();
                    return new al(this.a, String.format(e, poiItem.getPoiId(), Double.valueOf(latLonPoint.getLatitude()), Double.valueOf(latLonPoint.getLongitude()), poiItem.getTitle(), poiItem.getSnippet())).b();
                }
            } catch (AMapException e2) {
                i.a(e2, "ShareSearch", "searchPoiShareUrl");
                throw e2;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchBusRouteShareUrl(ShareSearch.ShareBusRouteQuery shareBusRouteQuery) throws AMapException {
        try {
            if (shareBusRouteQuery != null) {
                int busMode = shareBusRouteQuery.getBusMode();
                ShareSearch.ShareFromAndTo shareFromAndTo = shareBusRouteQuery.getShareFromAndTo();
                if (shareFromAndTo.getFrom() != null && shareFromAndTo.getTo() != null) {
                    LatLonPoint from = shareFromAndTo.getFrom();
                    LatLonPoint to = shareFromAndTo.getTo();
                    String fromName = shareFromAndTo.getFromName();
                    String toName = shareFromAndTo.getToName();
                    String str = b;
                    String str2 = f;
                    return new al(this.a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(busMode), 1, 0, str2, str2, str2)).b();
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            i.a(e2, "ShareSearch", "searchBusRouteShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchDrivingRouteShareUrl(ShareSearch.ShareDrivingRouteQuery shareDrivingRouteQuery) throws AMapException {
        try {
            if (shareDrivingRouteQuery != null) {
                int drivingMode = shareDrivingRouteQuery.getDrivingMode();
                ShareSearch.ShareFromAndTo shareFromAndTo = shareDrivingRouteQuery.getShareFromAndTo();
                if (shareFromAndTo.getFrom() != null && shareFromAndTo.getTo() != null) {
                    LatLonPoint from = shareFromAndTo.getFrom();
                    LatLonPoint to = shareFromAndTo.getTo();
                    String fromName = shareFromAndTo.getFromName();
                    String toName = shareFromAndTo.getToName();
                    String str = b;
                    String str2 = f;
                    return new al(this.a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(drivingMode), 0, 0, str2, str2, str2)).b();
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            i.a(e2, "ShareSearch", "searchDrivingRouteShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchNaviShareUrl(ShareSearch.ShareNaviQuery shareNaviQuery) throws AMapException {
        String str;
        try {
            if (shareNaviQuery != null) {
                ShareSearch.ShareFromAndTo fromAndTo = shareNaviQuery.getFromAndTo();
                if (fromAndTo.getTo() != null) {
                    LatLonPoint from = fromAndTo.getFrom();
                    LatLonPoint to = fromAndTo.getTo();
                    int naviMode = shareNaviQuery.getNaviMode();
                    if (fromAndTo.getFrom() == null) {
                        str = String.format(d, null, null, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode));
                    } else {
                        str = String.format(d, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode));
                    }
                    return new al(this.a, str).b();
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            i.a(e2, "ShareSearch", "searchNaviShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchWalkRouteShareUrl(ShareSearch.ShareWalkRouteQuery shareWalkRouteQuery) throws AMapException {
        try {
            if (shareWalkRouteQuery != null) {
                int walkMode = shareWalkRouteQuery.getWalkMode();
                ShareSearch.ShareFromAndTo shareFromAndTo = shareWalkRouteQuery.getShareFromAndTo();
                if (shareFromAndTo.getFrom() != null && shareFromAndTo.getTo() != null) {
                    LatLonPoint from = shareFromAndTo.getFrom();
                    LatLonPoint to = shareFromAndTo.getTo();
                    String fromName = shareFromAndTo.getFromName();
                    String toName = shareFromAndTo.getToName();
                    String str = b;
                    String str2 = f;
                    return new al(this.a, String.format(str, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), fromName, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), toName, Integer.valueOf(walkMode), 2, 0, str2, str2, str2)).b();
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            i.a(e2, "ShareSearch", "searchWalkRouteShareUrl");
            throw e2;
        }
    }
}
