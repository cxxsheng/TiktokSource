package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponLynxEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GrouponSearchRefreshInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GuessLikeInsertData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.ScrollControlInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfScreenDialogOpenParams;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.UpdateTabData;
import com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0bRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977960bRn extends ViewModel {
    public static final /* synthetic */ int n = 0;
    public final MutableLiveData<ScrollControlInfo> a = new MutableLiveData<>();
    public final MutableLiveData<UpdateTabData> b = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, CardFrameAttr>> c = new MutableLiveData<>();
    public final MutableLiveData<CommonResourceDataStruct> d = new MutableLiveData<>();
    public final MutableLiveData<C978520bSh> e = new MutableLiveData<>();
    public final MutableLiveData<HalfScreenDialogOpenParams> f = new MutableLiveData<>();
    public final MutableLiveData<GrouponLynxEvent> g = new MutableLiveData<>();
    public final MutableLiveData<GrouponSearchRefreshInfo> h = new MutableLiveData<>();
    public final MutableLiveData<ElementGuideBubbleStruct> i = new MutableLiveData<>();
    public final MutableLiveData<NearbyLiveWindowStruct> j = new MutableLiveData<>();
    public final MutableLiveData<C978310bSM> k = new MutableLiveData<>();
    public final MutableLiveData<Map<String, Object>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<GuessLikeInsertData> f2758m = new MutableLiveData<>();
}
