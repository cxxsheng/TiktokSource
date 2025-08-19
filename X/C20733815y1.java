package X;

import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.share.task.downLoad.DownloadLivePhotoExecutor;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20733815y1 {
    public static final C20733815y1 LIZ = new C20733815y1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public final boolean LIZ(C20733915y2 task) {
        Collection collectionListOf;
        Intrinsics.checkNotNullParameter(task, "task");
        String str = task.LJIIZILJ;
        String str2 = task.LIZJ;
        DownloadLivePhotoExecutor downloadLivePhotoExecutor = DownloadLivePhotoExecutor.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(task.LJIIJ);
        String url = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("share_");
        sb2.append(DigestUtils.md5Hex(url));
        String strRelease = StringBuilderCache.release(sb2);
        C515720K4h c515720K4hEncodeLivePhoto = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().encodeLivePhoto(str, str2, 0L);
        if (!c515720K4hEncodeLivePhoto.LIZIZ && (!c515720K4hEncodeLivePhoto.LIZ.isEmpty())) {
            List<String> list = c515720K4hEncodeLivePhoto.LIZ;
            collectionListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str3 : list) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true, false));
                sb3.append(File.separator);
                sb3.append(strRelease);
                sb3.append(".jpg");
                String strRelease2 = StringBuilderCache.release(sb3);
                UGPermissionsCert.LIZ.getClass();
                collectionListOf.add(Boolean.valueOf(UGFileUtilsKt.copyFile(str3, strRelease2, false, UGPermissionsCert.LJIJI)));
            }
        } else {
            collectionListOf = CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE);
        }
        new File(task.LJIIZILJ).setLastModified(System.currentTimeMillis());
        new File(task.LIZJ).setLastModified(System.currentTimeMillis());
        if (c515720K4hEncodeLivePhoto.LIZJ == 0) {
            if (!(collectionListOf instanceof Collection) || !collectionListOf.isEmpty()) {
                Iterator it = collectionListOf.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
