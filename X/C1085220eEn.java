package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085220eEn extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.landscape, SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.isprivate, SceneType.knowledge, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f083011);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.REPORT.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f083014);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11489e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Bundle extras;
        String string;
        Bundle extras2;
        String string2;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        SharePackage sharePackage = this.LIZ.LIZ;
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ) || interfaceC1082590eAYLIZIZ == SceneType.isprivate || C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.landscape) {
            String str = "type_common";
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && (string2 = extras2.getString("share_panel_type", "type_common")) != null) {
                str = string2;
            }
            String str2 = "";
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str2 = string;
            }
            if (!Intrinsics.areEqual(str2, "landscape_mode") && !Intrinsics.areEqual(str, "type_landscape")) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.forward && awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        boolean z = false;
        if (sharePackage != null && context != null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                z = extras.getBoolean(ExtraKey.privateType.getValue(), false);
            }
            ShareActionService shareActionServiceLJJJLIIL = ShareActionImpl.LJJJLIIL();
            Aweme awemeLIZ = this.LIZ.LIZ();
            C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
            if (c1089860eMH != null) {
                interfaceC2238708j8 = c1089860eMH.LJJII;
            } else {
                interfaceC2238708j8 = null;
            }
            C1085510eFG c1085510eFGLJIIZILJ = shareActionServiceLJJJLIIL.LJIIZILJ(interfaceC2238708j8, awemeLIZ, sharePackage, z);
            if (c1085510eFGLJIIZILJ != null) {
                c1085510eFGLJIIZILJ.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("ReportFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }
}
