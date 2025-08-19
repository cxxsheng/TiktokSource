package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084820eE9 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsJVMKt.listOf(SceneType.others);

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.TOP.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        return !this.LIZ.LIZ().isStory();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        int i;
        if (this.LIZ.LIZ().isTop()) {
            i = R.drawable.__res_0x7f082b00;
        } else {
            i = R.drawable.__res_0x7f082afc;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        int i;
        if (this.LIZ.LIZ().isTop()) {
            i = R.drawable.__res_0x7f082b04;
        } else {
            i = R.drawable.__res_0x7f082aff;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
            return false;
        }
        ShareDependService.LIZ.getClass();
        if (C1081320e8V.LIZ().LJ(awemeLIZ) == 0 || awemeLIZ.isLiveReplay()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        if (this.LIZ.LIZ().isTop()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a4b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114a8e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            SheetAction sheetActionLJJIIJ = ShareActionImpl.LJJJLIIL().LJJIIJ(this.LIZ.LIZ());
            if (sheetActionLJJIIJ != null) {
                sheetActionLJJIIJ.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("TopFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
