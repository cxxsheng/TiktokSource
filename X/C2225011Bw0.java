package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.OpenEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Bw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225011Bw0 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r2) {
        /*
            int r0 = r2.hashCode()
            java.lang.String r1 = "w"
            switch(r0) {
                case 97: goto L6d;
                case 114: goto L64;
                case 119: goto L5d;
                case 3050: goto L54;
                case 3122: goto L4b;
                case 3127: goto L42;
                case 3577: goto L39;
                case 3732: goto L30;
                case 3809: goto L27;
                case 96825: goto L1e;
                case 96980: goto L15;
                case 118122: goto Lc;
                default: goto L9;
            }
        L9:
            java.lang.String r1 = ""
        Lb:
            return r1
        Lc:
            java.lang.String r0 = "wx+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L15:
            java.lang.String r0 = "ax+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L1e:
            java.lang.String r0 = "as+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L27:
            java.lang.String r0 = "wx"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lb
            goto L9
        L30:
            java.lang.String r0 = "w+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L39:
            java.lang.String r0 = "r+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L42:
            java.lang.String r0 = "ax"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
            goto L9
        L4b:
            java.lang.String r0 = "as"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
            goto L9
        L54:
            java.lang.String r0 = "a+"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto L9
        L5d:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Lb
            goto L9
        L64:
            java.lang.String r1 = "r"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Lb
            goto L9
        L6d:
            java.lang.String r0 = "a"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
            goto L9
        L76:
            java.lang.String r1 = "rw"
            return r1
        L79:
            java.lang.String r1 = "wa"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2225011Bw0.LIZ(java.lang.String):java.lang.String");
    }

    public static OpenEntity.Result LIZIZ(BdpAppContext appContext, OpenEntity.Request request) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            if (MglPathUtil.LIZJ(request.filePath)) {
                String realPath = ((PathService) appContext.getService(PathService.class)).toRealPath(request.filePath);
                File finalCanonicalFile = IOUtils.getFinalCanonicalFile(realPath);
                if (finalCanonicalFile == null) {
                    return new OpenEntity.Result(ResultType.FAIL);
                }
                if (!MglPathUtil.LIZIZ(request.filePath)) {
                    return new OpenEntity.Result(ResultType.READ_PERMISSION_DENIED);
                }
                if (finalCanonicalFile.isDirectory() && !Intrinsics.areEqual(request.flag, "r")) {
                    return new OpenEntity.Result(ResultType.ILLEGAL_OPERATE_ON_DIR);
                }
                Intent intent = null;
                if (StringsKt__StringsKt.contains$default((CharSequence) request.flag, (CharSequence) "x", false, 2, (Object) null) && finalCanonicalFile.exists()) {
                    return new OpenEntity.Result(ResultType.ALREADY_EXIST);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) request.flag, (CharSequence) "a", false, 2, (Object) null) && !finalCanonicalFile.exists()) {
                    finalCanonicalFile.createNewFile();
                }
                if ((Intrinsics.areEqual(request.flag, "r") || Intrinsics.areEqual(request.flag, "r+")) && !finalCanonicalFile.exists()) {
                    return new OpenEntity.Result(ResultType.NO_SUCH_FILE);
                }
                String strLIZ = LIZ(request.flag);
                if (strLIZ.length() == 0) {
                    return new OpenEntity.Result(ResultType.OPEN_FLAG_IS_NOT_PERMITTED);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "r", false, 2, (Object) null) && !((PathService) appContext.getService(PathService.class)).isReadable(finalCanonicalFile)) {
                    return new OpenEntity.Result(ResultType.READ_PERMISSION_DENIED);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null) && !((PathService) appContext.getService(PathService.class)).isWritable(finalCanonicalFile)) {
                    return new OpenEntity.Result(ResultType.WRITE_PERMISSION_DENIED);
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) request.flag, (CharSequence) "w", false, 2, (Object) null) && finalCanonicalFile.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(finalCanonicalFile);
                }
                ContentResolver contentResolver = appContext.getApplicationContext().getContentResolver();
                Activity currentActivity = appContext.getCurrentActivity();
                Activity currentActivity2 = appContext.getCurrentActivity();
                if (currentActivity2 != null) {
                    intent = currentActivity2.getIntent();
                }
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(C1781630wM2.LIZ(currentActivity, intent, new File(realPath)), strLIZ);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return new OpenEntity.Result(ResultType.OPEN_FILE_FAIL_WITH_FLAG);
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                ((FileService) appContext.getService(FileService.class)).setFd(string, new FileService.FileDescriptorEntity(parcelFileDescriptorOpenFileDescriptor, request.flag));
                return new OpenEntity.Result(ResultType.SUCCESS, string);
            }
            return new OpenEntity.Result(ResultType.CANNOT_OPERATE_PKG_FILE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandOpenHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
            OpenEntity.Result result = new OpenEntity.Result(ResultType.FAIL);
            result.setThrowable(e);
            return result;
        }
    }
}
