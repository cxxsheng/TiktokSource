package X;

import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC873230Y7i extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC873490Y8i {
    public final RecyclerView a;
    public C0Y11 b;
    public List<? extends Aweme> c;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0.c
    public boolean LJJZZI() {
        return true;
    }

    @Override // X.C0Y11
    public void jb() {
    }

    @Override // X.InterfaceC873490Y8i
    public void LJIIIIZZ() {
        int childCount;
        if (this.a.getLayoutManager() == null || (childCount = this.a.getChildCount()) <= 0) {
            return;
        }
        int i = 0;
        do {
            RecyclerView recyclerView = this.a;
            Object childViewHolder = recyclerView.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i));
            if (childViewHolder instanceof InterfaceC872110Y3a) {
                ((InterfaceC872110Y3a) childViewHolder).LJIIIIZZ();
            }
            i++;
        } while (i < childCount);
    }

    @Override // X.InterfaceC873490Y8i
    public void LJJLI() {
        int childCount;
        if (this.a.getLayoutManager() == null || (childCount = this.a.getChildCount()) <= 0) {
            return;
        }
        int i = 0;
        do {
            RecyclerView recyclerView = this.a;
            Object childViewHolder = recyclerView.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i));
            if (childViewHolder instanceof InterfaceC872110Y3a) {
                ((InterfaceC872110Y3a) childViewHolder).LJJLI();
            }
            i++;
        } while (i < childCount);
    }

    @Override // X.InterfaceC873490Y8i
    public void pauseAll() {
        int childCount;
        if (this.a.getLayoutManager() == null || (childCount = this.a.getChildCount()) <= 0) {
            return;
        }
        int i = 0;
        do {
            RecyclerView recyclerView = this.a;
            Object childViewHolder = recyclerView.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i));
            if (childViewHolder instanceof InterfaceC872110Y3a) {
                ((InterfaceC872110Y3a) childViewHolder).LJIIIZ();
            }
            i++;
        } while (i < childCount);
    }

    public AbstractC873230Y7i(RecyclerView mRecyclerView) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.a = mRecyclerView;
        this.c = new ArrayList();
    }

    public Aweme LLLLIL(int i) {
        if (i >= 0 && i < this.c.size()) {
            return this.c.get(i);
        }
        return null;
    }

    public void IU(Aweme aweme) {
        Pair<Integer, Integer> pairLIZIZ;
        Integer num;
        String aid;
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZIZ = null;
        if (this.a.getLayoutManager() != null && (num = (pairLIZIZ = C0MF9.LIZIZ(this.a)).first) != null && pairLIZIZ.second != null) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Integer num2 = pairLIZIZ.second;
            Intrinsics.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            if (iIntValue > iIntValue2) {
                return;
            }
            while (true) {
                Aweme awemeLLLLIL = LLLLIL(iIntValue);
                if (awemeLLLLIL != null && awemeLLLLIL.getAid() != null) {
                    String aid2 = awemeLLLLIL.getAid();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (!Intrinsics.areEqual(aid2, aid)) {
                        Object objFindViewHolderForAdapterPosition = this.a.findViewHolderForAdapterPosition(iIntValue);
                        if (objFindViewHolderForAdapterPosition instanceof InterfaceC872110Y3a) {
                            ((InterfaceC872110Y3a) objFindViewHolderForAdapterPosition).LJIIIZ();
                        }
                    }
                }
                if (iIntValue != iIntValue2) {
                    iIntValue++;
                } else {
                    return;
                }
            }
        }
    }
}
