package com.bytedance.android.live.broadcast.live.newstream.proxy;

import X.C630130Ogq;
import X.C631560Oj9;
import X.C637880OtL;
import X.InterfaceC1445140nbJ;
import X.InterfaceC639450Ovs;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class EffectForPreview implements InterfaceC1445140nbJ {
    public final InterfaceC639450Ovs LIZ;
    public final C637880OtL LIZIZ;
    public final Lazy LIZJ;

    public final Observable<Integer> LIZ() {
        return this.LIZIZ.LJFF();
    }

    @Override // X.InterfaceC1445140nbJ
    public final C631560Oj9 s1() {
        return (C631560Oj9) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJJJJLL() {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.LJI();
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.setEffect("");
        }
        return -1;
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJJJJZI() {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.composerSetMode(1, 0);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerSetMode(1, 0);
        }
        return -1;
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJIIJ(String[] strArr) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.composerRemoveNodes(strArr, strArr.length);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerRemoveNodes(strArr, strArr.length);
        }
        return -1;
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJJIJIL(String[] strArr) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.composerSetNodes(strArr, strArr.length);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerSetNodes(strArr, strArr.length);
        }
        return -1;
    }

    public EffectForPreview(InterfaceC639450Ovs interfaceC639450Ovs, C637880OtL effectCoreManager) {
        Intrinsics.checkNotNullParameter(effectCoreManager, "effectCoreManager");
        this.LIZ = interfaceC639450Ovs;
        this.LIZIZ = effectCoreManager;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 16));
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.composerAppendNodesWithTags(strArr, strArr.length, strArr2);
        }
        return -1;
    }

    @Override // X.InterfaceC1445140nbJ
    public final int LJJLIIIJJI(String str, String str2) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.setCustomEffect(str, str2);
                return 0;
            }
            return -1;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null && (videoFilterMgr = liveCore.getVideoFilterMgr()) != null) {
            return videoFilterMgr.setCustomEffect(str, str2);
        }
        return -1;
    }

    @Override // X.InterfaceC1445140nbJ
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        LiveCore liveCore;
        IFilterManager videoFilterMgr;
        C630130Ogq effect;
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.LJIJJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
            if (interfaceC639450Ovs2 != null && (effect = interfaceC639450Ovs2.getEffect()) != null) {
                effect.sendEffectMsg(i, i2, i3, str);
                return;
            }
            return;
        }
        InterfaceC639450Ovs interfaceC639450Ovs3 = this.LIZ;
        if (interfaceC639450Ovs3 == null || (liveCore = interfaceC639450Ovs3.getLiveCore()) == null || (videoFilterMgr = liveCore.getVideoFilterMgr()) == null) {
            return;
        }
        videoFilterMgr.sendEffectMsg(i, i2, i3, str);
    }
}
