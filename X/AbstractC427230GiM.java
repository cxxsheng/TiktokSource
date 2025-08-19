package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC427230GiM implements InterfaceC426440Gh5 {
    public final ArrayList<String> LIZ = new ArrayList<>();
    public final HashMap<String, String> LIZIZ = new HashMap<>();

    @Override // X.InterfaceC426440Gh5
    public final Map<String, String> LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC426440Gh5
    public void LIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZLLL(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<String> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = next;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BaseDraftSaveHandler]: delete old file: ");
            sb.append(str);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            FileHelper.LJIJJ(str);
        }
    }

    public final String LJFF(C426320Ggt<VideoPublishEditModel> params, String str, String str2, DraftResourceType resourceType, boolean z, Function2<? super String, ? super String, Unit> function2) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        InterfaceC427040Gi3 interfaceC427040Gi3LJLL = C2268221DjV.LIZ().LJLL();
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null) {
            strLJJIII = awemeDraft.LJJIII();
        } else {
            strLJJIII = null;
        }
        DraftPathService draftPathServiceLJ = interfaceC427040Gi3LJLL.LJ(strLJJIII);
        if (FileUtils.LIZJ(str)) {
            File file = new File(str);
            if (!draftPathServiceLJ.LJI(file, resourceType)) {
                if (str2 == null) {
                    str2 = file.getName();
                }
                Intrinsics.checkNotNull(str2);
                File fileLJII = draftPathServiceLJ.LJII(str2, resourceType);
                if (!Intrinsics.areEqual(file.getAbsolutePath(), fileLJII.getAbsolutePath()) && FileUtils.LIZJ(fileLJII.getAbsolutePath()) && file.length() == fileLJII.length() && Intrinsics.areEqual(C427240GiN.LIZ(file), C427240GiN.LIZ(fileLJII))) {
                    String path = fileLJII.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    return path;
                }
                if (function2 != null) {
                    Intrinsics.checkNotNull(str);
                    String absolutePath = fileLJII.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    function2.invoke(str, absolutePath);
                } else {
                    fileLJII = draftPathServiceLJ.LIZ(str, str2, resourceType);
                }
                if (z && draftPathServiceLJ.LJIIIIZZ(file)) {
                    ArrayList<String> arrayList = this.LIZ;
                    Intrinsics.checkNotNull(str);
                    arrayList.add(str);
                }
                HashMap<String, String> map = this.LIZIZ;
                Intrinsics.checkNotNull(str);
                map.put(str, fileLJII.getPath());
                String path2 = fileLJII.getPath();
                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                return path2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BaseDraftSaveHandler]: copySingleFile, old path in draft: ");
            sb.append(str);
            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
            if (str == null) {
                return "";
            }
            return str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[BaseDraftSaveHandler]: copySingleFile, old path doesn't exist: ");
        sb2.append(str);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        if (str == null) {
            return "";
        }
        return str;
    }
}
