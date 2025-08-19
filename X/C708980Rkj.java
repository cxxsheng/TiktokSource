package X;

import X.C0GDR;
import X.C2316831Ffi;
import X.C2316851Ffk;
import X.C431710Gpa;
import X.C708980Rkj;
import X.InterfaceC700130RRo;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.EffectPosition;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.StickerDownloaderExtensionKt;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadConfigModel;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadFactorModel;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C708980Rkj {
    public final IActionConfig LIZ;
    public String LIZIZ;
    public SlipEffect LIZJ;
    public Pair<? extends Effect, Integer> LIZLLL;
    public final List<SlipEffect.SlipHotEffect> LJ;
    public final CopyOnWriteArrayList<Effect> LJFF;
    public final CopyOnWriteArrayList<Effect> LJI;
    public final List<SlipEffect> LJII;
    public SlipEffect LJIIIIZZ;
    public SlipEffect.SlipHotEffect LJIIIZ;
    public InterfaceC700130RRo LJIIJ;
    public Function1<? super C0RVK<?>, Unit> LJIIJJI;
    public boolean LJIIL;

    public C2301191Eva LIZJ() {
        throw null;
    }

    public void LIZLLL(C431710Gpa c431710Gpa) {
        throw null;
    }

    public final void LJ() {
        Object orNull;
        String name;
        SlipEffect slipEffect;
        Effect effectLIZ;
        C0GDR c0gdrLJIIIIZZ;
        EffectManager effectManager;
        EffectPreloadConfigModel effectPreloadConfigModel = LIZJ().LIZ.LJIILLIIL;
        if (effectPreloadConfigModel != null && effectPreloadConfigModel.getEnable()) {
            final EffectPreloadFactorModel factor = effectPreloadConfigModel.getFactor();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effectPreloadConfig: download:");
            sb.append(factor.getMaxDownloadTaskSize());
            sb.append(" preload:");
            sb.append(factor.getMaxPreloadTaskSize());
            sb.append(" left:");
            sb.append(factor.getLeftPreloadSize());
            sb.append(" right:");
            sb.append(factor.getRightPreloadSize());
            StringBuilderCache.release(sb);
            InterfaceC700130RRo interfaceC700130RRo = this.LJIIJ;
            if (interfaceC700130RRo != null && (c0gdrLJIIIIZZ = interfaceC700130RRo.LJIIIIZZ()) != null && (effectManager = c0gdrLJIIIIZZ.getEffectManager()) != null) {
                C708990Rkk c708990Rkk = new C708990Rkk();
                c708990Rkk.LIZ = factor.getMaxDownloadTaskSize();
                c708990Rkk.LIZIZ = factor.getMaxPreloadTaskSize();
                c708990Rkk.LIZJ = effectPreloadConfigModel.getPreloadLimitFactor();
                effectManager.updateTaskManagerConfig(c708990Rkk);
            }
            final ArrayList arrayList = new ArrayList();
            final int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends SlipEffect>) this.LJII, this.LJIIIIZZ);
            int rightPreloadSize = factor.getRightPreloadSize() + iIndexOf + 1;
            for (int leftPreloadSize = iIndexOf - factor.getLeftPreloadSize(); leftPreloadSize < rightPreloadSize; leftPreloadSize++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getEffect:");
                sb2.append(leftPreloadSize);
                sb2.append(" effect:");
                SlipEffect slipEffect2 = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(this.LJII, leftPreloadSize);
                if (slipEffect2 != null && (effectLIZ = C2306291F9c.LIZ(slipEffect2)) != null) {
                    name = effectLIZ.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                sb2.append(" isHot:");
                sb2.append(CollectionsKt___CollectionsKt.getOrNull(this.LJII, leftPreloadSize) instanceof SlipEffect.SlipHotEffect);
                StringBuilderCache.release(sb2);
                if (leftPreloadSize != iIndexOf && (slipEffect = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(this.LJII, leftPreloadSize)) != null && (slipEffect instanceof SlipEffect.SlipHotEffect)) {
                    arrayList.add(new C431710Gpa(((SlipEffect.SlipHotEffect) slipEffect).LIZ, leftPreloadSize, LIZIZ(leftPreloadSize, iIndexOf, factor)));
                }
            }
            ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideDataManager$preloadEffectsOpti$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C0GDR c0gdrLJIIIIZZ2;
                    EffectManager effectManager2;
                    List<C431710Gpa> list = arrayList;
                    C708980Rkj c708980Rkj = this;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        c708980Rkj.LJI((C431710Gpa) it.next());
                    }
                    C708980Rkj c708980Rkj2 = this;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sort task currentIndex: ");
                    sb3.append(iIndexOf);
                    StringBuilderCache.release(sb3);
                    c708980Rkj2.getClass();
                    InterfaceC700130RRo interfaceC700130RRo2 = this.LJIIJ;
                    if (interfaceC700130RRo2 != null && (c0gdrLJIIIIZZ2 = interfaceC700130RRo2.LJIIIIZZ()) != null && (effectManager2 = c0gdrLJIIIIZZ2.getEffectManager()) != null) {
                        final C708980Rkj c708980Rkj3 = this;
                        final int i = iIndexOf;
                        final EffectPreloadFactorModel effectPreloadFactorModel = factor;
                        effectManager2.sortTask(new Function2<C2316851Ffk, C2316831Ffi, Long>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideDataManager$preloadEffectsOpti$2.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Long invoke(C2316851Ffk c2316851Ffk, C2316831Ffi c2316831Ffi) {
                                Integer num;
                                int iIntValue;
                                C2316831Ffi config = c2316831Ffi;
                                Intrinsics.checkNotNullParameter(c2316851Ffk, "<unused var>");
                                Intrinsics.checkNotNullParameter(config, "config");
                                if (config.LJFF) {
                                    Object obj = ((LinkedHashMap) config.LIZ).get("effect_index");
                                    if ((obj instanceof Integer) && (num = (Integer) obj) != null && (iIntValue = num.intValue()) >= 0) {
                                        C708980Rkj c708980Rkj4 = c708980Rkj3;
                                        int i2 = i;
                                        EffectPreloadFactorModel effectPreloadFactorModel2 = effectPreloadFactorModel;
                                        c708980Rkj4.getClass();
                                        return Long.valueOf(C708980Rkj.LIZIZ(iIntValue, i2, effectPreloadFactorModel2));
                                    }
                                    C708980Rkj c708980Rkj5 = c708980Rkj3;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("sort task index -1 name:");
                                    sb4.append(((LinkedHashMap) config.LIZ).get("effect_name"));
                                    StringBuilderCache.release(sb4);
                                    c708980Rkj5.getClass();
                                    return 10L;
                                }
                                return Long.valueOf(config.LIZIZ);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends SlipEffect>) this.LJII, this.LJIIIIZZ);
        int i = LIZJ().LIZ.LJIILJJIL + iIndexOf2 + 1;
        for (int i2 = iIndexOf2 - LIZJ().LIZ.LJIILIIL; i2 < i; i2++) {
            if (i2 != iIndexOf2 && (orNull = CollectionsKt___CollectionsKt.getOrNull(this.LJII, i2)) != null) {
                arrayList2.add(orNull);
            }
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS541S0200000_16((List) arrayList2, (List<SlipEffect>) this, (C708980Rkj) 96));
    }

    public final void LJI(C431710Gpa c431710Gpa) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect—preload-mid name:");
        sb.append(c431710Gpa.LIZ.getName());
        sb.append(" index:");
        sb.append(c431710Gpa.LIZIZ);
        StringBuilderCache.release(sb);
        if (!this.LJI.contains(c431710Gpa.LIZ)) {
            LIZLLL(c431710Gpa);
            this.LJFF.add(c431710Gpa.LIZ);
        }
    }

    public final void LJFF(Effect effect, int i) {
        if (i == EffectPosition.CrossIcon.getValue()) {
            return;
        }
        this.LIZLLL = TuplesKt.to(effect, Integer.valueOf(i));
    }

    public C708980Rkj(C2301191Eva slideConfig, IActionConfig actionConfig) {
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        this.LIZ = actionConfig;
        this.LIZIZ = "";
        this.LIZLLL = TuplesKt.to(null, -1);
        this.LJ = new ArrayList();
        this.LJFF = new CopyOnWriteArrayList<>();
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJII = new ArrayList();
        this.LJIIL = true;
    }

    public static long LIZIZ(int i, int i2, EffectPreloadFactorModel effectPreloadFactorModel) {
        float f = 2;
        float leftPreloadSize = effectPreloadFactorModel.getLeftPreloadSize() * effectPreloadFactorModel.getPreloadCancelRangeScale() * f;
        float rightPreloadSize = effectPreloadFactorModel.getRightPreloadSize() * effectPreloadFactorModel.getPreloadCancelRangeScale() * f;
        int i3 = (i - i2) * 2;
        int i4 = -1;
        if (i3 > 0) {
            if (i3 <= rightPreloadSize) {
                i4 = (-1) + i3;
            }
        } else if (i3 < 0) {
            int i5 = -i3;
            if (i5 <= leftPreloadSize) {
                i4 = i5 + 2;
            }
        } else {
            i4 = 0;
        }
        return i4;
    }

    public final void LIZ(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig config) {
        int value;
        boolean z;
        C0RVB c0rvbStickerChanges;
        boolean z2;
        InterfaceC700130RRo interfaceC700130RRo;
        Effect effect2 = effect;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        Effect effectLJJJJIZL = null;
        if (slipEffect instanceof SlipEffect.SlipHotEffect) {
            Effect effect3 = ((SlipEffect.SlipHotEffect) slipEffect).LIZ;
            String second = LIZJ().LIZ.LJIIIIZZ.invoke().getSecond();
            if (second == null) {
                second = "";
            }
            if (effect3 != null) {
                if (effect2 == null) {
                    effect2 = effect3;
                }
                InterfaceC700130RRo interfaceC700130RRo2 = this.LJIIJ;
                if (interfaceC700130RRo2 != null) {
                    effectLJJJJIZL = interfaceC700130RRo2.LJJJJIZL();
                }
                if (Intrinsics.areEqual(effectLJJJJIZL, effect2) && (interfaceC700130RRo = this.LJIIJ) != null && StickerDownloaderExtensionKt.isEffectDownloaded(interfaceC700130RRo, effect3, false, false)) {
                    return;
                }
                InterfaceC700130RRo interfaceC700130RRo3 = this.LJIIJ;
                if (interfaceC700130RRo3 != null && (c0rvbStickerChanges = interfaceC700130RRo3.stickerChanges()) != null) {
                    int position = config.getPosition();
                    String parentId = effect2.getParentId();
                    if (parentId != null && parentId.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = false;
                    c0rvbStickerChanges.LJIIIIZZ(new C0RW2(effect2, 2, position, false, z2, second));
                } else {
                    z = false;
                }
                Function1<? super C0RVK<?>, Unit> function1 = this.LJIIJJI;
                if (function1 != null) {
                    int position2 = config.getPosition();
                    Bundle bundle = new Bundle();
                    bundle.putString("click_method", config.LIZIZ);
                    bundle.putString("tab_type", config.getTabType());
                    bundle.putString("bundle_tab_name", second);
                    bundle.putString("prop_tab_name", second);
                    bundle.putLong("first_scroll_duration", config.getScrollDuration());
                    bundle.putInt("continuous_apply_count_while_scroll", config.getContinuousApplyCount());
                    Bundle bundle2 = config.LJII;
                    if (bundle2 != null) {
                        bundle.putAll(bundle2);
                    }
                    function1.invoke(C708970Rki.LIZJ(effect2, position2, bundle, c0rvp, new C701480RWt(true, z)));
                    return;
                }
                return;
            }
        }
        if (!(slipEffect instanceof C0UAZ)) {
            if (slipEffect instanceof SlipEffect.SlipUnusableEffect) {
                value = EffectPosition.UnusableEffect.getValue();
            } else {
                return;
            }
        } else {
            value = EffectPosition.CancelEffect.getValue();
        }
        Function1<? super C0RVK<?>, Unit> function12 = this.LJIIJJI;
        if (function12 != null) {
            function12.invoke(C708970Rki.LIZ(RequestSource.UI_CLICK, Integer.valueOf(value), null, 4));
        }
    }
}
