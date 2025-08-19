package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433700nIr extends AbstractC1433690nIq implements InterfaceC1433150nHy {
    public String LJFF;

    @Override // X.AbstractC1433690nIq
    public final void LIZJ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1433700nIr(LiveEffectContextFactoryDelegate$Type type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJFF = "";
    }

    public final void LJII(String resourceID) {
        Intrinsics.checkNotNullParameter(resourceID, "resourceID");
        if (Intrinsics.areEqual(resourceID, this.LJFF)) {
            this.LJFF = "";
            LIZ(false, "tryRemoveBindSticker", null);
            LJFF(0, resourceID, "关联运镜移除成功");
            return;
        }
        LJFF(1, resourceID, "没有匹配的运镜");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0nIv] */
    public final void LJI(final String resourceID, final List<C1433760nIx> defaultValueConfig) {
        Object next;
        Intrinsics.checkNotNullParameter(resourceID, "resourceID");
        Intrinsics.checkNotNullParameter(defaultValueConfig, "defaultValueConfig");
        if (!LIZIZ().getCurrentSticker(this.LIZIZ).isEmpty()) {
            LJ(1, resourceID, "已有正在使用的运镜");
            return;
        }
        this.LJFF = resourceID;
        if (((ArrayList) this.LJ).isEmpty()) {
            AbstractC1433690nIq.LIZLLL(this, new InterfaceC1433770nIy() { // from class: X.0nIv
                @Override // X.InterfaceC1433770nIy
                public final void onFail() {
                    C1433700nIr c1433700nIr = this.LIZ;
                    String str = resourceID;
                    c1433700nIr.getClass();
                    C1433700nIr.LJ(2, str, "数据错误");
                }

                @Override // X.InterfaceC1433770nIy
                public final void onSuccess(List<Sticker> stickerList) {
                    Intrinsics.checkNotNullParameter(stickerList, "stickerList");
                    this.LIZ.LJI(resourceID, defaultValueConfig);
                }
            }, false, 14);
            return;
        }
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Sticker) next).getResourceId(), resourceID)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final Sticker sticker = (Sticker) next;
        if (sticker == null) {
            LJ(3, resourceID, "没有匹配的运镜");
            return;
        }
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((InterfaceC1433100nHt) value).LIZJ(this.LIZIZ, sticker, new C1433110nHu() { // from class: X.0nIs
            @Override // X.C1433110nHu, X.InterfaceC1436370nNA
            public final void LIZJ() {
                C1433700nIr c1433700nIr = this.LIZ;
                String str = resourceID;
                c1433700nIr.getClass();
                C1433700nIr.LJ(4, str, "下载失败");
            }

            @Override // X.InterfaceC1436370nNA
            public final void LIZLLL(Sticker sticker2) {
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                C1433700nIr c1433700nIr = this.LIZ;
                c1433700nIr.getClass();
                if (Intrinsics.areEqual(sticker2.getResourceId(), c1433700nIr.LJFF)) {
                    this.LIZ.LIZ(false, "tryApplyBindSticker", sticker);
                    for (C1433760nIx c1433760nIx : defaultValueConfig) {
                        C1433700nIr c1433700nIr2 = this.LIZ;
                        String tag = c1433760nIx.LIZ();
                        float fLIZIZ = c1433760nIx.LIZIZ();
                        c1433700nIr2.getClass();
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        List<String> list = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(c1433700nIr2.LIZ).LIZ().LLLZIL(c1433700nIr2.LIZIZ, sticker2, tag, fLIZIZ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                    }
                    C1433700nIr c1433700nIr3 = this.LIZ;
                    String str = resourceID;
                    c1433700nIr3.getClass();
                    C1433700nIr.LJ(0, str, "关联运镜应用成功");
                    return;
                }
                C1433700nIr c1433700nIr4 = this.LIZ;
                String str2 = resourceID;
                c1433700nIr4.getClass();
                C1433700nIr.LJ(5, str2, "当前运镜关联状态失效");
            }
        });
    }

    public static void LJ(int i, String str, String str2) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_MV_BIND_STICKER_APPLY, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(str, "resourceID");
        c944660aa5LIZJ.LJIIIIZZ(str2, "msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJFF(int i, String str, String str2) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_MV_BIND_STICKER_REMOVE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(str, "resourceID");
        c944660aa5LIZJ.LJIIIIZZ(str2, "msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
