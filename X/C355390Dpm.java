package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.shopping.abscontainer.arch.core.data.RefreshProtocolSource;
import com.bytedance.android.shopping.abscontainer.arch.platform.yata.PlatformYataAbilityProvider;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.ContainerName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355390Dpm<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> implements InterfaceC355370Dpk {
    public final YaTaInstance LIZ;
    public final PlatformYataAbilityProvider<STATE, PROPS> LIZIZ;
    public final Object LIZJ;

    @Override // X.InterfaceC355370Dpk
    public final YaTaInstance LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC355370Dpk
    public final boolean LJIIIZ() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // X.InterfaceC355370Dpk
    public final Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LJIIIIZZ(key);
    }

    @Override // X.InterfaceC355370Dpk
    public final View getViewByCode(String str) {
        if (str == null) {
            return null;
        }
        return this.LIZ.LJJIJIIJIL(str);
    }

    @Override // X.InterfaceC355370Dpk
    public final Map<String, Object> LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        YaTaInstance yaTaInstance = this.LIZ;
        yaTaInstance.getClass();
        return C363210E5s.LIZIZ(yaTaInstance, input).LIZ();
    }

    @Override // X.InterfaceC355370Dpk
    public final String LJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        YaTaInstance yaTaInstance = this.LIZ;
        yaTaInstance.getClass();
        return C363210E5s.LIZ(C363210E5s.LIZIZ(yaTaInstance, input), yaTaInstance, input, null);
    }

    @Override // X.InterfaceC355370Dpk
    public final RecyclerView getPopupView(String str) {
        C354170Dno c354170Dno;
        if (str == null || (c354170Dno = (C354170Dno) ((LinkedHashMap) this.LIZ.LJIJJLI.LIZLLL).get(str)) == null) {
            return null;
        }
        return c354170Dno.LIZ;
    }

    @Override // X.InterfaceC355370Dpk
    public final boolean LIZLLL(InterfaceC354600DoV interfaceC354600DoV) {
        String strLIZ;
        List<C0E6Y> listLJIILLIIL = this.LIZ.LJIILLIIL(ContainerName.BODY.getValue());
        if (listLJIILLIIL == null) {
            return false;
        }
        Iterator<C0E6Y> it = listLJIILLIIL.iterator();
        int i = 0;
        while (it.hasNext()) {
            String strLJIJJ = it.next().LJIJJ();
            if (interfaceC354600DoV != null) {
                strLIZ = interfaceC354600DoV.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(strLJIJJ, strLIZ)) {
                if (i < 0) {
                    return false;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @Override // X.InterfaceC355370Dpk
    public final int LJFF(InterfaceC354600DoV interfaceC354600DoV) {
        String strLIZ;
        List<C0E6Y> listLJIILLIIL = this.LIZ.LJIILLIIL(ContainerName.BODY.getValue());
        if (listLJIILLIIL != null) {
            Iterator<C0E6Y> it = listLJIILLIIL.iterator();
            int i = 0;
            while (it.hasNext()) {
                String strLJIJJ = it.next().LJIJJ();
                if (interfaceC354600DoV != null) {
                    strLIZ = interfaceC354600DoV.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!Intrinsics.areEqual(strLJIJJ, strLIZ)) {
                    i++;
                } else {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // X.InterfaceC355370Dpk
    public final List<InterfaceC354600DoV> getNodeListFilterFields(final Function1<? super InterfaceC354600DoV, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List<C0E6Y> listLJIJI = this.LIZ.LJIJI(new Function1<C0E6Y, Boolean>() { // from class: X.0DqF
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(C0E6Y c0e6y) {
                C0E6Y p1 = c0e6y;
                Intrinsics.checkNotNullParameter(p1, "p1");
                return predicate.invoke(C356180Dr3.LIZ(p1));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJI, 10));
        Iterator it = ((ArrayList) listLJIJI).iterator();
        while (it.hasNext()) {
            arrayList.add(C356180Dr3.LIZ((C0E6Y) it.next()));
        }
        return arrayList;
    }

    public C355390Dpm(YaTaInstance yataInstance, PlatformYataAbilityProvider<STATE, PROPS> provider) {
        Intrinsics.checkNotNullParameter(yataInstance, "yataInstance");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = yataInstance;
        this.LIZIZ = provider;
        this.LIZJ = new Object();
    }

    @Override // X.InterfaceC355370Dpk
    public final void LJI(IPopupConfig config, int i) {
        Intrinsics.checkNotNullParameter(config, "config");
        int iIntValue = ((Number) config.getParam("height", -1)).intValue();
        if (iIntValue > 0) {
            config.putParam("height", Integer.valueOf(iIntValue - i));
            config.putParam("bottom_offset", Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC355370Dpk
    public final void LJIIIIZZ(C02MT data, RefreshProtocolSource source, C356430DrS extra) {
        Strategy strategy;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(extra, "extra");
        int i = C355610Dq8.LIZ[source.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        strategy = C0E6B.LIZIZ;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    strategy = C0E6E.LIZIZ;
                }
            } else {
                strategy = C0E6D.LIZIZ;
            }
        } else {
            strategy = Strategy.Adjust.INSTANCE;
        }
        this.LIZ.LJIJJLI(data.LJ(), strategy, new YataRefreshPerfMonitor(System.currentTimeMillis(), extra.LIZ), extra.LIZIZ);
    }

    @Override // X.InterfaceC355370Dpk
    public final void LJII(View view, String renderNodeKey, String trigger, Map<String, ? extends Object> map, String scene) {
        Intrinsics.checkNotNullParameter(renderNodeKey, "renderNodeKey");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LJIIJJI().LJII(C0E62.LIZIZ.LIZ(this.LIZ, view, renderNodeKey, trigger, map, scene));
    }
}
