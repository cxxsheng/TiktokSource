package com.bytedance.alliance.base.component;

import X.C0HAY;
import X.C0HTH;
import X.C0HWX;
import X.C442440HGl;
import X.C443700HLh;
import X.C446540HWf;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.alliance.DepthsProcessProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BaseProvider extends ContentProvider {
    public static AtomicBoolean sIsFirstProcess;
    public static boolean sIsOnCreated;
    public long mOnCreateTimestamp = -1;
    public long mQueryTimestamp = -1;
    public long mGetTypeTimestamp = -1;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static boolean getAndSetFirstProcess() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[getAndSerFirstProcess]sIsFirstProcess:");
        sb.append(sIsFirstProcess);
        sb.append(" stack:");
        sb.append(Log.getStackTraceString(new Throwable()));
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
        if (sIsFirstProcess == null) {
            synchronized (BaseProvider.class) {
                boolean zLIZJ = C442440HGl.LIZIZ().LIZJ(C0HAY.LIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getAndSerFirstProcess]curIsFirstProcess:");
                sb2.append(zLIZJ);
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
                sIsFirstProcess = new AtomicBoolean(zLIZJ);
            }
        }
        return sIsFirstProcess.getAndSet(false);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        C0HTH.LIZ("BDAlliance", "[onCreate]on BaseProvider.onCreate");
        C443700HLh.LIZ.LJIILL(getContext());
        this.mOnCreateTimestamp = ToolUtils.LJFF();
        if (!sIsOnCreated) {
            if (sIsFirstProcess == null) {
                synchronized (BaseProvider.class) {
                    boolean zLIZJ = C442440HGl.LIZIZ().LIZJ(getContext());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onCreate]curIsFirstProcess:");
                    sb.append(zLIZJ);
                    C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                    sIsFirstProcess = new AtomicBoolean(zLIZJ);
                }
            }
            sIsOnCreated = true;
        }
        return true;
    }

    public String com_bytedance_alliance_base_component_BaseProvider__getType$___twin___(Uri uri) {
        this.mGetTypeTimestamp = ToolUtils.LJFF();
        event(uri, "get_type_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "get_type_provider");
        return null;
    }

    public static String com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BaseProvider baseProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, baseProvider.getClass().getCanonicalName());
        return baseProvider.com_bytedance_alliance_base_component_BaseProvider__getType$___twin___(uri);
    }

    public Uri com_bytedance_alliance_base_component_BaseProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "insert_provider");
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void event(Uri uri, String str) {
        String queryParameter;
        C0HTH.LIZ("BDAlliance", "on BaseProvider.event");
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(getContext());
        if (this instanceof DepthsProcessProvider) {
            String queryParameter2 = uri.getQueryParameter("others_process_alive_component_name");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on DepthsProcessProvider.event,othersProcessAliveComponentName:");
            sb.append(queryParameter2);
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(queryParameter2)) {
                C0HTH.LIZ("BDAlliance", "on DepthsProcessProvider.event,invoke onSmpProcessStart");
                ((C446540HWf) c0hwx.LJIILIIL()).LJIIL(getContext(), queryParameter2, "others_process_alive", null, null);
                return;
            }
        }
        boolean andSetFirstProcess = getAndSetFirstProcess();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("on BaseProvider event,isFirstProcess:");
        sb2.append(andSetFirstProcess);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
        if (uri == null) {
            C0HTH.LIZIZ("BDAlliance", "smp provider event uri is null");
            return;
        }
        try {
            queryParameter = uri.getQueryParameter("md5");
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (queryParameter != null && queryParameter.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                PassData passData = new PassData(uri);
                String queryParameter3 = uri.getQueryParameter("is_from_main_process");
                String queryParameter4 = uri.getQueryParameter("main_provider_on_create_timestamp");
                String queryParameter5 = uri.getQueryParameter("main_provider_query_timestamp");
                String queryParameter6 = uri.getQueryParameter("main_provider_get_type_timestamp");
                WakeUpLog wakeUpLog = new WakeUpLog();
                wakeUpLog.a = str;
                wakeUpLog.e = getClass().getName();
                try {
                    wakeUpLog.b = uri.getQueryParameter("source_app_package");
                    wakeUpLog.c = uri.getQueryParameter("source_app_name");
                    wakeUpLog.d = passData.c;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.all.ba.com3.BaseProvider", "e", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("BDAlliance", "smp provider event error", th2);
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("extra_on_create_timestamp", this.mOnCreateTimestamp);
                    jSONObject.put("extra_query_timestamp", this.mQueryTimestamp);
                    jSONObject.put("extra_get_type_timestamp", this.mGetTypeTimestamp);
                    if (!TextUtils.isEmpty(queryParameter3)) {
                        jSONObject.put("is_from_main_process", queryParameter3);
                    } else {
                        jSONObject.put("is_from_main_process", "0");
                    }
                    jSONObject.put("initiative_alliance_sdk_version_name", "");
                    jSONObject.put("initiative_alliance_sdk_version_code", "");
                    if (!TextUtils.isEmpty(queryParameter4)) {
                        jSONObject.put("main_provider_on_create_timestamp", queryParameter4);
                    }
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        jSONObject.put("main_provider_query_timestamp", queryParameter5);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        jSONObject.put("main_provider_get_type_timestamp", queryParameter6);
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.all.ba.com3.BaseProvider", "e", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("BDAlliance", "smp provider event get extra error", th3);
                }
                ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(getContext(), passData, wakeUpLog, andSetFirstProcess, jSONObject, WakeupComponentType.PROVIDER);
                return;
            }
            C0HTH.LIZIZ("BDAlliance", "smp provider event md5 check not pass");
        } catch (Throwable th4) {
            th = th4;
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseProvider", "e", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "smp provider event check md5 error", th);
        }
    }

    public static Uri com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BaseProvider baseProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, baseProvider.getClass().getCanonicalName());
        return baseProvider.com_bytedance_alliance_base_component_BaseProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_alliance_base_component_BaseProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "delete_provider");
        return 0;
    }

    public static int com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BaseProvider baseProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, baseProvider.getClass().getCanonicalName());
        return baseProvider.com_bytedance_alliance_base_component_BaseProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_bytedance_alliance_base_component_BaseProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "update_provider");
        return 0;
    }

    public static int com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BaseProvider baseProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, baseProvider.getClass().getCanonicalName());
        return baseProvider.com_bytedance_alliance_base_component_BaseProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_alliance_base_component_BaseProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        this.mQueryTimestamp = ToolUtils.LJFF();
        event(uri, "query_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "query_provider");
        return null;
    }

    public static Cursor com_bytedance_alliance_base_component_BaseProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BaseProvider baseProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, baseProvider.getClass().getCanonicalName());
        return baseProvider.com_bytedance_alliance_base_component_BaseProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
