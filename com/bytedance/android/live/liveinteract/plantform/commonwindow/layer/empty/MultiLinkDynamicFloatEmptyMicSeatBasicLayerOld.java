package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty;

import X.AbstractC663910PuE;
import X.C05F3;
import X.C0C7H;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C663070Pss;
import X.C666610Pya;
import X.C666900Pz3;
import X.InterfaceC664060PuT;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkDynamicFloatEmptyMicSeatBasicLayerOld extends AbstractC663910PuE<C663070Pss> {
    public C663070Pss e;
    public ViewGroup f;
    public HSImageView g;
    public View h;
    public ImageView i;
    public TextView j;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3dfa;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkDynamicFloatWindowEmptyLayerOld";
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C663070Pss c663070Pss = this.e;
        if (c663070Pss != null) {
            return c663070Pss.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        TextView textView;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZJ(context);
        if (!C666900Pz3.LIZ(LJIIL()) && LJIIL() != 0 && (textView = this.j) != null) {
            textView.setTextSize(6.0f);
        }
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_9_res_0x7f0ab151);
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_7_res_0x7f0ab14f);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab152);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_5_res_0x7f0ab14d);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0___res_0x7f0ab154);
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#322542"));
        }
        HSImageView hSImageView2 = this.g;
        if (hSImageView2 != null) {
            ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).height = C1621630sBy.LIZJ(28.0f);
        }
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = C1621630sBy.LIZJ(28.0f);
        }
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !C0C7H.LJIIJ().LJIIL()) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJJIZ(-1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkDynamicFloatEmptyMicSeatBasicLayerOld(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.InterfaceC663840Pu7
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C663070Pss itemData, int i) {
        int iLIZIZ;
        String colorMicText;
        String colorMicText2;
        String strLJJIII;
        List<IImageModel> iconMicNormals;
        IImageModel iImageModel;
        List<IImageModel> iconMicNormals2;
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.e = itemData;
        if (LJIIL() == 0 && (hSImageView = this.g) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 204)));
        }
        C666610Pya.LIZ(this.g);
        View view = this.h;
        String colorMicText3 = null;
        if (view != null) {
            view.setBackground(null);
        }
        IVoiceLiveTheme iVoiceLiveThemeLJIJI = LJIJI();
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086c58);
        }
        C663070Pss c663070Pss = this.e;
        if (c663070Pss != null) {
            iLIZIZ = c663070Pss.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        if (iLIZIZ >= 0 && iVoiceLiveThemeLJIJI != null && (iconMicNormals = iVoiceLiveThemeLJIJI.getIconMicNormals()) != null && iLIZIZ < iconMicNormals.size()) {
            if (iVoiceLiveThemeLJIJI != null && (iconMicNormals2 = iVoiceLiveThemeLJIJI.getIconMicNormals()) != null) {
                iImageModel = iconMicNormals2.get(iLIZIZ);
            } else {
                iImageModel = null;
            }
            if (IVoiceLiveTheme.Companion.isImageModelValid(iImageModel) && iImageModel != null) {
                ImageUtil.LJ(this.i, iImageModel, 0);
            }
        }
        TextView textView = this.j;
        if (textView != null) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41b);
            } else {
                C663070Pss c663070Pss2 = this.e;
                if (c663070Pss2 != null && c663070Pss2.LJI()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41c);
                } else {
                    C663070Pss c663070Pss3 = this.e;
                    if (c663070Pss3 != null && c663070Pss3.LJII()) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41b);
                    } else {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a425);
                    }
                }
            }
            textView.setText(strLJJIII);
        }
        if (iVoiceLiveThemeLJIJI != null && (colorMicText = iVoiceLiveThemeLJIJI.getColorMicText()) != null && colorMicText.length() > 0) {
            try {
                TextView textView2 = this.j;
                if (textView2 != null) {
                    if (iVoiceLiveThemeLJIJI == null) {
                        colorMicText2 = null;
                    } else {
                        colorMicText2 = iVoiceLiveThemeLJIJI.getColorMicText();
                    }
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorMicText2));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.emp.mul131", "htheui", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set color mic failed, color is ");
                if (iVoiceLiveThemeLJIJI != null) {
                    colorMicText3 = iVoiceLiveThemeLJIJI.getColorMicText();
                }
                sb.append(colorMicText3);
                ALogger.e("DynamicFloatEmptyMicSeatBasicLayer", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(Object obj, int i, Bundle payload) {
        C663070Pss itemData = (C663070Pss) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        LIZIZ(itemData, i);
    }
}
