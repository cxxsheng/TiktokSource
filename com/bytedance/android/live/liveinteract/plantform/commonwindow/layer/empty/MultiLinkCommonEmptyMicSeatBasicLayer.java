package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty;

import O.O;
import X.C05F3;
import X.C0C3A;
import X.C0C7H;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1HWJ;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311330C2e;
import X.C311630C3i;
import X.C311770C3w;
import X.C662760PsN;
import X.C663070Pss;
import X.C666550PyU;
import X.C666560PyV;
import X.C666900Pz3;
import X.InterfaceC1162204Zt;
import X.InterfaceC308290Bw0;
import X.InterfaceC308780Bwn;
import X.InterfaceC664060PuT;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class MultiLinkCommonEmptyMicSeatBasicLayer extends C666550PyU {
    public final LinkWindowLayoutConfig p;
    public final int q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f5919t;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3df3;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkCommonEmptyMicSeatBasicLayer";
    }

    public final LinkWindowLayoutConfig LJJIIZI() {
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = LJIILJJIL();
        if (interfaceC664060PuTLJIILJJIL == null || (linkWindowLayoutConfig = interfaceC664060PuTLJIILJJIL.getLinkWindowLayoutConfig()) == null) {
            return this.p;
        }
        return linkWindowLayoutConfig;
    }

    public final boolean LJJIJ() {
        return Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
    }

    @Override // X.C666550PyU
    public final void LJJ() {
        C666560PyV c666560PyV;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (LJIIL() != 1 && LJIIL() != 9 && !C666900Pz3.LIZIZ(LJIIL())) {
            if (LJIIL() == 5) {
                C666560PyV c666560PyV2 = this.i;
                if (c666560PyV2 != null) {
                    c666560PyV2.LIZJ.setTextSize(1, 8.0f);
                }
                C666560PyV c666560PyV3 = this.i;
                if (c666560PyV3 != null) {
                    int iLIZJ = C1621630sBy.LIZJ(16.0f);
                    int iLIZJ2 = C1621630sBy.LIZJ(16.0f);
                    ViewGroup.LayoutParams layoutParams = c666560PyV3.LIZIZ.getLayoutParams();
                    layoutParams.width = iLIZJ;
                    layoutParams.height = iLIZJ2;
                }
                if (LJJIIZI().LJIJJ() == 112 && (c666560PyV = this.i) != null) {
                    ViewGroup.LayoutParams layoutParams2 = c666560PyV.LIZJ.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c666560PyV.LIZJ, marginLayoutParams);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C666560PyV c666560PyV4 = this.i;
        if (c666560PyV4 != null) {
            c666560PyV4.LIZJ.setTextSize(2, 6.0f);
        }
        C666560PyV c666560PyV5 = this.i;
        if (c666560PyV5 == null) {
            return;
        }
        int iLIZJ3 = C1621630sBy.LIZJ(16.0f);
        int iLIZJ4 = C1621630sBy.LIZJ(16.0f);
        ViewGroup.LayoutParams layoutParams3 = c666560PyV5.LIZIZ.getLayoutParams();
        layoutParams3.width = iLIZJ3;
        layoutParams3.height = iLIZJ4;
    }

    @Override // X.C666550PyU
    public final void LJJIII() {
        String colorMicText;
        String colorMicText2;
        ImageView imageView;
        C666560PyV c666560PyV = this.i;
        if (c666560PyV != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1AFFFFFF");
            c666560PyV.LJIIJ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            if (c666560PyV.LIZ() && (imageView = c666560PyV.LIZLLL) != null) {
                imageView.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
        }
        View view = this.g;
        String colorMicText3 = null;
        if (view != null) {
            view.setBackground(null);
        }
        IVoiceLiveTheme iVoiceLiveThemeLJIJI = LJIJI();
        C666560PyV c666560PyV2 = this.i;
        if (c666560PyV2 != null) {
            c666560PyV2.LJ(R.drawable.__res_0x7f086c58);
        }
        if (iVoiceLiveThemeLJIJI != null) {
            C666560PyV c666560PyV3 = this.i;
            if (c666560PyV3 != null) {
                c666560PyV3.LJI(iVoiceLiveThemeLJIJI);
            }
            if (iVoiceLiveThemeLJIJI != null && (colorMicText = iVoiceLiveThemeLJIJI.getColorMicText()) != null && colorMicText.length() > 0) {
                try {
                    TextView textView = this.h;
                    if (textView != null) {
                        if (iVoiceLiveThemeLJIJI == null) {
                            colorMicText2 = null;
                        } else {
                            colorMicText2 = iVoiceLiveThemeLJIJI.getColorMicText();
                        }
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorMicText2));
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.emp.mul118", "hantheui", "java/lang/Exception", ProfileManager.VERSION);
                    if (iVoiceLiveThemeLJIJI != null) {
                        colorMicText3 = iVoiceLiveThemeLJIJI.getColorMicText();
                    }
                    ALogger.e("CommonEmptyMultiLinkMicSeatBasicLayer", O.C("set color mic failed, color is ", colorMicText3));
                    return;
                }
            }
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#87FFFFFF"));
        }
    }

    public final void LJJIJIIJI() {
        int i;
        String strLIZJ;
        View view = this.k;
        if (view == null || view.getVisibility() != 0) {
            UIUtils.setViewVisibility(this.k, 0);
            C0C7H.LJIIJ().getClass();
        }
        C663070Pss c663070Pss = this.e;
        if (c663070Pss != null && !c663070Pss.LJI()) {
            C307130Bu8.e.getClass();
            if (!C307120Bu7.LJII()) {
                C306480Bt5.h.getClass();
                InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
                if (interfaceC308290Bw0LIZJ == null || !interfaceC308290Bw0LIZJ.LLLLIL()) {
                    if (LJJIJ()) {
                        i = this.q;
                    } else {
                        i = this.r;
                    }
                    String strLJJIII = C1621630sBy.LJJIII(i);
                    C666560PyV c666560PyV = this.i;
                    if (c666560PyV != null) {
                        c666560PyV.LJII(strLJJIII);
                    }
                    C666560PyV c666560PyV2 = this.i;
                    if (c666560PyV2 != null && (strLIZJ = c666560PyV2.LIZJ()) != null) {
                        LiveAccessibilityHelper.LIZIZ(LJIILLIIL(), strLIZJ, true);
                    }
                }
            }
        }
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.add(Observable.timer(C0Q6W.LJJJJZ() * 1000, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 202), 89)));
        }
    }

    @Override // X.C666550PyU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        if (!LJJIJ() && LJJIIZI().LJIJJ() == 7) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJJIZ(-1);
        }
    }

    public final void LJJIJIIJIL(boolean z) {
        String strLIZJ;
        UIUtils.setViewVisibility(this.k, 4);
        C663070Pss c663070Pss = this.e;
        if (c663070Pss != null && !c663070Pss.LJI()) {
            C307130Bu8.e.getClass();
            if (!C307120Bu7.LJII()) {
                C306480Bt5.h.getClass();
                InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
                if (interfaceC308290Bw0LIZJ != null && interfaceC308290Bw0LIZJ.LLLLIL()) {
                    return;
                }
                LJJIJ();
                String strLJJIII = C1621630sBy.LJJIII(this.q);
                C666560PyV c666560PyV = this.i;
                if (c666560PyV != null) {
                    c666560PyV.LJII(strLJJIII);
                }
                C666560PyV c666560PyV2 = this.i;
                if (c666560PyV2 == null || (strLIZJ = c666560PyV2.LIZJ()) == null) {
                    return;
                }
                LiveAccessibilityHelper.LIZIZ(LJIILLIIL(), strLIZJ, true);
            }
        }
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((C663070Pss) obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C666550PyU
    /* renamed from: LJJIIJ */
    public final void LIZIZ(C663070Pss itemData, int i) {
        int i2;
        int i3;
        int iIntValue;
        String strLIZJ;
        SelfDisciplineContext selfDisciplineContextLIZLLL;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        String value;
        C666560PyV c666560PyV;
        C666560PyV c666560PyV2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(itemData, i);
        if (LJIIL() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 201)));
        }
        if (LJJIJ()) {
            if (C0C3A.LIZJ()) {
                TextView textView = this.h;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                C666560PyV c666560PyV3 = this.i;
                if (c666560PyV3 != null) {
                    c666560PyV3.LJFF(0);
                }
            } else if (LJJIIZI().LJIJJ() == 15) {
                TextView textView2 = this.h;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                C666560PyV c666560PyV4 = this.i;
                if (c666560PyV4 != null) {
                    c666560PyV4.LJFF(0);
                }
            } else {
                int iLJIJJ = LJJIIZI().LJIJJ();
                if (iLJIJJ != 9 && iLJIJJ != 1 && iLJIJJ != 6 && LJJIIZI().LJIJJ() != 112 && LJJIIZI().LJIJJ() != 29) {
                    if (C311630C3i.LJ(LJJIIZI().LJIJJ())) {
                        TextView textView3 = this.h;
                        if (textView3 != null) {
                            textView3.setVisibility(0);
                        }
                        C666560PyV c666560PyV5 = this.i;
                        if (c666560PyV5 != null) {
                            c666560PyV5.LJFF(8);
                        }
                    } else {
                        TextView textView4 = this.h;
                        if (textView4 != null) {
                            textView4.setText(String.valueOf(itemData.LIZIZ() + 1));
                        }
                        TextView textView5 = this.h;
                        if (textView5 != null) {
                            textView5.setVisibility(0);
                        }
                        C666560PyV c666560PyV6 = this.i;
                        if (c666560PyV6 != null) {
                            c666560PyV6.LJFF(8);
                        }
                    }
                } else {
                    TextView textView6 = this.h;
                    if (textView6 != null) {
                        textView6.setText(String.valueOf(itemData.LIZIZ()));
                    }
                    TextView textView7 = this.h;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                    C666560PyV c666560PyV7 = this.i;
                    if (c666560PyV7 != null) {
                        c666560PyV7.LJFF(8);
                    }
                }
            }
            C666560PyV c666560PyV8 = this.i;
            if (c666560PyV8 != null) {
                c666560PyV8.LJII(C1621630sBy.LJJIII(this.q));
            }
        } else {
            TextView textView8 = this.h;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            C666560PyV c666560PyV9 = this.i;
            if (c666560PyV9 != null) {
                c666560PyV9.LJ(R.drawable.__res_0x7f086c58);
            }
            C666560PyV c666560PyV10 = this.i;
            if (c666560PyV10 != null) {
                c666560PyV10.LJFF(0);
            }
            if (C311630C3i.LJ(LJJIIZI().LJIJJ())) {
                if (!C311770C3w.LIZ(LJJIIZI().LJIJJ(), Integer.valueOf(i))) {
                    TextView textView9 = this.h;
                    if (textView9 != null) {
                        textView9.setText(String.valueOf(itemData.LIZIZ()));
                    }
                    TextView textView10 = this.h;
                    if (textView10 != null) {
                        textView10.setVisibility(0);
                    }
                    C666560PyV c666560PyV11 = this.i;
                    if (c666560PyV11 != null) {
                        c666560PyV11.LJFF(8);
                    }
                }
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && 2 == num.intValue()) {
                i2 = this.r;
            } else {
                i2 = this.s;
            }
            String strLJJIII = C1621630sBy.LJJIII(i2);
            C666560PyV c666560PyV12 = this.i;
            if (c666560PyV12 != null) {
                c666560PyV12.LJII(strLJJIII);
            }
        }
        if (!LJJIJ() && itemData.LJI() && (c666560PyV2 = this.i) != null) {
            c666560PyV2.LJII(C1621630sBy.LJJIII(this.f5919t));
        }
        LJJIIZ();
        if (!LJJIJ()) {
            SelfDisciplineContext.i.getClass();
            if (C311330C2e.LJI() && (selfDisciplineContextLIZLLL = C311330C2e.LIZLLL()) != null && (interfaceC1162204ZtZk1 = selfDisciplineContextLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && (!StringsKt__StringsKt.isBlank(value)) && (c666560PyV = this.i) != null) {
                c666560PyV.LJII(value);
            }
        }
        if (itemData.LJIIIIZZ()) {
            if (!LJJIJ() && !itemData.LJII()) {
                C666560PyV c666560PyV13 = this.i;
                if (c666560PyV13 != null) {
                    c666560PyV13.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11b145));
                }
            } else {
                C666560PyV c666560PyV14 = this.i;
                if (c666560PyV14 != null) {
                    c666560PyV14.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11b144));
                }
            }
        }
        if (itemData.LJFF()) {
            LJJIJIIJI();
        }
        C666560PyV c666560PyV15 = this.i;
        if (c666560PyV15 != null && (strLIZJ = c666560PyV15.LIZJ()) != null) {
            LiveAccessibilityHelper.LIZIZ(LJIILLIIL(), i + C1621630sBy.LJJIII(R.string.__res_0x7f11a63c) + strLIZJ, true);
        }
        LJJIII();
        LJJII(false);
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null) {
            interfaceC308780BwnTeamFightService.LLIIIZ(this, SceneType.SCENE_VIDEO_TALKROOM);
        }
        if (C311630C3i.LJ(LJJIIZI().LJIJJ())) {
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            C311770C3w.LIZLLL(i, iIntValue, this);
        }
        if (C311630C3i.LJ(LJJIIZI().LJIJJ()) && LJIIL() != 0) {
            if (C311770C3w.LIZ(LJJIIZI().LJIJJ(), Integer.valueOf(i))) {
                C666560PyV c666560PyV16 = this.i;
                if (c666560PyV16 != null) {
                    c666560PyV16.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f08727a);
                    ImageView imageView = c666560PyV16.LIZLLL;
                    if (imageView != null) {
                        imageView.setBackgroundResource(R.drawable.__res_0x7f08727a);
                    }
                }
                C666560PyV c666560PyV17 = this.i;
                if (c666560PyV17 != null) {
                    c666560PyV17.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f119fa9));
                    return;
                }
                return;
            }
            C666560PyV c666560PyV18 = this.i;
            if (c666560PyV18 != null) {
                c666560PyV18.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f087279);
                ImageView imageView2 = c666560PyV18.LIZLLL;
                if (imageView2 != null) {
                    imageView2.setBackgroundResource(R.drawable.__res_0x7f087279);
                }
            }
            TextView textView11 = this.h;
            if (textView11 != null) {
                if (LJJIIZI().LJIJJ() == 51) {
                    i3 = (i % 2) + ((i / 4) * 2);
                } else {
                    i3 = i % 6;
                }
                textView11.setText(String.valueOf(i3 + 1));
            }
            C666560PyV c666560PyV19 = this.i;
            if (c666560PyV19 == null) {
                return;
            }
            c666560PyV19.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f119fab));
        }
    }

    @Override // X.C666550PyU, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C663070Pss) obj, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkCommonEmptyMicSeatBasicLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.p = layoutConfig;
        this.q = R.string.__res_0x7f11a41b;
        this.r = R.string.__res_0x7f11a41a;
        this.s = R.string.__res_0x7f11a425;
        this.f5919t = R.string.__res_0x7f11a41c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C666550PyU
    /* renamed from: LJJIIJZLJL */
    public final void LJIIIZ(C663070Pss itemData, int i, Bundle payload) {
        C666560PyV c666560PyV;
        int i2;
        Integer num;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        String value;
        C666560PyV c666560PyV2;
        C662760PsN c662760PsNLIZ;
        Integer numLJI;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        for (String str : payload.keySet()) {
            if (str != null) {
                IImageModel avatarThumb = null;
                switch (str.hashCode()) {
                    case 223389637:
                        if (str.equals("payload_key_friend_online_update") && (c662760PsNLIZ = itemData.LIZ()) != null && c662760PsNLIZ.LIZ != null && (numLJI = C309430Bxq.LJI()) != null && (numLJI.intValue() == 5 || numLJI.intValue() == 1 || numLJI.intValue() == 102 || numLJI.intValue() == 43 || numLJI.intValue() == 11 || numLJI.intValue() == 12 || numLJI.intValue() == 3)) {
                            C662760PsN friendOnlineInviteeInfo = itemData.LIZ();
                            Intrinsics.checkNotNull(friendOnlineInviteeInfo);
                            Intrinsics.checkNotNullParameter(friendOnlineInviteeInfo, "friendOnlineInviteeInfo");
                            ImageView imageView = this.l;
                            IBaseUser iBaseUser = friendOnlineInviteeInfo.LIZ;
                            if (iBaseUser != null) {
                                avatarThumb = iBaseUser.getAvatarThumb();
                            }
                            ImageUtil.LJIIL(imageView, avatarThumb);
                            this.f = friendOnlineInviteeInfo;
                            C1HWJ c1hwj = this.f1987m;
                            if (c1hwj != null) {
                                c1hwj.LIZJ();
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 817798352:
                        if (str.equals("payload_key_position_item_update")) {
                            LJJIIZ();
                            break;
                        } else {
                            break;
                        }
                    case 1052690544:
                        if (str.equals("payload_key_theme_update")) {
                            LJJIII();
                            break;
                        } else {
                            break;
                        }
                    case 1074297423:
                        if (str.equals("payload_key_interact_state_update")) {
                            if (!LJJIJ()) {
                                SelfDisciplineContext.i.getClass();
                                if (C311330C2e.LJI() && ((num = (Integer) C0C7H.LJIIJ().LIZIZ) == null || 2 != num.intValue())) {
                                    SelfDisciplineContext selfDisciplineContextLIZLLL = C311330C2e.LIZLLL();
                                    if (selfDisciplineContextLIZLLL != null && (interfaceC1162204ZtZk1 = selfDisciplineContextLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && (!StringsKt__StringsKt.isBlank(value)) && (c666560PyV2 = this.i) != null) {
                                        c666560PyV2.LJII(value);
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                            }
                            if (LJJIJ()) {
                                i2 = this.q;
                            } else if (itemData.LJI()) {
                                i2 = this.f5919t;
                            } else {
                                Integer num2 = (Integer) C0C7H.LJIIJ().LIZIZ;
                                if (num2 != null && num2.intValue() == 2) {
                                    i2 = this.r;
                                } else {
                                    i2 = this.s;
                                }
                            }
                            String strLJJIII = C1621630sBy.LJJIII(i2);
                            C666560PyV c666560PyV3 = this.i;
                            if (c666560PyV3 != null) {
                                c666560PyV3.LJII(strLJJIII);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                        break;
                    case 1486084776:
                        if (!str.equals("payload_key_dynamic_data_update_for_empty_info") || (c666560PyV = this.i) == null) {
                            break;
                        } else {
                            c666560PyV.LIZ = this.e;
                            c666560PyV.LJIIIIZZ();
                            break;
                        }
                        break;
                    case 1926167357:
                        if (!str.equals("payload_key_position_invite_guide_update") || !itemData.LJFF()) {
                            break;
                        } else {
                            LJJIJIIJI();
                            break;
                        }
                        break;
                }
            }
        }
        LJJII(false);
    }
}
