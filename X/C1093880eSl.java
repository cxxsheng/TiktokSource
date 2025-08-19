package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.experiment.ProfileTabLongPressMaskExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093880eSl {
    public static final void LIZ(Context context, Aweme aweme, boolean z, String showType, C1093890eSm config) {
        String str;
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(config, "config");
        if (z) {
            str = "from_profile_self";
        } else {
            str = "";
        }
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(aweme);
        builder.LJJLIIIJLJLI(str);
        builder.LJII(config.LIZ);
        builder.LJIIIIZZ("output_list");
        builder.LJJLIIJ(config.LIZIZ);
        if (((Number) ProfileTabLongPressMaskExp.LIZ.getValue()).intValue() == 1) {
            builder.LJ();
        }
        Bundle bundle = new Bundle();
        bundle.putString("show_type", showType);
        bundle.putBoolean("enable_batch_manage", config.LIZJ);
        bundle.putBoolean("enable_batch_download", config.LIZLLL);
        builder.LJIIJ(bundle);
        builder.LJIIJJI(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("tab_name", config.LIZIZ)));
        LongPressPanelLauncher.LIZIZ(context, new LongPressDialogConfig(builder), LongPressPanelOccasion.PROFILE_TAB);
    }
}
