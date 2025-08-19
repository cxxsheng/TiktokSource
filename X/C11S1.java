package X;

import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11S1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final List<PlatformSupportPkg> LJI;
    public final String LJII;

    public C11S1(String packageName, String taskGroup, String page, JSONObject extra, boolean z, String str, List<PlatformSupportPkg> list, String str2) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = packageName;
        this.LIZIZ = taskGroup;
        this.LIZJ = page;
        this.LIZLLL = extra;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = list;
        this.LJII = str2;
    }
}
