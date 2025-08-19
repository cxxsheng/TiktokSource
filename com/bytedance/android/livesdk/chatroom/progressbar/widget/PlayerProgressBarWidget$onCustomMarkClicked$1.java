package com.bytedance.android.livesdk.chatroom.progressbar.widget;

import X.InterfaceC1716506h6;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class PlayerProgressBarWidget$onCustomMarkClicked$1 extends FunctionReferenceImpl implements Function3<InterfaceC1716506h6, EpisodeHighLight, Boolean, Unit> {
    public static final PlayerProgressBarWidget$onCustomMarkClicked$1 INSTANCE = new PlayerProgressBarWidget$onCustomMarkClicked$1();

    public PlayerProgressBarWidget$onCustomMarkClicked$1() {
        super(3, InterfaceC1716506h6.class, "onClickHighLightMark", "onClickHighLightMark(Lcom/bytedance/android/livesdkapi/depend/model/live/episode/EpisodeHighLight;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1716506h6 interfaceC1716506h6, EpisodeHighLight episodeHighLight, Boolean bool) {
        invoke(interfaceC1716506h6, episodeHighLight, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC1716506h6 p0, EpisodeHighLight p1, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.LLJJIJI(p1);
    }
}
