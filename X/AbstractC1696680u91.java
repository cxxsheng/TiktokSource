package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1696680u91<K extends FlowAwemeSet> extends AbstractC554310Lhq<K> {
    public final MutableLiveData<String> u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1696680u91(C554320Lhr config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.u = new MutableLiveData<>();
    }
}
