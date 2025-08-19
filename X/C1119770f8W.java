package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0f8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119770f8W {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_first_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsWidgetGuideFirstPageShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_final_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsWidgetGuideLastPageClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_final_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsWidgetGuideLastPageShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("click_target", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_widget_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetEventHelper", "onCloseFriendsWidgetGuideClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
