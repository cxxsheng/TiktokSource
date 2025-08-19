package X;

import Y.ACallableS127S0200000_34;
import Y.AContinuationS314S0200000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.mine.MineEmojiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742520vKx extends ListViewModel<C1742240vKV> {
    public LifecycleOwner e;
    public final MutableLiveData<MineEmojiState> f = new MutableLiveData<>(MineEmojiState.NORMAL);

    public C1742520vKx() {
        if (Yk1().getValue() == null) {
            Yk1().setValue(new ArrayList());
        }
    }

    public final void dl1(Observer<MineEmojiState> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        MutableLiveData<MineEmojiState> mutableLiveData = this.f;
        LifecycleOwner lifecycleOwner = this.e;
        if (lifecycleOwner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            lifecycleOwner = null;
        }
        mutableLiveData.observe(lifecycleOwner, observer);
    }

    public final void el1(List<C1742240vKV> list) {
        if (list != null && !list.isEmpty()) {
            Task.call(new ACallableS127S0200000_34(this, list, 4), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS314S0200000_34(list, this, 5), Task.UI_THREAD_EXECUTOR);
        }
    }
}
