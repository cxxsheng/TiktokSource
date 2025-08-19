package Y;

import X.C2249061Cth;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes6.dex */
public class ACListenerS48S1000000_13 implements DialogInterface.OnClickListener {
    public final int $t;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS48S1000000_13(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS48S1000000_13 aCListenerS48S1000000_13, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", aCListenerS48S1000000_13.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("realname_verify_popup_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.verify.RealNameServiceImpl", "com.ss.android.ugc.aweme.verify.RealNameServiceImpl$showRealNameDialogWithIcon$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$0(ACListenerS48S1000000_13 aCListenerS48S1000000_13, DialogInterface dialogInterface, int i) {
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJIIIZ(aCListenerS48S1000000_13.s0);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "share_dialog");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_appeal", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.utils.FeedSelfSeeNoticeUtils", "com.ss.android.ugc.aweme.share.utils.FeedSelfSeeNoticeUtils$showFeedSelfSeeDialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }
}
