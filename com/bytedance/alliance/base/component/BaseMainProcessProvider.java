package com.bytedance.alliance.base.component;

import X.C0HTH;
import X.C443700HLh;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.ss.android.message.util.ToolUtils;

/* loaded from: classes3.dex */
public class BaseMainProcessProvider extends ContentProvider {
    public static boolean sIsOnCreated;
    public long mOnCreateTimestamp = -1;
    public long mQueryTimestamp = -1;
    public long mGetTypeTimestamp = -1;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        C0HTH.LIZ("BDAlliance", "BaseMainProcessProvider.onCreate begin");
        C443700HLh.LIZ.LJIILL(getContext());
        if (!sIsOnCreated) {
            this.mOnCreateTimestamp = ToolUtils.LJFF();
            sIsOnCreated = true;
        }
        return true;
    }

    public String com_bytedance_alliance_base_component_BaseMainProcessProvider__getType$___twin___(Uri uri) {
        this.mGetTypeTimestamp = ToolUtils.LJFF();
        event(uri, "get_type_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "get_type_provider");
        return null;
    }

    public static String com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(BaseMainProcessProvider baseMainProcessProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, baseMainProcessProvider.getClass().getCanonicalName());
        return baseMainProcessProvider.com_bytedance_alliance_base_component_BaseMainProcessProvider__getType$___twin___(uri);
    }

    public Uri com_bytedance_alliance_base_component_BaseMainProcessProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "insert_provider");
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:10|(1:14)|15|67|16|65|17|63|18|61|19|(6:75|20|71|21|73|22)|47|(1:49)(1:51)|50|69|52|55|(2:57|(1:78))|59|60) */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0119, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.all.ba.com3.BaseMainProcessProvider", "e", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C0HTH.LIZJ("BDAlliance", "main provider event get extra error", r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void event(android.net.Uri r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alliance.base.component.BaseMainProcessProvider.event(android.net.Uri, java.lang.String):void");
    }

    public static Uri com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(BaseMainProcessProvider baseMainProcessProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, baseMainProcessProvider.getClass().getCanonicalName());
        return baseMainProcessProvider.com_bytedance_alliance_base_component_BaseMainProcessProvider__insert$___twin___(uri, contentValues);
    }

    public int com_bytedance_alliance_base_component_BaseMainProcessProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "delete_provider");
        return 0;
    }

    public static int com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(BaseMainProcessProvider baseMainProcessProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, baseMainProcessProvider.getClass().getCanonicalName());
        return baseMainProcessProvider.com_bytedance_alliance_base_component_BaseMainProcessProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_bytedance_alliance_base_component_BaseMainProcessProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "update_provider");
        return 0;
    }

    public static int com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(BaseMainProcessProvider baseMainProcessProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, baseMainProcessProvider.getClass().getCanonicalName());
        return baseMainProcessProvider.com_bytedance_alliance_base_component_BaseMainProcessProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_alliance_base_component_BaseMainProcessProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C0HTH.LIZ("BDAlliance", "BaseMainProcessProvider.query begin");
        this.mQueryTimestamp = ToolUtils.LJFF();
        event(uri, "query_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "query_provider");
        return null;
    }

    public static Cursor com_bytedance_alliance_base_component_BaseMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(BaseMainProcessProvider baseMainProcessProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, baseMainProcessProvider.getClass().getCanonicalName());
        return baseMainProcessProvider.com_bytedance_alliance_base_component_BaseMainProcessProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
