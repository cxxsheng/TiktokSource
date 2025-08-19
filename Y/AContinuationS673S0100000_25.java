package Y;

import X.C1129660fOT;
import X.C1132350fSo;
import X.C1489605lb;
import X.C20553215Nv;
import X.InterfaceC1132370fSq;
import X.InterfaceC1132510fT4;
import X.InterfaceC1726040uuN;
import android.graphics.Bitmap;
import android.widget.ImageView;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2;
import com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService;
import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.new_user.NewUserPendantComponent;
import com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneFeedComponent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public class AContinuationS673S0100000_25 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            default:
                return null;
        }
    }

    public AContinuationS673S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$0(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        ((C1489605lb) aContinuationS673S0100000_25.l0).LIZIZ.run();
        return new Object();
    }

    public static final Object then$5(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        C1129660fOT c1129660fOT = (C1129660fOT) aContinuationS673S0100000_25.l0;
        c1129660fOT.LJJLJ(c1129660fOT.e, 80);
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        C1129660fOT c1129660fOT = (C1129660fOT) aContinuationS673S0100000_25.l0;
        c1129660fOT.LJJLJ(c1129660fOT.d, 5);
        return Unit.INSTANCE;
    }

    public static final Object then$7(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        C1129660fOT c1129660fOT = (C1129660fOT) aContinuationS673S0100000_25.l0;
        c1129660fOT.LJJLJ(c1129660fOT.c, 48);
        return Unit.INSTANCE;
    }

    public static final Object then$8(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        ((PendantSafeZoneFeedComponent) aContinuationS673S0100000_25.l0).LJLJI();
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
        if (iWidgetIncentiveTaskServiceLJ != null) {
            WidgetIncentiveTaskHandlerV2 widgetIncentiveTaskHandlerV2 = (WidgetIncentiveTaskHandlerV2) aContinuationS673S0100000_25.l0;
            iWidgetIncentiveTaskServiceLJ.LIZLLL(widgetIncentiveTaskHandlerV2.taskType, widgetIncentiveTaskHandlerV2.guideEnterFrom, null, false, true, false, true);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$3(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) GoldPendantService.INSTANCE.query(InterfaceC1132510fT4.class);
        if (interfaceC1132510fT4 != null) {
            interfaceC1132510fT4.LLJLILLLLZIIL(((NewUserPendantComponent) aContinuationS673S0100000_25.l0).f);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$4(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        C1132350fSo c1132350fSo = (C1132350fSo) aContinuationS673S0100000_25.l0;
        InterfaceC1132370fSq interfaceC1132370fSqLLIFFJFJJ = c1132350fSo.LLIFFJFJJ();
        if (interfaceC1132370fSqLLIFFJFJJ != null) {
            interfaceC1132370fSqLLIFFJFJJ.LLJJIJIL(new ALambdaS856S0100000_25(c1132350fSo, 473));
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS673S0100000_25 aContinuationS673S0100000_25, Task task) {
        String conversationId;
        ((ImageView) ((IMFriendWidgetGuideDialog) aContinuationS673S0100000_25.l0).findViewById(R.id.dfh)).setImageBitmap((Bitmap) task.getResult());
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        SingleSessionInfo singleSessionInfo = ((IMFriendWidgetGuideDialog) aContinuationS673S0100000_25.l0).getSingleSessionInfo();
        String conversationId2 = null;
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        String strLIZJ = c20553215Nv.LIZJ(conversationId);
        InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = c20553215Nv.LJIJJLI();
        SingleSessionInfo singleSessionInfo2 = ((IMFriendWidgetGuideDialog) aContinuationS673S0100000_25.l0).getSingleSessionInfo();
        if (singleSessionInfo2 != null) {
            conversationId2 = singleSessionInfo2.getConversationId();
        }
        String strLJII = interfaceC1726040uuNLJIJJLI.LJII(conversationId2);
        Map<String, String> map = ChatMilestoneUIManager.LIZ;
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (strLJII != null) {
            str = strLJII;
        }
        ChatMilestoneUIManager.LIZ(strLIZJ, str, false, new ALambdaS150S1100000_25(strLJII, (IMFriendWidgetGuideDialog) aContinuationS673S0100000_25.l0, 5));
        return Unit.INSTANCE;
    }
}
