package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.CompilationFlowParam;
import com.ss.android.ugc.aweme.mix.api.Source;
import java.util.HashMap;
import java.util.Set;
import kotlin.Pair;

/* renamed from: X.0uD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699210uD6 extends ViewModel {
    public final MutableLiveData<HashMap<String, Set<Integer>>> a = new MutableLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final MutableLiveData<Pair<Source, Aweme>> c = new MutableLiveData<>();
    public final C1406440mat d = new MutableLiveData<Pair<? extends Source, ? extends Aweme>>() { // from class: X.0mat
        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        public final void setValue(Object obj) {
            Aweme second;
            Pair<Source, Aweme> pair = (Pair) obj;
            if (pair == null || (second = pair.getSecond()) == null || !second.isAd()) {
                this.a.c.setValue(pair);
            }
            super.setValue(pair);
        }
    };
    public CompilationFlowParam e;
    public C1699650uDo f;

    public final MixStruct Zk1() {
        return Yk1(null).LIZJ.LIZ();
    }

    public final C1699650uDo Yk1(CompilationFlowParam compilationFlowParam) {
        String mixId;
        C1699650uDo c1699650uDo = this.f;
        if (c1699650uDo == null) {
            this.e = compilationFlowParam;
            if (compilationFlowParam == null || (mixId = compilationFlowParam.getMixId()) == null) {
                mixId = "";
            }
            CompilationFlowParam compilationFlowParam2 = this.e;
            if (compilationFlowParam2 != null) {
                compilationFlowParam2.getPreMixId();
            }
            c1699650uDo = new C1699650uDo(mixId, this.d);
            this.f = c1699650uDo;
        }
        return c1699650uDo;
    }
}
