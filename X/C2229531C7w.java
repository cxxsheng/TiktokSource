package X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.history.BdpAppHistoryService;
import com.bytedance.bdp.appbase.history.BdpDelAppHistoryCallback;
import com.bytedance.bdp.appbase.history.BdpGetAppHistoryCallback;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1C7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229531C7w implements BdpAppHistoryService {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static Flow d = null;
    public static boolean e = false;
    public static final List<AppLaunchInfo> f = new ArrayList();

    @Override // com.bytedance.bdp.appbase.history.BdpAppHistoryService
    public final List<AppLaunchInfo> getCacheList() {
        ArrayList arrayList;
        List<AppLaunchInfo> list = f;
        synchronized (list) {
            arrayList = new ArrayList(list);
        }
        return arrayList;
    }

    public final void LIZ(List<AppLaunchInfo> list) {
        List<AppLaunchInfo> list2 = f;
        synchronized (list2) {
            e = true;
            ((ArrayList) list2).clear();
            ((ArrayList) list2).addAll(list);
        }
    }

    @Override // com.bytedance.bdp.appbase.history.BdpAppHistoryService
    public final void addToRecentApps(final AppInfo appInfo) {
        if (appInfo == null || appInfo.isNotRecordRecentUseApps()) {
            return;
        }
        final String appId = appInfo.getAppId();
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(b);
        chainCreate.postOnIO();
        chainCreate.join((IJoinCall<Object, N>) new IJoinCall<Object, NetResult<JSONObject>>() { // from class: X.0Ies
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<JSONObject>> call(Object obj, Flow flow) {
                C476060Iev c476060Iev = new C476060Iev();
                String str = appId;
                if (str == null) {
                    str = "";
                }
                return c476060Iev.LIZ(new C476010Ieq(str));
            }
        }).map((ICnCall<N, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: X.1C7v
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<JSONObject> netResult, Flow flow) {
                if (netResult.data != null) {
                    AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                    appLaunchInfo.appId = appInfo.getAppId();
                    appLaunchInfo.state = appInfo.getState();
                    appLaunchInfo.icon = appInfo.getIcon();
                    appLaunchInfo.appName = appInfo.getAppName();
                    appLaunchInfo.minJssdk = appInfo.getMinJssdk();
                    appLaunchInfo.mark = 1;
                    appLaunchInfo.ttid = appInfo.getTtId();
                    appLaunchInfo.timestamp = System.currentTimeMillis() / 1000;
                    appLaunchInfo.orientation = appInfo.isLandScape() ? 1 : 0;
                    appLaunchInfo.type = appInfo.getType();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BdpAppHistoryServiceImpl", "addToDB ", appLaunchInfo.appId);
                    }
                    this.LIZIZ.getClass();
                    if (C2229531C7w.e) {
                        List<AppLaunchInfo> list = C2229531C7w.f;
                        synchronized (list) {
                            ((ArrayList) list).add(0, appLaunchInfo);
                        }
                    }
                    C2229491C7s.LIZ.LIZ.LIZLLL(appLaunchInfo);
                    return null;
                }
                return null;
            }
        }).start();
    }

    @Override // com.bytedance.bdp.appbase.history.BdpAppHistoryService
    public final void deleteRecentApp(final String str, final BdpDelAppHistoryCallback bdpDelAppHistoryCallback) {
        if (TextUtils.isEmpty(str) && bdpDelAppHistoryCallback != null) {
            bdpDelAppHistoryCallback.result(false, "appid is empty");
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(c);
        chainCreate.postOnIO();
        chainCreate.join((IJoinCall<Object, N>) new IJoinCall<Object, NetResult<JSONObject>>() { // from class: X.0Iet
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<JSONObject>> call(Object obj, Flow flow) {
                return new C476060Iev().LIZIZ(new C476020Ier(str));
            }
        }).map((ICnCall<N, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: X.1C7x
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<JSONObject> netResult, Flow flow) {
                NetResult<JSONObject> netResult2 = netResult;
                int i = 0;
                if (netResult2.data != null) {
                    C2229531C7w c2229531C7w = this.LIZJ;
                    final String str2 = str;
                    c2229531C7w.getClass();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("BdpAppHistoryServiceImpl", "removeFromDB appId ", str2);
                    }
                    BdpPool.execute(new Runnable() { // from class: X.1C7r
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2229461C7p c2229461C7p = C2229491C7s.LIZ.LIZ;
                            String str3 = str2;
                            synchronized (c2229461C7p) {
                                try {
                                    try {
                                        c2229461C7p.LIZ();
                                        String str4 = String.format("delete from %s where appID = '%s'", Arrays.copyOf(new Object[]{"TB_RECENT_APPS", str3}, 2));
                                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                        SQLiteDatabase sQLiteDatabase = c2229461C7p.LIZIZ;
                                        Intrinsics.checkNotNull(sQLiteDatabase);
                                        sQLiteDatabase.execSQL(str4);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.hi.dat1.rec14.rec20", "remrec5app", "java/lang/Exception", ProfileManager.VERSION);
                                        BdpLogger.e("RecentAppsDao", e2);
                                    }
                                } finally {
                                    c2229461C7p.LIZIZ();
                                }
                            }
                        }
                    });
                    C2229531C7w c2229531C7w2 = this.LIZJ;
                    String str3 = str;
                    c2229531C7w2.getClass();
                    if (C2229531C7w.e) {
                        synchronized (C2229531C7w.f) {
                            while (true) {
                                List<AppLaunchInfo> list = C2229531C7w.f;
                                if (i >= ((ArrayList) list).size()) {
                                    break;
                                }
                                if (((AppLaunchInfo) ((ArrayList) list).get(i)).appId.equals(str3)) {
                                    ((ArrayList) list).remove(i);
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                    BdpDelAppHistoryCallback bdpDelAppHistoryCallback2 = bdpDelAppHistoryCallback;
                    if (bdpDelAppHistoryCallback2 != null) {
                        bdpDelAppHistoryCallback2.result(true, null);
                    }
                } else {
                    BdpDelAppHistoryCallback bdpDelAppHistoryCallback3 = bdpDelAppHistoryCallback;
                    if (bdpDelAppHistoryCallback3 != null) {
                        bdpDelAppHistoryCallback3.result(false, netResult2.errInfo.msg);
                        return null;
                    }
                }
                return null;
            }
        }).start();
    }

    @Override // com.bytedance.bdp.appbase.history.BdpAppHistoryService
    public final void getRecentAppList(LifecycleOwner lifecycleOwner, final BdpGetAppHistoryCallback bdpGetAppHistoryCallback) {
        final boolean z;
        if (d == null) {
            z = true;
        } else {
            z = false;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(a);
        chainCreate.postOnIO();
        chainCreate.onLifecycleOnlyDestroy(lifecycleOwner);
        d = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.1C83
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) throws Event {
                if (!z && C2229531C7w.e) {
                    throw new Event();
                }
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall<Object, NetResult<C1C84>>() { // from class: X.0Ieu
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<C1C84>> call(Object obj, Flow flow) {
                return new C476060Iev().requestQueryHistory();
            }
        }).map(new ICnCall<NetResult<C1C84>, Object>() { // from class: X.1C7t
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<C1C84> netResult, Flow flow) {
                ArrayList arrayList;
                Cursor cursorRawQuery;
                Cursor cursor;
                boolean z2;
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                long jLongValue;
                NetResult<C1C84> netResult2 = netResult;
                atomicBoolean.set(true);
                if (netResult2.data != null) {
                    final ArrayList arrayList2 = new ArrayList();
                    List<C2229561C7z> list = netResult2.data.LIZ.LIZ;
                    if (list != null) {
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            C2229561C7z c2229561C7z = (C2229561C7z) it.next();
                            AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                            appLaunchInfo.ttid = c2229561C7z.LIZ;
                            appLaunchInfo.appId = c2229561C7z.LIZIZ;
                            appLaunchInfo.appName = c2229561C7z.LIZJ;
                            appLaunchInfo.icon = c2229561C7z.LIZLLL;
                            appLaunchInfo.schema = c2229561C7z.LJ;
                            Long l = c2229561C7z.LJFF;
                            if (l == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = l.intValue();
                            }
                            appLaunchInfo.type = iIntValue;
                            Long l2 = c2229561C7z.LJI;
                            if (l2 == null) {
                                iIntValue2 = 0;
                            } else {
                                iIntValue2 = l2.intValue();
                            }
                            appLaunchInfo.orientation = iIntValue2;
                            Long l3 = c2229561C7z.LJII;
                            if (l3 == null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = l3.intValue();
                            }
                            appLaunchInfo.state = iIntValue3;
                            appLaunchInfo.summary = c2229561C7z.LJIIIIZZ;
                            appLaunchInfo.minJssdk = c2229561C7z.LJIIIZ;
                            Long l4 = c2229561C7z.LJIIJ;
                            if (l4 == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = l4.longValue();
                            }
                            appLaunchInfo.timestamp = jLongValue;
                            appLaunchInfo.mark = 1;
                            arrayList2.add(appLaunchInfo);
                        }
                    }
                    atomicBoolean.set(false);
                    this.LIZIZ.getClass();
                    BdpPool.execute(new Runnable() { // from class: X.1C7q
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2229461C7p c2229461C7p = C2229491C7s.LIZ.LIZ;
                            synchronized (c2229461C7p) {
                                try {
                                    try {
                                        c2229461C7p.LIZ();
                                        String str = String.format("delete from %s", Arrays.copyOf(new Object[]{"TB_RECENT_APPS"}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                        SQLiteDatabase sQLiteDatabase = c2229461C7p.LIZIZ;
                                        Intrinsics.checkNotNull(sQLiteDatabase);
                                        sQLiteDatabase.execSQL(str);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.hi.dat1.rec14.rec20", "clerec5app", "java/lang/Exception", ProfileManager.VERSION);
                                        BdpLogger.e("RecentAppsDao", e2);
                                    }
                                    c2229461C7p.LIZIZ();
                                } catch (Throwable th) {
                                    c2229461C7p.LIZIZ();
                                    throw th;
                                }
                            }
                            if (arrayList2.size() > 0) {
                                C2229491C7s.LIZ.LIZ.LIZJ(arrayList2);
                            }
                        }
                    });
                    this.LIZIZ.LIZ(arrayList2);
                } else if (!C2229531C7w.e) {
                    C2229461C7p c2229461C7p = C2229491C7s.LIZ.LIZ;
                    synchronized (c2229461C7p) {
                        arrayList = new ArrayList();
                        try {
                            try {
                                c2229461C7p.LIZIZ = c2229461C7p.LIZ.getReadableDatabase();
                                String str = String.format("select * from %s ORDER BY %s DESC", Arrays.copyOf(new Object[]{"TB_RECENT_APPS", "timestamp"}, 2));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                SQLiteDatabase sQLiteDatabase = c2229461C7p.LIZIZ;
                                if (sQLiteDatabase != null) {
                                    cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
                                } else {
                                    cursorRawQuery = null;
                                }
                                c2229461C7p.LIZJ = cursorRawQuery;
                                if (cursorRawQuery != null) {
                                    while (cursorRawQuery.moveToNext()) {
                                        AppLaunchInfo appLaunchInfo2 = new AppLaunchInfo();
                                        appLaunchInfo2.appId = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "appID"));
                                        appLaunchInfo2.appName = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "appName"));
                                        appLaunchInfo2.ttid = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "ttid"));
                                        appLaunchInfo2.icon = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "icon"));
                                        appLaunchInfo2.type = cursorRawQuery.getInt(C2229461C7p.LJ(cursorRawQuery, "type"));
                                        appLaunchInfo2.orientation = cursorRawQuery.getInt(C2229461C7p.LJ(cursorRawQuery, "orientation"));
                                        appLaunchInfo2.mark = cursorRawQuery.getInt(C2229461C7p.LJ(cursorRawQuery, "mark"));
                                        appLaunchInfo2.minJssdk = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "minJssdk"));
                                        appLaunchInfo2.schema = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "schema"));
                                        appLaunchInfo2.state = cursorRawQuery.getInt(C2229461C7p.LJ(cursorRawQuery, "state"));
                                        appLaunchInfo2.summary = cursorRawQuery.getString(C2229461C7p.LJ(cursorRawQuery, "summary"));
                                        appLaunchInfo2.timestamp = cursorRawQuery.getLong(C2229461C7p.LJ(cursorRawQuery, "timestamp"));
                                        if (appLaunchInfo2.type == 2) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        appLaunchInfo2.isGame = z2;
                                        arrayList.add(appLaunchInfo2);
                                    }
                                }
                                cursor = c2229461C7p.LIZJ;
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.hi.dat1.rec14.rec20", "grec5app9", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("RecentAppsDao", e2);
                                Cursor cursor2 = c2229461C7p.LIZJ;
                                if (cursor2 != null) {
                                    Intrinsics.checkNotNull(cursor2);
                                    cursor2.close();
                                }
                            }
                            if (cursor != null) {
                                Intrinsics.checkNotNull(cursor);
                                cursor.close();
                                c2229461C7p.LIZJ = null;
                            }
                            SQLiteDatabase sQLiteDatabase2 = c2229461C7p.LIZIZ;
                            Intrinsics.checkNotNull(sQLiteDatabase2);
                            sQLiteDatabase2.close();
                        } catch (Throwable th) {
                            Cursor cursor3 = c2229461C7p.LIZJ;
                            if (cursor3 != null) {
                                Intrinsics.checkNotNull(cursor3);
                                cursor3.close();
                                c2229461C7p.LIZJ = null;
                            }
                            SQLiteDatabase sQLiteDatabase3 = c2229461C7p.LIZIZ;
                            Intrinsics.checkNotNull(sQLiteDatabase3);
                            sQLiteDatabase3.close();
                            throw th;
                        }
                    }
                    this.LIZIZ.LIZ(arrayList);
                    return null;
                }
                return null;
            }
        }).certain(new ICertainCall<Object, Object>() { // from class: X.1C80
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(Object obj, Throwable th, Flow flow) {
                BdpGetAppHistoryCallback bdpGetAppHistoryCallback2 = bdpGetAppHistoryCallback;
                if (bdpGetAppHistoryCallback2 != null) {
                    bdpGetAppHistoryCallback2.result(this.LIZJ.getCacheList(), atomicBoolean.get());
                }
                C2229531C7w.d = null;
                return null;
            }
        }).start();
    }
}
