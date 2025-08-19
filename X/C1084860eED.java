package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eED, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084860eED extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others});
    public final Integer LJII = Integer.valueOf(R.color.__res_0x7f0610d8);
    public final Integer LJIIIIZZ = Integer.valueOf(R.drawable.im_share_function_green_bg);

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d72);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.LIVE_PHOTO.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082d72);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143ec);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (awemeLIZ.getDownloadStatus() != 0 || awemeLIZ.getDownloadStatus() == 1 || !awemeLIZ.getAwemeControl().canShare()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            Aweme awemeLIZ = c1088100eJR.LIZ();
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            SheetAction sheetActionLJIIJJI = ShareActionImpl.LJJJLIIL().LJIIJJI(awemeLIZ, str);
            if (sheetActionLJIIJJI == null) {
                return false;
            }
            sheetActionLJIIJJI.execute(context, sharePackage);
            return true;
        }
        C559630LqQ.LJFF("LivePhotoFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Bundle extras;
        String string;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        SharePackage sharePackage = this.LIZ.LIZ;
        if (!C1085300eEv.LIZ(LJIIIZ, interfaceC1082590eAYLIZIZ) || PhotosService.LIZIZ.LJJJ().isSlides(awemeLIZ)) {
            return false;
        }
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if (awemeLIZ.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!videoControl.isAllowDynamicWallpaper) {
                return false;
            }
        }
        ShareDependService.LIZ.getClass();
        if (!C1081320e8V.LIZ().LJJJLZIJ(awemeLIZ)) {
            return false;
        }
        C1081320e8V.LIZ().LJII(awemeLIZ, str);
        return true;
    }
}
