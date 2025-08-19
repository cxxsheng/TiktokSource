package X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.IDataChangedListener;
import com.bytedance.push.settings.storage.MainProcessSettingsProvider;
import com.bytedance.push.settings.storage.SmpProcessSettingsProvider;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441230HBu implements C0HCH {
    public static boolean LIZLLL;
    public final Context LIZ;
    public final String LIZIZ;
    public final Map<IDataChangedListener, ContentObserver> LIZJ = new ConcurrentHashMap();

    public static ContentProviderClient LIZIZ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1364625907);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static ContentProviderClient LIZJ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-399546451);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HBq] */
    @Override // X.C0HCH
    public final SharedPreferences.Editor edit() {
        final Context context = this.LIZ;
        final String str = this.LIZIZ;
        final ?? r0 = new InterfaceC441200HBr() { // from class: X.0HBq
        };
        return new SharedPreferences.Editor(context, str, r0) { // from class: X.0HBp
            public final InterfaceC441200HBr LIZ;
            public final String LIZIZ;
            public final Context LIZJ;
            public final ContentValues LIZLLL = new ContentValues();

            public static ContentProviderClient LIZ(ContentResolver contentResolver, Uri uri) {
                if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
                    return contentResolver.acquireUnstableContentProviderClient(uri);
                }
                Object[] objArr = {uri};
                if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
                    return contentResolver.acquireUnstableContentProviderClient(uri);
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
                extraInfo.setHashTokenValue(-319372567);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
                return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
            }

            @Override // android.content.SharedPreferences.Editor
            public final boolean commit() {
                return false;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor clear() {
                throw new UnsupportedOperationException("no support clear");
            }

            @Override // android.content.SharedPreferences.Editor
            public final synchronized void apply() {
                C0HCI c0hci = new C0HCI(this.LIZIZ, "key", "val", "type");
                try {
                    InterfaceC441200HBr interfaceC441200HBr = this.LIZ;
                    Context context2 = this.LIZJ;
                    ((C441190HBq) interfaceC441200HBr).getClass();
                    Uri uriLIZLLL = C441230HBu.LIZLLL(context2, c0hci);
                    if (Build.VERSION.SDK_INT >= 29) {
                        ContentProviderClient contentProviderClientLIZ = LIZ(this.LIZJ.getContentResolver(), uriLIZLLL);
                        if (contentProviderClientLIZ != null) {
                            try {
                                contentProviderClientLIZ.insert(uriLIZLLL, this.LIZLLL);
                                contentProviderClientLIZ.close();
                            } catch (Throwable th) {
                                contentProviderClientLIZ.close();
                                throw th;
                            }
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.LIZJ.getContentResolver(), uriLIZLLL, this.LIZLLL);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pus.set1.sto1.MultiProcessSpStorage$EditorImpl", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[apply]exception:");
                    sb.append(th2.getLocalizedMessage());
                    StringBuilderCache.release(sb);
                }
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor remove(String str2) {
                this.LIZLLL.putNull(str2);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putString(String str2, String str3) {
                this.LIZLLL.put(str2, str3);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putBoolean(String str2, boolean z) {
                this.LIZLLL.put(str2, Boolean.valueOf(z));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putFloat(String str2, float f) {
                this.LIZLLL.put(str2, Float.valueOf(f));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putInt(String str2, int i) {
                this.LIZLLL.put(str2, Integer.valueOf(i));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putLong(String str2, long j) {
                this.LIZLLL.put(str2, Long.valueOf(j));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putStringSet(String str2, Set<String> set) {
                throw new UnsupportedOperationException("putStringSet not support");
            }

            {
                this.LIZJ = context.getApplicationContext();
                this.LIZ = r0;
                this.LIZIZ = str;
            }
        };
    }

    @Override // X.C0HCH
    public final boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    @Override // X.C0HCH
    public final float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    @Override // X.C0HCH
    public final int getInt(String str) {
        return getInt(str, 0);
    }

    @Override // X.C0HCH
    public final long getLong(String str) {
        return getLong(str, 0L);
    }

    @Override // X.C0HCH
    public final String getString(String str) {
        return getString(str, null);
    }

    public static void LJFF(Cursor cursor) {
        try {
            cursor.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MultiProcessSpStorage", "safclo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final Cursor LJ(Uri uri) {
        Cursor cursorQuery = null;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "getSpCursor", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getSpCursor]exception:");
            sb.append(th.getLocalizedMessage());
            StringBuilderCache.release(sb);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            ContentProviderClient contentProviderClientLIZIZ = LIZIZ(this.LIZ.getContentResolver(), uri);
            if (contentProviderClientLIZIZ != null) {
                try {
                    cursorQuery = contentProviderClientLIZIZ.query(uri, null, null, null, null);
                    return cursorQuery;
                } finally {
                    contentProviderClientLIZIZ.close();
                }
            }
            return cursorQuery;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZ.getContentResolver(), uri, null, null, null, null);
    }

    @Override // X.C0HCH
    public final void unregisterValChanged(IDataChangedListener iDataChangedListener) {
        ContentObserver contentObserverRemove;
        if (iDataChangedListener == null || (contentObserverRemove = this.LIZJ.remove(iDataChangedListener)) == null) {
            return;
        }
        ContentResolver contentResolver = this.LIZ.getContentResolver();
        if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
            Object[] objArr = {contentObserverRemove};
            if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-176241856);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.unregisterContentObserver(contentObserverRemove);
    }

    @Override // X.C0HCH
    public final boolean contains(String str) {
        try {
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = null;
            Uri uriLIZLLL = LIZLLL(this.LIZ, null);
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentProviderClient contentProviderClientLIZJ = LIZJ(this.LIZ.getContentResolver(), uriLIZLLL);
                    if (contentProviderClientLIZJ == null) {
                        return false;
                    }
                    try {
                        String authority = uriLIZLLL.getAuthority();
                        String str2 = this.LIZIZ;
                        Bundle bundle = new Bundle();
                        bundle.putString("_storage_key", str2);
                        bundle.putString("_key", str);
                        bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = contentProviderClientLIZJ.call(authority, "_contains", null, bundle);
                        contentProviderClientLIZJ.close();
                    } catch (Throwable th) {
                        contentProviderClientLIZJ.close();
                        throw th;
                    }
                } else {
                    ContentResolver contentResolver = this.LIZ.getContentResolver();
                    String str3 = this.LIZIZ;
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_storage_key", str3);
                    bundle2.putString("_key", str);
                    bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uriLIZLLL, "_contains", null, bundle2);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pus.set1.sto1.MultiProcessSpStorage", "con11", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[contains]exception:");
                sb.append(th2.getLocalizedMessage());
                StringBuilderCache.release(sb);
            }
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
                return false;
            }
            return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getBoolean("_result");
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.pus.set1.sto1.MultiProcessSpStorage", "con11", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static synchronized Uri LIZLLL(Context context, C0HCI c0hci) {
        if (LIZLLL) {
            return SmpProcessSettingsProvider.getContentUri(context, c0hci);
        }
        return MainProcessSettingsProvider.getContentUri(context, c0hci);
    }

    @Override // X.C0HCH
    public final float getFloat(String str, float f) {
        float f2;
        try {
            Cursor cursorLJ = LJ(LIZLLL(this.LIZ, new C0HCI(this.LIZIZ, str, String.valueOf(f), "float")));
            if (cursorLJ != null) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gflva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (cursorLJ.moveToFirst()) {
                    f2 = cursorLJ.getFloat(0);
                } else {
                    f2 = f;
                }
                LJFF(cursorLJ);
                return f2;
            }
            return f;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gfl", "java/lang/Throwable", ProfileManager.VERSION);
            return f;
        }
    }

    @Override // X.C0HCH
    public final int getInt(String str, int i) {
        int i2;
        try {
            Cursor cursorLJ = LJ(LIZLLL(this.LIZ, new C0HCI(this.LIZIZ, str, String.valueOf(i), "integer")));
            if (cursorLJ != null) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (cursorLJ.moveToFirst()) {
                    i2 = cursorLJ.getInt(0);
                } else {
                    i2 = i;
                }
                LJFF(cursorLJ);
                return i2;
            }
            return i;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    @Override // X.C0HCH
    public final String getString(String str, String str2) {
        String string;
        try {
            Cursor cursorLJ = LJ(LIZLLL(this.LIZ, new C0HCI(this.LIZIZ, str, str2, "string")));
            if (cursorLJ != null) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (cursorLJ.moveToFirst()) {
                    string = cursorLJ.getString(0);
                } else {
                    string = str2;
                }
                LJFF(cursorLJ);
                return string;
            }
            return str2;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }

    public C441230HBu(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create MultiProcessSpStorage with storageKey:");
        sb.append(str);
        sb.append(" isSmp will be set to false");
        StringBuilderCache.release(sb);
        this.LIZ = context;
        this.LIZIZ = str;
        LIZLLL = false;
    }

    @Override // X.C0HCH
    public final boolean getBoolean(String str, boolean z) {
        boolean z2;
        try {
            Cursor cursorLJ = LJ(LIZLLL(this.LIZ, new C0HCI(this.LIZIZ, str, String.valueOf(z), "boolean")));
            if (cursorLJ != null) {
                try {
                } finally {
                    try {
                        z2 = z;
                        return z2;
                    } finally {
                    }
                }
                if (cursorLJ.moveToFirst()) {
                    z2 = false;
                    if (cursorLJ.getInt(0) > 0) {
                        z2 = true;
                    }
                } else {
                    z2 = z;
                }
                return z2;
            }
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    @Override // X.C0HCH
    public final long getLong(String str, long j) {
        long j2;
        try {
            Cursor cursorLJ = LJ(LIZLLL(this.LIZ, new C0HCI(this.LIZIZ, str, String.valueOf(j), "long")));
            if (cursorLJ != null) {
                try {
                } finally {
                    try {
                        j2 = j;
                        return j2;
                    } finally {
                    }
                }
                if (cursorLJ.moveToFirst()) {
                    j2 = cursorLJ.getLong(0);
                } else {
                    j2 = j;
                }
                return j2;
            }
            return j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }

    public C441230HBu(Context context, String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create MultiProcessSpStorage with storageKey:");
        sb.append(str);
        sb.append(" isSmp: ");
        sb.append(true);
        StringBuilderCache.release(sb);
        this.LIZ = context;
        this.LIZIZ = str;
        LIZLLL = true;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C441240HBv c441240HBv) {
        CallbackContextCarrier.captureAndSet(c441240HBv);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c441240HBv};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1863640365);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c441240HBv);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0HBv, java.lang.Object] */
    @Override // X.C0HCH
    public final void registerValChanged(Context context, String str, String str2, final IDataChangedListener iDataChangedListener) {
        Uri observerUri;
        if (iDataChangedListener == null || (observerUri = MainProcessSettingsProvider.getObserverUri(context, this.LIZIZ, str, str2)) == null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiProcessSpStorage_registerValChanged");
        final TransmitHandler transmitHandler2 = transmitHandler;
        ?? r2 = new ContentObserver(transmitHandler2) { // from class: X.0HBv
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    super.onChange(z, uri);
                    iDataChangedListener.onChange();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        try {
            LIZ(context.getContentResolver(), observerUri, r2);
            ((ConcurrentHashMap) this.LIZJ).put(iDataChangedListener, r2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.sto1.MultiProcessSpStorage", "registerValChanged", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when  registerContentObserver:");
            sb.append(th.getLocalizedMessage());
            StringBuilderCache.release(sb);
        }
    }
}
