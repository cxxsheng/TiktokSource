package com.bytedance.android.live.broadcast.bgbroadcast.game.volume;

import X.C1451610nlk;
import X.C1457430nv8;
import X.C779102uI;
import X.C779202uJ;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.event.LiveAnchorShowMicNoVoiceMsgEvent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VolumeController {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final C1451610nlk LIZJ;
    public RoomCenterDialog LIZLLL;
    public C1457430nv8 LJ;
    public boolean LJFF;
    public Disposable LJI;
    public Disposable LJII;
    public Disposable LJIIIIZZ;

    public final void LIZ() {
        this.LJIIIIZZ = RxBus.LIZJ().LIZIZ(LiveAnchorShowMicNoVoiceMsgEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 89), 55));
    }

    public VolumeController(FragmentActivity context, Fragment fragment, C1451610nlk dialogDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dialogDispatcher, "dialogDispatcher");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = dialogDispatcher;
        this.LJI = RxBus.LIZJ().LIZIZ(C779102uI.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 88), 55));
        this.LJII = RxBus.LIZJ().LIZIZ(C779202uJ.class).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C779202uJ, Unit>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeController.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C779202uJ c779202uJ) {
                VolumeController volumeController = VolumeController.this;
                if (volumeController.LIZJ.b.contains(7)) {
                    volumeController.LIZJ.al1(7);
                    volumeController.LJFF = false;
                }
                return Unit.INSTANCE;
            }
        }, 55));
    }
}
