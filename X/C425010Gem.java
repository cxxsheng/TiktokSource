package X;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425010Gem {
    public static final boolean LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!effect.getTypes().contains("recent_used") && !effect.getTypes().contains("recent_looked") && !effect.getTypes().contains("recent_liked")) {
            return false;
        }
        return true;
    }

    public static final String LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (effect.getTypes().contains("recent_used")) {
            return "recent_used";
        }
        if (effect.getTypes().contains("recent_looked")) {
            return "recent_looked";
        }
        if (effect.getTypes().contains("recent_liked")) {
            return "recent_liked";
        }
        if (effect.getTypes().contains("my_collection")) {
            return "my_collection";
        }
        if (effect.getTypes().contains("diy_template")) {
            return "diy_template";
        }
        if (effect.getTypes().contains("diy_custom")) {
            return "diy_custom";
        }
        return null;
    }

    public static final Effect LIZ(String str) {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setId(str);
        effect.setUnzipPath("");
        return effect;
    }

    public static final boolean LIZIZ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!C2268221DjV.LIZ().LJLIIIL().LJIJI(effect) && !effect.is_busi() && !C2268221DjV.LIZ().LJIILLIIL().getEffectService().isSmartScan(effect) && !C0RQX.LJI(effect) && ((!z || ((!C699860RQn.LJIILIIL(effect, "is_answer_question") || !C0RQX.LJIJJLI(effect)) && !C0RQX.LJIJ(effect))) && (!z || !C699860RQn.LIZIZ(effect, "needAlgPreprocess", false)))) {
            return false;
        }
        return true;
    }
}
