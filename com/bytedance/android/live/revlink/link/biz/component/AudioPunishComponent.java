package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20900316jm;
import X.C20970316v4;
import X.C20970416v5;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20894716is;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20951616s3;
import X.InterfaceC20970616v7;
import X.InterfaceC20971716vI;
import Y.AObjectS345S0200000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AudioPunishComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final PkBaseDataContext c;
    public final InterfaceC20951616s3 d;
    public final String e;
    public final CompositeDisposable f;
    public C20970316v4 g;
    public final IRoom h;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC20970616v7 interfaceC20970616v7L2;
        MutableLiveData audioPunishInfo;
        InterfaceC20901616jz interfaceC20901616jz = this.a;
        C20970316v4 c20970316v4 = new C20970316v4(interfaceC20901616jz, interfaceC20901616jz.LLLLLL(), this.h, this.c, this.d, this.a.y());
        this.g = c20970316v4;
        InterfaceC20901816k1 interfaceC20901816k1 = c20970316v4.a;
        if (interfaceC20901816k1 != null && (interfaceC20970616v7L2 = interfaceC20901816k1.l2()) != null && (audioPunishInfo = interfaceC20970616v7L2.getAudioPunishInfo()) != null) {
            audioPunishInfo.observeForever(c20970316v4.j);
        }
        DisposableKt.bind(C17AR.LJI(this.a.LJJIII(), new AudioPunishComponent$attach$1(this)), this.f);
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(this);
        AudioPunishComponent$attach$2 audioPunishComponent$attach$2 = new AudioPunishComponent$attach$2(this);
        anchorLinkUserCenterV2LJJIIZ.getClass();
        anchorLinkUserCenterV2LJJIIZ.LJIIL.add(audioPunishComponent$attach$2);
        DisposableKt.bind(Disposables.INSTANCE.fromAction(new AObjectS345S0200000_43(anchorLinkUserCenterV2LJJIIZ, audioPunishComponent$attach$2, 39)), this.f);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20970616v7 interfaceC20970616v7L2;
        InterfaceC20970616v7 interfaceC20970616v7L22;
        MutableLiveData audioPunishInfo;
        MutableLiveData<Long> mutableLiveDataBJ;
        this.f.clear();
        C20970316v4 c20970316v4 = this.g;
        if (c20970316v4 != null) {
            InterfaceC20912116lg interfaceC20912116lg = c20970316v4.d;
            if (interfaceC20912116lg != null && (mutableLiveDataBJ = interfaceC20912116lg.BJ()) != null) {
                mutableLiveDataBJ.setValue(0L);
            }
            InterfaceC20901816k1 interfaceC20901816k1 = c20970316v4.a;
            if (interfaceC20901816k1 != null && (interfaceC20970616v7L22 = interfaceC20901816k1.l2()) != null && (audioPunishInfo = interfaceC20970616v7L22.getAudioPunishInfo()) != null) {
                audioPunishInfo.removeObserver(c20970316v4.j);
            }
            InterfaceC20901816k1 interfaceC20901816k12 = c20970316v4.a;
            if (interfaceC20901816k12 != null && (interfaceC20970616v7L2 = interfaceC20901816k12.l2()) != null) {
                interfaceC20970616v7L2.reset();
            }
            C20970416v5 c20970416v5 = c20970316v4.i;
            if (c20970416v5 != null) {
                c20970416v5.LIZ();
            }
            c20970316v4.g.dispose();
        }
    }

    public final void onSwitchSceneEvent() {
        long remainSeconds;
        String strY30;
        InterfaceC20912116lg interfaceC20912116lg;
        List<String> listQ30;
        InterfaceC20971716vI interfaceC20971716vILJJLIIIJ;
        InterfaceC20894716is interfaceC20894716isLLLLLJLJLL;
        MutableLiveData<IAudioPunishInfo> mutableLiveDataOa1;
        IAudioPunishInfo value;
        C20970316v4 c20970316v4 = this.g;
        if (c20970316v4 != null) {
            InterfaceC20912116lg interfaceC20912116lg2 = c20970316v4.d;
            String userId = null;
            if (interfaceC20912116lg2 != null && (mutableLiveDataOa1 = interfaceC20912116lg2.Oa1()) != null && (value = mutableLiveDataOa1.getValue()) != null) {
                userId = value.getUserId();
                remainSeconds = value.getRemainSeconds();
            } else {
                remainSeconds = 0;
            }
            InterfaceC20901816k1 interfaceC20901816k1 = c20970316v4.a;
            if (interfaceC20901816k1 == null || (interfaceC20894716isLLLLLJLJLL = interfaceC20901816k1.LLLLLJLJLL()) == null || (strY30 = interfaceC20894716isLLLLLJLJLL.y30()) == null) {
                strY30 = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePunishBySwitchScene punishUserId = ");
            sb.append(userId);
            sb.append(", remainSeconds = ");
            sb.append(remainSeconds);
            sb.append(",guestLinkmicId = ");
            sb.append(strY30);
            C21223317um.LIZLLL("audio_punish", StringBuilderCache.release(sb));
            if (c20970316v4.b && (interfaceC20912116lg = c20970316v4.d) != null && (listQ30 = interfaceC20912116lg.q30()) != null && listQ30.contains(strY30) && (interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(c20970316v4)) != null) {
                interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", "2");
            }
        }
    }

    public AudioPunishComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, PkBaseDataContext baseDataContext, InterfaceC20951616s3 interfaceC20951616s3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(baseDataContext, "baseDataContext");
        this.a = context;
        this.b = roomService;
        this.c = baseDataContext;
        this.d = interfaceC20951616s3;
        this.e = "AudioPunishComponent";
        this.f = new CompositeDisposable();
        IRoomBase iRoomBaseSF0 = roomService.getRoomContext().sF0();
        Intrinsics.checkNotNull(iRoomBaseSF0, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        this.h = (IRoom) iRoomBaseSF0;
    }
}
