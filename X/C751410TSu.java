package X;

import O.O;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.draft.model.SaveLocal;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.InfiniDraftGson;
import com.ss.android.ugc.aweme.tools.draft.database.ext.DraftAttachmentsError;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751410TSu {
    public static final void LIZ(AwemeDraft awemeDraft) {
        Object objCreateFailure;
        Map<String, String> mapLJIILJJIL;
        Collection<String> collectionValues;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        DraftMonitorLog.LIZIZ("clean attachments");
        try {
            File[] fileArrListFiles = new File(C2268221DjV.LIZ().LJJIJL().LIZIZ(awemeDraft.LIZIZ(), DraftResourceType.ATTACHMENTS)).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (!file.isDirectory() && ((mapLJIILJJIL = awemeDraft.LJIILJJIL()) == null || (collectionValues = mapLJIILJJIL.values()) == null || !collectionValues.contains(file.getName()))) {
                        new StringBuilder();
                        DraftMonitorLog.LIZIZ(O.C("clean attachments: ", file.getName()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.ext2.dra10", "cle1att2ca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            DraftMobUtils.LJ("clean_attachments", thM1869exceptionOrNullimpl, awemeDraft);
            DraftMonitorLog.LIZIZ("failure: clean_attachments");
        }
    }

    public static final void LIZIZ(AwemeDraft awemeDraft) {
        Object objCreateFailure;
        String message;
        DraftAttachmentsError draftAttachmentsError;
        String extra;
        Class<?> type;
        Pair pair;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LJIILJJIL() == null) {
            return;
        }
        DraftAttachmentsError draftAttachmentsError2 = null;
        try {
            String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(awemeDraft.LIZIZ(), DraftResourceType.ATTACHMENTS);
            Field[] declaredFields = awemeDraft.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (field.isAnnotationPresent(SaveLocal.class) && !Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Field field2 = (Field) it.next();
                field2.setAccessible(true);
                SaveLocal saveLocal = (SaveLocal) field2.getAnnotation(SaveLocal.class);
                if (saveLocal != null) {
                    if (!awemeDraft.LJIILJJIL().containsKey(saveLocal.uniqueName())) {
                        pair = TuplesKt.to(field2, null);
                    } else {
                        String str = awemeDraft.LJIILJJIL().get(saveLocal.uniqueName());
                        if (str != null) {
                            File file = new File(strLIZIZ, str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read ");
                            sb.append(awemeDraft.LIZIZ());
                            sb.append(' ');
                            sb.append(saveLocal.uniqueName());
                            sb.append(" attachments: ");
                            sb.append(file.getName());
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                            String absolutePath = file.getAbsolutePath();
                            if (FileUtils.LIZJ(absolutePath)) {
                                pair = TuplesKt.to(field2, absolutePath);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("readFromAttachmentsFile ");
                                sb2.append(saveLocal.uniqueName());
                                sb2.append(" 文件不存在");
                                throw new DraftAttachmentsError(StringBuilderCache.release(sb2), absolutePath);
                            }
                        } else {
                            throw new DraftAttachmentsError("readFromAttachmentsFile 获取文件路径异常", saveLocal.uniqueName());
                        }
                    }
                    arrayList2.add(pair);
                } else {
                    throw new DraftAttachmentsError("readFromAttachmentsFile 获取annotation异常", null);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Pair pair2 = (Pair) it2.next();
                Field field3 = (Field) pair2.getFirst();
                String str2 = (String) pair2.getSecond();
                if (str2 != null && str2.length() != 0) {
                    FileReader fileReader = new FileReader(str2);
                    try {
                        Gson gsonLIZ = InfiniDraftGson.LIZ();
                        if (Intrinsics.areEqual(field3.getType(), InfiniProjectDraftData.class)) {
                            type = InfiniProjectData.class;
                        } else {
                            type = field3.getType();
                        }
                        field3.set(awemeDraft, gsonLIZ.fromJson((Reader) fileReader, (Class) type));
                        CloseableKt.closeFinally(fileReader, null);
                    } finally {
                        th = th;
                    }
                }
            }
            objCreateFailure = Boolean.TRUE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.ext2.dra10", "reafatt2fi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            DraftMobUtils.LJ("read_attachments", thM1869exceptionOrNullimpl, awemeDraft);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("failure: read_attachments, msg = ");
            boolean z = thM1869exceptionOrNullimpl instanceof DraftAttachmentsError;
            if (z) {
                draftAttachmentsError2 = (DraftAttachmentsError) thM1869exceptionOrNullimpl;
            }
            String str3 = "none";
            if ((draftAttachmentsError2 == null || (message = draftAttachmentsError2.getMsg()) == null) && (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
                message = "none";
            }
            sb3.append(message);
            sb3.append(", extra = ");
            if (z && (draftAttachmentsError = (DraftAttachmentsError) thM1869exceptionOrNullimpl) != null && (extra = draftAttachmentsError.getExtra()) != null) {
                str3 = extra;
            }
            sb3.append(str3);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    public static final HashMap<String, String> LIZJ(AwemeDraft awemeDraft) {
        HashMap<String, String> map;
        DraftAttachmentsError draftAttachmentsError;
        String message;
        DraftAttachmentsError draftAttachmentsError2;
        String message2;
        HashMap<String, String> map2;
        String strRelease;
        boolean z;
        FileInputStream fileInputStream;
        int i;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        HashMap<String, String> map3 = null;
        try {
            String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(awemeDraft.LIZIZ(), DraftResourceType.ATTACHMENTS);
            map2 = new HashMap<>();
            Field[] declaredFields = awemeDraft.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList();
            int length = declaredFields.length;
            int i2 = 0;
            while (true) {
                boolean z2 = true;
                if (i2 >= length) {
                    break;
                }
                Field field = declaredFields[i2];
                if (!field.isAnnotationPresent(SaveLocal.class) || Modifier.isStatic(field.getModifiers())) {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(field);
                }
                i2++;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Field field2 = (Field) it.next();
                field2.setAccessible(true);
                SaveLocal saveLocal = (SaveLocal) field2.getAnnotation(SaveLocal.class);
                Object obj = field2.get(awemeDraft);
                if (saveLocal != null) {
                    arrayList2.add(TuplesKt.to(saveLocal, obj));
                } else {
                    throw new DraftAttachmentsError("获取annotation异常", null);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                SaveLocal saveLocal2 = (SaveLocal) pair.getFirst();
                Object second = pair.getSecond();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UUID.randomUUID());
                sb.append(".json");
                File file = new File(strLIZIZ, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create ");
                sb2.append(awemeDraft.LIZIZ());
                sb2.append(' ');
                sb2.append(saveLocal2.uniqueName());
                sb2.append(" attachments: ");
                sb2.append(file.getName());
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    bufferedWriter.write(GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), second));
                    bufferedWriter.flush();
                    CloseableKt.closeFinally(bufferedWriter, null);
                    map2.put(saveLocal2.uniqueName(), file.getName());
                } finally {
                    th = th;
                }
            }
            strRelease = "";
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                File file2 = new File(strLIZIZ, entry.getValue());
                if (!FileUtils.LIZJ(file2.getAbsolutePath())) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(entry.getKey());
                    sb3.append(';');
                    strRelease = StringBuilderCache.release(sb3);
                }
                try {
                    fileInputStream = new FileInputStream(file2);
                    try {
                        i = fileInputStream.read();
                        String strValueOf = String.valueOf((char) i);
                        if (!Intrinsics.areEqual(strValueOf, "{")) {
                            try {
                                DraftMobUtils.LJ("check_attachments_header", new DraftAttachmentsError(strValueOf, null), awemeDraft);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.ext2.dra10", "wrtatt2fi", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        CloseableKt.closeFinally(fileInputStream, th);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = null;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                if (i != 0) {
                    try {
                        CloseableKt.closeFinally(fileInputStream, null);
                    } catch (Throwable th6) {
                        th = th6;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.ext2.dra10", "wrtatt2fi", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("failure: write_attachments. ");
                        sb4.append(Log.getStackTraceString(th));
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                        if (!(th instanceof DraftAttachmentsError)) {
                            DraftMobUtils.LJ("check_attachments", th, awemeDraft);
                        } else {
                            throw th;
                        }
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(file2.getName());
                    sb5.append(" 文件损坏");
                    throw new DraftAttachmentsError(StringBuilderCache.release(sb5), null);
                }
            }
            if (strRelease.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.t.dr.dat1.ext2.dra10", "wrtatt2fi", "java/lang/Throwable", ProfileManager.VERSION);
            ?? CreateFailure = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(CreateFailure);
            map = CreateFailure;
        }
        if (!z) {
            Result.m1866constructorimpl(map2);
            map = map2;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(map);
            if (thM1869exceptionOrNullimpl != null) {
                CurdTrackNode curdTrackNode = CurdTrackNode.SAVE;
                DraftTrackEvent.NodeStatus nodeStatus = DraftTrackEvent.NodeStatus.HANDLING;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("error = ");
                boolean z3 = thM1869exceptionOrNullimpl instanceof DraftAttachmentsError;
                if (z3) {
                    draftAttachmentsError = (DraftAttachmentsError) thM1869exceptionOrNullimpl;
                } else {
                    draftAttachmentsError = null;
                }
                String str = "none";
                if ((draftAttachmentsError == null || (message = draftAttachmentsError.getMsg()) == null) && (message = thM1869exceptionOrNullimpl.getMessage()) == null) {
                    message = "none";
                }
                sb6.append(message);
                C426860Ghl.LIZIZ(awemeDraft, curdTrackNode, "", nodeStatus, StringBuilderCache.release(sb6), null);
                DraftMobUtils.LJ("write_attachments", thM1869exceptionOrNullimpl, awemeDraft);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("failure: write_attachments_onFailure. msg = ");
                if (z3) {
                    draftAttachmentsError2 = (DraftAttachmentsError) thM1869exceptionOrNullimpl;
                } else {
                    draftAttachmentsError2 = null;
                }
                if ((draftAttachmentsError2 != null && (message2 = draftAttachmentsError2.getMsg()) != null) || (message2 = thM1869exceptionOrNullimpl.getMessage()) != null) {
                    str = message2;
                }
                sb7.append(str);
                sb7.append("  ");
                sb7.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb7));
            }
            if (!Result.m1872isFailureimpl(map)) {
                map3 = map;
            }
            return map3;
        }
        throw new DraftAttachmentsError(strRelease + " 文件未生成", null);
    }
}
