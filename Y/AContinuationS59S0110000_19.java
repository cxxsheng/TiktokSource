package Y;

import X.C0UTU;
import X.C802180VSb;
import X.InterfaceC802190VSc;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.closefriends.notes.presenter.MomentBubbleShowReplyPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.OperateType;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AContinuationS59S0110000_19 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // bolts.Continuation
    public final Object then(Task<Aweme> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS59S0110000_19 aContinuationS59S0110000_19, Task task) {
        Aweme aweme = (Aweme) task.getResult();
        if (!task.isFaulted() && aweme != null) {
            if (aContinuationS59S0110000_19.z1) {
                ((MomentBubbleShowReplyPresenter) aContinuationS59S0110000_19.l0).LJI = new C0UTU(aweme, OperateType.PRELOAD, 4);
            } else {
                ((MomentBubbleShowReplyPresenter) aContinuationS59S0110000_19.l0).LIZIZ.setValue(new C0UTU(aweme, OperateType.SUCCESS, 4));
            }
            return AwemeService.LJIJI().LLIIIZ(aweme);
        }
        if (aContinuationS59S0110000_19.z1) {
            ((MomentBubbleShowReplyPresenter) aContinuationS59S0110000_19.l0).LJI = null;
        } else {
            MomentBubbleShowReplyPresenter momentBubbleShowReplyPresenter = (MomentBubbleShowReplyPresenter) aContinuationS59S0110000_19.l0;
            if (momentBubbleShowReplyPresenter.LJ < 3) {
                momentBubbleShowReplyPresenter.LIZIZ.setValue(new C0UTU(null, OperateType.RETRY, 4));
            } else {
                momentBubbleShowReplyPresenter.LIZIZ.setValue(new C0UTU(null, OperateType.FAIL, 4));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS59S0110000_19 aContinuationS59S0110000_19, Task task) {
        int i;
        boolean z = aContinuationS59S0110000_19.z1;
        InterfaceC802190VSc interfaceC802190VSc = (InterfaceC802190VSc) aContinuationS59S0110000_19.l0;
        int iOptInt = new JSONObject((String) task.getResult()).optInt("status_code");
        int i2 = 1;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        if (iOptInt == 0) {
            i2 = 0;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(iOptInt));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", Integer.valueOf(i));
        TerminalMonitor.monitorStatusRate("monitor_tt_content_sync_switch", i2, eventJsonBuilderNewBuilder.build());
        if (iOptInt == 0) {
            ((C802180VSb) interfaceC802190VSc).LIZIZ();
            return null;
        }
        ((C802180VSb) interfaceC802190VSc).LIZ();
        return null;
    }

    public AContinuationS59S0110000_19(boolean z, Object obj, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = obj;
    }
}
