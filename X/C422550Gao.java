package X;

import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.ALambdaS0S3102000_9;
import kotlin.jvm.internal.ALambdaS0S4100000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422550Gao {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        String parent;
        String parent2;
        String str3 = null;
        if (str != null) {
            parent = new File(str).getParent();
        } else {
            parent = null;
        }
        if (str2 != null) {
            parent2 = new File(str2).getParent();
        } else {
            parent2 = null;
        }
        if (!Intrinsics.areEqual(parent, parent2) && parent == null) {
            if (parent2 != null) {
                str3 = parent2;
            }
        } else {
            str3 = parent;
        }
        FileUtils.LJIJ(str3);
        FileUtils.LJIJI(str3);
    }

    public static void LIZIZ(String customizedPropId, String templatePropId, String effectZipPath, InfiniCreationDataProvider editModel, String str) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(customizedPropId, "customizedPropId");
        Intrinsics.checkNotNullParameter(templatePropId, "templatePropId");
        Intrinsics.checkNotNullParameter(effectZipPath, "effectZipPath");
        C1382910lyw.LJI(new ALambdaS0S4100000_9(customizedPropId, templatePropId, effectZipPath, editModel, str, 2), new ALambdaS21S2000000_9(effectZipPath, str, 6), false);
    }

    public static void LIZJ(int i, int i2, String str, String str2, String str3, InterfaceC744940T3x interfaceC744940T3x) {
        CreativeMonitorExperiment.LJII("custom_prop_upload_state", new ALambdaS0S3102000_9(i, i2, str, str3, str2, interfaceC744940T3x, 0));
    }
}
