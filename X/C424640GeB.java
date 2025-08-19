package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424640GeB {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public final void LIZ() {
        String str;
        String str2;
        String strRelease;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        String str3 = this.LIZIZ;
        if (str3 != null && str3.length() != 0) {
            if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
                iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(false, true);
            }
            Map<String, String> map = this.LJ;
            if (map != null) {
                str = map.get("extra_inspire_category_id");
            } else {
                str = null;
            }
            Activity activity = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("//studio/create?shoot_way=");
            sb.append(this.LIZIZ);
            sb.append("&shoot_enter_from=");
            sb.append(this.LIZJ);
            sb.append("&initial_tab=");
            if (Intrinsics.areEqual(this.LIZLLL, "aicreation_record_enter_from_inspire")) {
                str2 = "inspire";
            } else {
                str2 = "aigc";
            }
            sb.append(str2);
            sb.append("&backed_from_ai_creation=true");
            if (str != null && str.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("&extra_inspire_category_id=");
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = "";
            }
            sb.append(strRelease);
            SmartRouter.buildRoute(activity, StringBuilderCache.release(sb)).open();
        }
    }

    public C424640GeB(Activity activity, String str, String str2, String str3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = map;
    }
}
