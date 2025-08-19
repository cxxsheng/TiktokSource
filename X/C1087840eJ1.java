package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.ReuseMvThemeAction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.IConfigService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PublishPlusAlienation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087840eJ1 extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.forward, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d97);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.REUSE_MV_TEMPLATE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082d9b);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        if (AvOutsideServiceImpl.LIZ().abTestService().abCutsameNameText() == 1) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a5);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a4);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            ReuseMvThemeAction reuseMvThemeActionLJJJIL = ShareActionImpl.LJJJLIIL().LJJJIL(LJIILJJIL(this.LIZ.LIZ()), str);
            if (reuseMvThemeActionLJJJIL != null) {
                reuseMvThemeActionLJJJIL.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("ReuseMVTemplateFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        IExternalService.Companion companion;
        IExternalService orNull;
        IConfigService iConfigServiceConfigService;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig;
        List<ImageUrlStruct> list;
        IABTestService iABTestServiceAbTestService;
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
            return false;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        Aweme awemeLJIILJJIL = LJIILJJIL(awemeLIZ);
        SceneType sceneType = SceneType.isprivate;
        if (interfaceC1082590eAYLIZIZ == sceneType && awemeLJIILJJIL.hasStickerID() && C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        if ((interfaceC1082590eAYLIZIZ != sceneType && awemeLJIILJJIL.hasStickerID()) || (orNull = (companion = IExternalService.Companion).getOrNull()) == null || (iConfigServiceConfigService = orNull.configService()) == null || (iAVSettingsServiceAvsettingsConfig = iConfigServiceConfigService.avsettingsConfig()) == null || !iAVSettingsServiceAvsettingsConfig.showMvThemeRecordMode()) {
            return false;
        }
        IExternalService orNull2 = companion.getOrNull();
        if ((orNull2 == null || (iABTestServiceAbTestService = orNull2.abTestService()) == null || !iABTestServiceAbTestService.abImuseTemplateAB()) && awemeLJIILJJIL.getUploadMiscInfoStruct().mvType == 12) {
            return false;
        }
        if (awemeLJIILJJIL.getAwemeType() == 61 && !LJIILL(awemeLJIILJJIL)) {
            return false;
        }
        if (awemeLIZ.publishWay == 1 && (list = awemeLIZ.images) != null) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String str = ((ImageUrlStruct) it.next()).imageTemplateId;
                    if (str == null || str.length() == 0) {
                    }
                }
            }
            return false;
        }
        if (!AwemeUtilKt.LJIILIIL(awemeLJIILJJIL) && !LJIILL(awemeLJIILJJIL)) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLJIILJJIL.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(Aweme aweme) {
        String lokiId;
        AVUploadMiscInfoStruct uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct();
        String str = null;
        if (uploadMiscInfoStruct != null) {
            str = uploadMiscInfoStruct.mvThemeId;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            if (aweme.getUploadMiscInfoStruct().mvType != 14) {
                MvModel mvModel = aweme.getUploadMiscInfoStruct().mvInfo;
                if (mvModel != null && (lokiId = mvModel.getLokiId()) != null && !StringsKt__StringsKt.isBlank(lokiId)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final Aweme LJIILJJIL(Aweme aweme) {
        Aweme forwardItem;
        if (aweme.isForwardAweme() && aweme.isReversionForwardAweme() && aweme.getForwardItem() != null) {
            Aweme forwardItem2 = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            if (forwardItem2.isDelete() || (forwardItem = aweme.getForwardItem()) == null) {
                return aweme;
            }
            forwardItem.setInnerForwardAweme(true);
            forwardItem.setRepostUserId(aweme.getAuthorUid());
            forwardItem.setRepostGroupId(aweme.getAid());
            return forwardItem;
        }
        return aweme;
    }
}
