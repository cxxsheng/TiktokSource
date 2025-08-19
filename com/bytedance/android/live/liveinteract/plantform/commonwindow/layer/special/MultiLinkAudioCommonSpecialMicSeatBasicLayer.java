package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.special;

import X.C05F3;
import X.C1621630sBy;
import X.C294920BaR;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306630BtK;
import X.C307660Buz;
import X.C308510BwM;
import X.C309430Bxq;
import X.C663620Ptl;
import X.C663820Pu5;
import X.C666540PyT;
import X.C666560PyV;
import X.C666570PyW;
import X.C670250QAq;
import X.InterfaceC306190Bsc;
import X.InterfaceC664060PuT;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkAudioCommonSpecialMicSeatBasicLayer extends C666570PyW {
    public final LinkWindowLayoutConfig i;
    public View j;
    public PositionNameTv k;
    public C666560PyV l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f5920m;

    @Override // X.C666570PyW
    public final void LJJ() {
    }

    @Override // X.C666570PyW, X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C663620Ptl c663620Ptl = this.e;
        if (c663620Ptl != null) {
            return c663620Ptl.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        int i = C663820Pu5.LIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                return R.layout.__res_0x7f0d3de3;
            }
            return R.layout.__res_0x7f0d3ddb;
        }
        return R.layout.__res_0x7f0d3dda;
    }

    public final void LJJIII() {
        int i;
        LinkmicPositionItem linkmicPositionItem;
        PositionNameTv positionNameTv;
        int i2;
        List<Integer> listEmptyList;
        C663620Ptl c663620Ptl;
        boolean z = C666540PyT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateEmptySeatPositionName, isShowFromFullScreenAll = ");
        C663620Ptl c663620Ptl2 = this.e;
        int i3 = -1;
        if (c663620Ptl2 != null) {
            i = c663620Ptl2.LIZLLL;
        } else {
            i = -1;
        }
        sb.append(C670250QAq.LJFF(i));
        sb.append(", positionNameItem = ");
        C663620Ptl c663620Ptl3 = this.e;
        LinkmicPositionItem linkmicPositionItem2 = null;
        if (c663620Ptl3 != null) {
            linkmicPositionItem = c663620Ptl3.LJIIL;
        } else {
            linkmicPositionItem = null;
        }
        sb.append(linkmicPositionItem);
        sb.append(", positionNameTv = ");
        sb.append(this.k);
        boolean z2 = false;
        C666540PyT.LIZ("AudioSpecialLayer", StringBuilderCache.release(sb), false);
        C663620Ptl c663620Ptl4 = this.e;
        if (c663620Ptl4 != null) {
            i3 = c663620Ptl4.LIZLLL;
        }
        if (C670250QAq.LJFF(i3) && (positionNameTv = this.k) != null) {
            C663620Ptl c663620Ptl5 = this.e;
            if (c663620Ptl5 != null) {
                linkmicPositionItem2 = c663620Ptl5.LJIIL;
            }
            boolean zLIZLLL = C307660Buz.LIZLLL();
            C663620Ptl c663620Ptl6 = this.e;
            if (c663620Ptl6 != null) {
                i2 = c663620Ptl6.LJFF;
                listEmptyList = c663620Ptl6.LJI;
                if (listEmptyList == null) {
                }
                c663620Ptl = this.e;
                if (c663620Ptl != null && c663620Ptl.LIZLLL > 0) {
                    z2 = true;
                }
                PositionNameTv.LJIJJLI(positionNameTv, linkmicPositionItem2, zLIZLLL, i2, listEmptyList, z2);
            }
            i2 = 0;
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            c663620Ptl = this.e;
            if (c663620Ptl != null) {
                z2 = true;
            }
            PositionNameTv.LJIJJLI(positionNameTv, linkmicPositionItem2, zLIZLLL, i2, listEmptyList, z2);
        }
    }

    @Override // X.C666570PyW, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab1cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab154);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = new C666560PyV((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, null, 0, true);
    }

    public final void LJJII(C663620Ptl c663620Ptl) {
        String strLIZJ;
        Integer num;
        C666560PyV c666560PyV;
        if (LJIIZILJ() == MicSeatScene.AUDIO_LINK_LARGE) {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() && C308510BwM.LJI(null) && (num = this.f5920m) != null) {
                if (c663620Ptl.LJIILIIL) {
                    C666560PyV c666560PyV2 = this.l;
                    if (c666560PyV2 != null) {
                        c666560PyV2.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11b0e9));
                    }
                } else {
                    Intrinsics.checkNotNull(num);
                    int iLIZIZ = C308510BwM.LIZIZ(num.intValue());
                    if (iLIZIZ != 1) {
                        if (iLIZIZ == 2 && (c666560PyV = this.l) != null) {
                            c666560PyV.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a541));
                        }
                    } else {
                        C666560PyV c666560PyV3 = this.l;
                        if (c666560PyV3 != null) {
                            c666560PyV3.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a542));
                        }
                    }
                }
            } else if (!C307660Buz.LIZLLL() && C294920BaR.LIZ().LIZJ) {
                C666560PyV c666560PyV4 = this.l;
                if (c666560PyV4 != null) {
                    c666560PyV4.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41c));
                }
            } else if (!c663620Ptl.LJIILIIL && !C309430Bxq.LJJI()) {
                C666560PyV c666560PyV5 = this.l;
                if (c666560PyV5 != null) {
                    c666560PyV5.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a425));
                }
            } else {
                C666560PyV c666560PyV6 = this.l;
                if (c666560PyV6 != null) {
                    c666560PyV6.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a419));
                }
            }
        } else if (!C307660Buz.LIZLLL() && C294920BaR.LIZ().LIZJ) {
            C666560PyV c666560PyV7 = this.l;
            if (c666560PyV7 != null) {
                c666560PyV7.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41c));
            }
        } else if (c663620Ptl.LJIILIIL) {
            C666560PyV c666560PyV8 = this.l;
            if (c666560PyV8 != null) {
                c666560PyV8.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a41b));
            }
        } else {
            C306480Bt5.h.getClass();
            InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
            if (interfaceC306190BscLIZ != null && interfaceC306190BscLIZ.k3()) {
                C666560PyV c666560PyV9 = this.l;
                if (c666560PyV9 != null) {
                    c666560PyV9.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f1199bd));
                }
            } else {
                C666560PyV c666560PyV10 = this.l;
                if (c666560PyV10 != null) {
                    c666560PyV10.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a425));
                }
            }
        }
        C666560PyV c666560PyV11 = this.l;
        if (c666560PyV11 != null && (strLIZJ = c666560PyV11.LIZJ()) != null) {
            LiveAccessibilityHelper.LIZIZ(LJIILLIIL(), strLIZJ, true);
        }
    }

    @Override // X.C666570PyW, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((C663620Ptl) obj, i);
    }

    @Override // X.C666570PyW
    /* renamed from: LJJI */
    public final void LIZIZ(C663620Ptl itemData, int i) {
        TextView textView;
        ViewTreeObserver viewTreeObserver;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(itemData, i);
        this.f5920m = Integer.valueOf(i);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab152);
        this.k = (PositionNameTv) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bo_res_0x7f0ab204);
        if (LJIIL() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 207)));
        }
        LJJIII();
        if (C309430Bxq.LJJI()) {
            C666560PyV c666560PyV = this.l;
            if (c666560PyV != null) {
                c666560PyV.LJII(C1621630sBy.LJJIII(R.string.__res_0x7f11a419));
            }
            C666560PyV c666560PyV2 = this.l;
            if (c666560PyV2 != null && (strLIZJ = c666560PyV2.LIZJ()) != null) {
                LiveAccessibilityHelper.LIZIZ(LJIILLIIL(), strLIZJ, true);
            }
        } else {
            C666560PyV c666560PyV3 = this.l;
            if (c666560PyV3 != null) {
                c666560PyV3.LJFF(0);
            }
            LJJII(itemData);
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isVoiceMultiEnlargeSeat(this.i.LJIJJ(), i)) {
            View view = this.j;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PyZ
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        TextView textView2;
                        ViewTreeObserver viewTreeObserver2;
                        View view2 = this.a.j;
                        if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        View view3 = this.a.j;
                        if (view3 != null) {
                            int measuredWidth = view3.getMeasuredWidth();
                            C666560PyV c666560PyV4 = this.a.l;
                            if (c666560PyV4 != null && (textView2 = c666560PyV4.LIZJ) != null) {
                                textView2.setTranslationY(measuredWidth * (-0.1f));
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        C666560PyV c666560PyV4 = this.l;
        if (c666560PyV4 == null || (textView = c666560PyV4.LIZJ) == null) {
            return;
        }
        textView.setTranslationY(0.0f);
    }

    @Override // X.C666570PyW, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C663620Ptl) obj, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAudioCommonSpecialMicSeatBasicLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.i = layoutConfig;
    }

    @Override // X.C666570PyW
    /* renamed from: LJJIFFI */
    public final void LJIIIZ(C663620Ptl itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        this.f5920m = Integer.valueOf(i);
        for (String str : payload.keySet()) {
            if (Intrinsics.areEqual(str, "payload_key_position_item_update")) {
                LJJIII();
            } else if (Intrinsics.areEqual(str, "payload_key_interact_state_update")) {
                LJJII(itemData);
            }
        }
        LJJIII();
    }
}
