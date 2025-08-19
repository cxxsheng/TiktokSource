package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20560215Qn extends AbstractC362390E2o {
    public final QLiveData<List<PromotionProductSkuStruct>> b;
    public final QLiveData<Map<String, String>> c;
    public final QLiveData<Map<String, String>> d;
    public final QLiveData<String> e;
    public final QLiveData<Boolean> f;
    public Function1<? super String, Unit> g;
    public C20562315Ri h;
    public CommentParams i;
    public Function1<? super Map<String, String>, Unit> j;
    public Function0<Unit> k;

    public C20560215Qn() {
        super(0);
        this.b = new QLiveData<>();
        this.c = new QLiveData<>();
        this.d = new QLiveData<>();
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
    }
}
