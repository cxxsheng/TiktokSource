package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920750zyQ implements InterfaceC1920780zyT {
    public final List<InterfaceC1920780zyT> LIZ;
    public boolean LIZIZ;
    public final Keva LIZJ;

    @Override // X.InterfaceC1920780zyT
    public final boolean canShow() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1920780zyT
    public final void onShow() {
        this.LIZJ.storeInt("red_dot_show_state", 1);
        Iterator<InterfaceC1920780zyT> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onShow();
        }
    }

    @Override // X.InterfaceC1920780zyT
    public final void onClick() {
        if (this.LIZJ.getInt("red_dot_show_state", 0) == 1) {
            this.LIZJ.storeInt("red_dot_show_state", 2);
            Iterator<InterfaceC1920780zyT> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onClick();
            }
        }
    }

    @Override // X.InterfaceC1920780zyT
    public final void onUpdate() {
        boolean z;
        if (this.LIZJ.getInt("red_dot_show_state", 0) > 0 && (!this.LIZ.isEmpty())) {
            this.LIZJ.erase("red_dot_show_state");
            Iterator<InterfaceC1920780zyT> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onUpdate();
            }
            this.LIZIZ = false;
            return;
        }
        for (InterfaceC1920780zyT interfaceC1920780zyT : this.LIZ) {
            if (this.LIZIZ && interfaceC1920780zyT.canShow()) {
                z = true;
            } else {
                z = false;
            }
            this.LIZIZ = z;
        }
    }

    public C1920750zyQ(final int i, final String dotType, C1919290zw4 config) {
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopIconLive-");
        sb.append(dotType);
        sb.append("-RedDot-Fc");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('-');
        sb2.append(i);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb2), 1);
        if (config.LIZ() != null && config.LIZ().LIZLLL()) {
            final C1919280zw3 c1919280zw3LIZ = config.LIZ();
            arrayList.add(new InterfaceC1920780zyT(i, dotType, c1919280zw3LIZ) { // from class: X.0zyR
                public final C1919280zw3 LIZ;
                public final Keva LIZIZ;

                @Override // X.InterfaceC1920780zyT
                public final void onUpdate() {
                }

                @Override // X.InterfaceC1920780zyT
                public final void onClick() {
                    this.LIZIZ.erase("not_click_timestamp");
                    this.LIZIZ.erase("exit_time");
                }

                @Override // X.InterfaceC1920780zyT
                public final void onShow() {
                    this.LIZIZ.storeLong("not_click_timestamp", System.currentTimeMillis());
                    this.LIZIZ.storeLong("exit_time", System.currentTimeMillis());
                }

                @Override // X.InterfaceC1920780zyT
                public final boolean canShow() {
                    long j = this.LIZIZ.getLong("exit_time", 0L);
                    long j2 = this.LIZIZ.getLong("not_click_timestamp", 0L);
                    if (j2 <= 0 || System.currentTimeMillis() - j2 < this.LIZ.LIZIZ() * 24 * 60 * 60 * 1000) {
                        return true;
                    }
                    if (j > 0 && System.currentTimeMillis() - j > (this.LIZ.LIZ() + this.LIZ.LIZIZ()) * 24 * 60 * 60 * 1000) {
                        this.LIZIZ.erase("not_click_timestamp");
                        this.LIZIZ.erase("exit_time");
                        return true;
                    }
                    return false;
                }

                {
                    Intrinsics.checkNotNullParameter(dotType, "dotType");
                    Intrinsics.checkNotNullParameter(c1919280zw3LIZ, "config");
                    this.LIZ = c1919280zw3LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DesktopIconLive-noClickExit-Fc-");
                    sb3.append(i);
                    sb3.append('-');
                    sb3.append(dotType);
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb3), 1);
                }
            });
        }
        if (config.LIZIZ() != null && config.LIZIZ().LIZLLL()) {
            final C1919300zw5 c1919300zw5LIZIZ = config.LIZIZ();
            arrayList.add(new InterfaceC1920780zyT(i, dotType, c1919300zw5LIZIZ) { // from class: X.0zyS
                public final C1919300zw5 LIZ;
                public final Keva LIZIZ;

                @Override // X.InterfaceC1920780zyT
                public final void onUpdate() {
                }

                @Override // X.InterfaceC1920780zyT
                public final void onShow() {
                    this.LIZIZ.storeLong("not_click_time", System.currentTimeMillis());
                }

                @Override // X.InterfaceC1920780zyT
                public final void onClick() {
                    this.LIZIZ.erase("not_click_time");
                    this.LIZIZ.storeLong("click_time", System.currentTimeMillis());
                }

                @Override // X.InterfaceC1920780zyT
                public final boolean canShow() {
                    long j = this.LIZIZ.getLong("not_click_time", 0L);
                    if (j > 0) {
                        if (System.currentTimeMillis() - j <= this.LIZ.LIZIZ() * 60 * 60 * 1000) {
                            return false;
                        }
                        return true;
                    }
                    long j2 = this.LIZIZ.getLong("click_time", 0L);
                    if (j2 > 0 && System.currentTimeMillis() - j2 <= this.LIZ.LIZ() * 60 * 60 * 1000) {
                        return false;
                    }
                    return true;
                }

                {
                    Intrinsics.checkNotNullParameter(dotType, "dotType");
                    Intrinsics.checkNotNullParameter(c1919300zw5LIZIZ, "config");
                    this.LIZ = c1919300zw5LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("DesktopIconLive-RefreshInterval-Fc-");
                    sb3.append(i);
                    sb3.append('-');
                    sb3.append(dotType);
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb3), 1);
                }
            });
        }
    }
}
