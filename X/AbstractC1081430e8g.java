package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1081430e8g {
    public abstract SharePanelModel LIZJ(C1086920eHX c1086920eHX);

    public abstract Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel sharePanelModel);

    public abstract List<String> LJI();

    public static boolean LJII(SharePanelModel sharePanelModel) {
        Boolean boolValueOf;
        if (sharePanelModel.e instanceof CommonShareDialogPanel) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dialog is common share dialog panel key board is open ");
            Dialog dialog = sharePanelModel.e;
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel");
            AbsFragmentInfer diaFragment = ((CommonShareDialogPanel) dialog).getDiaFragment();
            if (diaFragment != null) {
                boolValueOf = Boolean.valueOf(diaFragment.isKeyBoardOpen());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            CrashlyticsWrapper.log("SharePanelModelExp1", StringBuilderCache.release(sb));
            Dialog dialog2 = sharePanelModel.e;
            Intrinsics.checkNotNull(dialog2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.ui.CommonShareDialogPanel");
            AbsFragmentInfer diaFragment2 = ((CommonShareDialogPanel) dialog2).getDiaFragment();
            if (diaFragment2 != null) {
                return diaFragment2.isKeyBoardOpen();
            }
            return false;
        }
        return false;
    }

    public static List LIZIZ(String listSource, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listSource, "listSource");
        if (IMProxy.get().getExperimentService().LJZ() && Intrinsics.areEqual(listSource, "channels")) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            C197301121g.LIZIZ(mutableList, AFLambdaS382S0000000_24.get$arr$(134));
            return mutableList;
        }
        return list;
    }

    public static List LJ(List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) it.next();
            if (!C1086050eG8.LIZIZ.contains(abstractC1069140dor.LJIIJ().getValue())) {
                arrayList.add(abstractC1069140dor);
            }
        }
        return arrayList;
    }

    public static List LJFF(String listSource, List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listSource, "listSource");
        if (!z) {
            return LIZIZ(listSource, list);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) it.next();
            if (!C1086050eG8.LIZIZ.contains(abstractC1069140dor.LJIIJ().getValue())) {
                arrayList.add(abstractC1069140dor);
            }
        }
        return LIZIZ(listSource, arrayList);
    }

    public final void LJIIIIZZ(List<ShareChannelModel> channelList, SharePanelModel panelModel, VisualMode uiMode, int i) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        Intrinsics.checkNotNullParameter(uiMode, "uiMode");
        LIZ(channelList, panelModel, uiMode, i, null);
    }

    public static void LIZ(List channelList, SharePanelModel sharePanelModel, VisualMode uiMode, int i, Map map) {
        Integer num;
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(uiMode, "uiMode");
        Iterator it = channelList.iterator();
        while (it.hasNext()) {
            ShareChannelModel shareChannelModel = (ShareChannelModel) it.next();
            if (map != null && (num = (Integer) map.get(shareChannelModel.LJIIJ())) != null) {
                shareChannelModel.LJ(num.intValue());
            } else if (shareChannelModel.LJIIIIZZ() == 0) {
                shareChannelModel.LJ(i);
            }
            shareChannelModel.getClass();
            shareChannelModel.n = uiMode;
            shareChannelModel.l = channelList.indexOf(shareChannelModel) + 1;
            if (sharePanelModel != null) {
                sharePanelModel.LJI(-1, shareChannelModel);
            }
        }
    }
}
