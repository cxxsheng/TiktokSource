package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0RWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701400RWl {
    public static final boolean LJ(String str) {
        String[] strArr = C701420RWn.LIZ;
        return ArraysKt___ArraysKt.contains(C701420RWn.LIZ, str);
    }

    public static final boolean LIZ(InterfaceC701430RWo shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        String shootWay = shortVideoContext.getRapidEditReportModel().getShootWay();
        if (shootWay == null || !StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite", false, 2, null)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(InterfaceC701430RWo shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        return LIZJ(shortVideoContext.getRapidEditReportModel().getShootWay(), shortVideoContext.getRapidIsShowRedPackSticker());
    }

    public static final boolean LJFF(Effect effect) {
        if (effect == null) {
            return false;
        }
        if (!C699860RQn.LJIJJLI(effect) && !C699860RQn.LJIILJJIL(effect.getExtra(), "lite_record_support_gold")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(InterfaceC701430RWo shortVideoContext) {
        String challengeTaskKey;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        String shootWay = shortVideoContext.getRapidEditReportModel().getShootWay();
        String enterFrom = shortVideoContext.getRapidEditReportModel().getEnterFrom();
        if ((!Intrinsics.areEqual(shootWay, "prop_page") || !Intrinsics.areEqual(enterFrom, "task_page")) && ((!LJ(shootWay) || !shortVideoContext.getRapidIsShowRedPackSticker()) && !Intrinsics.areEqual(shootWay, "prop_challenge_page"))) {
            if (LIZ(shortVideoContext)) {
                PublishExternalModel rapidPublishExternalModel = shortVideoContext.getRapidPublishExternalModel();
                if (rapidPublishExternalModel != null) {
                    challengeTaskKey = rapidPublishExternalModel.getChallengeTaskKey();
                } else {
                    challengeTaskKey = null;
                }
                if (!Intrinsics.areEqual(challengeTaskKey, "publish_red_pack")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static final boolean LIZJ(String str, boolean z) {
        if (SettingsManager.getInstance().getIntValue("rapid_tools_is_support_red_pack_video", 0) <= 0 || !LJ(str) || !z) {
            return false;
        }
        return true;
    }
}
