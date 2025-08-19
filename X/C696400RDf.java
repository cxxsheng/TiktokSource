package X;

import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditSettingsList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696400RDf implements InterfaceC1394870mIE {
    public final boolean LIZ;

    public C696400RDf(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC1394870mIE
    public final ToolbarSection LIZ(C0RDW id) {
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.LIZ) {
            return id.getSection();
        }
        C696380RDd c696380RDd = (C696380RDd) OptimizeEditSettingsList.LIZ.getValue();
        if (c696380RDd != null && (mapLIZIZ = c696380RDd.LIZIZ()) != null && !mapLIZIZ.isEmpty()) {
            String confName = id.getConfName();
            if (StringsKt__StringsKt.isBlank(confName)) {
                return id.getSection();
            }
            String str = mapLIZIZ.get(confName);
            if (str == null) {
                return id.getSection();
            }
            return ToolbarSection.valueOf(str);
        }
        return id.getSection();
    }
}
