package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851710yB4 extends SkylightVHComponent<C1852040yBb> implements InterfaceC1852060yBd {
    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final /* bridge */ /* synthetic */ InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        return null;
    }

    @Override // X.InterfaceC1852060yBd
    public final boolean LJIIJJI(int i, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        if (C1754050vdY.LJ().LJJJJZ(i, iconId) >= 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1852060yBd
    public final boolean LJJJJZI(int i, String iconId) {
        Intrinsics.checkNotNullParameter(iconId, "iconId");
        Boolean boolLJJJLZIJ = C1754050vdY.LJ().LJJJLZIJ(i, iconId);
        Intrinsics.checkNotNullExpressionValue(boolLJJJLZIJ, "getTopWindowWithRedDotHasClick(...)");
        return boolLJJJLZIJ.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1852040yBb state, UpdateStateFrom from) {
        BaseInfo baseInfo;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        Object obj = state.LIZ;
        String string = null;
        if (obj instanceof BaseInfo) {
            baseInfo = (BaseInfo) obj;
        } else {
            baseInfo = null;
        }
        if (baseInfo instanceof IconInfo) {
            C1851220yAH c1851220yAH = C1851220yAH.LIZ;
            IconInfo iconInfo = (IconInfo) baseInfo;
            int iLJJI = iconInfo.LJJI();
            String strValueOf = String.valueOf(iconInfo.LJJIFFI());
            c1851220yAH.getClass();
            C1851220yAH.LJFF(iLJJI, strValueOf);
            if (C3261018e.LIZ) {
                Set<String> set = C1851220yAH.LIZIZ;
                int iLJJI2 = iconInfo.LJJI();
                int iLJJIFFI = iconInfo.LJJIFFI();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iLJJI2);
                sb.append(iLJJIFFI);
                if (!set.contains(StringBuilderCache.release(sb))) {
                    IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TopIconConfigureBaseHelper not show type:");
                    sb2.append(iconInfo.LJJI());
                    sb2.append("  iconId:");
                    sb2.append(iconInfo.LJJIFFI());
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    int iLJJI3 = iconInfo.LJJI();
                    int iLJJIFFI2 = iconInfo.LJJIFFI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iLJJI3);
                    sb3.append(iLJJIFFI2);
                    set.add(StringBuilderCache.release(sb3));
                    C1754050vdY.LJ().LJLLL(iconInfo.LJJI(), String.valueOf(iconInfo.LJJIFFI()));
                }
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.TOP_ONLINE;
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("version", Integer.valueOf(iconInfo.LJJIFFI()));
            pairArr[1] = TuplesKt.to("type", Integer.valueOf(iconInfo.LJJI()));
            pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, iconInfo.LJJ());
            Map<String, String> mapLJIIJ = iconInfo.LJIIJ();
            if (mapLJIIJ != null) {
                string = mapLJIIJ.toString();
            }
            pairArr[3] = TuplesKt.to(MiPushMessage.KEY_EXTRA, string);
            IMLog2.LJIIJ(iMModuleTag2, "TopIconConfigureBaseViewHolder initData", MapsKt__MapsKt.mapOf(pairArr));
        }
    }
}
