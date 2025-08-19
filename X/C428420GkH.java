package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateConsumeDurationLogic;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428420GkH {
    public final InterfaceC428520GkR LIZ;
    public final CreationData LIZIZ;
    public final C428490GkO LIZJ;
    public C418870GNu LIZLLL;

    public final String LIZ() {
        String str;
        Map<String, Object> map;
        C418870GNu c418870GNu = this.LIZLLL;
        Object obj = null;
        if (c418870GNu != null && (map = c418870GNu.LIZ) != null) {
            obj = map.get("aigc_generated_mode");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "default";
        }
        return str;
    }

    public final int LIZIZ() {
        Integer num;
        Map<String, Object> map;
        C418870GNu c418870GNu = this.LIZLLL;
        Object obj = null;
        if (c418870GNu != null && (map = c418870GNu.LIZ) != null) {
            obj = map.get("aigc_loading_type");
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            return num.intValue();
        }
        return -1;
    }

    public C428420GkH(AigcAsyncTemplateConsumeDurationLogic aigcTemplateConsumeDuration, CreationData creationData, C428490GkO aigcAsyncTemplateTemplateHandler) {
        Intrinsics.checkNotNullParameter(aigcTemplateConsumeDuration, "aigcTemplateConsumeDuration");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(aigcAsyncTemplateTemplateHandler, "aigcAsyncTemplateTemplateHandler");
        this.LIZ = aigcTemplateConsumeDuration;
        this.LIZIZ = creationData;
        this.LIZJ = aigcAsyncTemplateTemplateHandler;
    }
}
