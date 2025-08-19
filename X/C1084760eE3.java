package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.AdmireAuth;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084760eE3 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsJVMKt.listOf(SceneType.others);

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082bd9);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.REWARD.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082bdd);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        AdmireAuth admireAuth;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ) || (admireAuth = awemeLIZ.admireAuth) == null || admireAuth.isAdmire != 1 || awemeLIZ.isStory()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        FragmentActivity fragmentActivity;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (sharePackage != null && fragmentActivity != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            C1080960e7v c1080960e7vLJJ = ShareActionImpl.LJJJLIIL().LJJ(fragmentActivity, this.LIZ.LIZ(), str);
            if (c1080960e7vLJJ != null) {
                c1080960e7vLJJ.execute(fragmentActivity, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("RewardFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        String string;
        long jLongValue;
        Bundle extras;
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        } else {
            string = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = this.LIZ.LIZ().getAid();
        if (aid != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        Long l = this.LIZ.LIZ().authorUserId;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", jLongValue);
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.RewardFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.RewardFunction", "onFunctionShow", "()V", "0");
    }
}
