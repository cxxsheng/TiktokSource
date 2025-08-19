package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.BaseGlobalConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989670bkg implements InterfaceC992860bpp {
    public final AbstractC992620bpR LIZ;

    public C989670bkg(BaseGlobalConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    @Override // X.InterfaceC992860bpp
    public final void LIZ(AbsElement<?> element) {
        C989560bkV c989560bkVLIZJ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(element, "element");
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C988950bjW.LIZ(this.LIZ);
        if (dopDiamondTraceHelperLIZ != null && (c989560bkVLIZJ = dopDiamondTraceHelperLIZ.LIZJ()) != null) {
            String strLIZJ = c989560bkVLIZJ.LIZJ();
            if (strLIZJ.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZJ);
                sb.append(',');
                sb.append(element.LJFF());
                strLJFF = StringBuilderCache.release(sb);
            } else {
                strLJFF = element.LJFF();
            }
            c989560bkVLIZJ.LJFF(strLJFF);
        }
    }

    @Override // X.InterfaceC992860bpp
    public final void LIZIZ(AbsElement<?> element) {
        C989560bkV c989560bkVLIZJ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(element, "element");
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C988950bjW.LIZ(this.LIZ);
        if (dopDiamondTraceHelperLIZ != null && (c989560bkVLIZJ = dopDiamondTraceHelperLIZ.LIZJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert reuse id ");
            sb.append(element.LJFF());
            StringBuilderCache.release(sb);
            String strLJ = c989560bkVLIZJ.LJ();
            if (strLJ.length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLJ);
                sb2.append(',');
                sb2.append(element.LJFF());
                strLJFF = StringBuilderCache.release(sb2);
            } else {
                strLJFF = element.LJFF();
            }
            c989560bkVLIZJ.LJI(strLJFF);
        }
    }
}
