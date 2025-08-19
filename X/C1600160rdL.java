package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600160rdL extends AbstractC1601670rfm<C1599120rbf> {
    public final BarrageWidgetContext LIZ;
    public final C1599070rba LIZIZ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1599120rbf c1599120rbf) {
        C1599120rbf data = c1599120rbf;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZJ) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1601620rfh(data));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601590rfe(data, this.LIZIZ));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rba] */
    public C1600160rdL(final View templateView, final BarrageWidgetContext barrageWidgetContext) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        this.LIZ = barrageWidgetContext;
        this.LIZIZ = new AbstractC1601810rg0<C1599120rbf, View>(templateView, barrageWidgetContext) { // from class: X.0rba
            public final BarrageWidgetContext LJ;
            public final ImageView LJFF;
            public float LJI;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                this.LJ = barrageWidgetContext;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.bpk);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJFF = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.LJI = 1.0f;
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                InterfaceC1591810rPs roomDataContext;
                float fFloatValue;
                float f;
                EggItem eggItem;
                Float f2;
                C1599510rcI c1599510rcI;
                float alpha;
                C1599120rbf data = (C1599120rbf) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (this.LJ != null) {
                    try {
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        List<EggItem> list = null;
                        if (iRoomContextService == null) {
                            roomDataContext = null;
                        } else {
                            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
                        }
                        int size = 0;
                        if (C06AH.LIZ().LIZLLL() && roomDataContext != null && Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE) && Intrinsics.areEqual(roomDataContext.LJJJJZI(), Boolean.FALSE) && (c1599510rcI = (C1599510rcI) entity.LJ(C1599510rcI.class)) != null) {
                            BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
                            if (barrageSettingLIZ != null) {
                                alpha = barrageSettingLIZ.getAlpha();
                            } else {
                                alpha = 75.0f;
                            }
                            c1599510rcI.a = (int) (c1599510rcI.a * (alpha / 100.0f));
                        }
                        this.LJFF.setImageDrawable(null);
                        int i = data.LIZ;
                        ChatCarnivalMessage value = this.LJ.gs().getValue();
                        if (value != null && (list = value.o) != null) {
                            size = list.size();
                        }
                        if (i < size && i >= 0) {
                            this.LJI = this.LJ.cl1().getValue().floatValue();
                            C1600430rdm c1600430rdm = (C1600430rdm) entity.LJ(C1600430rdm.class);
                            if (c1600430rdm != null && (f2 = c1600430rdm.a) != null) {
                                fFloatValue = f2.floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                            this.LJI *= fFloatValue;
                            Bitmap bitmap = data.LJI;
                            if (bitmap != null) {
                                this.LJFF.setImageDrawable(new BitmapDrawable(bitmap));
                                ViewGroup.LayoutParams layoutParams = this.LJFF.getLayoutParams();
                                if (list == null || (eggItem = list.get(i)) == null) {
                                    f = 0.0f;
                                } else {
                                    f = eggItem.c;
                                }
                                layoutParams.height = (int) (this.LJI * C1621630sBy.LIZJ(f));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJFF, layoutParams);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.bin.car49", "bi", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("CARNIVAL_MESSAGE", "bind danmaku egg error");
                    }
                }
            }
        };
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1599120rbf c1599120rbf) {
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value;
        int size;
        int size2;
        float f;
        long jLongValue;
        C1599120rbf data = c1599120rbf;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.CarnivalEgg);
        int iLongValue = 0;
        entity.LIZ(C1601550rfa.class, new C1601550rfa(0));
        BarrageWidgetContext barrageWidgetContext = this.LIZ;
        if (barrageWidgetContext != null && (interfaceC1162704ZyGs = barrageWidgetContext.gs()) != null && (value = interfaceC1162704ZyGs.getValue()) != null) {
            List<Long> list = value.u;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            List<Long> list2 = value.v;
            if (list2 != null) {
                size2 = list2.size();
            } else {
                size2 = 0;
            }
            if (size != 0 && size2 != 0 && size2 == size) {
                int iRandom = RangesKt___RangesKt.random(RangesKt___RangesKt.until(0, size), Random.Default);
                List<Long> list3 = value.u;
                if (list3 != null) {
                    jLongValue = list3.get(iRandom).longValue();
                } else {
                    jLongValue = 100;
                }
                f = jLongValue / 100.0f;
                List<Long> list4 = value.v;
                if (list4 != null) {
                    iLongValue = (int) list4.get(iRandom).longValue();
                }
            } else {
                f = 1.0f;
            }
            entity.LIZ(C1599510rcI.class, new C1599510rcI((int) (255 * f)));
            if (data.LIZJ && data.LIZLLL) {
                entity.LIZ(C1600430rdm.class, new C1600430rdm(Float.valueOf(f), Integer.valueOf(iLongValue), Boolean.TRUE, null, 0, 24));
                entity.LJFF = 99;
            } else {
                entity.LIZ(C1600430rdm.class, new C1600430rdm(Float.valueOf(f), Integer.valueOf(iLongValue), null, null, 0, 28));
            }
        }
    }
}
