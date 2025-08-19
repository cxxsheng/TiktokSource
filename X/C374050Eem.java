package X;

import X.InterfaceC374030Eek;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.state.CoroutinesStateStore$setupTriggerFlushQueues$1;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* renamed from: X.0Eem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374050Eem<S extends InterfaceC374030Eek> {
    public final CoroutineScope LIZ;
    public final CoroutineContext LIZIZ;
    public final Channel<Function1<S, S>> LIZJ;
    public final Channel<Function1<S, Unit>> LIZLLL;
    public final MutableLiveData<S> LJ;
    public volatile S LJFF;
    public final MutableLiveData LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C374050Eem(InterfaceC374030Eek initialState, CoroutineScope scope) {
        EmptyCoroutineContext contextOverride = EmptyCoroutineContext.INSTANCE;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(contextOverride, "contextOverride");
        this.LIZ = scope;
        this.LIZIZ = contextOverride;
        this.LIZJ = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        this.LIZLLL = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);
        MutableLiveData<S> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(initialState);
        this.LJ = mutableLiveData;
        this.LJFF = initialState;
        this.LJI = mutableLiveData;
        BuildersKt__Builders_commonKt.launch$default(scope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(contextOverride), null, new CoroutinesStateStore$setupTriggerFlushQueues$1(this, null), 2, null);
    }
}
