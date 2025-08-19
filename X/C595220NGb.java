package X;

import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595220NGb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECWindowViewModel viewModel, ECLynxCardPerfSession eCLynxCardPerfSession, String str, boolean z) {
        ConcurrentHashMap<String, String> paramsMap;
        String str2;
        String string;
        String str3;
        Long drawEnd;
        Long cardCreateTime;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String string2 = null;
        if (eCLynxCardPerfSession != null) {
            paramsMap = eCLynxCardPerfSession.getParamsMap();
        } else {
            paramsMap = null;
        }
        Pair<String, String>[] pairArr = new Pair[5];
        if (viewModel.i.isCroppedStyle()) {
            str2 = "split";
        } else {
            str2 = "full";
        }
        pairArr[0] = TuplesKt.to("modal", str2);
        if (eCLynxCardPerfSession != null && (cardCreateTime = eCLynxCardPerfSession.getCardCreateTime()) != null) {
            string = cardCreateTime.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("cardCreateTime", string);
        if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
            string2 = drawEnd.toString();
        }
        pairArr[2] = TuplesKt.to("draw_end", string2);
        pairArr[3] = TuplesKt.to("item_type", str);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[4] = TuplesKt.to("is_preload", str3);
        viewModel.doEventAction("ec_perf_duration_window_lynx_card_setup", paramsMap, pairArr);
    }

    public static void LIZIZ(ECWindowViewModel viewModel, ECLynxCardPerfSession eCLynxCardPerfSession, String str, String str2, boolean z) {
        String updateFlag;
        ConcurrentHashMap<String, String> paramsMap;
        String str3;
        String string;
        String str4;
        Long drawEnd;
        Long cardCreateTime;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String string2 = null;
        if (eCLynxCardPerfSession != null) {
            updateFlag = eCLynxCardPerfSession.getUpdateFlag();
        } else {
            updateFlag = null;
        }
        if (!Intrinsics.areEqual(updateFlag, str)) {
            return;
        }
        if (eCLynxCardPerfSession != null) {
            paramsMap = eCLynxCardPerfSession.getParamsMap();
        } else {
            paramsMap = null;
        }
        Pair<String, String>[] pairArr = new Pair[5];
        if (viewModel.i.isCroppedStyle()) {
            str3 = "split";
        } else {
            str3 = "full";
        }
        pairArr[0] = TuplesKt.to("modal", str3);
        if (eCLynxCardPerfSession != null && (cardCreateTime = eCLynxCardPerfSession.getCardCreateTime()) != null) {
            string = cardCreateTime.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("cardCreateTime", string);
        if (eCLynxCardPerfSession != null && (drawEnd = eCLynxCardPerfSession.getDrawEnd()) != null) {
            string2 = drawEnd.toString();
        }
        pairArr[2] = TuplesKt.to("draw_end", string2);
        pairArr[3] = TuplesKt.to("item_type", str2);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        pairArr[4] = TuplesKt.to("is_preload", str4);
        viewModel.doEventAction("ec_perf_duration_window_lynx_card_update", paramsMap, pairArr);
    }
}
