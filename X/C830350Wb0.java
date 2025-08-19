package X;

import X.InterfaceC830340Waz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuLineCountResearchAB;
import com.ss.android.ugc.aweme.feed.danmaku.adapter.ConfigAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.adapter.PadConfigAdapter$1;
import com.ss.android.ugc.aweme.feed.danmaku.adapter.PortraitConfigAdapter$1;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830350Wb0 {
    public static final /* synthetic */ C830350Wb0 LIZ = new C830350Wb0();

    public static InterfaceC830320Wax LIZ(final DanmakuConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        String str = config.LIZ;
        if (Intrinsics.areEqual(str, "landscape")) {
            return new C830330Way(config);
        }
        if (Intrinsics.areEqual(str, "pad")) {
            return new InterfaceC830320Wax(config) { // from class: X.0X8h
                public final ConfigAdapter LIZIZ;

                @Override // X.InterfaceC830320Wax
                public final void LIZ(String enterMethod, boolean z) {
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    this.LIZIZ.LIZ(enterMethod, z);
                }

                @Override // X.InterfaceC830320Wax
                public final boolean LIZIZ(boolean z) {
                    this.LIZIZ.LIZIZ(z);
                    return true;
                }

                @Override // X.InterfaceC830320Wax
                public final boolean LIZJ() {
                    return this.LIZIZ.LIZJ();
                }

                @Override // X.InterfaceC830320Wax
                public final void LIZLLL(C0X8N action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    this.LIZIZ.LIZLLL(action);
                }

                @Override // X.InterfaceC830320Wax
                public final boolean LJFF() {
                    return this.LIZIZ.LJFF();
                }

                @Override // X.InterfaceC830320Wax
                public final void LJIIIIZZ(ConfigContentBean snapshot, ConfigContentBean configContentBean, String enterMethod) {
                    Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    this.LIZIZ.LJIIIIZZ(snapshot, configContentBean, enterMethod);
                }

                @Override // X.InterfaceC830320Wax
                public final void LJIIJ(boolean z) {
                    this.LIZIZ.LJIIJ(z);
                }

                @Override // X.InterfaceC830320Wax
                public final int LJIIJJI() {
                    return this.LIZIZ.LJIIJJI();
                }

                @Override // X.InterfaceC830320Wax
                public final double LJIIL() {
                    return this.LIZIZ.LJIIL();
                }

                @Override // X.InterfaceC830320Wax
                public final void LJIILIIL(int i) {
                    this.LIZIZ.LJIILIIL(i);
                }

                @Override // X.InterfaceC830320Wax
                public final int LJIILJJIL() {
                    return this.LIZIZ.LJIILJJIL();
                }

                @Override // X.InterfaceC830320Wax
                public final void LJIILLIIL(boolean z) {
                    this.LIZIZ.LJIILLIIL(z);
                }

                @Override // X.InterfaceC830320Wax
                public final ConfigContentBean LJIIZILJ() {
                    return this.LIZIZ.LJIIZILJ();
                }

                @Override // X.InterfaceC830320Wax
                public final int LJIJJ() {
                    return this.LIZIZ.LJIJJ();
                }

                @Override // X.InterfaceC830320Wax
                public final void LJJI(ConfigContentBean snapshot) {
                    Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                    this.LIZIZ.LJJI(snapshot);
                }

                @Override // X.InterfaceC830320Wax
                public final String LJJIFFI(int i) {
                    return this.LIZIZ.LJJIFFI(i);
                }

                @Override // X.InterfaceC830320Wax
                public final int LJJII() {
                    return this.LIZIZ.LJJII();
                }

                @Override // X.InterfaceC830320Wax
                public final String LJJIIJ(float f) {
                    return this.LIZIZ.LJJIIJ(f);
                }

                @Override // X.InterfaceC830320Wax
                public final String LJJIIJZLJL(int i) {
                    return this.LIZIZ.LJJIIJZLJL(i);
                }

                @Override // X.InterfaceC830320Wax
                public final void LJJIIZI(int i) {
                    this.LIZIZ.LJJIIZI(i);
                }

                @Override // X.InterfaceC830320Wax
                public final Pair<Float, Float> LJJIJIIJI() {
                    return this.LIZIZ.LJJIJIIJI();
                }

                @Override // X.InterfaceC830320Wax
                public final int LJJIJIIJIL() {
                    return this.LIZIZ.LJJIJIIJIL();
                }

                @Override // X.InterfaceC830320Wax
                public final String LJJIJIL(int i) {
                    return this.LIZIZ.LJJIJIL(i);
                }

                @Override // X.InterfaceC830320Wax
                public final float getAlpha() {
                    return this.LIZIZ.getAlpha();
                }

                @Override // X.InterfaceC830320Wax
                public final void restore() {
                    this.LIZIZ.restore();
                }

                @Override // X.InterfaceC830320Wax
                public final void setAlpha(float f) {
                    this.LIZIZ.setAlpha(f);
                }

                @Override // X.InterfaceC830320Wax
                public final float LJJ() {
                    return this.LIZIZ.LJIJI();
                }

                {
                    ConfigAdapter configAdapter = new ConfigAdapter(config, LazyKt__LazyJVMKt.lazy((PadConfigAdapter$1) new Function0<InterfaceC830340Waz>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.adapter.PadConfigAdapter$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ InterfaceC830340Waz invoke() {
                            return (InterfaceC830340Waz) DanmakuConfigUtil.LIZIZ.getValue();
                        }
                    }));
                    Intrinsics.checkNotNullParameter(config, "config");
                    this.LIZIZ = configAdapter;
                }

                @Override // X.InterfaceC830320Wax
                public final int LJJIIZ(boolean z) {
                    ConfigAdapter configAdapter = this.LIZIZ;
                    List<Integer> listLJJIII = configAdapter.LJJIII();
                    if (listLJJIII == null) {
                        return 0;
                    }
                    int iLJJIJ = configAdapter.LJJIJ();
                    Iterator<Integer> it = listLJJIII.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().intValue() == configAdapter.LIZJ.LJ().LIZ) {
                                break;
                            }
                            i++;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        return numValueOf.intValue();
                    }
                    return iLJJIJ;
                }

                @Override // X.InterfaceC830320Wax
                public final void LJIILL(int i, boolean z) {
                    int iIntValue;
                    Integer num;
                    ConfigAdapter configAdapter = this.LIZIZ;
                    List<Integer> listLJJIII = configAdapter.LJJIII();
                    if (listLJJIII != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLJJIII, i)) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    configAdapter.LIZJ.LJ().LIZIZ(iIntValue);
                }
            };
        }
        return new InterfaceC830320Wax(config) { // from class: X.0X8g
            public final ConfigAdapter LIZIZ;

            @Override // X.InterfaceC830320Wax
            public final void LIZ(String enterMethod, boolean z) {
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                this.LIZIZ.LIZ(enterMethod, z);
            }

            @Override // X.InterfaceC830320Wax
            public final boolean LIZIZ(boolean z) {
                this.LIZIZ.LIZIZ(z);
                return true;
            }

            @Override // X.InterfaceC830320Wax
            public final boolean LIZJ() {
                return this.LIZIZ.LIZJ();
            }

            @Override // X.InterfaceC830320Wax
            public final void LIZLLL(C0X8N action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZIZ.LIZLLL(action);
            }

            @Override // X.InterfaceC830320Wax
            public final boolean LJFF() {
                return this.LIZIZ.LJFF();
            }

            @Override // X.InterfaceC830320Wax
            public final void LJIIIIZZ(ConfigContentBean snapshot, ConfigContentBean configContentBean, String enterMethod) {
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                this.LIZIZ.LJIIIIZZ(snapshot, configContentBean, enterMethod);
            }

            @Override // X.InterfaceC830320Wax
            public final void LJIIJ(boolean z) {
                this.LIZIZ.LJIIJ(z);
            }

            @Override // X.InterfaceC830320Wax
            public final int LJIIJJI() {
                return this.LIZIZ.LJIIJJI();
            }

            @Override // X.InterfaceC830320Wax
            public final double LJIIL() {
                return this.LIZIZ.LJIIL();
            }

            @Override // X.InterfaceC830320Wax
            public final void LJIILIIL(int i) {
                this.LIZIZ.LJIILIIL(i);
            }

            @Override // X.InterfaceC830320Wax
            public final int LJIILJJIL() {
                return this.LIZIZ.LJIILJJIL();
            }

            @Override // X.InterfaceC830320Wax
            public final void LJIILLIIL(boolean z) {
                this.LIZIZ.LJIILLIIL(z);
            }

            @Override // X.InterfaceC830320Wax
            public final ConfigContentBean LJIIZILJ() {
                return this.LIZIZ.LJIIZILJ();
            }

            @Override // X.InterfaceC830320Wax
            public final int LJIJJ() {
                return this.LIZIZ.LJIJJ();
            }

            @Override // X.InterfaceC830320Wax
            public final void LJJI(ConfigContentBean snapshot) {
                Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                this.LIZIZ.LJJI(snapshot);
            }

            @Override // X.InterfaceC830320Wax
            public final String LJJIFFI(int i) {
                return this.LIZIZ.LJJIFFI(i);
            }

            @Override // X.InterfaceC830320Wax
            public final int LJJII() {
                return this.LIZIZ.LJJII();
            }

            @Override // X.InterfaceC830320Wax
            public final String LJJIIJ(float f) {
                return this.LIZIZ.LJJIIJ(f);
            }

            @Override // X.InterfaceC830320Wax
            public final String LJJIIJZLJL(int i) {
                return this.LIZIZ.LJJIIJZLJL(i);
            }

            @Override // X.InterfaceC830320Wax
            public final void LJJIIZI(int i) {
                this.LIZIZ.LJJIIZI(i);
            }

            @Override // X.InterfaceC830320Wax
            public final Pair<Float, Float> LJJIJIIJI() {
                return this.LIZIZ.LJJIJIIJI();
            }

            @Override // X.InterfaceC830320Wax
            public final int LJJIJIIJIL() {
                return this.LIZIZ.LJJIJIIJIL();
            }

            @Override // X.InterfaceC830320Wax
            public final float getAlpha() {
                return this.LIZIZ.getAlpha();
            }

            @Override // X.InterfaceC830320Wax
            public final void restore() {
                this.LIZIZ.restore();
            }

            @Override // X.InterfaceC830320Wax
            public final void setAlpha(float f) {
                this.LIZIZ.setAlpha(f);
            }

            @Override // X.InterfaceC830320Wax
            public final float LJJ() {
                return this.LIZIZ.LJIJI();
            }

            {
                ConfigAdapter configAdapter = new ConfigAdapter(config, LazyKt__LazyJVMKt.lazy((PortraitConfigAdapter$1) new Function0<InterfaceC830340Waz>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.adapter.PortraitConfigAdapter$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ InterfaceC830340Waz invoke() {
                        Lazy lazy = DanmakuConfigUtil.LIZ;
                        return (InterfaceC830340Waz) DanmakuConfigUtil.LIZJ.getValue();
                    }
                }));
                Intrinsics.checkNotNullParameter(config, "config");
                this.LIZIZ = configAdapter;
            }

            @Override // X.InterfaceC830320Wax
            public final String LJJIJIL(int i) {
                Object orNull;
                StringBuilder sb = StringBuilderCache.get();
                List<Integer> listLJJIII = this.LIZIZ.LJJIII();
                if (listLJJIII != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(listLJJIII, i);
                } else {
                    orNull = null;
                }
                sb.append(orNull);
                sb.append(C817760Vvn.LJFF(R.string.__res_0x7f112fad));
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC830320Wax
            public final int LJJIIZ(boolean z) {
                ConfigAdapter configAdapter = this.LIZIZ;
                Lazy lazy = DanmakuLineCountResearchAB.LIZ;
                int iLIZ = DanmakuLineCountResearchAB.LIZ(configAdapter.LIZJ.LJ().LIZ, z, configAdapter.LIZJ.LJ().LIZIZ);
                List<Integer> listLJJIII = configAdapter.LJJIII();
                if (listLJJIII == null) {
                    return 0;
                }
                int iLJJIJ = configAdapter.LJJIJ();
                Iterator<Integer> it = listLJJIII.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().intValue() == iLIZ) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() >= 0) {
                    return numValueOf.intValue();
                }
                return iLJJIJ;
            }

            @Override // X.InterfaceC830320Wax
            public final void LJIILL(int i, boolean z) {
                int iIntValue;
                Integer num;
                if (i == LJJIIZ(z)) {
                    return;
                }
                ConfigAdapter configAdapter = this.LIZIZ;
                List<Integer> listLJJIII = configAdapter.LJJIII();
                if (listLJJIII != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLJJIII, i)) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                configAdapter.LIZJ.LJ().LIZIZ(iIntValue);
                configAdapter.LIZJ.LJ().LIZJ(false);
            }
        };
    }
}
