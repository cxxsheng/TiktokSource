package Y;

import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class ADListenerS83S1200000_19 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS83S1200000_19 aDListenerS83S1200000_19, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS83S1200000_19.l1).element) {
            ((SettingsSearchMiddlePageActivity) aDListenerS83S1200000_19.l2).c4(aDListenerS83S1200000_19.s0);
            ((SettingsSearchMiddlePageActivity) aDListenerS83S1200000_19.l2).i = aDListenerS83S1200000_19.s0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onDismiss$0(ADListenerS83S1200000_19 aDListenerS83S1200000_19, DialogInterface dialogInterface) {
        ((FragmentActivity) aDListenerS83S1200000_19.l1).finish();
        String str = aDListenerS83S1200000_19.s0;
        String str2 = (String) ((Ref.ObjectRef) aDListenerS83S1200000_19.l2).element;
        if (str2 == null) {
            str2 = "click_return";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("guide_type", "homepage_line");
        eventMapBuilderNewBuilder.appendParam("click_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_animation_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitDialogHelper", "com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitDialogHelper", "eventGuideClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ADListenerS83S1200000_19(Object obj, FragmentActivity fragmentActivity, String str, Ref.ObjectRef<String> objectRef) {
        this.$t = objectRef;
        this.l1 = obj;
        this.s0 = fragmentActivity;
        this.l2 = str;
    }
}
