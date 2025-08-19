package X;

import android.content.Context;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.ugc.aweme.PublishPlusAlienation;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eIN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087440eIN extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082d82);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.REUSE_STICKER.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082d85);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1148a3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            String str = "";
            String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
            if (string != null) {
                str = string;
            }
            C1091570eP2 c1091570eP2LJJIL = ShareActionImpl.LJJJLIIL().LJJIL(LJIILJJIL(this.LIZ.LIZ()), str);
            if (c1091570eP2LJJIL != null) {
                c1091570eP2LJJIL.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("ReuseStickerFunction sharePackage or context is null", false, false, false, 14);
        return false;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        InterfaceC1082590eAY interfaceC1082590eAYLIZIZ = this.LIZ.LIZIZ();
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, interfaceC1082590eAYLIZIZ)) {
            return false;
        }
        Aweme awemeLJIILJJIL = LJIILJJIL(awemeLIZ);
        if (!awemeLJIILJJIL.hasStickerID()) {
            return false;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.isprivate) {
            if (!awemeLIZ.hasStickerID() || !C21629519e6.LJJJJLL(awemeLIZ)) {
                return false;
            }
            return true;
        }
        if (interfaceC1082590eAYLIZIZ == SceneType.forward && !awemeLIZ.isReversionForwardAweme()) {
            return false;
        }
        PublishPlusAlienation publishPlusAlienation = awemeLJIILJJIL.publishPlusAlienation;
        if (publishPlusAlienation != null && publishPlusAlienation.alienationType == 2) {
            return false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("prop_id", awemeLJIILJJIL.getStickerIDs());
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLJIILJJIL.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_reuse_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ReuseStickerFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ReuseStickerFunction", "canShow", "()Z", "0");
        return true;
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
