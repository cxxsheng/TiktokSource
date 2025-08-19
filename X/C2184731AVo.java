package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184731AVo extends GoldInteractionBaseViewModel {
    public static final /* synthetic */ int l = 0;

    @Override // com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel
    public final void el1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        if (al1()) {
            str = "give";
        } else {
            str = "reward";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZLLL = item.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("cell_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("message_from_user_id", sendUserId);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, str);
        eventMapBuilderNewBuilder.appendParam("is_success", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_delete_message_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionDialogViewModel", "com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionDialogViewModel", "onGoldInteractionFailed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/goldbooster_api/sendgold/model/GoldInteractionItem;Ljava/lang/String;ZI)V", "0");
    }

    @Override // com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel
    public final void fl1(Aweme aweme, C2184761AVr item, String sendUserId, boolean z, int i) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(sendUserId, "sendUserId");
        if (al1()) {
            str = "give";
        } else {
            str = "reward";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strLIZLLL = item.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        eventMapBuilderNewBuilder.appendParam("cell_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("message_from_user_id", sendUserId);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, str);
        eventMapBuilderNewBuilder.appendParam("is_success", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_delete_message_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionDialogViewModel", "com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionDialogViewModel", "onGoldInteractionSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/goldbooster_api/sendgold/model/GoldInteractionItem;Ljava/lang/String;ZI)V", "0");
    }
}
