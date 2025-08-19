package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.utils.DanmakuCacheProviders;
import com.bytedance.android.livesdk.interactivity.zdanmaku.attributes.DanmakuType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.render.canvas.template.SnapType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600170rdM extends AbstractC1601670rfm<C1594030rTS> {
    public final BarrageWidgetContext LIZ;
    public final C1599060rbZ LIZIZ;

    @Override // X.AbstractC1601670rfm
    public final List LIZIZ(C1594030rTS data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return CollectionsKt__CollectionsJVMKt.listOf(new C1601590rfe(data, this.LIZIZ));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rbZ] */
    public C1600170rdM(final View templateView, final BarrageWidgetContext barrageWidgetContext) {
        Intrinsics.checkNotNullParameter(templateView, "templateView");
        this.LIZ = barrageWidgetContext;
        this.LIZIZ = new AbstractC1601810rg0<C1594030rTS, View>(templateView, barrageWidgetContext) { // from class: X.0rbZ
            public final BarrageWidgetContext LJ;
            public final LinearLayout LJFF;
            public final LinearLayout LJI;
            public final TextView LJII;
            public final ImageView LJIIIIZZ;
            public final LinearLayout LJIIIZ;
            public final TextView LJIIJ;
            public final ImageView LJIIJJI;
            public final LinearLayout LJIIL;
            public final LinearLayout LJIILIIL;
            public boolean LJIILJJIL;
            public int LJIILL;
            public List<ChatItem> LJIILLIIL;
            public ChatItem LJIIZILJ;
            public float LJIJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(templateView, DanmakuCacheProviders.LIZ, SnapType.Bitmap, 8);
                Intrinsics.checkNotNullParameter(templateView, "itemView");
                this.LJ = barrageWidgetContext;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.c6m);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJFF = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.e0c);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.LJI = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.kqm);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.LJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.kql);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.LJIIIIZZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id.e2t);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                this.LJIIIZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_q_res_0x7f0ac49e);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                this.LJIIJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_p_res_0x7f0ac49d);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                this.LJIIJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_t_res_0x7f0ac4a1);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                this.LJIIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(templateView, R.id._3_u_res_0x7f0ac4a2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                this.LJIILIIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                this.LJIJ = 1.0f;
            }

            @Override // X.InterfaceC1601690rfo
            public final void LIZIZ(RenderEntity entity, Object obj) {
                InterfaceC1591810rPs roomDataContext;
                boolean z;
                List<ChatItem> mutableList;
                int size;
                float fFloatValue;
                Float f;
                List<ChatItem> list;
                C1599510rcI c1599510rcI;
                float alpha;
                C1594030rTS data = (C1594030rTS) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(entity, "entity");
                if (this.LJ != null) {
                    try {
                        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        ChatItem chatItem = null;
                        if (iRoomContextService == null) {
                            roomDataContext = null;
                        } else {
                            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
                        }
                        if (C06AH.LIZ().LIZLLL() && roomDataContext != null && Intrinsics.areEqual(roomDataContext.LLFZ(), Boolean.TRUE) && Intrinsics.areEqual(roomDataContext.LJJJJZI(), Boolean.FALSE) && (c1599510rcI = (C1599510rcI) entity.LJ(C1599510rcI.class)) != null) {
                            BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
                            if (barrageSettingLIZ != null) {
                                alpha = barrageSettingLIZ.getAlpha();
                            } else {
                                alpha = 75.0f;
                            }
                            c1599510rcI.a = (int) (c1599510rcI.a * (alpha / 100.0f));
                        }
                        ChatCarnivalMessage value = this.LJ.gs().getValue();
                        if (value != null && value.q == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LJIILJJIL = z;
                        this.LJIILL = data.b;
                        ChatCarnivalMessage value2 = this.LJ.gs().getValue();
                        if (value2 != null && (list = value2.n) != null) {
                            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                        } else {
                            mutableList = null;
                        }
                        this.LJIILLIIL = mutableList;
                        if (mutableList == null) {
                            size = 0;
                        } else {
                            size = mutableList.size();
                        }
                        int i = this.LJIILL;
                        if (i < size) {
                            List<ChatItem> list2 = this.LJIILLIIL;
                            if (list2 != null) {
                                chatItem = list2.get(i);
                            }
                            this.LJIIZILJ = chatItem;
                            this.LJIJ = this.LJ.cl1().getValue().floatValue();
                            C1600430rdm c1600430rdm = (C1600430rdm) entity.LJ(C1600430rdm.class);
                            if (c1600430rdm != null && (f = c1600430rdm.a) != null) {
                                fFloatValue = f.floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                            this.LJIJ *= fFloatValue;
                            if (this.LJIILJJIL) {
                                this.LJI.setVisibility(8);
                                this.LJIIIZ.setVisibility(0);
                                LIZLLL(this.LJIIJ, this.LJIIJJI, this.LJIILJJIL, data);
                            } else {
                                this.LJIIIZ.setVisibility(8);
                                this.LJI.setVisibility(0);
                                LIZLLL(this.LJII, this.LJIIIIZZ, this.LJIILJJIL, data);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.bin.car8", "bi", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("CARNIVAL_MESSAGE", "bind danmaku error");
                    }
                }
            }

            public final void LIZLLL(TextView textView, ImageView imageView, boolean z, C1594030rTS c1594030rTS) {
                float f;
                float f2;
                float f3;
                byte[] ninePatchChunk;
                String str;
                this.LJFF.setBackground(null);
                Boolean bool = C1593980rTN.LIZ;
                c1594030rTS.isSelfSendFake();
                textView.setText(C1593980rTN.LIZIZ(c1594030rTS, textView.getTextSize(), z));
                ChatItem chatItem = this.LJIIZILJ;
                float f4 = 20.0f;
                if (chatItem != null) {
                    f = chatItem.c;
                } else {
                    f = 20.0f;
                }
                textView.setTextSize(0, C1621630sBy.LIZJ(f * this.LJIJ));
                try {
                    ChatItem chatItem2 = this.LJIIZILJ;
                    if (chatItem2 == null || (str = chatItem2.d) == null) {
                        str = "#FFFFFF";
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.bin.car8", "biinn", "java/lang/Exception", ProfileManager.VERSION);
                    textView.setTextColor(-1);
                }
                textView.setTypeface(Typeface.DEFAULT);
                if (!c1594030rTS.isSelfSendFake()) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                    ChatItem chatItem3 = this.LJIIZILJ;
                    if (chatItem3 != null) {
                        f4 = chatItem3.b;
                    }
                    float f5 = f4 * this.LJIJ;
                    Bitmap bitmap = c1594030rTS.c;
                    if (bitmap != null) {
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.height = C1621630sBy.LIZJ(f5);
                        layoutParams.width = C1621630sBy.LIZJ(f5);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        imageView.setImageBitmap(bitmap);
                    }
                }
                Bitmap bitmap2 = c1594030rTS.d;
                if (z) {
                    ChatItem chatItem4 = this.LJIIZILJ;
                    if (chatItem4 != null) {
                        f3 = chatItem4.f;
                    } else {
                        f3 = 36.0f;
                    }
                    int iLIZJ = C1621630sBy.LIZJ(f3);
                    if (bitmap2 != null && (ninePatchChunk = bitmap2.getNinePatchChunk()) != null) {
                        Rect rectLJIIIIZZ = LiveImageUtils.LJIIIIZZ(ninePatchChunk);
                        iLIZJ -= rectLJIIIIZZ.bottom + rectLJIIIIZZ.top;
                    }
                    int i = (int) (iLIZJ * this.LJIJ);
                    ViewGroup.LayoutParams layoutParams2 = this.LJIIIZ.getLayoutParams();
                    layoutParams2.height = i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIIZ, layoutParams2);
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    this.LJIILIIL.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth = this.LJIILIIL.getMeasuredWidth();
                    int measuredHeight = this.LJIILIIL.getMeasuredHeight();
                    ViewGroup.LayoutParams layoutParams3 = this.LJIIL.getLayoutParams();
                    layoutParams3.width = measuredHeight;
                    layoutParams3.height = measuredHeight;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIL, layoutParams3);
                    float f6 = measuredWidth * 0.5f;
                    this.LJIIL.setPivotX(f6);
                    this.LJIIL.setPivotY(f6);
                    this.LJIIIZ.setPadding(0, (this.LJIIIZ.getHeight() - this.LJIILIIL.getWidth()) / 2, 0, 0);
                }
                if (C1621630sBy.LJIJI() != null) {
                    f2 = C1621630sBy.LJIJI().getDisplayMetrics().density / 3.0f;
                } else {
                    f2 = 1.0f;
                }
                float f7 = f2 * this.LJIJ;
                if (bitmap2 != null) {
                    NinePatchDrawable ninePatchDrawableLJII = LiveImageUtils.LJII(bitmap2, f7);
                    Intrinsics.checkNotNullExpressionValue(ninePatchDrawableLJII, "getNinePatchDrawableWithScaleFixed(...)");
                    C1621630sBy.LJJIJIIJI(this.LJFF, ninePatchDrawableLJII);
                }
            }
        };
    }

    @Override // X.AbstractC1601670rfm
    public final void LIZ(RenderEntity entity, C1594030rTS c1594030rTS) {
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value;
        int size;
        int size2;
        long jLongValue;
        long jLongValue2;
        C1594030rTS data = c1594030rTS;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(data, "data");
        entity.LIZIZ(DanmakuType.Carnival);
        entity.LIZ(C1601550rfa.class, new C1601550rfa(0));
        entity.LIZ(C1600580re1.class, new C1600580re1(data.getScore()));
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
                float f = jLongValue / 100.0f;
                List<Long> list4 = value.v;
                if (list4 != null) {
                    jLongValue2 = list4.get(iRandom).longValue();
                } else {
                    jLongValue2 = 0;
                }
                entity.LIZ(C1599510rcI.class, new C1599510rcI((int) (255 * f)));
                entity.LIZ(C1600430rdm.class, new C1600430rdm(Float.valueOf(f), Integer.valueOf((int) jLongValue2), null, null, 0, 28));
            }
        }
    }
}
