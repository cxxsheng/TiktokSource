package com.bytedance.android.livesdk.chatroom.ui.background;

import X.C0ZN2;
import X.C903000ZNv;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.content.Context;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BackgroundFrameBlur {
    public final Context LIZ;
    public final HSImageView LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public ILivePlayerClient LJ;
    public Disposable LJFF;

    public static C903000ZNv LIZ() {
        C903000ZNv value = C0ZN2.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public final void LIZJ() {
        if (!LIZ().LIZ) {
            return;
        }
        this.LIZLLL = true;
        LJ();
    }

    public final void LIZLLL() {
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
            this.LIZJ = true;
        }
        this.LIZLLL = false;
        this.LJFF = null;
    }

    public final void LJ() {
        long j;
        long j2;
        if (this.LIZJ && this.LIZLLL) {
            this.LIZJ = false;
            this.LIZLLL = false;
            if (LIZ().LJIIJJI > 0) {
                j = LIZ().LJIIJJI;
            } else {
                j = 0;
            }
            if (LIZ().LJII > 0) {
                j2 = LIZ().LJII;
            } else {
                j2 = 30000;
            }
            this.LJFF = Observable.interval(j, j2, TimeUnit.MILLISECONDS).flatMap(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 182), 3)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 183), 3)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS921S0100000_37(this, 51), 66), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(81), 66));
        }
    }

    public final void LIZIZ(LiveMode liveMode) {
        ILivePlayerClient iLivePlayerClient;
        IRenderView renderView;
        int height;
        Pair<Integer, Integer> videoSize;
        if (!LIZ().LIZ) {
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.LJ;
        if ((iLivePlayerClient2 != null && (videoSize = iLivePlayerClient2.getVideoSize()) != null && videoSize.getFirst().intValue() > 0 && videoSize.getSecond().intValue() > 0 && videoSize.getFirst().intValue() > videoSize.getSecond().intValue()) || ((iLivePlayerClient = this.LJ) != null && (renderView = iLivePlayerClient.getRenderView()) != null && (height = renderView.getHeight()) > 0 && height <= ScreenUtils.getScreenHeight() * 0.7f)) {
            if (liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.MEDIA) {
                this.LIZJ = true;
                LJ();
            }
        }
    }

    public BackgroundFrameBlur(Context context, HSImageView hSImageView) {
        this.LIZ = context;
        this.LIZIZ = hSImageView;
    }
}
