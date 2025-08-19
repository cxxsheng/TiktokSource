package com.bytedance.android.livesdk.ktvimpl.base.lyricmodule;

import X.AbstractC653060Pcj;
import X.AbstractC654000PeF;
import X.C0PY3;
import X.C652880PcR;
import X.C653050Pci;
import X.C653080Pcl;
import X.C653750Pdq;
import X.C656680PiZ;
import X.C656710Pic;
import X.C656730Pie;
import X.C656890Piu;
import X.InterfaceC656740Pif;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.graphics.RectF;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.LyricLinearLayoutManager;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS591S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ScrollLyricService extends AbsLyricService {
    public final C656890Piu LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final ArrayList<Function1<C653750Pdq, Unit>> LJIIJ;
    public final C653750Pdq LJIIJJI;
    public int LJIIL;
    public Function2<? super Integer, ? super Integer, Unit> LJIILIIL;
    public final int LJIILJJIL;
    public C656680PiZ LJIILL;

    @Override // X.InterfaceC653610Pdc
    public final AbstractC654000PeF LJIILIIL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC653610Pdc
    public final C656890Piu getRenderView() {
        return this.LJII;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJIILLIIL() {
        this.LJII.setNestedScrollingEnabled(false);
    }

    @Override // X.InterfaceC653610Pdc
    public final List<Object> getLyrics() {
        return this.LIZLLL.LIZLLL();
    }

    public final ScrollLyricAdapterV2 LJIJJ() {
        return (ScrollLyricAdapterV2) this.LJIIIIZZ.getValue();
    }

    public final C656710Pic LJIJJLI() {
        return (C656710Pic) this.LJIIIZ.getValue();
    }

    @Override // X.InterfaceC653610Pdc
    public final Long LIZLLL() {
        C652880PcR c652880PcR;
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        if (listLIZLLL != null && (c652880PcR = (C652880PcR) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL)) != null) {
            return Long.valueOf(c652880PcR.LIZIZ);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService, X.InterfaceC653610Pdc
    public final void reset() {
        C656710Pic c656710PicLJIJJLI = LJIJJLI();
        c656710PicLJIJJLI.LJ = -1;
        c656710PicLJIJJLI.LIZJ(false);
        c656710PicLJIJJLI.LIZIZ.LIZIZ(0);
        QmiHandler.removeCallbacks2(c656710PicLJIJJLI.LIZLLL, c656710PicLJIJJLI.LJIILL);
        super.reset();
    }

    @Override // X.InterfaceC653610Pdc
    public final void LIZ() {
        ScrollLyricConfigV2 scrollLyricConfigV2;
        NextLiveData<Integer> nextLiveData;
        this.LJIIJJI.getClass();
        this.LJIIJJI.LIZIZ = null;
        AbstractC654000PeF abstractC654000PeF = this.LIZIZ;
        if ((abstractC654000PeF instanceof ScrollLyricConfigV2) && (scrollLyricConfigV2 = (ScrollLyricConfigV2) abstractC654000PeF) != null && (nextLiveData = scrollLyricConfigV2.LJIILIIL) != null) {
            nextLiveData.setValue(null);
        }
        LJIJJLI().LJ = -1;
        LJIJJLI().LIZJ(false);
    }

    @Override // X.InterfaceC653610Pdc
    public final int LJFF() {
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        if (listLIZLLL == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (((C652880PcR) obj).LIZ == 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C656680PiZ LJIJI() {
        /*
            r4 = this;
            X.0PiZ r0 = r4.LJIILL
            r3 = 0
            if (r0 == 0) goto L1f
            int r0 = r0.getAdapterPosition()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            X.0PeF r1 = r4.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2
            if (r0 == 0) goto L43
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r1 = (com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2) r1
            if (r1 == 0) goto L43
            java.lang.Integer r0 = r1.LJFF
        L19:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L40
        L1f:
            X.0PeF r1 = r4.LIZIZ
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2
            if (r0 == 0) goto L40
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r1 = (com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2) r1
            if (r1 == 0) goto L40
            java.lang.Integer r0 = r1.LJFF
            if (r0 == 0) goto L40
            int r1 = r0.intValue()
            X.0Piu r0 = r4.LJII
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r0.findViewHolderForAdapterPosition(r1)
            boolean r0 = r1 instanceof X.C656680PiZ
            if (r0 == 0) goto L3e
            r3 = r1
            X.0PiZ r3 = (X.C656680PiZ) r3
        L3e:
            r4.LJIILL = r3
        L40:
            X.0PiZ r0 = r4.LJIILL
            return r0
        L43:
            r0 = r3
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService.LJIJI():X.0PiZ");
    }

    @Override // X.InterfaceC653610Pdc
    public final void LIZIZ(Function2<? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIILIIL = callback;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJIIJJI(Function2<? super Integer, ? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LJII.LJIJJLI(cb);
    }

    @Override // X.InterfaceC653610Pdc
    public final long LJI(int i) {
        C652880PcR c652880PcR;
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        if (listLIZLLL != null && (c652880PcR = (C652880PcR) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, i)) != null) {
            return c652880PcR.LIZIZ;
        }
        return 0L;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJII(boolean z) {
        C656710Pic c656710PicLJIJJLI = LJIJJLI();
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c656710PicLJIJJLI.LIZ, c656710PicLJIJJLI.LJIIIZ);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c656710PicLJIJJLI.LIZ, null);
        }
    }

    @Override // X.InterfaceC653610Pdc
    public final long LJIIIZ(int i) {
        C652880PcR c652880PcR;
        Integer num;
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        if (listLIZLLL != null && (c652880PcR = (C652880PcR) CollectionsKt___CollectionsKt.getOrNull(listLIZLLL, i)) != null && (num = c652880PcR.LJIIL) != null) {
            return num.intValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJIIJ(Function1<? super C653750Pdq, Unit> function1) {
        if (function1 == null) {
            this.LJIIJ.clear();
        } else if (!this.LJIIJ.contains(function1)) {
            this.LJIIJ.add(function1);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService, X.InterfaceC653610Pdc
    public final void LJIILL(C656730Pie request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AbstractC654000PeF abstractC654000PeF = this.LIZIZ;
        if (abstractC654000PeF.LJ <= 0.0f) {
            abstractC654000PeF.LJ = this.LJII.getWidth();
        }
        super.LJIILL(request);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[PHI: r2
      0x003d: PHI (r2v2 X.0PcR) = (r2v1 X.0PcR), (r2v5 X.0PcR) binds: [B:6:0x001d, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.Integer r8) {
        /*
            r7 = this;
            r1 = -1
            r7.LJIIL = r1
            com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2 r6 = r7.LJIJJ()
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r0 = r6.a
            r5 = 0
            r0.LJFF = r5
            X.0Pci r0 = r6.b
            java.util.ArrayList<X.0PcR> r0 = r0.LIZIZ
            if (r8 == 0) goto L16
            int r1 = r8.intValue()
        L16:
            java.lang.Object r2 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJLIJ(r1, r0)
            X.0PcR r2 = (X.C652880PcR) r2
            r4 = 0
            if (r2 != 0) goto L3d
            X.0Pci r0 = r6.b
            java.util.ArrayList<X.0PcR> r0 = r0.LIZIZ
            java.util.Iterator r3 = r0.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L53
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0PcR r0 = (X.C652880PcR) r0
            int r1 = r0.LIZ
            r0 = 2
            if (r1 != r0) goto L27
        L39:
            X.0PcR r2 = (X.C652880PcR) r2
            if (r2 == 0) goto L3f
        L3d:
            r2.LIZ = r4
        L3f:
            r6.notifyDataSetChanged()
            com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2 r0 = r7.LJIJJ()
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r0 = r0.a
            r0.LJI = r5
            com.bytedance.android.livesdk.ktvimpl.base.lyricv2.view.ScrollLyricAdapterV2 r0 = r7.LJIJJ()
            com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2 r0 = r0.a
            r0.LJII = r5
            return
        L53:
            r2 = r5
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService.LJIL(java.lang.Integer):void");
    }

    @Override // X.InterfaceC653610Pdc
    public final int LJIIL(long j) {
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        if (listLIZLLL != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZLLL) {
                if (((C652880PcR) obj).LIZ == 0) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                if (j >= ((C652880PcR) arrayList.get(0)).LIZIZ) {
                    if (j < ((C652880PcR) arrayList.get(i2)).LIZIZ && i2 > 0) {
                        return i2 - 1;
                    }
                    if (i2 == arrayList.size() - 1 && j >= ((C652880PcR) arrayList.get(i2)).LIZIZ) {
                        return arrayList.size() - 1;
                    }
                    if (i2 < arrayList.size() && j > ((C652880PcR) arrayList.get(i2)).LIZIZ && j < ((C652880PcR) arrayList.get(i2)).LIZJ) {
                        i = i2;
                    }
                }
            }
            return i;
        }
        return 0;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJIILJJIL(int i, int i2) {
        this.LIZLLL.LIZ(i, i2);
        LJIJJ().notifyDataSetChanged();
    }

    @Override // X.InterfaceC653610Pdc
    public final void LJ(int i, RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        C656890Piu c656890Piu = this.LJII;
        c656890Piu.getClass();
        c656890Piu.l.setColor(i);
        c656890Piu.i = rectF;
        c656890Piu.invalidate();
    }

    @Override // X.InterfaceC653610Pdc
    public final int LJIIZILJ(Integer num, Long l) {
        AbstractC653060Pcj abstractC653060Pcj;
        if (num != null && num.intValue() == 2) {
            return LJIJJLI().LJIIJJI;
        }
        if (l == null) {
            return this.LIZLLL.LIZJ();
        }
        InterfaceC656740Pif interfaceC656740Pif = this.LIZLLL;
        if ((interfaceC656740Pif instanceof C653050Pci) && (abstractC653060Pcj = (AbstractC653060Pcj) interfaceC656740Pif) != null) {
            return abstractC653060Pcj.LJFF(l.longValue());
        }
        return 0;
    }

    @Override // X.InterfaceC653610Pdc
    public final void LIZJ(int i, int i2) {
        C652880PcR c652880PcR;
        this.LJIIL = -1;
        List<C652880PcR> listLIZLLL = this.LIZLLL.LIZLLL();
        C652880PcR c652880PcR2 = null;
        if (listLIZLLL != null && (c652880PcR = (C652880PcR) KtvUtilsKt.LJJIJLIJ(i, listLIZLLL)) != null) {
            int i3 = c652880PcR.LIZIZ;
            if (i3 < i2) {
                LJIL(null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startCountDownOnTheLine:startTime is less than countDownDuration.#");
                sb.append(i3);
                ALogger.i("ScrollLyricService", StringBuilderCache.release(sb));
                return;
            }
            LJIJJ().a.LJI = Integer.valueOf(i3 - i2);
            LJIJJ().a.LJII = Integer.valueOf(i3);
        }
        ScrollLyricAdapterV2 scrollLyricAdapterV2LJIJJ = LJIJJ();
        Iterator<C652880PcR> it = scrollLyricAdapterV2LJIJJ.b.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C652880PcR next = it.next();
            if (next.LIZ == 2) {
                c652880PcR2 = next;
                break;
            }
        }
        C652880PcR c652880PcR3 = c652880PcR2;
        if (c652880PcR3 != null) {
            c652880PcR3.LIZ = 0;
        }
        C652880PcR c652880PcR4 = (C652880PcR) KtvUtilsKt.LJJIJLIJ(i, scrollLyricAdapterV2LJIJJ.b.LIZIZ);
        if (c652880PcR4 != null) {
            c652880PcR4.LIZ = 2;
        }
        scrollLyricAdapterV2LJIJJ.a.LJIIIZ.setValue(Float.valueOf(0.0f));
        ScrollLyricConfigV2 scrollLyricConfigV2 = scrollLyricAdapterV2LJIJJ.a;
        Integer numValueOf = Integer.valueOf(i);
        scrollLyricConfigV2.LJFF = numValueOf;
        if (numValueOf != null && scrollLyricConfigV2.LJIIIIZZ != numValueOf.intValue()) {
            scrollLyricConfigV2.LIZIZ(numValueOf.intValue());
        }
        scrollLyricAdapterV2LJIJJ.notifyDataSetChanged();
        LJIJJLI().LIZ(true);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.AbsLyricService, X.InterfaceC653610Pdc
    public final void LJIIIIZZ(long j, boolean z, Boolean bool) {
        int iIntValue;
        C656680PiZ c656680PiZLJIJI;
        C656680PiZ c656680PiZLJIJI2;
        C653080Pcl c653080Pcl;
        C653080Pcl c653080Pcl2;
        int iIntValue2;
        int i;
        ScrollLyricConfigV2 scrollLyricConfigV2;
        Integer num;
        C656680PiZ c656680PiZ;
        C653080Pcl c653080Pcl3;
        C653080Pcl c653080Pcl4;
        if (z) {
            LJIJJLI().LIZJ(false);
            super.LJIIIIZZ(j, z, bool);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                LJIJJLI().LIZIZ(true);
                return;
            }
            return;
        }
        if (LJIJJLI().LIZIZ.LJI != null) {
            Integer num2 = LJIJJ().a.LJI;
            if (num2 == null) {
                return;
            }
            long jIntValue = num2.intValue();
            if (j < jIntValue) {
                if (jIntValue - j > this.LJIILJJIL) {
                    C656680PiZ c656680PiZLJIJI3 = LJIJI();
                    if (c656680PiZLJIJI3 != null && (c653080Pcl4 = c656680PiZLJIJI3.d) != null) {
                        c653080Pcl4.setVisibility(8);
                    }
                } else {
                    C656680PiZ c656680PiZLJIJI4 = LJIJI();
                    if (c656680PiZLJIJI4 != null && (c653080Pcl3 = c656680PiZLJIJI4.d) != null) {
                        c653080Pcl3.setVisibility(0);
                    }
                }
            } else {
                Integer num3 = LJIJJ().a.LJII;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                } else {
                    iIntValue = 0;
                }
                if (j < iIntValue && (((c656680PiZLJIJI = LJIJI()) == null || (c653080Pcl2 = c656680PiZLJIJI.d) == null || c653080Pcl2.getVisibility() != 0) && (c656680PiZLJIJI2 = LJIJI()) != null && (c653080Pcl = c656680PiZLJIJI2.d) != null)) {
                    c653080Pcl.setVisibility(0);
                }
            }
            Integer num4 = LJIJJ().a.LJII;
            if (num4 != null) {
                iIntValue2 = num4.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (j > iIntValue2) {
                if (this.LJIIL <= 0) {
                    return;
                }
                LJIL(null);
                return;
            }
            if (jIntValue >= j || (i = ((int) ((j - jIntValue) / 1000)) + 1) == this.LJIIL) {
                return;
            }
            AbstractC654000PeF abstractC654000PeF = this.LIZIZ;
            if ((abstractC654000PeF instanceof ScrollLyricConfigV2) && (scrollLyricConfigV2 = (ScrollLyricConfigV2) abstractC654000PeF) != null && (num = scrollLyricConfigV2.LJFF) != null) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.LJII.findViewHolderForAdapterPosition(num.intValue());
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C656680PiZ) && (c656680PiZ = (C656680PiZ) viewHolderFindViewHolderForAdapterPosition) != null) {
                    C653080Pcl c653080Pcl5 = c656680PiZ.d;
                    if (c653080Pcl5 != null) {
                        c653080Pcl5.d = i;
                        int i2 = c653080Pcl5.c;
                        if (i > i2) {
                            c653080Pcl5.d = i2;
                        }
                        c653080Pcl5.invalidate();
                    }
                    c656680PiZ.e = Integer.valueOf(i);
                }
            }
            this.LJIIL = i;
            return;
        }
        super.LJIIIIZZ(j, z, bool);
        LJIJJLI().LIZIZ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollLyricService(Context context, ScrollLyricConfigV2 displayConfig, C0PY3 resourceManager, C653050Pci model) {
        super(displayConfig, resourceManager, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        Intrinsics.checkNotNullParameter(resourceManager, "resourceManager");
        Intrinsics.checkNotNullParameter(model, "model");
        C656890Piu c656890Piu = new C656890Piu(context);
        this.LJII = c656890Piu;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS289S0300000_15(context, displayConfig, model, 14));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS289S0300000_15(this, displayConfig, model, 15));
        this.LJIIJ = new ArrayList<>();
        this.LJIIJJI = new C653750Pdq();
        this.LJIIL = -1;
        c656890Piu.LJIJJLI(new ALambdaS952S0100000_15(displayConfig, 27));
        c656890Piu.setOnSizeChangedListener(new ALambdaS591S0200000_15(displayConfig, this, 4));
        c656890Piu.setFadingEdgeEnable(displayConfig.LJIIZILJ);
        c656890Piu.setTouchable(displayConfig.LJIJ);
        c656890Piu.setAdapter(LJIJJ());
        c656890Piu.setLayoutManager(new LyricLinearLayoutManager(context));
        LJIJJLI().LJIIIIZZ = new ALambdaS899S0100000_15(this, 465);
        displayConfig.LJIILIIL.observeForever(new AObjectS153S0100000_15(this, 123));
        if (displayConfig.LJIILLIIL) {
            c656890Piu.setItemViewCacheSize(UserPublishActiveness.INVALID_VALUE);
        }
        this.LJIILJJIL = 1000;
    }
}
