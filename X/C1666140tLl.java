package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.Question31SlidesFix;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666140tLl {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static boolean LIZIZ(Aweme aweme) {
        String aid;
        HashSet<String> hashSet = C1667170tNQ.LIZJ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        if (hashSet.contains(aid) || aweme == null || (!aweme.isMeteor() && ((!C1975207hj.LIZ(aweme) || (CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme))) && !aweme.isStory()))) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(VideoItemParams videoItemParams) {
        String aid;
        if (videoItemParams == null) {
            return false;
        }
        if ((!Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hot") && !Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_square") && !Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_mediumvideo") && !Intrinsics.areEqual(videoItemParams.getEventType(), "compilation_play") && !Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hangout") && !Intrinsics.areEqual(videoItemParams.getEventType(), "general_search")) || !LIZIZ(videoItemParams.getAweme())) {
            return false;
        }
        Set<String> set = LIZ;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (CollectionsKt___CollectionsKt.contains(set, aid)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        QuestionnaireStruct questionnaireStruct;
        QuestionnaireStruct questionnaireStruct2;
        if (((Boolean) Question31SlidesFix.LIZ.getValue()).booleanValue()) {
            if (aweme != null && (questionnaireStruct2 = aweme.questionnaire) != null && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct2.schema) && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct2.feData) && Intrinsics.areEqual(questionnaireStruct2.version, "3.1")) {
                return true;
            }
            return false;
        }
        if (aweme != null && (questionnaireStruct = aweme.questionnaire) != null && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.feData) && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.schema) && Intrinsics.areEqual(questionnaireStruct.version, "3.1") && aweme.getIsInteractQuestionnaire() != 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(QuestionnaireStruct questionnaireStruct) {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionHelper.isFeQuestionV31: questionnaireStruct=");
        String str3 = null;
        if (questionnaireStruct != null) {
            str = questionnaireStruct.feData;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(' ');
        if (questionnaireStruct != null) {
            str2 = questionnaireStruct.schema;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(' ');
        if (questionnaireStruct != null) {
            str3 = questionnaireStruct.version;
        }
        sb.append(str3);
        StringBuilderCache.release(sb);
        if (questionnaireStruct != null && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.feData) && StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.schema) && Intrinsics.areEqual(questionnaireStruct.version, "3.1")) {
            return true;
        }
        return false;
    }
}
