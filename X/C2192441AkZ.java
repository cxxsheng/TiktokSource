package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.guider.CompleteMethod;
import com.ss.android.ugc.aweme.dsp.guider.DspTutorialType;
import com.ss.android.ugc.aweme.dsp.guider.OpenType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192441AkZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(TabInfo pageType, DspTutorialType tutorialType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", pageType.getEventLoggerName());
        String strName = tutorialType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("tutorial_type", lowerCase);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tutorial_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "logTutorialShow", "(Lcom/ss/android/ugc/aweme/dsp/TabInfo;Lcom/ss/android/ugc/aweme/dsp/guider/DspTutorialType;)V", "0");
    }

    public static void LIZIZ(TabInfo pageType, DspTutorialType tutorialType, CompleteMethod completeMethod) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        Intrinsics.checkNotNullParameter(completeMethod, "completeMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", pageType.getEventLoggerName());
        String strName = tutorialType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("tutorial_type", lowerCase);
        String strName2 = completeMethod.name();
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = strName2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("complete_method", lowerCase2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tutorial_complete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "logTutorialComplete", "(Lcom/ss/android/ugc/aweme/dsp/TabInfo;Lcom/ss/android/ugc/aweme/dsp/guider/DspTutorialType;Lcom/ss/android/ugc/aweme/dsp/guider/CompleteMethod;)V", "0");
    }

    public static void LIZJ(String enterFrom, DspTutorialType tutorialType, CompleteMethod completeMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tutorialType, "tutorialType");
        Intrinsics.checkNotNullParameter(completeMethod, "completeMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String strName = tutorialType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("tutorial_type", lowerCase);
        String strName2 = completeMethod.name();
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = strName2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("complete_method", lowerCase2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tutorial_complete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "logTutorialComplete", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/guider/DspTutorialType;Lcom/ss/android/ugc/aweme/dsp/guider/CompleteMethod;)V", "0");
    }

    public static void LIZ(int i, int i2, OpenType openType) {
        String str;
        Intrinsics.checkNotNullParameter(openType, "openType");
        String str2 = "public";
        if (i == 0) {
            str = "private";
        } else if (i == 1) {
            str = "friend";
        } else if (i == 2) {
            str = "public";
        } else {
            str = "error: " + i;
        }
        if (i2 == 0) {
            str2 = "private";
        } else if (i2 == 1) {
            str2 = "friend";
        } else if (i2 != 2) {
            str2 = "error: " + i2;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "my_music");
        eventMapBuilder.appendParam("from_status", str);
        eventMapBuilder.appendParam("to_status", str2);
        String strName = openType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilder.appendParam("open_method", lowerCase);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_authorization", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "com.ss.android.ugc.aweme.dsp.guider.NewUserGuiderLogger", "logChangeAuthorization", "(IILjava/lang/String;Lcom/ss/android/ugc/aweme/dsp/guider/OpenType;)V", "0");
    }
}
