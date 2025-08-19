package Y;

import X.C1847130y3g;
import X.C1853830yEU;
import X.C1853840yEV;
import X.C1853850yEW;
import X.InterfaceC1847200y3n;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.ecom.ui.title.EcomTitleBarRightLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveListViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.topbar.IncentiveTopbarLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AActionS596S0100000_36 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public static final void run$0(AActionS596S0100000_36 aActionS596S0100000_36) {
        ((EcomTitleBarRightLogic) aActionS596S0100000_36.l0).getEcomSessionListApi().clearAllUnRead();
    }

    public static final void run$1(AActionS596S0100000_36 aActionS596S0100000_36) {
        ((View) aActionS596S0100000_36.l0).setClickable(true);
    }

    public static final void run$2(AActionS596S0100000_36 aActionS596S0100000_36) {
        ((IncentiveListViewHolder) aActionS596S0100000_36.l0).h.setClickable(true);
    }

    public static final void run$3(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveTopbarLogic) aActionS596S0100000_36.l0).disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$4(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveChatGroupInviteViewHolder) aActionS596S0100000_36.l0).U4;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$5(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveChatGroupReceiveViewHolder) aActionS596S0100000_36.l0).a5;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$6(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveChatGroupInviteCellUI) aActionS596S0100000_36.l0).disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$7(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveChatGroupReceiveCellUI) aActionS596S0100000_36.l0).disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$8(AActionS596S0100000_36 aActionS596S0100000_36) {
        Disposable disposable = ((IncentiveChatPrivateInviteViewHolder) aActionS596S0100000_36.l0).Y4;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$9(AActionS596S0100000_36 aActionS596S0100000_36) {
        Throwable th;
        Object objPrevious;
        C1847130y3g c1847130y3g = (C1847130y3g) aActionS596S0100000_36.l0;
        InterfaceC1847200y3n interfaceC1847200y3n = c1847130y3g.LJI;
        if (interfaceC1847200y3n != null) {
            interfaceC1847200y3n.LIZ(c1847130y3g.LIZJ, c1847130y3g.LJ);
        }
        String processId = ((C1847130y3g) aActionS596S0100000_36.l0).LIZIZ;
        Intrinsics.checkNotNullParameter(processId, "processId");
        C1853840yEV c1853840yEVRemove = C1853850yEW.LIZ.remove(processId);
        if (c1853840yEVRemove != null && c1853840yEVRemove.LIZJ) {
            ArrayList arrayList = (ArrayList) c1853840yEVRemove.LIZLLL;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                th = null;
                if (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((C1853830yEU) objPrevious).LIZLLL != null) {
                        break;
                    }
                } else {
                    objPrevious = null;
                    break;
                }
            }
            C1853830yEU c1853830yEU = (C1853830yEU) objPrevious;
            if (c1853830yEU != null) {
                th = c1853830yEU.LIZLLL;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share-dump processId: ");
            sb.append(c1853840yEVRemove.LIZ);
            sb.append(" last pipe: ");
            sb.append(c1853840yEVRemove.LIZIZ);
            sb.append(" error: ");
            sb.append(th);
            IMLog.i(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("share-trace-dump processId: ");
            sb2.append(c1853840yEVRemove.LIZ);
            sb2.append(" begin >>>>>>>> ");
            IMLog.i(StringBuilderCache.release(sb2));
            Iterator it = ((ArrayList) c1853840yEVRemove.LIZLLL).iterator();
            while (it.hasNext()) {
                C1853830yEU c1853830yEU2 = (C1853830yEU) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("trace ");
                sb3.append(c1853830yEU2.LIZ);
                sb3.append(" cast ");
                sb3.append(c1853830yEU2.LIZJ);
                sb3.append(" error ");
                sb3.append(c1853830yEU2.LIZIZ);
                IMLog.i(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("<<<<<<<<  share-trace-dump processId: ");
            sb4.append(c1853840yEVRemove.LIZ);
            sb4.append(" end");
            IMLog.i(StringBuilderCache.release(sb4));
        }
    }

    public AActionS596S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
