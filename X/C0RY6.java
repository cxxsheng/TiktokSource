package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0RY6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RY6 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"react", "duet"});

    @JvmStatic
    public static final void LIZ(ShortVideoContext shortVideoContext) {
        String appId;
        if (shortVideoContext == null) {
            return;
        }
        MicroAppModel microAppModel = shortVideoContext.k4;
        if (microAppModel != null) {
            appId = microAppModel.getAppId();
        } else {
            appId = null;
        }
        C2317371Fga.LJII.LJJJJJL().LJFF(shortVideoContext.F, new C11HA(appId, false, !CollectionsKt___CollectionsKt.contains(LIZ, shortVideoContext.getEditReportModel().getShootWay()), shortVideoContext.LJII(), 0L, false, 114), shortVideoContext.getEditReportModel().getContentType());
        C2317371Fga.LJII.LJJJJZ();
    }
}
