package X;

import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.SceneParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417130GHc {
    public static final AbstractC417120GHb LIZ(String aigcType) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        if (!Intrinsics.areEqual(aigcType, AIType.AILora.getValue()) && !Intrinsics.areEqual(aigcType, AIType.AIUGCLora.getValue())) {
            return new AbstractC417120GHb() { // from class: X.0GHi
            };
        }
        return new AbstractC417120GHb() { // from class: X.0GHj
        };
    }

    public static final SceneParam LIZIZ(String aigcType, String str, final Map map, final String str2, boolean z) {
        AbstractC417120GHb abstractC417120GHb;
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        if (Intrinsics.areEqual(aigcType, AIType.AIDance.getValue())) {
            if (z) {
                final String str3 = null;
                abstractC417120GHb = new AbstractC417120GHb(str3, map) { // from class: X.0GHe
                    {
                        super("aigc_effect", "generate", C0GFO.LIZ(str3, map));
                    }
                };
            } else {
                abstractC417120GHb = new AbstractC417120GHb(map) { // from class: X.0GHa
                    {
                        super("ai_dance", "generate", C0GFO.LIZ(null, map));
                    }
                };
            }
        } else if (!Intrinsics.areEqual(aigcType, AIType.AILora.getValue()) && !Intrinsics.areEqual(aigcType, AIType.AIUGCLora.getValue())) {
            if (Intrinsics.areEqual(aigcType, AIType.AICreationModel.getValue())) {
                abstractC417120GHb = new AbstractC417120GHb(map) { // from class: X.0GHh
                    {
                        super("lora", "create_model", C0GFO.LIZ(null, map));
                    }
                };
            } else {
                abstractC417120GHb = new AbstractC417120GHb(str2, map) { // from class: X.0GHe
                    {
                        super("aigc_effect", "generate", C0GFO.LIZ(str2, map));
                    }
                };
            }
        } else if (Intrinsics.areEqual(str, "aigc_multi_lora")) {
            abstractC417120GHb = new AbstractC417120GHb(map) { // from class: X.0GHd
                {
                    CustomParams customParams;
                    if (map != null && Intrinsics.areEqual(map.get("use_old_interaction"), Boolean.TRUE)) {
                        customParams = new CustomParams("false", Boolean.FALSE, null, null, "true", null, null, null);
                    } else {
                        customParams = new CustomParams("true", Boolean.FALSE, null, null, "true", null, null, null);
                    }
                    super("lora", "generate_image", customParams);
                }
            };
        } else if (Intrinsics.areEqual(str, "ai_live_photo")) {
            abstractC417120GHb = new AbstractC417120GHb(map) { // from class: X.0GHg
                {
                    super("lora", "regenerate", C0GFO.LIZ(null, map));
                }
            };
        } else {
            abstractC417120GHb = new AbstractC417120GHb(map) { // from class: X.0GHf
                {
                    super("lora", "generate_image", C0GFO.LIZ(null, map));
                }
            };
        }
        return C0GFO.LIZIZ(abstractC417120GHb);
    }
}
