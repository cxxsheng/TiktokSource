package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403790mWc extends AbstractC1403370mVw implements InterfaceC1404030mX0 {
    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.InterfaceC1404030mX0
    public final void LJIJJLI() {
        LJIILJJIL().LIZ().LIZ(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403790mWc(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String enterFrom = LJIIJ().getEnterFrom();
        String enterMethodValue = LJIIJ().getEnterMethodValue();
        String previousPage = LJIIJ().getPreviousPage();
        String userId = LJIIJ().getUserId();
        Integer relationTag = LJIIJ().getRelationTag();
        if (relationTag != null) {
            iIntValue = relationTag.intValue();
        } else {
            iIntValue = -1;
        }
        boolean zIsFromUpdateNoticeBobble = LJIIJ().isFromUpdateNoticeBobble();
        String circleSource = LJIIJ().getCircleSource();
        Integer numIsFromSelfItem = LJIIJ().isFromSelfItem();
        activity();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (LJIIJ().isMyNotesCellPublish()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("my_notes_cell_publish", str);
        Integer numValueOf = Integer.valueOf(iIntValue);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (enterMethodValue == null) {
            enterMethodValue = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethodValue);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_enable", 0);
        if (!C8284035j.LIZ()) {
            str2 = "a2";
        } else {
            str2 = "other";
        }
        eventMapBuilderNewBuilder.appendParam("version", str2);
        if (previousPage == null) {
            previousPage = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("to_user_id", userId);
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder.appendParam("update_notice", zIsFromUpdateNoticeBobble ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("circle_source", circleSource);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) linkedHashMap);
        if (numIsFromSelfItem != null && numIsFromSelfItem.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("is_host", numIsFromSelfItem.intValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_close_friends_moment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendEnterMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Landroidx/fragment/app/FragmentActivity;Ljava/util/Map;)V", "0");
    }
}
