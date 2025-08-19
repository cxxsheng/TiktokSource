package androidx.core.content;

import X.C459530HtM;
import X.C637802Ub;
import X.InterfaceC638302Ug;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.fp.FileProviderUsedDetectorImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.launch.LazyFileProvider;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class FileProvider extends ContentProvider {
    public static final String[] COLUMNS = {"_display_name", "_size"};
    public static final File DEVICE_ROOT = new File("/");
    public static final HashMap<String, InterfaceC638302Ug> sCache = new HashMap<>();
    public String mAuthority;
    public Object mLazyProviderInfo;
    public InterfaceC638302Ug mLocalPathStrategy;
    public int mResourceId;

    public static Uri getUriForFile(Context context, String str, File file) {
        return androidx_core_content_FileProvider_com_ss_android_ugc_aweme_security_FileProviderLancet_getUriForFile(context, str, file);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_attachInfo(this, context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_openFile(this, uri, str);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public FileProvider() {
    }

    private InterfaceC638302Ug getLocalPathStrategy() {
        InterfaceC638302Ug interfaceC638302Ug;
        synchronized (this) {
            if (this.mLocalPathStrategy == null) {
                this.mLocalPathStrategy = getPathStrategy(getContext(), this.mAuthority, this.mResourceId);
            }
            interfaceC638302Ug = this.mLocalPathStrategy;
        }
        return interfaceC638302Ug;
    }

    public FileProvider(int i) {
        this.mResourceId = i;
    }

    public String androidx_core_content_FileProvider__getType$___twin___(Uri uri) {
        File fileLIZ = getLocalPathStrategy().LIZ(uri);
        int iLastIndexOf = fileLIZ.getName().lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileLIZ.getName().substring(iLastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
            return "application/octet-stream";
        }
        return "application/octet-stream";
    }

    public static int modeToMode(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if (!"w".equals(str) && !"wt".equals(str)) {
            if ("wa".equals(str)) {
                return 704643072;
            }
            if ("rw".equals(str)) {
                return 939524096;
            }
            if ("rwt".equals(str)) {
                return 1006632960;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid mode: ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return 738197504;
    }

    public static String[] copyOf(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, i);
        return strArr2;
    }

    public Uri androidx_core_content_FileProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public static Object[] copyOf(Object[] objArr, int i) {
        Object[] objArr2 = new Object[i];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return objArr2;
    }

    public static String androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(FileProvider fileProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.androidx_core_content_FileProvider__getType$___twin___(uri);
    }

    public static File buildPath(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    public ParcelFileDescriptor androidx_core_content_FileProvider__openFile$___twin___(Uri uri, String str) {
        return ParcelFileDescriptor.open(getLocalPathStrategy().LIZ(uri), modeToMode(str));
    }

    public static String androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_getType(FileProvider fileProvider, Uri uri) {
        if (fileProvider != null) {
            synchronized (fileProvider) {
                Object obj = fileProvider.mLazyProviderInfo;
                if (obj != null && (obj instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) obj);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(fileProvider, uri);
    }

    public void androidx_core_content_FileProvider__attachInfo$___twin___(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (!providerInfo.exported) {
            if (providerInfo.grantUriPermissions) {
                this.mAuthority = providerInfo.authority.split(";")[0];
                HashMap<String, InterfaceC638302Ug> map = sCache;
                synchronized (map) {
                    map.remove(this.mAuthority);
                }
                return;
            }
            throw new SecurityException("Provider must grant uri permissions");
        }
        throw new SecurityException("Provider must not be exported");
    }

    public static Uri androidx_core_content_FileProvider__getUriForFile$___twin___(Context context, String str, File file) {
        return getPathStrategy(context, str, 0).LIZIZ(file);
    }

    public int androidx_core_content_FileProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(getLocalPathStrategy().LIZ(uri)) ? 1 : 0;
    }

    public static Uri androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(FileProvider fileProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.androidx_core_content_FileProvider__insert$___twin___(uri, contentValues);
    }

    public static void androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_attachInfo(FileProvider fileProvider, Context context, ProviderInfo providerInfo) {
        if (fileProvider != null) {
            if (fileProvider.getContext() == null) {
                LazyFileProvider.securityCheck(providerInfo);
                fileProvider.mLazyProviderInfo = providerInfo;
                providerInfo.grantUriPermissions = false;
                try {
                    fileProvider.androidx_core_content_FileProvider__attachInfo$___twin___(context, providerInfo);
                } catch (SecurityException unused) {
                }
                providerInfo.grantUriPermissions = true;
                return;
            }
            fileProvider.androidx_core_content_FileProvider__attachInfo$___twin___(context, providerInfo);
            return;
        }
        throw new NullPointerException("androidx_core_content_FileProvider__attachInfo$___twin___");
    }

    public static ParcelFileDescriptor androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_openFile(FileProvider fileProvider, Uri uri, String str) {
        if (fileProvider != null) {
            synchronized (fileProvider) {
                Object obj = fileProvider.mLazyProviderInfo;
                if (obj != null && (obj instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) obj);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return fileProvider.androidx_core_content_FileProvider__openFile$___twin___(uri, str);
    }

    public static Uri androidx_core_content_FileProvider_com_ss_android_ugc_aweme_security_FileProviderLancet_getUriForFile(Context context, String str, File file) {
        Uri uriAndroidx_core_content_FileProvider__getUriForFile$___twin___ = androidx_core_content_FileProvider__getUriForFile$___twin___(context, str, file);
        SecurityServiceImpl.LJIIIIZZ().LJII();
        if (FileProviderUsedDetectorImpl.LIZ.LIZ(context, uriAndroidx_core_content_FileProvider__getUriForFile$___twin___, file)) {
            return new Uri.Builder().scheme(MiPushMessage.KEY_CONTENT).build();
        }
        return uriAndroidx_core_content_FileProvider__getUriForFile$___twin___;
    }

    public static InterfaceC638302Ug getPathStrategy(Context context, String str, int i) {
        InterfaceC638302Ug pathStrategy;
        HashMap<String, InterfaceC638302Ug> map = sCache;
        synchronized (map) {
            pathStrategy = map.get(str);
            if (pathStrategy == null) {
                try {
                    pathStrategy = parsePathStrategy(context, str, i);
                    map.put(str, pathStrategy);
                } catch (IOException e) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                } catch (XmlPullParserException e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            }
        }
        return pathStrategy;
    }

    public static InterfaceC638302Ug parsePathStrategy(Context context, String str, int i) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        C637802Ub c637802Ub = new C637802Ub(str);
        XmlResourceParser fileProviderPathsMetaData = getFileProviderPathsMetaData(context, str, context.getPackageManager().resolveContentProvider(str, 128), i);
        while (true) {
            int next = fileProviderPathsMetaData.next();
            if (next != 1) {
                if (next == 2) {
                    String name = fileProviderPathsMetaData.getName();
                    String attributeValue = fileProviderPathsMetaData.getAttributeValue(null, "name");
                    String attributeValue2 = fileProviderPathsMetaData.getAttributeValue(null, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                    if ("root-path".equals(name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = DEVICE_ROOT;
                    } else if ("files-path".equals(name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                    } else if ("cache-path".equals(name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
                    } else if ("external-path".equals(name)) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
                    } else if ("external-files-path".equals(name)) {
                        File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
                        if (externalFilesDirs.length > 0) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalFilesDirs[0];
                        } else {
                            continue;
                        }
                    } else if ("external-cache-path".equals(name)) {
                        File[] externalCacheDirs = ContextCompat.getExternalCacheDirs(context);
                        if (externalCacheDirs.length > 0) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = externalCacheDirs[0];
                        } else {
                            continue;
                        }
                    } else if ("external-media-path".equals(name)) {
                        File[] fileArrLIZ = C459530HtM.LIZ(context);
                        if (fileArrLIZ.length > 0) {
                            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = fileArrLIZ[0];
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                        File fileBuildPath = buildPath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, attributeValue2);
                        if (!TextUtils.isEmpty(attributeValue)) {
                            try {
                                c637802Ub.LIZIZ.put(attributeValue, fileBuildPath.getCanonicalFile());
                            } catch (IOException e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Failed to resolve canonical path for ");
                                sb.append(fileBuildPath);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
                            }
                        } else {
                            throw new IllegalArgumentException("Name must not be empty");
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                return c637802Ub;
            }
        }
    }

    public int androidx_core_content_FileProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    public static int androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(FileProvider fileProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.androidx_core_content_FileProvider__delete$___twin___(uri, str, strArr);
    }

    public static Uri getUriForFile(Context context, String str, File file, String str2) {
        return getUriForFile(context, str, file).buildUpon().appendQueryParameter("displayName", str2).build();
    }

    public static int androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_delete(FileProvider fileProvider, Uri uri, String str, String[] strArr) {
        if (fileProvider != null) {
            synchronized (fileProvider) {
                Object obj = fileProvider.mLazyProviderInfo;
                if (obj != null && (obj instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) obj);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(fileProvider, uri, str, strArr);
    }

    public static XmlResourceParser getFileProviderPathsMetaData(Context context, String str, ProviderInfo providerInfo, int i) {
        if (providerInfo != null) {
            if (providerInfo.metaData == null && i != 0) {
                Bundle bundle = new Bundle(1);
                providerInfo.metaData = bundle;
                bundle.putInt("android.support.FILE_PROVIDER_PATHS", i);
            }
            XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (xmlResourceParserLoadXmlMetaData != null) {
                return xmlResourceParserLoadXmlMetaData;
            }
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Couldn't find meta-data for provider with authority ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(FileProvider fileProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.androidx_core_content_FileProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor androidx_core_content_FileProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        String name;
        File fileLIZ = getLocalPathStrategy().LIZ(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = COLUMNS;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                if (queryParameter == null) {
                    name = fileLIZ.getName();
                } else {
                    name = queryParameter;
                }
                objArr[i2] = name;
            } else if ("_size".equals(str3)) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(fileLIZ.length());
            }
            i2 = i;
        }
        String[] strArrCopyOf = copyOf(strArr3, i2);
        Object[] objArrCopyOf = copyOf(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(strArrCopyOf, 1);
        matrixCursor.addRow(objArrCopyOf);
        return matrixCursor;
    }

    public static Cursor androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(FileProvider fileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, fileProvider.getClass().getCanonicalName());
        return fileProvider.androidx_core_content_FileProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }

    public static Cursor androidx_core_content_FileProvider_com_ss_android_ugc_aweme_lancet_launch_LazyFileProvider_query(FileProvider fileProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (fileProvider != null) {
            synchronized (fileProvider) {
                Object obj = fileProvider.mLazyProviderInfo;
                if (obj != null && (obj instanceof ProviderInfo)) {
                    try {
                        fileProvider.attachInfo(fileProvider.getContext(), (ProviderInfo) obj);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        throw new RuntimeException(th);
                    }
                }
            }
        }
        return androidx_core_content_FileProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(fileProvider, uri, strArr, str, strArr2, str2);
    }
}
