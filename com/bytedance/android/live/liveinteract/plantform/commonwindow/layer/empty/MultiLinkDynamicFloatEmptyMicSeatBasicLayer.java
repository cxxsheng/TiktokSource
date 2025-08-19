package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty;

import O.O;
import X.AbstractC663910PuE;
import X.C05F3;
import X.C0Q6W;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C663070Pss;
import X.C666900Pz3;
import X.InterfaceC664060PuT;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkDynamicFloatEmptyMicSeatBasicLayer extends AbstractC663910PuE<C663070Pss> {
    public final int e;
    public C663070Pss f;
    public ViewGroup g;
    public ViewGroup h;
    public ImageView i;
    public TextView j;

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3df9;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkDynamicFloatWindowEmptyLayer";
    }

    @Override // X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C663070Pss c663070Pss = this.f;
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkDynamicFloatEmptyMicSeatBasicLayer.LIZ(android.content.Context):void");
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
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.f = itemData;
        if (LJIIL() == 0 && (viewGroup = this.h) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 203)));
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        }
        IVoiceLiveTheme iVoiceLiveThemeLJIJI = LJIJI();
        C663070Pss c663070Pss = this.f;
        if (c663070Pss != null) {
            iLIZIZ = c663070Pss.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        String colorMicText3 = null;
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
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086c59);
        }
        TextView textView = this.j;
        if (textView != null) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41b);
            } else {
                C663070Pss c663070Pss2 = this.f;
                if (c663070Pss2 != null && c663070Pss2.LJI()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41c);
                } else {
                    C663070Pss c663070Pss3 = this.f;
                    if (c663070Pss3 != null && c663070Pss3.LJII()) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a41b);
                    } else if (C0Q6W.LJJLIIIJLJLI() == 0) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1ca);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.lay1.emp.mul85", "htheui", "java/lang/Exception", ProfileManager.VERSION);
                if (iVoiceLiveThemeLJIJI != null) {
                    colorMicText3 = iVoiceLiveThemeLJIJI.getColorMicText();
                }
                ALogger.e("DynamicFloatEmptyMicSeatBasicLayer", O.C("set color mic failed, color is ", colorMicText3));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkDynamicFloatEmptyMicSeatBasicLayer(MicSeatScene scene, int i, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.e = i;
    }

    @Override // X.InterfaceC663840Pu7
    public final void LJIIIZ(Object obj, int i, Bundle payload) {
        C663070Pss itemData = (C663070Pss) obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        LIZIZ(itemData, i);
    }
}
