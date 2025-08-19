package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085940eFx extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082be7);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.ANALYSIS.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082c9d);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        return ShareExperimentImpl.LJIILIIL().LJFF(this.LIZ.LIZ());
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a5c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            C1085970eG0 c1085970eG0LJJJJLI = ShareActionImpl.LJJJLIIL().LJJJJLI(this.LIZ.LIZ(), str);
            if (c1085970eG0LJJJJLI != null) {
                c1085970eG0LJJJJLI.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("AnalysisFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ) || !C21629519e6.LJJJJLL(awemeLIZ) || C21629519e6.LJJIJ(awemeLIZ) || !C01BE.LIZ()) {
            return false;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.isprivate) {
            return !awemeLIZ.isMeteor();
        }
        if (awemeLIZ.getCreateTime() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String string;
        Bundle extras;
        Aweme awemeLIZ = this.LIZ.LIZ();
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = awemeLIZ.getAid();
        if (aid != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("is_daily", awemeLIZ.isStory() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_data_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AnalysisFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.AnalysisFunction", "onFunctionShow", "()V", "0");
    }
}
