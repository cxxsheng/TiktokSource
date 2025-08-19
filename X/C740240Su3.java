package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Su3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740240Su3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Intent intent, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(model, "model");
        model.effectPoiStyleList = intent.getParcelableArrayListExtra("effect_poi_style_list");
        model.selectedEffectPoiStyle = (Effect) intent.getParcelableExtra("selected_effect_poi_style");
    }
}
