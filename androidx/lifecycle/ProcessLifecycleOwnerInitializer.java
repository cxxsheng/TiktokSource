package androidx.lifecycle;

import X.C813710VpG;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ProcessLifecycleOwnerInitializer extends ContentProvider {
    public int androidx_lifecycle_ProcessLifecycleOwnerInitializer__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String androidx_lifecycle_ProcessLifecycleOwnerInitializer__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri androidx_lifecycle_ProcessLifecycleOwnerInitializer__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor androidx_lifecycle_ProcessLifecycleOwnerInitializer__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int androidx_lifecycle_ProcessLifecycleOwnerInitializer__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        C813710VpG.LIZ(getContext());
        ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.Companion;
        Context context = getContext();
        companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ProcessLifecycleOwner.newInstance.attach$lifecycle_process_release(context);
        return true;
    }

    public static String androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(ProcessLifecycleOwnerInitializer processLifecycleOwnerInitializer, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, processLifecycleOwnerInitializer.getClass().getCanonicalName());
        return processLifecycleOwnerInitializer.androidx_lifecycle_ProcessLifecycleOwnerInitializer__getType$___twin___(uri);
    }

    public static Uri androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(ProcessLifecycleOwnerInitializer processLifecycleOwnerInitializer, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, processLifecycleOwnerInitializer.getClass().getCanonicalName());
        return processLifecycleOwnerInitializer.androidx_lifecycle_ProcessLifecycleOwnerInitializer__insert$___twin___(uri, contentValues);
    }

    public static int androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(ProcessLifecycleOwnerInitializer processLifecycleOwnerInitializer, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, processLifecycleOwnerInitializer.getClass().getCanonicalName());
        return processLifecycleOwnerInitializer.androidx_lifecycle_ProcessLifecycleOwnerInitializer__delete$___twin___(uri, str, strArr);
    }

    public static int androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(ProcessLifecycleOwnerInitializer processLifecycleOwnerInitializer, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, processLifecycleOwnerInitializer.getClass().getCanonicalName());
        return processLifecycleOwnerInitializer.androidx_lifecycle_ProcessLifecycleOwnerInitializer__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor androidx_lifecycle_ProcessLifecycleOwnerInitializer_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(ProcessLifecycleOwnerInitializer processLifecycleOwnerInitializer, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, processLifecycleOwnerInitializer.getClass().getCanonicalName());
        return processLifecycleOwnerInitializer.androidx_lifecycle_ProcessLifecycleOwnerInitializer__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
