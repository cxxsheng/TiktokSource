package Y;

import X.InterfaceC20453814tx;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.IMLivePlayManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ASListenerS29S0100000_41 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) throws NumberFormatException {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS29S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS29S0100000_41 aSListenerS29S0100000_41, RecyclerView recyclerView, int i) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            return;
        }
        ((ChatRoomLiveStateManager) aSListenerS29S0100000_41.l0).LJIILJJIL(false);
    }

    public static final void onScrollStateChanged$0(ASListenerS29S0100000_41 aSListenerS29S0100000_41, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((ArrayList) ((IMLivePlayManager) aSListenerS29S0100000_41.l0).g).size() > 0 && i == 0) {
            IMLivePlayManager iMLivePlayManager = (IMLivePlayManager) aSListenerS29S0100000_41.l0;
            InterfaceC20453814tx interfaceC20453814txLIZIZ = iMLivePlayManager.LIZIZ();
            if (interfaceC20453814txLIZIZ != null) {
                iMLivePlayManager.LIZJ(interfaceC20453814txLIZIZ);
            }
            IMLog iMLog = IMLog.LIZ;
        }
    }

    public static final void onScrolled$0(ASListenerS29S0100000_41 aSListenerS29S0100000_41, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((ArrayList) ((IMLivePlayManager) aSListenerS29S0100000_41.l0).g).size() <= 0) {
            return;
        }
        IMLivePlayManager iMLivePlayManager = (IMLivePlayManager) aSListenerS29S0100000_41.l0;
        if (iMLivePlayManager.c) {
            ArrayList arrayList = (ArrayList) iMLivePlayManager.LIZ();
            if (arrayList.size() == 0) {
                iMLivePlayManager.LIZLLL();
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Number) pair.getSecond()).floatValue() < 0.7f && Intrinsics.areEqual(pair.getFirst(), iMLivePlayManager.f)) {
                    iMLivePlayManager.LIZLLL();
                }
            }
        }
    }
}
