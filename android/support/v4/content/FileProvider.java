package android.support.v4.content;

import X.C0HTH;
import X.C0HWA;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes3.dex */
public class FileProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public String android_support_v4_content_FileProvider__getType$___twin___(Uri uri) {
        parseProviderParams(uri, "get_type_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "get_type_provider");
        return null;
    }

    public static String android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(FileProvider fileProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.android_support_v4_content_FileProvider__getType$___twin___(uri);
    }

    private void parseProviderParams(Uri uri, String str) {
        if (uri == null) {
            C0HTH.LIZIZ("BDAlliance", "[parseProviderParams]file provider uri is null");
        } else {
            C0HWA.onProviderEvent(getContext(), uri, str, getClass().getName());
        }
    }

    public Uri android_support_v4_content_FileProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "insert_provider");
        return null;
    }

    public static Uri android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(FileProvider fileProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.android_support_v4_content_FileProvider__insert$___twin___(uri, contentValues);
    }

    public int android_support_v4_content_FileProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "delete_provider");
        return 0;
    }

    public static int android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(FileProvider fileProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.android_support_v4_content_FileProvider__delete$___twin___(uri, str, strArr);
    }

    public int android_support_v4_content_FileProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "update_provider");
        return 0;
    }

    public static int android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(FileProvider fileProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.android_support_v4_content_FileProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor android_support_v4_content_FileProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        parseProviderParams(uri, "query_provider");
        PushServiceManager.get().getPushExternalService().onContentProviderLaunch(getClass().getName(), "query_provider");
        return null;
    }

    public static Cursor android_support_v4_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(FileProvider fileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.android_support_v4_content_FileProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
