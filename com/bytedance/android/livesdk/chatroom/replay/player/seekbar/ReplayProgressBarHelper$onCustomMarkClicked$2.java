package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.InterfaceC1716706h8;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ReplayProgressBarHelper$onCustomMarkClicked$2 extends FunctionReferenceImpl implements Function3<InterfaceC1716706h8, EpisodeHighLight, Boolean, Unit> {
    public static final ReplayProgressBarHelper$onCustomMarkClicked$2 INSTANCE = new ReplayProgressBarHelper$onCustomMarkClicked$2();

    public ReplayProgressBarHelper$onCustomMarkClicked$2() {
        super(3, InterfaceC1716706h8.class, "onClickHighLightMark", "onClickHighLightMark(Lcom/bytedance/android/livesdkapi/depend/model/live/episode/EpisodeHighLight;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716706h8 interfaceC1716706h8, EpisodeHighLight episodeHighLight, Boolean bool) {
        invoke(interfaceC1716706h8, episodeHighLight, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC1716706h8 p0, EpisodeHighLight p1, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.LLJJIJI(p1);
    }
}
