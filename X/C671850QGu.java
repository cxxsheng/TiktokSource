package X;

import android.graphics.PointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo;
import com.bytedance.android.livesdk.revenue.interact.animation.ScriptInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671850QGu extends AbstractC1487160oh5<InterfaceC671650QGa> implements InterfaceC1637870scA {
    @Override // X.InterfaceC1637870scA
    public final boolean LIZ() {
        return ((InterfaceC671650QGa) this.a).LIZ();
    }

    @Override // X.InterfaceC1637870scA
    public final boolean LIZIZ() {
        return ((InterfaceC671650QGa) this.a).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C671850QGu(InterfaceC671650QGa instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // X.InterfaceC1637870scA
    public final PointF LIZJ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((InterfaceC671650QGa) this.a).LIZJ(userId);
    }

    @Override // X.InterfaceC1637870scA
    public final void LIZLLL(InterfaceC671660QGb interfaceC671660QGb, C671840QGt giftInfo, C671860QGv c671860QGv, String str, ScriptInfo scriptInfo, C671880QGx positionInfo) {
        C671870QGw c671870QGw;
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        InterfaceC671650QGa interfaceC671650QGa = (InterfaceC671650QGa) this.a;
        C0QGT c0qgt = new C0QGT(interfaceC671660QGb);
        GiftMetaInfo giftMetaInfo = new GiftMetaInfo(giftInfo.LIZ, giftInfo.LIZIZ, giftInfo.LIZJ, giftInfo.LIZLLL, giftInfo.LJ, giftInfo.LJFF, giftInfo.LJI, giftInfo.LJII, giftInfo.LJIIIIZZ, giftInfo.LJIIIZ, giftInfo.LJIIJ, giftInfo.LJIIJJI, giftInfo.LJIIL);
        MultiLinkScriptInfo multiLinkScriptInfo = null;
        if (c671860QGv != null) {
            c671870QGw = new C671870QGw(c671860QGv.LIZ, c671860QGv.LIZIZ, c671860QGv.LIZJ, c671860QGv.LIZLLL, c671860QGv.LJ, c671860QGv.LJFF);
        } else {
            c671870QGw = null;
        }
        if (scriptInfo != null) {
            multiLinkScriptInfo = new MultiLinkScriptInfo(scriptInfo.getName(), scriptInfo.getDuration(), scriptInfo.getScript());
        }
        PointF pointF = positionInfo.LIZ;
        List<String> list = positionInfo.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        interfaceC671650QGa.LJFF(c0qgt, giftMetaInfo, c671870QGw, null, str, multiLinkScriptInfo, new C671830QGs(pointF, arrayList, positionInfo.LIZJ));
    }
}
