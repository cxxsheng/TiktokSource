package X;

import android.content.Context;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.setting.services.DppPauseSettingImpl;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857350XdS {
    public static final HashMap<String, C857350XdS> LJFF;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    static {
        boolean z;
        Pair[] pairArr = new Pair[2];
        String value = IFeedPauseModeBizModule.ModuleName.C2_RELATED_BOTTOM_TAB.getValue();
        Integer enableClose = DppPauseBottomWordExp.LJ().getEnableClose();
        if (enableClose != null && enableClose.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsOpen = DppPauseSettingImpl.LIZIZ().isOpen();
        String settingHeaderImg = DppPauseBottomWordExp.LJ().getSettingHeaderImg();
        if (settingHeaderImg == null) {
            settingHeaderImg = "";
        }
        pairArr[0] = TuplesKt.to(value, new C857350XdS(R.drawable.__res_0x7f0857c2, "相关推荐", settingHeaderImg, z, zIsOpen));
        pairArr[1] = TuplesKt.to(IFeedPauseModeBizModule.ModuleName.AI_SEARCH.getValue(), new C857350XdS(R.drawable.__res_0x7f0857a0, "Ai搜", "https://p3-main-activity.byteimg.com/tos-cn-i-3a9ajr9h4x/setting_switch_dialog_header_ai_search.png~tplv-3a9ajr9h4x-webp_compressed.webp", true, true));
        LJFF = MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public final String LIZ(Context context) throws Resources.NotFoundException {
        Resources resourcesLJ;
        if (context == null || (resourcesLJ = context.getResources()) == null) {
            resourcesLJ = C817760Vvn.LJ();
        }
        String string = resourcesLJ.getString(R.string.__res_0x7f111b7d, this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public C857350XdS(int i, String bizTitle, String bizGuideUrl, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bizTitle, "bizTitle");
        Intrinsics.checkNotNullParameter(bizGuideUrl, "bizGuideUrl");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = bizTitle;
        this.LIZLLL = i;
        this.LJ = bizGuideUrl;
    }
}
