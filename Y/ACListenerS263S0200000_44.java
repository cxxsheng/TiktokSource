package Y;

import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent;
import com.ss.ugc.aweme.LivePaidRoom;

/* loaded from: classes40.dex */
public class ACListenerS263S0200000_44 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public ACListenerS263S0200000_44(PaidLiveComponent paidLiveComponent, Aweme aweme, int i) {
        this.$t = i;
        this.l0 = paidLiveComponent;
        this.l1 = aweme;
    }

    public static final void onClick$0(ACListenerS263S0200000_44 aCListenerS263S0200000_44, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        PaidLiveComponent paidLiveComponent = (PaidLiveComponent) aCListenerS263S0200000_44.l0;
        paidLiveComponent.j = false;
        Activity activityP = paidLiveComponent.a.getActivityP();
        if (activityP != null) {
            activityP.finish();
        }
        PaidLiveComponent paidLiveComponent2 = (PaidLiveComponent) aCListenerS263S0200000_44.l0;
        String authorUid = ((Aweme) aCListenerS263S0200000_44.l1).getAuthorUid();
        String aid = ((Aweme) aCListenerS263S0200000_44.l1).getAid();
        paidLiveComponent2.getClass();
        PaidLiveComponent.LJJZ("quit", authorUid, aid);
    }

    public static final void onClick$1(ACListenerS263S0200000_44 aCListenerS263S0200000_44, DialogInterface dialogInterface, int i) {
        Long l;
        LivePaidRoom livePaidRoom;
        dialogInterface.dismiss();
        PaidLiveComponent paidLiveComponent = (PaidLiveComponent) aCListenerS263S0200000_44.l0;
        paidLiveComponent.j = false;
        String aid = ((Aweme) aCListenerS263S0200000_44.l1).getAid();
        Aweme aweme = (Aweme) aCListenerS263S0200000_44.l1;
        if (aweme != null && (livePaidRoom = aweme.livePaidRoom) != null) {
            l = livePaidRoom.ticketId;
        } else {
            l = null;
        }
        paidLiveComponent.LJL(2, l, aid);
        PaidLiveComponent paidLiveComponent2 = (PaidLiveComponent) aCListenerS263S0200000_44.l0;
        String authorUid = ((Aweme) aCListenerS263S0200000_44.l1).getAuthorUid();
        String aid2 = ((Aweme) aCListenerS263S0200000_44.l1).getAid();
        paidLiveComponent2.getClass();
        PaidLiveComponent.LJJZ("continue", authorUid, aid2);
    }
}
