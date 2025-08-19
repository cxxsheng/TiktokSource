package com.bytedance.android.livesdk.chatroom.replay.player;

import X.AnonymousClass0710;
import X.AnonymousClass0769;
import X.C071T;
import X.C073D;
import X.C07VH;
import Y.AOSubscribeS358S0200000_3;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS21S0200100_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayInnerPreloadService implements C071T, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(141));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C071T
    public final C073D LIZIZ() {
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) this.a.getValue();
        if (anonymousClass0710 != null) {
            anonymousClass0710.LIZIZ();
            return AnonymousClass0769.LIZ;
        }
        return null;
    }

    @Override // X.C071T
    public final void LIZ(long j, Bundle bundle) {
        if (ReplayABSettingKeys.LIVE_REPLAY_ENTER_OPTIMIZE.getValue().getEnterPreload()) {
            ALambdaS21S0200100_3 aLambdaS21S0200100_3 = new ALambdaS21S0200100_3(this, j, bundle, 1);
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
            final WeakReference weakReference = new WeakReference(this);
            Observable.create(new AOSubscribeS358S0200000_3(aLambdaS21S0200100_3, new Object(weakReference) { // from class: X.071q
                {
                    Intrinsics.checkNotNullParameter(weakReference, "weakRef");
                }
            }, 3)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
        }
    }
}
