package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319580kKn extends ViewModel {
    public List<? extends HotSearchItem> c;
    public HotSearchEntity d;
    public HotSearchListResponse e;
    public int f;
    public int g;
    public boolean h;
    public final MutableLiveData<HotSearchListResponse> a = new MutableLiveData<>();
    public final QLiveData<HotSearchListResponse> b = new QLiveData<>();
    public boolean i = true;
    public final HotSpotRepo j = new HotSpotRepo();

    public static HotSearchListResponse Yk1(List list) {
        HotSearchListResponse hotSearchListResponse = new HotSearchListResponse();
        HotSearchEntity hotSearchEntity = new HotSearchEntity();
        hotSearchEntity.setList(list);
        hotSearchListResponse.setData(hotSearchEntity);
        return hotSearchListResponse;
    }

    public final void Zk1(HotSearchListResponse hotSearchListResponse, Function1<? super HotSearchListResponse, Unit> function1, HotSearchListResponse hotSearchListResponse2) {
        HotSearchEntity data;
        if (hotSearchListResponse2 != null) {
            this.b.setValue(hotSearchListResponse2);
        } else if (hotSearchListResponse != null) {
            C0QWN.LIZIZ(this.a, hotSearchListResponse);
        }
        function1.invoke(hotSearchListResponse);
        this.e = hotSearchListResponse;
        List<HotSearchItem> list = null;
        if (hotSearchListResponse != null) {
            data = hotSearchListResponse.getData();
        } else {
            data = null;
        }
        this.d = data;
        if (data != null) {
            list = data.getList();
        }
        this.c = list;
    }
}
