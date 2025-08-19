package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.experiment.CompilationTabLoadSettingKt;
import com.ss.android.ugc.aweme.mix.flow.CompilationTabFlow;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0Liw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554990Liw extends ViewModel {
    public Aweme c;
    public C10P5 d;
    public final HashMap<String, CompilationFlow> a = new HashMap<>();
    public final CompilationTabFlow b = new CompilationTabFlow(((Number) CompilationTabLoadSettingKt.LIZ.getValue()).intValue(), 2);
    public final Set<String> e = new LinkedHashSet();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>(Boolean.FALSE);
    public int g = 5;

    public final String getEventType() {
        C10P5 c10p5 = this.d;
        if (c10p5 != null && c10p5.LIZ) {
            return "personal_homepage";
        }
        return "others_homepage";
    }
}
