package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.debug.filemanager.Node;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.util.ClipboardManagerUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0wLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1781280wLT {
    public static final String[] LIZ = {"bdp", "appbrand", "unisus", "multi_process_sp"};

    public static final long LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "file.listFiles()");
            long jLIZ = 0;
            for (File child : fileArrListFiles) {
                Intrinsics.checkNotNullExpressionValue(child, "child");
                jLIZ += LIZ(child);
            }
            return jLIZ;
        }
        return file.length();
    }

    public static void LJFF(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), text, 0));
    }

    public static final void LIZIZ(Node node, AppCompatActivity context) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ClipboardManagerUtil.set(node.LIZ.getAbsolutePath(), context);
            LJFF(context, "copied to clipboard");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.fil17.fil24", "coppat", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ProjectSettingFileManager_", "clipboard error", e);
        }
    }

    public static final void LIZLLL(AppCompatActivity activity, File file) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (file == null) {
            return;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(file.getAbsolutePath()));
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("creating intent, mimeType is ");
            sb.append(mimeTypeFromExtension);
            BdpLogger.d("ProjectSettingFileManager_", StringBuilderCache.release(sb));
        }
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "*/*";
        }
        intent.setType(mimeTypeFromExtension);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("creating intent, type is ");
            sb2.append(intent.getType());
            BdpLogger.d("ProjectSettingFileManager_", StringBuilderCache.release(sb2));
        }
        intent.putExtra("android.intent.extra.TITLE", file.getName());
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 99);
    }

    public static final boolean LIZJ(Context context, Uri uri, File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        FileInputStream fileInputStream = new FileInputStream(file);
        OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream != null) {
            byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
            Intrinsics.checkNotNullExpressionValue(bArrObtainBytes, "obtainBytes(IOUtils.TMP_BUF_SIZE)");
            try {
                try {
                    new Ref.IntRef();
                    while (true) {
                        int i = fileInputStream.read(bArrObtainBytes);
                        if (i > 0) {
                            outputStreamOpenOutputStream.write(bArrObtainBytes, 0, i);
                        } else {
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            fileInputStream.close();
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                            return true;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.fil17.fil24", "fiiostr1buri", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    fileInputStream.close();
                    outputStreamOpenOutputStream.flush();
                    outputStreamOpenOutputStream.close();
                }
            } catch (Throwable th) {
                TmpBufPool.recycleBytes(bArrObtainBytes);
                fileInputStream.close();
                outputStreamOpenOutputStream.flush();
                outputStreamOpenOutputStream.close();
                throw th;
            }
        }
        return false;
    }

    public static final boolean LJ(Context context, Uri parentUri, File file) throws FileNotFoundException {
        String treeDocumentId;
        Intrinsics.checkNotNullParameter(parentUri, "parentUri");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (DocumentsContract.isDocumentUri(context, parentUri)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(file.getName());
                sb.append(" getting documentID, in if");
                BdpLogger.i("ProjectSettingFileManager_", StringBuilderCache.release(sb));
                treeDocumentId = DocumentsContract.getDocumentId(parentUri);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(file.getName());
                sb2.append(" getting documentID, in else");
                BdpLogger.i("ProjectSettingFileManager_", StringBuilderCache.release(sb2));
                treeDocumentId = DocumentsContract.getTreeDocumentId(parentUri);
            }
            Uri uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(parentUri, treeDocumentId), "vnd.android.document/directory", file.getName());
            if (uriCreateDocument == null) {
                return false;
            }
            File[] fileArrListFiles = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "folder.listFiles()");
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "f.absolutePath");
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(absolutePath));
                    ContentResolver contentResolver = context.getContentResolver();
                    if (mimeTypeFromExtension == null) {
                        mimeTypeFromExtension = "*/*";
                    }
                    Uri uriCreateDocument2 = DocumentsContract.createDocument(contentResolver, uriCreateDocument, mimeTypeFromExtension, file2.getName());
                    if (uriCreateDocument2 != null) {
                        LIZJ(context, uriCreateDocument2, file2);
                    } else {
                        BdpLogger.i("ProjectSettingFileManager_", "create copied File fail");
                    }
                } else if (file2.isDirectory()) {
                    LJ(context, uriCreateDocument, file2);
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.deb.fil17.fil24", "safol2buricon81", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("copyFolderByUri", "save folder error", e);
            return false;
        }
    }
}
