package com.bytedance.alliance.base.component;

import X.C0HLE;
import X.C0HTH;
import X.C440770HAa;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.alliance.base.component.PreLoadMainProcessProvider;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class PreLoadMainProcessProvider extends ContentProvider {
    public final String TAG = "PreLoadMainProcessProvider";

    public int com_bytedance_alliance_base_component_PreLoadMainProcessProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Uri com_bytedance_alliance_base_component_PreLoadMainProcessProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_alliance_base_component_PreLoadMainProcessProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_alliance_base_component_PreLoadMainProcessProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public String com_bytedance_alliance_base_component_PreLoadMainProcessProvider__getType$___twin___(Uri uri) {
        if (uri == null) {
            C0HTH.LJ("PreLoadMainProcessProvider", "provider event uri is null");
            return null;
        }
        final String queryParameter = uri.getQueryParameter("pre_load_reason");
        if (TextUtils.isEmpty(queryParameter)) {
            C0HTH.LJ("PreLoadMainProcessProvider", "preLoadReason is null");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadReason is ");
        sb.append(queryParameter);
        C0HTH.LIZ("PreLoadMainProcessProvider", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(queryParameter)) {
            ((C0HLE) C0HLE.LJJII()).LJJIIZ();
            ((C0HLE) C0HLE.LJJII()).LJJIIJZLJL(true);
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HLK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C443700HLh.LIZ.LJII().onPreLoadEvent(this.b.getContext(), queryParameter, PreLoadMainProcessProvider.class);
            }
        });
        return null;
    }

    public static String com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(PreLoadMainProcessProvider preLoadMainProcessProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, preLoadMainProcessProvider.getClass().getCanonicalName());
        return preLoadMainProcessProvider.com_bytedance_alliance_base_component_PreLoadMainProcessProvider__getType$___twin___(uri);
    }

    public static Uri com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(PreLoadMainProcessProvider preLoadMainProcessProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, preLoadMainProcessProvider.getClass().getCanonicalName());
        return preLoadMainProcessProvider.com_bytedance_alliance_base_component_PreLoadMainProcessProvider__insert$___twin___(uri, contentValues);
    }

    public static int com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(PreLoadMainProcessProvider preLoadMainProcessProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, preLoadMainProcessProvider.getClass().getCanonicalName());
        return preLoadMainProcessProvider.com_bytedance_alliance_base_component_PreLoadMainProcessProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(PreLoadMainProcessProvider preLoadMainProcessProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, preLoadMainProcessProvider.getClass().getCanonicalName());
        return preLoadMainProcessProvider.com_bytedance_alliance_base_component_PreLoadMainProcessProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_alliance_base_component_PreLoadMainProcessProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(PreLoadMainProcessProvider preLoadMainProcessProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, preLoadMainProcessProvider.getClass().getCanonicalName());
        return preLoadMainProcessProvider.com_bytedance_alliance_base_component_PreLoadMainProcessProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
