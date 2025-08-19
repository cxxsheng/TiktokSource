package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ImK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480650ImK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IAppInfo iAppInfo, boolean z, String buttonClicked, String style) {
        String str;
        Intrinsics.checkNotNullParameter(buttonClicked, "buttonClicked");
        Intrinsics.checkNotNullParameter(style, "style");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_interact_game_certification_selection", iAppInfo);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("if_screen_horizontal", str);
        builder.kv("button_clicked", buttonClicked);
        builder.kv("style", style);
        builder.build().flush();
    }
}
