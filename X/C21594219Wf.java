package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.dux.common.live_data.NextLiveData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.19Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21594219Wf extends ViewModel {
    public static final List<String> g = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_detail", "graphic_minidetail"});
    public String a;
    public String b;
    public String c;
    public String d;
    public C1170140gRl e;
    public final ArrayList<Function1<String, Map<String, String>>> f;

    public C21594219Wf() {
        new C21594319Wg(null, null, null, 8191);
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        new NextLiveData();
        this.f = new ArrayList<>();
    }
}
