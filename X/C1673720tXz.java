package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.0tXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673720tXz extends QViewModel {
    public final C1673830tYA<Boolean> a = new C1673830tYA<>("shouldCompatNativeBtn");
    public final C1673830tYA<String> b = new C1673830tYA<>("playableLokiScene");
    public final QArchLiveData<Pair<String, JSONObject>> c = new QArchLiveData<>();
    public final QArchLiveData<Map<String, Rect>> d = new QArchLiveData<>();
    public final C1673830tYA<Boolean> e = new C1673830tYA<>("keepCleanMode");
    public final C1673830tYA<Function2<Boolean, String, Unit>> f = new C1673830tYA<>("lokiSetVisible");
}
