package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.shopping.api.mall.MallLoadMoreStatus;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowCardRefreshModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard;
import java.util.List;

/* renamed from: X.0N6L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6L extends ViewModel {
    public boolean b;
    public final String a = "xtab_homepage";
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<ECHybridListVO> d = new MutableLiveData<>();
    public final MutableLiveData<ECHybridListVO> e = new MutableLiveData<>();
    public final MutableLiveData<SkylightCard> f = new MutableLiveData<>();
    public final MutableLiveData<MallLoadMoreStatus> g = new MutableLiveData<>();
    public final MutableLiveData<InterfaceC592800N6t> h = new MutableLiveData<>();
    public final MutableLiveData<Long> i = new MutableLiveData<>();
    public final MutableLiveData<Long> j = new MutableLiveData<>();
    public final MutableLiveData<List<FollowCardRefreshModel>> k = new MutableLiveData<>();
    public final MutableLiveData<ECHybridListVO> l = new MutableLiveData<>();
}
