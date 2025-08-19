package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084970eEO {
    public static final /* synthetic */ int LIZ = 0;

    public static ShareChannelModel LIZ(AwemeSharePackage sharePackage, C1085290eEu model, AbstractC1082920eB5 commonModel, String channelKey, C0CZB channelDesc) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
        if (((ArrayList) C1086290eGW.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(channelKey), sharePackage, model, true, "")).isEmpty()) {
            IMLog.i("Share panel checkModuleCanShow null");
            return null;
        }
        return LIZIZ(sharePackage, model, commonModel, channelKey, channelDesc);
    }

    public static ShareChannelModel LIZIZ(SharePackage sharePackage, InterfaceC1085420eF7 interfaceC1085420eF7, AbstractC1082920eB5 abstractC1082920eB5, String str, C0CZB c0czb) {
        int iIntValue;
        ShareChannelModel shareChannelModelLIZ = C02T2.LIZ(str);
        if (shareChannelModelLIZ != null) {
            Intrinsics.checkNotNull(interfaceC1085420eF7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.model.AwemeShareModel");
            C1085290eEu c1085290eEu = (C1085290eEu) interfaceC1085420eF7;
            SceneType sceneTypeLIZIZ = C1085280eEt.LIZIZ(sharePackage, c1085290eEu);
            Intrinsics.checkNotNullParameter(sceneTypeLIZIZ, "<set-?>");
            shareChannelModelLIZ.k = sceneTypeLIZIZ;
            Intrinsics.checkNotNullParameter(c0czb, "<set-?>");
            shareChannelModelLIZ.d = c0czb;
            shareChannelModelLIZ.p = abstractC1082920eB5;
            Activity activity = c1085290eEu.LIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareChannelModelLIZ.LJIILJJIL((FragmentActivity) activity);
            shareChannelModelLIZ.b = c1085290eEu.LIZJ;
            Integer numLJFF = c0czb.LJFF();
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 0;
            }
            shareChannelModelLIZ.LJ(iIntValue);
            ArrayList<String> arrayList = C1084950eEM.LIZ;
            if (shareChannelModelLIZ.LJI()) {
                return shareChannelModelLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Share panel getVisibleChannel not canShow ");
            sb.append(c0czb.LIZIZ());
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            IMLog.i("Share panel getChannel null");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Share panel getVisibleChannel null ");
        sb2.append(c0czb.LIZIZ());
        IMLog.i(StringBuilderCache.release(sb2));
        return null;
    }
}
