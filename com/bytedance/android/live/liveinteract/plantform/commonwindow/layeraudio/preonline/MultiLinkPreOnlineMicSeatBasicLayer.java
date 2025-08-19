package com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.preonline;

import X.AbstractC663290PtE;
import X.C05F3;
import X.C0C7H;
import X.C0CID;
import X.C1621630sBy;
import X.C294920BaR;
import X.C297820Bf7;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C663570Ptg;
import X.InterfaceC1698806eF;
import X.InterfaceC664060PuT;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class MultiLinkPreOnlineMicSeatBasicLayer extends AbstractC663290PtE<C663570Ptg> implements InterfaceC1698806eF<Integer> {
    public ImageView d;
    public TextView e;
    public PositionNameTv f;
    public View g;
    public C663570Ptg h;

    public void LJIJJLI() {
    }

    public void LJIL() {
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        C0C7H.LJIIJ().LJIIIZ(this);
    }

    public final void LJJI() {
        boolean zBooleanValue;
        LinkmicPositionItem linkmicPositionItem;
        int iIntValue;
        Integer numLJI;
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        boolean z = false;
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        PositionNameTv positionNameTv = this.f;
        if (positionNameTv != null) {
            C663570Ptg c663570Ptg = this.h;
            if (c663570Ptg != null) {
                linkmicPositionItem = c663570Ptg.LJIILIIL;
            } else {
                linkmicPositionItem = null;
            }
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue = numLJI2.intValue();
            } else {
                iIntValue = 0;
            }
            List playModes = CollectionsKt__CollectionsKt.emptyList();
            Intrinsics.checkNotNullParameter(playModes, "playModes");
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF() && PositionNameTv.LJJI(linkmicPositionItem)) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
            if (iIntValue == 25) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
            if (iIntValue == 29) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
            if (iIntValue == 30) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
            C307130Bu8.e.getClass();
            if (C307120Bu7.LJII() && linkmicPositionItem != null && linkmicPositionItem.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
                if (!C297820Bf7.LIZJ()) {
                    UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                    return;
                }
            } else if ((!C297820Bf7.LIZ() && !C297820Bf7.LIZIZ(iIntValue, playModes, false, false)) || linkmicPositionItem == null || ((positionNameTv.LJJIFFI() && !C308510BwM.LJI(null)) || PositionNameTv.LJJ(null) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 28))) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
                return;
            }
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            if (linkmicPositionItem != null && linkmicPositionItem.getPositionType() == LinkmicPositionItem.LinkmicPositionType.PERFORMER.ordinal()) {
                z = true;
            }
            positionNameTv.d = z;
            if ((zBooleanValue || zIsAdmin) && linkmicPositionItem.getVerifyStatus() == 1) {
                positionNameTv.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d75));
                UtilityKotlinExtentionsKt.LJIL(positionNameTv);
            } else if (!TextUtils.isEmpty(linkmicPositionItem.getActiveName())) {
                positionNameTv.setText(linkmicPositionItem.getActiveName());
                UtilityKotlinExtentionsKt.LJIL(positionNameTv);
            } else {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            }
            if (positionNameTv.getVisibility() != 0) {
                return;
            }
            if (positionNameTv.d) {
                positionNameTv.LJJIIJZLJL();
            } else {
                positionNameTv.LJJIIJ(PositionNameTv.e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1698806eF
    public final void onChanged(Integer num) {
        T t2 = C0C7H.LJIIJ().LIZIZ;
        Intrinsics.checkNotNullExpressionValue(t2, "getData(...)");
        LJJ(((Number) t2).intValue());
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_5_res_0x7f0ab14d);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1a__res_0x7f0ab1f3);
        this.f = (PositionNameTv) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bo_res_0x7f0ab204);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_9_res_0x7f0ab151);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab14f);
        C0C7H.LJIIJ().LJI(this);
    }

    public final void LJJ(int i) {
        TextView textView = this.e;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (i == 1) {
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f11b282);
            }
            TextView textView4 = this.e;
            if (textView4 != null) {
                textView4.setSelected(true);
            }
            LJIL();
            TextView textView5 = this.e;
            if (textView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 221)));
                return;
            }
            return;
        }
        if (C294920BaR.LIZ().LIZJ) {
            TextView textView6 = this.e;
            if (textView6 != null) {
                textView6.setText(R.string.__res_0x7f11a980);
            }
            TextView textView7 = this.e;
            if (textView7 != null) {
                textView7.setSelected(false);
            }
            LJIL();
            TextView textView8 = this.e;
            if (textView8 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 222)));
            return;
        }
        TextView textView9 = this.e;
        if (textView9 != null) {
            textView9.setSelected(false);
        }
        TextView textView10 = this.e;
        if (textView10 != null) {
            textView10.setText(R.string.__res_0x7f11b280);
        }
        LJIL();
        TextView textView11 = this.e;
        if (textView11 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView11, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 223)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkPreOnlineMicSeatBasicLayer(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C663570Ptg itemData, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.h = itemData;
        IBaseUser iBaseUser = itemData.LJIIJ;
        if (iBaseUser != null) {
            ImageView imageView = this.d;
            IImageModel avatarThumb = iBaseUser.getAvatarThumb();
            MicSeatScene micSeatSceneLJIIZILJ = LJIIZILJ();
            MicSeatScene micSeatScene = MicSeatScene.AUDIO_LINK_LARGE;
            int i3 = R.dimen.__res_0x7f070e00;
            if (micSeatSceneLJIIZILJ == micSeatScene) {
                i2 = R.dimen.__res_0x7f070e00;
            } else {
                i2 = R.dimen.__res_0x7f070dfd;
            }
            int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(i2);
            if (LJIIZILJ() != micSeatScene) {
                i3 = R.dimen.__res_0x7f070dfd;
            }
            LiveImageUtils.LJIL(imageView, avatarThumb, iLJIIIIZZ, C1621630sBy.LJIIIIZZ(i3));
        }
        LJJ(itemData.LJIIJJI);
        LJJI();
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJIJJ, reason: merged with bridge method [inline-methods] */
    public void LJIIIZ(C663570Ptg itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.h = itemData;
    }
}
