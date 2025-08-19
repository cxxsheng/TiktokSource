package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0c8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004420c8T extends ViewModel {
    public Pair<NearbyBubbleStruct, ? extends Map<String, String>> c;
    public Pair<NearbyBubbleStruct, ? extends Map<String, String>> d;
    public NearbyBubbleStruct e;
    public GuideSceneInfo f;
    public NearbyGeneralBubbleStruct g;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Aweme> h = new MutableLiveData<>();
}
