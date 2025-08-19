package X;

import androidx.room.RoomDatabase;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraft;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraftDatabase;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraftDbStorage;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0w8V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773240w8V {
    public static final MomentDraftDbStorage LIZ = new MomentDraftDbStorage();

    public static InterfaceC1773250w8W LIZJ() {
        String strLIZJ;
        RoomDatabase roomDatabase;
        C1786510wTu c1786510wTu = (C1786510wTu) LIZ.LIZ.getValue();
        synchronized (c1786510wTu) {
            if (C1795780wir.LIZ().getAccountService().isLogin()) {
                C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
                if (curUser == null || (strLIZJ = curUser.LIZJ()) == null || !(!StringsKt__StringsKt.isBlank(strLIZJ))) {
                    strLIZJ = "default";
                }
                ConcurrentHashMap<String, V> concurrentHashMap = c1786510wTu.LIZIZ;
                Object objLIZIZ = concurrentHashMap.get(strLIZJ);
                if (objLIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1786510wTu.LIZ.LIZIZ);
                    sb.append('_');
                    sb.append(strLIZJ);
                    objLIZIZ = c1786510wTu.LIZIZ(StringBuilderCache.release(sb));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strLIZJ, objLIZIZ);
                    if (objPutIfAbsent != null) {
                        objLIZIZ = objPutIfAbsent;
                    }
                }
                roomDatabase = (RoomDatabase) objLIZIZ;
            } else {
                roomDatabase = null;
            }
        }
        MomentDraftDatabase momentDraftDatabase = (MomentDraftDatabase) roomDatabase;
        if (momentDraftDatabase == null) {
            return null;
        }
        return momentDraftDatabase.LIZJ();
    }

    public static void LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && FileUtils.LJIILL() && FileUtils.LIZJ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete file: ");
            sb.append(str);
            C1771850w6G.LJI("Moment_File_", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("path: ");
        sb2.append(str);
        sb2.append(" is not exist");
        C1771850w6G.LJI("Moment_File_", StringBuilderCache.release(sb2));
    }

    public static void LIZIZ(MomentDraft momentDraft) {
        Object objCreateFailure;
        List listFilterNotNull;
        String filePath;
        LIZ(momentDraft.getFilePath());
        LIZ(momentDraft.getFilePathSecondary());
        LIZ(momentDraft.getCoverFilePath());
        try {
            Object objFromJson = CukaieManifest.LJ().fromJson(momentDraft.getExtraUploadFrames(), new TypeToken<List<? extends String>>() { // from class: X.01mj
            }.getType());
            if (!(objFromJson instanceof List)) {
                objFromJson = null;
            }
            objCreateFailure = (List) objFromJson;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.dat.dr.mom25", "exupfratli", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List list = (List) objCreateFailure;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null && !listFilterNotNull.isEmpty() && (filePath = momentDraft.getFilePath()) != null && !StringsKt__StringsJVMKt.endsWith$default(filePath, "mp4", false, 2, null)) {
            LIZ((String) listFilterNotNull.get(0));
        }
        C1406860mbZ.LIZ(C1795780wir.LIZ().LIZ().LIZ(momentDraft.getPublishId()));
    }
}
