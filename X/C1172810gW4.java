package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172810gW4 {
    public static long LIZ;
    public static String LIZIZ = "";
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;

    public static void LIZ(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("voice_button_position", "middle_page");
        eventMapBuilderNewBuilder.appendParam("result_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_channel_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "mobInitResult", "(I)V", "0");
    }

    public static void LJ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("state", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vos_asr_state", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onVosAsrState", "(ILjava/lang/String;)V", "0");
    }

    public static void LJFF(String str, String enterFrom, String str2, String voiceButtonPosition, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("btm", str);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition);
        eventMapBuilder.appendParam("allow_voice", z ? 1 : 0);
        eventMapBuilder.appendParamIfNotEmpty("enter_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("window_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onWindowClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZJ(String str, String enterFrom, VosViewModel vosViewModel, String str2, String type, C1172820gW5 c1172820gW5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(vosViewModel, "vosViewModel");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!StringsKt__StringsKt.isBlank(type)) {
            LIZIZ = type;
            LIZJ = System.currentTimeMillis();
        }
        String str3 = vosViewModel.c;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("btm", str);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("voice_button_position", str3);
        eventMapBuilder.appendParam("group_id", str2);
        eventMapBuilder.appendParam("search_position", vosViewModel.G);
        if (c1172820gW5 != null) {
            eventMapBuilder.appendParamIfNotNull("query_id", c1172820gW5.LIZ);
            eventMapBuilder.appendParamIfNotNull("raw_query", c1172820gW5.LIZIZ);
            eventMapBuilder.appendParamIfNotNull("search_id", c1172820gW5.LIZJ);
            eventMapBuilder.appendParamIfNotNull("search_position", c1172820gW5.LIZLLL);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_voice_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onVoiceButtonClick", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/voice/viewmodel/VosViewModel;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/voice/viewmodel/VosResultParam;)V", "0");
    }

    public static void LIZLLL(String str, String enterFrom, String voiceButtonPosition, String str2, C1172820gW5 c1172820gW5, String searchPosition) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("btm", str);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition);
        eventMapBuilder.appendParam("group_id", str2);
        eventMapBuilder.appendParam("search_position", searchPosition);
        if (c1172820gW5 != null) {
            eventMapBuilder.appendParamIfNotNull("query_id", c1172820gW5.LIZ);
            eventMapBuilder.appendParamIfNotNull("raw_query", c1172820gW5.LIZIZ);
            eventMapBuilder.appendParamIfNotNull("search_id", c1172820gW5.LIZJ);
            eventMapBuilder.appendParamIfNotNull("search_position", c1172820gW5.LIZLLL);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_button_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onVoiceButtonShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/voice/viewmodel/VosResultParam;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String str, String enterFrom, String str2, String voiceButtonPosition, String str3, String type, C1172820gW5 c1172820gW5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(voiceButtonPosition, "voiceButtonPosition");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!StringsKt__StringsKt.isBlank(type)) {
            LIZIZ = type;
            LIZJ = System.currentTimeMillis();
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("btm", str);
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("voice_button_position", voiceButtonPosition);
        eventMapBuilder.appendParam("group_id", str3);
        eventMapBuilder.appendParamIfNotEmpty("enter_type", str2);
        if (c1172820gW5 != null) {
            eventMapBuilder.appendParamIfNotNull("query_id", c1172820gW5.LIZ);
            eventMapBuilder.appendParamIfNotNull("raw_query", c1172820gW5.LIZIZ);
            eventMapBuilder.appendParamIfNotNull("search_id", c1172820gW5.LIZJ);
            eventMapBuilder.appendParamIfNotNull("search_position", c1172820gW5.LIZLLL);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_recept_board_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "com.ss.android.ugc.aweme.search.voice.constant.VoiceSearchEvent", "onPanelClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/voice/viewmodel/VosResultParam;)V", "0");
    }
}
