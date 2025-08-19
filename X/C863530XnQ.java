package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863530XnQ {
    @JvmStatic
    public static Pair LIZ(QModel qModel) {
        Aweme aweme;
        boolean z;
        String anchorMessage;
        boolean z2;
        InterfaceC863380XnB interfaceC863380XnB;
        C865830Xr8 config;
        C863580XnV c863580XnV;
        C863540XnR c863540XnR;
        C863550XnS c863550XnSLIZ;
        SearchCardParams searchCardParams;
        boolean z3 = qModel instanceof SearchCardParams;
        SearchCardParams searchCardParams2 = null;
        if (z3 && (searchCardParams = (SearchCardParams) qModel) != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        int i = 8;
        if (aweme == null) {
            return new Pair(8, "GONE aweme is null");
        }
        if (z3) {
            searchCardParams2 = (SearchCardParams) qModel;
        }
        if (searchCardParams2 != null && searchCardParams2.k) {
            z = true;
        } else {
            z = false;
        }
        String str = "GONE isIaaOrIap";
        if (z) {
            if (!C867250XtQ.LIZIZ(aweme)) {
                if ((qModel instanceof InterfaceC863380XnB) && (interfaceC863380XnB = (InterfaceC863380XnB) qModel) != null && (config = interfaceC863380XnB.getConfig()) != null && (c863580XnV = config.LIZ) != null && (c863540XnR = c863580XnV.LIZJ) != null && (c863550XnSLIZ = c863540XnR.LIZ()) != null && c863550XnSLIZ.LIZ() == 1) {
                    str = "VISIBLE via config";
                    i = 0;
                } else {
                    str = "GONE via config";
                }
            }
            return new Pair(Integer.valueOf(i), str);
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo == null || (anchorMessage = anchorInfo.getAnchorMessage()) == null) {
            anchorMessage = "";
        }
        if (C861410Xk0.LIZ(aweme) && (!SearchIterationCodeSettings.LIZIZ("fix_xigua_componentization_ui_abnormal")) && !GeneralSearchVideoPlayerNative.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (anchorMessage.length() > 0) {
            str = "GONE hintText.isNotEmpty";
        } else if (z2) {
            str = "GONE xiguaHide";
        } else if (!C867250XtQ.LIZIZ(aweme)) {
            if (C867250XtQ.LIZ(aweme)) {
                str = "GONE iaaOrIapTimeHide";
            } else {
                str = "VISIBLE";
                i = 0;
            }
        }
        return new Pair(Integer.valueOf(i), str);
    }
}
