package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ThP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757880ThP {
    public static final File LIZ;

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
        LIZ = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "drafts_archive");
    }

    public static String LIZIZ(List drafts) throws IOException {
        boolean z;
        String strRelease;
        String string;
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        LIZ.mkdirs();
        ArrayList arrayList = new ArrayList();
        Iterator it = drafts.iterator();
        while (it.hasNext()) {
            AwemeDraft awemeDraft = (AwemeDraft) it.next();
            arrayList.add(TuplesKt.to(new File(AwemeDraftExtension.LJIJJ(awemeDraft)), "old_draft"));
            arrayList.add(TuplesKt.to(C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LIZIZ()).LIZ, "new_draft"));
            String strLJIILIIL = AwemeDraftExtension.LJIILIIL(awemeDraft);
            if (strLJIILIIL != null) {
                arrayList.add(TuplesKt.to(new File(C1FEY.LJIIIZ, DigestUtils.md5Hex(strLJIILIIL)), "background"));
            }
        }
        DraftMonitorLog.LIZIZ("[Feedback] start queryDraftToJSON");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(drafts, 10));
        Iterator it2 = drafts.iterator();
        while (it2.hasNext()) {
            AwemeDraft awemeDraft2 = (AwemeDraft) it2.next();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            String strLJJIJIIJI = awemeDraft2.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            C427270GiQ.LIZ.getClass();
            arrayList2.add(((C751210TSa) C427270GiQ.LIZ()).LJJIIJZLJL(strLJJIJIIJI));
        }
        File fileResolve = FilesKt__UtilsKt.resolve(LIZ, "db.json");
        DraftMonitorLog.LIZIZ("[Feedback] start write DB info");
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), arrayList2);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        FilesKt__FileReadWriteKt.writeText$default(fileResolve, json, null, 2, null);
        arrayList.add(TuplesKt.to(fileResolve, ""));
        arrayList.add(TuplesKt.to(FilesKt__UtilsKt.resolve(new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null)), "draft_db_journey.log"), ""));
        try {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(drafts, 10));
            Iterator it3 = drafts.iterator();
            while (it3.hasNext()) {
                File file = C2268221DjV.LIZ().LJLL().LJ(((AwemeDraft) it3.next()).LIZIZ()).LIZ;
                Intrinsics.checkNotNullParameter(file, "<this>");
                if (!file.isDirectory()) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(file.getName());
                    sb.append("\n");
                    C757890ThQ.LIZ("", file, sb);
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                arrayList3.add(string);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, "\n\n\n", null, null, 0, null, null, 62, null);
            File fileResolve2 = FilesKt__UtilsKt.resolve(LIZ, "tree.txt");
            FilesKt__FileReadWriteKt.writeText$default(fileResolve2, strJoinToString$default, null, 2, null);
            Result.m1866constructorimpl(Boolean.valueOf(arrayList.add(TuplesKt.to(fileResolve2, ""))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.fee2.dra21", "packageDraft", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it4 = drafts.iterator();
        while (it4.hasNext()) {
            BriefAwemeDraft briefAwemeDraft = (BriefAwemeDraft) it4.next();
            DraftMonitorLog.LIZIZ("[Feedback] start fillPathFields: " + briefAwemeDraft.LIZIZ());
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), briefAwemeDraft);
            Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
            LIZ(jsonTree, linkedHashSet, 0);
        }
        Iterator it5 = linkedHashSet.iterator();
        while (it5.hasNext()) {
            arrayList.add(TuplesKt.to(new File((String) it5.next()), "resource"));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Feedback] start cleanPath: ");
        sb2.append(arrayList);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            if (i2 <= lastIndex) {
                int i3 = i2;
                while (true) {
                    String canonicalPath = ((File) ((Pair) arrayList.get(i)).getFirst()).getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                    String canonicalPath2 = ((File) ((Pair) arrayList.get(i3)).getFirst()).getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
                        linkedHashSet2.add(arrayList.get(i));
                    } else {
                        String canonicalPath3 = ((File) ((Pair) arrayList.get(i3)).getFirst()).getCanonicalPath();
                        Intrinsics.checkNotNullExpressionValue(canonicalPath3, "getCanonicalPath(...)");
                        String canonicalPath4 = ((File) ((Pair) arrayList.get(i)).getFirst()).getCanonicalPath();
                        Intrinsics.checkNotNullExpressionValue(canonicalPath4, "getCanonicalPath(...)");
                        if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath3, canonicalPath4, false, 2, null)) {
                            linkedHashSet2.add(arrayList.get(i3));
                        }
                    }
                    if (i3 != lastIndex) {
                        i3++;
                    }
                }
            }
            i = i2;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (true) {
            boolean z2 = true;
            if (!it6.hasNext()) {
                break;
            }
            Object next = it6.next();
            Pair pair = (Pair) next;
            if (linkedHashSet2.contains(pair) || !((File) pair.getFirst()).exists()) {
                z2 = false;
            }
            if (z2) {
                arrayList4.add(next);
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList4);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[Feedback] end cleanPath: ");
        sb3.append(arrayList);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            Pair pair2 = (Pair) it7.next();
            if (((CharSequence) pair2.getSecond()).length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                strRelease = ((File) pair2.getFirst()).getName();
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(FileExtKt.LIZ((String) pair2.getSecond()));
                sb4.append(((File) pair2.getFirst()).getName());
                strRelease = StringBuilderCache.release(sb4);
            }
            arrayList5.add(TuplesKt.to(strRelease, ((File) pair2.getFirst()).getCanonicalPath()));
        }
        Map map = MapsKt__MapsKt.toMap(arrayList5);
        File file2 = LIZ;
        File fileResolve3 = FilesKt__UtilsKt.resolve(file2, "mapping.json");
        DraftMonitorLog.LIZIZ("[Feedback] start write mapping");
        String json2 = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), map);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        FilesKt__FileReadWriteKt.writeText$default(fileResolve3, json2, null, 2, null);
        arrayList.add(TuplesKt.to(fileResolve3, ""));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[Feedback] draft entry paths: ");
        sb5.append(arrayList);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
        String path = file2.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return LIZLLL(path, arrayList);
    }

    public static String LIZLLL(String dir, List filePathEntries) {
        boolean z;
        String strLIZ;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(filePathEntries, "filePathEntries");
        if (filePathEntries.isEmpty()) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dir);
            sb.append(File.separator);
            sb.append("drafts_archive.zip");
            File file = new File(StringBuilderCache.release(sb));
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            try {
                Iterator it = filePathEntries.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    File file2 = (File) pair.getFirst();
                    if (file2.exists()) {
                        if (((CharSequence) pair.getSecond()).length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            strLIZ = "";
                        } else {
                            strLIZ = FileExtKt.LIZ((String) pair.getSecond());
                        }
                        LIZJ(file2, zipOutputStream, strLIZ);
                    }
                }
                zipOutputStream.flush();
                String absolutePath = file.getAbsolutePath();
                CloseableKt.closeFinally(zipOutputStream, null);
                return absolutePath;
            } finally {
                th = th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.fee2.dra21", "zwent1ma", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZ(JsonElement jsonElement, Set set, int i) throws IOException {
        if (i >= 24) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Feedback] [");
        sb.append(jsonElement.getClass().getName());
        sb.append("] ");
        sb.append(i);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
            String asString = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            File file = new File(asString);
            if (file.exists()) {
                String canonicalPath = file.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                set.add(canonicalPath);
                return;
            }
            return;
        }
        if (jsonElement.isJsonArray()) {
            Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                JsonElement next = it.next();
                Intrinsics.checkNotNull(next);
                LIZ(next, set, i + 1);
            }
            return;
        }
        if (!jsonElement.isJsonObject()) {
            return;
        }
        Iterator<Map.Entry<String, JsonElement>> it2 = jsonElement.getAsJsonObject().entrySet().iterator();
        while (it2.hasNext()) {
            JsonElement value = it2.next().getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            LIZ(value, set, i + 1);
        }
    }

    public static void LIZJ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        if (file.isDirectory()) {
            Iterator it = ArrayIteratorKt.iterator(file.listFiles());
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(file.getName());
                    sb.append(File.separator);
                    LIZJ(file2, zipOutputStream, StringBuilderCache.release(sb));
                }
            }
            return;
        }
        if (file.isFile()) {
            byte[] bArr = new byte[2048];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            Throwable th = null;
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(file.getName());
                zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb2)));
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i != -1) {
                        zipOutputStream.write(bArr, 0, i);
                    } else {
                        CloseableKt.closeFinally(bufferedInputStream, null);
                        return;
                    }
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra4.fee2.dra21", "rec21z", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(bufferedInputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
    }
}
