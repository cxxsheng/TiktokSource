package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063180dfF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String actionName, String str, String actionType, String buttonType) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", "mention_to_group");
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("action_type", actionType);
        eventMapBuilderNewBuilder.appendParamIfNotNull("button_type", buttonType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(actionName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupMobHelper", "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupMobHelper", "mobMentiontoGroupPanelOrCheck", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
