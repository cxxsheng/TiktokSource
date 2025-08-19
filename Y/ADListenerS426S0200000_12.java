package Y;

import X.C539050KyK;
import X.C544890LIm;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.JSBImageResultCode;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler;
import io.reactivex.subjects.AsyncSubject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ADListenerS426S0200000_12 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$2(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS426S0200000_12.l0).element) {
            ((Function0) aDListenerS426S0200000_12.l1).invoke();
        }
    }

    public static final void onDismiss$4(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS426S0200000_12.l0).element) {
            ((Function0) aDListenerS426S0200000_12.l1).invoke();
        }
    }

    public static final void onDismiss$5(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS426S0200000_12.l0).element) {
            ((Function0) aDListenerS426S0200000_12.l1).invoke();
        }
    }

    public static final void onDismiss$6(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        if (!((Ref.BooleanRef) aDListenerS426S0200000_12.l0).element) {
            ((Function0) aDListenerS426S0200000_12.l1).invoke();
        }
    }

    public static final void onDismiss$0(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        ((Ref.ObjectRef) aDListenerS426S0200000_12.l0).element = null;
        ((AsyncSubject) aDListenerS426S0200000_12.l1).onNext("cancel");
        ((AsyncSubject) aDListenerS426S0200000_12.l1).onComplete();
    }

    public static final void onDismiss$1(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        if (((Ref.BooleanRef) aDListenerS426S0200000_12.l0).element) {
            ((ImageSelectionMethod) aDListenerS426S0200000_12.l1).LIZLLL(new C539050KyK<>(JSBImageResultCode.CANCEL, (String) null, 6));
        }
    }

    public static final void onDismiss$3(ADListenerS426S0200000_12 aDListenerS426S0200000_12, DialogInterface dialogInterface) {
        ((IMShareInviteCardHandler) aDListenerS426S0200000_12.l0).LJIIIIZZ(21001, "The inviter is not the current login user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "backflow");
        eventMapBuilderNewBuilder.appendParam("game_app_id", ((C544890LIm) aDListenerS426S0200000_12.l1).LJII);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "game_invite");
        eventMapBuilderNewBuilder.appendParam("link_id", ((C544890LIm) aDListenerS426S0200000_12.l1).LJIILIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mismatch_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler", "com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$handleGameDirectInvitation$2", "onDismiss", "(Landroid/content/DialogInterface;)V", "0");
    }

    public ADListenerS426S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
