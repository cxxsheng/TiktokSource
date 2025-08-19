package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.TeenDetailFeedMineWorkDeleteComponent$initViewModel$1;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.TeenDetailFeedMineWorkDeleteComponent$initViewModel$2;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete.TeenDetailFeedMineWorkDeleteFragmentVM;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0LSD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSD extends TeenBaseFragmentComponent {
    public final Lazy b = LLII(TeenDetailFeedMineWorkDeleteFragmentVM.class);
    public final Lazy c = LLII(C1304650jwi.class);

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        LifecycleOwner viewLifecycleOwner;
        TeenDetailFeedMineWorkDeleteFragmentVM teenDetailFeedMineWorkDeleteFragmentVM = (TeenDetailFeedMineWorkDeleteFragmentVM) this.b.getValue();
        if (teenDetailFeedMineWorkDeleteFragmentVM != null) {
            LLIILZL(teenDetailFeedMineWorkDeleteFragmentVM.a, new TeenDetailFeedMineWorkDeleteComponent$initViewModel$2(this));
        }
        C1304650jwi c1304650jwi = (C1304650jwi) this.c.getValue();
        if (c1304650jwi != null) {
            MutableLiveData<List<Aweme>> mutableLiveData = c1304650jwi.a;
            TeenDetailFeedMineWorkDeleteComponent$initViewModel$1 teenDetailFeedMineWorkDeleteComponent$initViewModel$1 = new TeenDetailFeedMineWorkDeleteComponent$initViewModel$1(this);
            TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
            if (teenAmeBaseFragmentLLIIII != null && (viewLifecycleOwner = teenAmeBaseFragmentLLIIII.getViewLifecycleOwner()) != null && mutableLiveData != null) {
                mutableLiveData.observe(viewLifecycleOwner, new C022B(teenDetailFeedMineWorkDeleteComponent$initViewModel$1));
            }
        }
    }
}
