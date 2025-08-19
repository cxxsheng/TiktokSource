package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301941Ewn {
    public static final C2301941Ewn LIZ = new C2301941Ewn();

    public final void LIZ(C2301931Ewm familiarBegForStayShowMobParam) {
        Intrinsics.checkNotNullParameter(familiarBegForStayShowMobParam, "familiarBegForStayShowMobParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", familiarBegForStayShowMobParam.LJI.LJ);
        eventMapBuilderNewBuilder.appendParam("shoot_way", familiarBegForStayShowMobParam.LJI.LIZ);
        eventMapBuilderNewBuilder.appendParam("tab_name", familiarBegForStayShowMobParam.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", familiarBegForStayShowMobParam.LJI.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("content_type", familiarBegForStayShowMobParam.LJI.LIZJ);
        eventMapBuilderNewBuilder.appendParam("content_source", familiarBegForStayShowMobParam.LJI.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_fast_shoot", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_sheet_publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "begForStayPublishClick", "(Lcom/ss/android/ugc/aweme/familiar/model/FamiliarBegForStayShowMobParam;)V", "0");
    }

    public final void LIZIZ(C2301931Ewm familiarBegForStayShowMobParam) {
        Intrinsics.checkNotNullParameter(familiarBegForStayShowMobParam, "familiarBegForStayShowMobParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("sheet_type", familiarBegForStayShowMobParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("enter_method", familiarBegForStayShowMobParam.LJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", familiarBegForStayShowMobParam.LJI.LJ);
        eventMapBuilderNewBuilder.appendParam("shoot_way", familiarBegForStayShowMobParam.LJI.LIZ);
        eventMapBuilderNewBuilder.appendParam("tab_name", familiarBegForStayShowMobParam.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", familiarBegForStayShowMobParam.LJI.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("content_type", familiarBegForStayShowMobParam.LJI.LIZJ);
        eventMapBuilderNewBuilder.appendParam("content_source", familiarBegForStayShowMobParam.LJI.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("har_record", familiarBegForStayShowMobParam.LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_sheet_save_draft", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "begForStaySaveDraftClick", "(Lcom/ss/android/ugc/aweme/familiar/model/FamiliarBegForStayShowMobParam;)V", "0");
    }

    public final void LIZJ(C2301931Ewm familiarBegForStayShowMobParam) {
        String str;
        Intrinsics.checkNotNullParameter(familiarBegForStayShowMobParam, "familiarBegForStayShowMobParam");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", familiarBegForStayShowMobParam.LJ);
        eventMapBuilderNewBuilder.appendParam("sheet_type", familiarBegForStayShowMobParam.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("with_save_draft_button", familiarBegForStayShowMobParam.LJFF ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", familiarBegForStayShowMobParam.LJI.LJ);
        eventMapBuilderNewBuilder.appendParam("shoot_way", familiarBegForStayShowMobParam.LJI.LIZ);
        eventMapBuilderNewBuilder.appendParam("tab_name", familiarBegForStayShowMobParam.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("creation_id", familiarBegForStayShowMobParam.LJI.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("content_type", familiarBegForStayShowMobParam.LJI.LIZJ);
        eventMapBuilderNewBuilder.appendParam("with_daily_button", familiarBegForStayShowMobParam.LIZJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("content_source", familiarBegForStayShowMobParam.LJI.LIZLLL);
        if (familiarBegForStayShowMobParam.LIZ) {
            str = "physical";
        } else {
            str = "left_corner";
        }
        eventMapBuilderNewBuilder.appendParam("return_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_sheet_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "com.ss.android.ugc.aweme.utils.FamiliarToolsMob", "begForStayShow", "(Lcom/ss/android/ugc/aweme/familiar/model/FamiliarBegForStayShowMobParam;)V", "0");
    }
}
