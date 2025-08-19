package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.improve.action.IDeleteAction;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085240eEp extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.timerAweme, SceneType.isprivate, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082f60);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DELETE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082f63);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ()) || !C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        if (!LJIILJJIL()) {
            if (!(!C2272281Dq3.LIZIZ.LJIIIIZZ(this.LIZ.LIZ()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11230c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            callResult.value = string;
        }
        return (String) callScope.getCallResult().value;
    }

    public final boolean LJIILJJIL() {
        AwemeCommerceStruct commerceVideoAuthInfo;
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1079460e5V.LIZ(awemeLIZ) || !C1079460e5V.LIZIZ(awemeLIZ) || (commerceVideoAuthInfo = awemeLIZ.getCommerceVideoAuthInfo()) == null || commerceVideoAuthInfo.getAdType() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        InterfaceC2238708j8 interfaceC2238708j8;
        if (LJIILJJIL()) {
            return false;
        }
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            C1089860eMH c1089860eMH = c1088100eJR.LIZLLL;
            if (c1089860eMH == null || (interfaceC2238708j8 = c1089860eMH.LJJII) == null) {
                interfaceC2238708j8 = new InterfaceC2238708j8() { // from class: X.085F
                    @Override // X.InterfaceC2238708j8
                    public final void onInternalEvent(C21629419e5 c21629419e5) {
                    }
                };
            }
            String str = "";
            String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
            if (string == null) {
                string = "";
            }
            int i = sharePackage.getExtras().getInt(ExtraKey.pageType.getValue(), 0);
            String string2 = sharePackage.getExtras().getString(ExtraKey.forwardPageType.getValue(), "");
            if (string2 != null) {
                str = string2;
            }
            IDeleteAction iDeleteActionLIZJ = ShareActionImpl.LJJJLIIL().LIZJ(this.LIZ.LIZ(), interfaceC2238708j8, string, i, str, sharePackage.getExtras(), sharePackage.getExtras().getBoolean(ExtraKey.privateType.getValue(), false));
            if (iDeleteActionLIZJ != null) {
                iDeleteActionLIZJ.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("DeleteFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
