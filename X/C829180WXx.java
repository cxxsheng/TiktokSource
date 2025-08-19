package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829180WXx {
    public static void LIZJ(Aweme aweme, String str, final String str2, boolean z) {
        final AFLambdaS378S0000000_20 paramBuilder = AFLambdaS378S0000000_20.get$arr$(97);
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        LIZ("click_danmaku_blocked_word_setting", str, z, aweme, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.blocking.BlockingWordsEventsKt$emitEnterBlockingWordsEvent$builder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder eventMapBuilder2 = eventMapBuilder;
                Intrinsics.checkNotNullParameter(eventMapBuilder2, "<this>");
                String str3 = str2;
                if (str3 == null) {
                    str3 = "";
                }
                eventMapBuilder2.appendParam("enter_method", str3);
                paramBuilder.invoke(eventMapBuilder2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZ(String eventName, String str, boolean z, Aweme aweme, Function1 paramBuilder) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramBuilder, "paramBuilder");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        paramBuilder.invoke(eventMapBuilderNewBuilder);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.blocking.BlockingWordsEventsKt", "com.ss.android.ugc.aweme.feed.danmaku.blocking.BlockingWordsEventsKt", "emitBlockingWordsEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
    }
}
