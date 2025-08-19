package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.message.model.IOrderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Pt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C663160Pt1 extends AbstractC663910PuE<C664550PvG> implements InterfaceC663270PtC, InterfaceC663280PtD, InterfaceC665060Pw5 {
    public final InterfaceC664370Puy e;
    public final int f;
    public final SeatAnimEngineWrapper g;
    public final C667760Q1b h;
    public C664550PvG i;
    public SeatAnimationView j;
    public int k;

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC663290PtE
    public int LJIILIIL() {
        return R.layout.__res_0x7f0d3e06;
    }

    @Override // X.AbstractC663290PtE
    public String LJIILL() {
        return "MultiLinkMicSeatAnimLayer";
    }

    @Override // X.InterfaceC663280PtD
    public final void LJII() {
        C664680PvT c664680PvTLLJILJILJ;
        InterfaceC664370Puy interfaceC664370Puy = this.e;
        if (interfaceC664370Puy != null && (c664680PvTLLJILJILJ = interfaceC664370Puy.LLJILJILJ(this.k)) != null) {
            c664680PvTLLJILJILJ.LJII();
        }
    }

    @Override // X.InterfaceC663280PtD
    public final void LJIIIIZZ() {
        C664680PvT c664680PvTLLJILJILJ;
        InterfaceC664370Puy interfaceC664370Puy = this.e;
        if (interfaceC664370Puy != null && (c664680PvTLLJILJILJ = interfaceC664370Puy.LLJILJILJ(this.k)) != null) {
            c664680PvTLLJILJILJ.LJIIIIZZ();
        }
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C664550PvG c664550PvG = this.i;
        if (c664550PvG != null) {
            return c664550PvG.LIZJ;
        }
        return null;
    }

    public void LJJ() {
        TimonTransmit.android_view_View_post(LJJIFFI(), new Runnable() { // from class: X.0Pmq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJIIJJI;
                C664680PvT c664680PvTLLJILJILJ;
                C664680PvT c664680PvTLLJILJILJ2;
                C663160Pt1 c663160Pt1 = this.a;
                InterfaceC664370Puy interfaceC664370Puy = c663160Pt1.e;
                View viewLJIIJJI2 = null;
                if (interfaceC664370Puy != null && (c664680PvTLLJILJILJ2 = interfaceC664370Puy.LLJILJILJ(c663160Pt1.k)) != null) {
                    viewLJIIJJI = c664680PvTLLJILJILJ2.LJIIJJI(R.id._0_v_res_0x7f0ab16b);
                } else {
                    viewLJIIJJI = null;
                }
                ImageView imageView = (ImageView) viewLJIIJJI;
                if (imageView != null) {
                    this.a.LJJIFFI().setGuestAvatar(imageView);
                }
                C663160Pt1 c663160Pt12 = this.a;
                InterfaceC664370Puy interfaceC664370Puy2 = c663160Pt12.e;
                if (interfaceC664370Puy2 != null && (c664680PvTLLJILJILJ = interfaceC664370Puy2.LLJILJILJ(c663160Pt12.k)) != null) {
                    viewLJIIJJI2 = c664680PvTLLJILJILJ.LJIIJJI(R.id._0_c_res_0x7f0ab180);
                }
                TextView textView = (TextView) viewLJIIJJI2;
                if (textView != null) {
                    this.a.LJJIFFI().setGuestName(textView);
                }
            }
        });
    }

    public final SeatAnimationView LJJIFFI() {
        SeatAnimationView seatAnimationView = this.j;
        if (seatAnimationView != null) {
            return seatAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animationView");
        return null;
    }

    public boolean LJJI() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        C664550PvG c664550PvG = this.i;
        boolean z = false;
        if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && iLinkPlayerInfoBridge.isEnlarged()) {
            z = true;
        }
        return !z;
    }

    public void onEmojiAnimEvent(AbstractC659210Pme event) {
        C664680PvT c664680PvTLLJILJILJ;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC664370Puy interfaceC664370Puy = this.e;
        if (interfaceC664370Puy != null && (c664680PvTLLJILJILJ = interfaceC664370Puy.LLJILJILJ(this.k)) != null) {
            c664680PvTLLJILJILJ.onEmojiAnimEvent(event);
        }
    }

    @Override // X.InterfaceC665060Pw5
    public final void LJ(C307220BuH event) {
        SeatAnimManager seatAnimManager;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(event, "event");
        SeatAnimEngineWrapper seatAnimEngineWrapper = this.g;
        if (seatAnimEngineWrapper != null && (seatAnimManager = seatAnimEngineWrapper.d) != null) {
            if (event instanceof C665310PwU) {
                C665310PwU c665310PwU = (C665310PwU) event;
                String str = c665310PwU.LIZ;
                Map<String, SeatAnimationView> map = seatAnimManager.LIZIZ;
                str.toString();
                SeatAnimationView seatAnimationView = (SeatAnimationView) ((LinkedHashMap) map).get(str);
                if (seatAnimationView != null) {
                    seatAnimationView.LJ(c665310PwU);
                    return;
                } else {
                    if (!c665310PwU.LJIIIIZZ || (function0 = c665310PwU.LJI) == null) {
                        return;
                    }
                    function0.invoke();
                    return;
                }
            }
            if (!(event instanceof C663210Pt6)) {
                return;
            }
            C663210Pt6 c663210Pt6 = (C663210Pt6) event;
            String strLIZJ = c663210Pt6.LIZ.LIZJ();
            Map<String, SeatAnimationView> map2 = seatAnimManager.LIZIZ;
            strLIZJ.toString();
            SeatAnimationView seatAnimationView2 = (SeatAnimationView) ((LinkedHashMap) map2).get(strLIZJ);
            if (seatAnimationView2 == null) {
                return;
            }
            seatAnimationView2.LJ(c663210Pt6);
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        List<Integer> list;
        boolean zBooleanValue;
        boolean z;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        final Integer numValueOf = null;
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            list = c0c5mLJJIII2.LIZIZ;
        } else {
            list = null;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c0c5mLJJIII.LIZJ);
        }
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        int iLJIIIIZZ = 0;
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
        MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_LARGE;
        if (micSeatSceneLJIIZILJ == micSeatScene) {
            z = true;
        } else {
            z = false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.xjm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SeatAnimationView seatAnimationView = (SeatAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(seatAnimationView, "<set-?>");
        this.j = seatAnimationView;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 24) {
            zBooleanValue = false;
        }
        if (LJIIZILJ() != MicSeatScene.AUDIO_LINK && LJIIZILJ() != MicSeatScene.AUDIO_LINK_ANCHOR && LJIIZILJ() != micSeatScene && LJIIZILJ() != MicSeatScene.AUDIO_LINK_C_POSITION && LJIIZILJ() != MicSeatScene.AUDIO_LINK_C_POSITION_V2 && LJIIZILJ() != MicSeatScene.AUDIO_LINK_HAMLET_AVATAR_C_POSITION && LJIIZILJ() != MicSeatScene.AUDIO_LINK_HEAD_RADIO) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJIFFI(), new ConstraintLayout.LayoutParams(-1, -1));
            if (LJIIZILJ() == micSeatScene) {
                iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070e08);
            }
            LJJIFFI().LIZIZ(this.f, LJIIZILJ(), z, zBooleanValue, list, iLJIIIIZZ, iLJIIIIZZ);
        } else {
            final boolean z2 = z;
            final boolean z3 = zBooleanValue;
            final List<Integer> list2 = list;
            TimonTransmit.android_view_View_post(LJJIFFI(), new Runnable(z2, z3, list2, numValueOf) { // from class: X.0Pt2
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ List<Integer> d;

                @Override // java.lang.Runnable
                public final void run() {
                    int width = this.a.LJJIFFI().getWidth();
                    SeatAnimationView seatAnimationViewLJJIFFI = this.a.LJJIFFI();
                    C663160Pt1 c663160Pt1 = this.a;
                    seatAnimationViewLJJIFFI.LIZIZ(c663160Pt1.f, c663160Pt1.LJIIZILJ(), this.b, this.c, this.d, width, width);
                }
            });
        }
        SeatAnimationView seatAnimationViewLJJIFFI = LJJIFFI();
        if (seatAnimationViewLJJIFFI != null) {
            TimonTransmit.android_view_View_post(seatAnimationViewLJJIFFI, new Runnable() { // from class: X.0Psy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SeatAnimationView seatAnimationViewLJJIFFI2;
                    SeatAnimationView seatAnimationViewLJJIFFI3 = this.a.LJJIFFI();
                    if (seatAnimationViewLJJIFFI3 != null) {
                        seatAnimationViewLJJIFFI3.setLinkSucCallback(this.a);
                    }
                    SeatAnimationView seatAnimationViewLJJIFFI4 = this.a.LJJIFFI();
                    if (seatAnimationViewLJJIFFI4 != null) {
                        seatAnimationViewLJJIFFI4.setEmojiCallback(this.a);
                    }
                    C663160Pt1 c663160Pt1 = this.a;
                    if (c663160Pt1.h != null && (seatAnimationViewLJJIFFI2 = c663160Pt1.LJJIFFI()) != null) {
                        seatAnimationViewLJJIFFI2.setTaskChain(this.a.h);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b1  */
    @Override // X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.Object r19, int r20) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C663160Pt1.LIZIZ(java.lang.Object, int):void");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        SeatAnimEngineWrapper seatAnimEngineWrapper;
        IOrderInfo iOrderInfo;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        for (String str : payload.keySet()) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -715388833) {
                    if (iHashCode != -703589172) {
                        if (iHashCode == 577182853 && str.equals("payload_key_ktv_business_update") && (seatAnimEngineWrapper = this.g) != null) {
                            C315250CHg c315250CHg = itemData.LJIILL;
                            if (c315250CHg != null) {
                                iOrderInfo = c315250CHg.LIZ;
                            } else {
                                iOrderInfo = null;
                            }
                            SeatAnimManager seatAnimManager = seatAnimEngineWrapper.d;
                            if (seatAnimManager != null) {
                                seatAnimManager.LIZLLL(iOrderInfo);
                            }
                        }
                    } else if (str.equals("payload_key_user_position")) {
                        TimonTransmit.android_view_View_post(LJJIFFI(), new RunnableC663120Psx(this, i));
                    }
                } else if (str.equals("payload_key_is_c_position_update")) {
                    TimonTransmit.android_view_View_post(LJJIFFI(), new RunnableC663120Psx(this, i));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663160Pt1(InterfaceC664370Puy interfaceC664370Puy, int i, SeatAnimEngineWrapper seatAnimEngineWrapper, MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        super(scene, interfaceC664060PuT);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.e = interfaceC664370Puy;
        this.f = i;
        this.g = seatAnimEngineWrapper;
        this.h = null;
    }
}
