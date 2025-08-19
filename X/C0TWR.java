package X;

import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TWR {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static String LIZIZ(File file) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        Closeable closeable = null;
        if (file.length() > 500) {
            FileInputStream fileInputStreamLIZJ = C757900ThR.LIZJ(file);
            try {
                if (fileInputStreamLIZJ != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream(LivePhotoEditExperiments.DEFAULT);
                        try {
                            C757900ThR.LIZIZ(fileInputStreamLIZJ, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();
                            file = byteArrayOutputStream;
                        } catch (IOException e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arr3.arr4", "reainpstr1", "java/io/IOException", ProfileManager.VERSION);
                            file = byteArrayOutputStream;
                            C757900ThR.LIZ(file);
                            return C0HJ8.LIZJ(byteArray);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        byteArrayOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        C757900ThR.LIZ(closeable);
                        throw th;
                    }
                    C757900ThR.LIZ(file);
                }
                return C0HJ8.LIZJ(byteArray);
            } catch (Throwable th2) {
                th = th2;
                closeable = file;
            }
        } else {
            return C0HJ8.LIZ(file, null);
        }
    }

    public static boolean LIZLLL(String str, C0TWM c0twm) {
        String str2 = c0twm.LIZIZ.LIZIZ;
        if (str2 == null) {
            return true;
        }
        Intrinsics.checkNotNull(str2);
        String strLIZ = C1893310zGA.LIZ(str, str2, DraftResourceType.INFINI_PREVIEW.getNameSpace());
        if (!FileUtils.LIZ(strLIZ)) {
            return true;
        }
        if (PublishFailOpt.LIZ().getDraftSaveCheckOpt() && FileUtils.LIZ(c0twm.LIZIZ.LIZIZ)) {
            String str3 = c0twm.LIZIZ.LIZIZ;
            Intrinsics.checkNotNull(str3);
            if (!LIZ("need_copy_check", str3, strLIZ)) {
                return true;
            }
        }
        C0TWN c0twn = c0twm.LIZIZ;
        c0twn.LIZIZ = strLIZ;
        c0twn.LIZJ = strLIZ;
        C0TWQ c0twq = C0TWQ.LIZ;
        Intrinsics.checkNotNullParameter(c0twq, "<set-?>");
        c0twm.LIZ = c0twq;
        return false;
    }

    public static boolean LIZ(final String scene, final String sourceFile, String targetFile) {
        final boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        Intrinsics.checkNotNullParameter(targetFile, "targetFile");
        final C0TWN c0twn = new C0TWN(null, null, targetFile, 11);
        final long jLJFF = FileAdapterUtils.LJFF(sourceFile);
        final long jLJFF2 = FileAdapterUtils.LJFF(c0twn.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArrowCopyHandler [copyCompletely]: sourceSize = ");
        sb.append(jLJFF);
        sb.append(" targetSize: ");
        sb.append(jLJFF2);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (jLJFF == jLJFF2 && jLJFF2 > 0) {
            z = true;
        } else {
            z = false;
        }
        CreativeMonitorExperiment.LJII("infini_draft_copy_complete_check", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.arrow.ArrowCopyProcessor$copyCompletely$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("is_success", str);
                creativeMobEvent.appendParam("source_size", jLJFF);
                creativeMobEvent.appendParam("target_size", jLJFF2);
                creativeMobEvent.appendParam("source_path", sourceFile);
                creativeMobEvent.appendParam("target_path", c0twn.LIZJ);
                return Unit.INSTANCE;
            }
        });
        return z;
    }

    public static boolean LIZJ(File file, String str, DraftResourceType draftResourceType) {
        File file2 = new File(C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(draftResourceType), file.getName());
        if (!file2.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isSrcEquals2TargetFile]: targetFileInDraft: ");
            sb.append(file2);
            sb.append(" not exist");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb));
            return false;
        }
        long length = file.length();
        long length2 = file2.length();
        if (length != length2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isSrcEquals2TargetFile]: src: ");
            sb2.append(file);
            sb2.append(" length: ");
            sb2.append(length);
            sb2.append(" target: ");
            sb2.append(file2);
            sb2.append(" length: ");
            sb2.append(length2);
            sb2.append(" not equal");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb2));
            return false;
        }
        if (!Intrinsics.areEqual(LIZIZ(file), LIZIZ(file2))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[isSrcEquals2TargetFile]: src: ");
            sb3.append(file);
            sb3.append(" target: ");
            sb3.append(file2);
            sb3.append(" md5 not equal");
            DraftMonitorLog.LJI(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }

    public static void LJ(String str, C0TWM task, int i) {
        Object objCreateFailure;
        boolean zLIZ;
        DraftResourceType draftResourceType;
        String strConvertUriToPath;
        File first;
        Intrinsics.checkNotNullParameter(task, "task");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ArrowCopyHandler [processSave]: ");
            sb.append(AwemeDraftExtension.LJIJ(i));
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            zLIZ = false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.arr3.arr4", "pr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (str != null && str.length() != 0) {
            if (AwemeDraftExtension.LJIJ(i)) {
                draftResourceType = DraftResourceType.INFINI_RECORD;
            } else {
                draftResourceType = DraftResourceType.INFINI_PREVIEW;
            }
            if (LIZLLL(str, task)) {
                if (C232500oK.LIZ()) {
                    if (FileUtils.LIZ(task.LIZIZ.LIZIZ) && FileAdapterUtils.LJFF(task.LIZIZ.LIZIZ) > 0) {
                        zLIZ = true;
                    }
                } else {
                    zLIZ = FileUtils.LIZ(task.LIZIZ.LIZIZ);
                }
                String second = "";
                if (!zLIZ) {
                    C0TWN c0twn = task.LIZIZ;
                    Intrinsics.checkNotNullParameter(c0twn, "<this>");
                    strConvertUriToPath = BdFileUtils.convertUriToPath(C2268221DjV.LIZIZ(), Uri.parse(c0twn.LIZ));
                    if (strConvertUriToPath == null) {
                        strConvertUriToPath = "";
                    }
                } else {
                    strConvertUriToPath = task.LIZIZ.LIZIZ;
                    Intrinsics.checkNotNull(strConvertUriToPath);
                }
                File file = new File(strConvertUriToPath);
                if (file.length() > 2147483648L) {
                    task.LIZIZ.LIZJ = strConvertUriToPath;
                    C0TWQ c0twq = C0TWQ.LIZ;
                    Intrinsics.checkNotNullParameter(c0twq, "<set-?>");
                    task.LIZ = c0twq;
                } else {
                    DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
                    File fileLIZLLL = draftPathServiceLJ.LIZLLL(draftResourceType);
                    String absolutePath = fileLIZLLL.getAbsolutePath();
                    String name = file.getName();
                    C0TWN c0twn2 = task.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(absolutePath);
                    sb2.append(File.separator);
                    sb2.append(name);
                    c0twn2.LIZJ = StringBuilderCache.release(sb2);
                    String str2 = task.LIZIZ.LIZJ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    boolean zLIZJ = LIZJ(file, str, draftResourceType);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("calculate equals cost: ");
                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                    if (zLIZJ) {
                        first = new File(fileLIZLLL, name);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("don't need copy: sourceFile: ");
                        sb4.append(file);
                        sb4.append(", targetFile: ");
                        sb4.append(first);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                    } else {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Intrinsics.checkNotNull(name);
                        Pair<File, String> pairLJ = draftPathServiceLJ.LJ(strConvertUriToPath, name, draftResourceType);
                        first = pairLJ.getFirst();
                        second = pairLJ.getSecond();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("do copy: sourceFile: ");
                        sb5.append(file);
                        sb5.append(", targetFile: ");
                        sb5.append(first);
                        sb5.append(" cost: ");
                        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
                    }
                    if (first != null) {
                        DraftMonitorLog.LIZIZ("copyFile: " + str2 + ", srcFilePath:" + task.LIZIZ.LIZ + ", newFileName:" + str2 + " cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        C0TWQ c0twq2 = C0TWQ.LIZ;
                        Intrinsics.checkNotNullParameter(c0twq2, "<set-?>");
                        task.LIZ = c0twq2;
                    } else {
                        DraftMonitorLog.LJI("copyFile: " + str2 + ", copy file failed");
                        throw new DraftCopyException("failed##" + second);
                    }
                }
            }
            Result.m1866constructorimpl(task);
            objCreateFailure = task;
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS46S0100100_18(jCurrentTimeMillis, (C0TWM) objCreateFailure, 1));
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null && (thM1869exceptionOrNullimpl instanceof DraftCopyException)) {
                task.LIZ = new C0TWO((DraftCopyException) thM1869exceptionOrNullimpl);
                CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS46S0100100_18(jCurrentTimeMillis, task, 0));
                return;
            }
            return;
        }
        throw new DraftCopyException("creation id is null");
    }
}
