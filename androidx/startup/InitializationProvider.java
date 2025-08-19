package androidx.startup;

import X.C821370W3w;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;
import com.bytedance.android.ug.expore.ExploreServiceImpl;

/* loaded from: classes13.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            if (context.getApplicationContext() != null) {
                C821370W3w c821370W3wLIZJ = C821370W3w.LIZJ(context);
                c821370W3wLIZJ.getClass();
                try {
                    try {
                        Trace.beginSection("Startup");
                        c821370W3wLIZJ.LIZ(c821370W3wLIZJ.LIZJ.getPackageManager().getProviderInfo(new ComponentName(c821370W3wLIZJ.LIZJ.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                        return true;
                    } catch (PackageManager.NameNotFoundException e) {
                        throw new StartupException(e);
                    }
                } finally {
                    Trace.endSection();
                }
            }
            return true;
        }
        throw new StartupException("Context cannot be null");
    }

    public final String androidx_startup_InitializationProvider__getType$___twin___(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    public final Uri androidx_startup_InitializationProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    public static String androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(InitializationProvider initializationProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, initializationProvider.getClass().getCanonicalName());
        return initializationProvider.androidx_startup_InitializationProvider__getType$___twin___(uri);
    }

    public final int androidx_startup_InitializationProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    public static Uri androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(InitializationProvider initializationProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, initializationProvider.getClass().getCanonicalName());
        return initializationProvider.androidx_startup_InitializationProvider__insert$___twin___(uri, contentValues);
    }

    public final int androidx_startup_InitializationProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    public static int androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(InitializationProvider initializationProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, initializationProvider.getClass().getCanonicalName());
        return initializationProvider.androidx_startup_InitializationProvider__delete$___twin___(uri, str, strArr);
    }

    public final Cursor androidx_startup_InitializationProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    public static int androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(InitializationProvider initializationProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, initializationProvider.getClass().getCanonicalName());
        return initializationProvider.androidx_startup_InitializationProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor androidx_startup_InitializationProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(InitializationProvider initializationProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, initializationProvider.getClass().getCanonicalName());
        return initializationProvider.androidx_startup_InitializationProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
