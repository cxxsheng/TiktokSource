package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Llj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556720Llj extends ViewModel implements InterfaceC556730Llk {
    public static final /* synthetic */ int b = 0;
    public final NextLiveData<List<C1853330yDg>> a = new NextLiveData<>();

    public C556720Llj() {
        IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).setDataChangedListener(this);
        IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).refreshFriendTabTopData();
    }

    @Override // X.InterfaceC556730Llk
    public final void eP0(List<C1853330yDg> finalList) {
        Intrinsics.checkNotNullParameter(finalList, "finalList");
        this.a.postValue(finalList);
    }
}
