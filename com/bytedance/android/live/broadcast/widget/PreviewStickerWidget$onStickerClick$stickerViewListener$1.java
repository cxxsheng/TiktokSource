package com.bytedance.android.live.broadcast.widget;

import O.O;
import X.C1360670lP4;
import X.C1431860nFt;
import X.C1437940nPh;
import X.C1437970nPk;
import X.C1441490nVQ;
import X.C1445180nbN;
import X.C1484910odS;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C785730UlE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1438010nPo;
import X.InterfaceC1445130nbI;
import X.InterfaceC1447900nfl;
import X.InterfaceC1485280oe3;
import X.InterfaceC701040RVb;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewStickerWidget$onStickerClick$stickerViewListener$1 implements InterfaceC701040RVb {
    public String LIZ = "";
    public Sticker LIZIZ;
    public final /* synthetic */ PreviewStickerWidget LIZJ;

    public PreviewStickerWidget$onStickerClick$stickerViewListener$1(PreviewStickerWidget previewStickerWidget) {
        this.LIZJ = previewStickerWidget;
    }

    @Override // X.InterfaceC701040RVb
    public final void LIZJ(String panel) {
        Sticker sticker;
        Intrinsics.checkNotNullParameter(panel, "panel");
        PreviewStickerWidget previewStickerWidget = this.LIZJ;
        ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(previewStickerWidget.B, previewStickerWidget, PreviewStickerWidget.H[0])).bl1().setValue(2);
        InterfaceC1447900nfl interfaceC1447900nfl = this.LIZJ.G;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        InterfaceC1438010nPo interfaceC1438010nPoLJIILJJIL = interfaceC1447900nfl.LJIILJJIL();
        if (interfaceC1438010nPoLJIILJJIL != null) {
            ((C1445180nbN) interfaceC1438010nPoLJIILJJIL).LIZ(false);
        }
        InterfaceC1445130nbI interfaceC1445130nbI = this.LIZJ.s;
        if (interfaceC1445130nbI != null) {
            interfaceC1445130nbI.Xl(false);
        }
        if (C785730UlE.LIZ.getValue().booleanValue() && (sticker = this.LIZIZ) != null) {
            PreviewStickerWidget previewStickerWidget2 = this.LIZJ;
            Intrinsics.checkNotNull(sticker);
            previewStickerWidget2.getClass();
            if (PreviewStickerWidget.Ah(sticker)) {
                PreviewStickerWidget previewStickerWidget3 = this.LIZJ;
                Sticker sticker2 = this.LIZIZ;
                Intrinsics.checkNotNull(sticker2);
                previewStickerWidget3.zh(sticker2, AFLambdaS358S0000000_6.get$arr$(27));
            }
        }
    }

    @Override // X.InterfaceC701040RVb
    public final void onTabChanged(String str) {
        String str2;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.LIZ = str2;
        PreviewStickerWidget previewStickerWidget = this.LIZJ;
        if (str == null) {
            str = "";
        }
        previewStickerWidget.getClass();
        HashMap map = new HashMap();
        map.put("tab", str);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_take";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_take_page";
        iLiveLoggerLIZLLL.sendLog("pm_live_sticker_tab_change", map, c274780Aj3);
    }

    @Override // X.InterfaceC701040RVb
    public final void LIZLLL(Sticker faceSticker) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyEl1;
        Intrinsics.checkNotNullParameter(faceSticker, "faceSticker");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("sticker");
        PreviewWidgetContext previewWidgetContextJg = this.LIZJ.Jg();
        if (previewWidgetContextJg != null && (interfaceC1162704ZyEl1 = previewWidgetContextJg.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(null);
        }
        View view = this.LIZJ.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086bbb);
        }
        C1441490nVQ c1441490nVQ = this.LIZJ.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f086bbb, null, false);
        }
        ViewGroup viewGroup = this.LIZJ.containerView;
        if (viewGroup != null) {
            viewGroup.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11b009));
        }
        ViewGroup viewGroup2 = this.LIZJ.containerView;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dsq)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(C1621630sBy.LJJIII(R.string.__res_0x7f11b009));
        }
        C1441490nVQ c1441490nVQ2 = this.LIZJ.h;
        if (c1441490nVQ2 != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b009);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            BasePreviewToolbarItem.LJIIJJI(c1441490nVQ2, strLJJIII);
        }
        InterfaceC1445130nbI interfaceC1445130nbI = this.LIZJ.s;
        if (interfaceC1445130nbI != null) {
            interfaceC1445130nbI.dt(faceSticker, C1431860nFt.LIZJ);
        }
        InterfaceC1445130nbI interfaceC1445130nbI2 = this.LIZJ.s;
        if (interfaceC1445130nbI2 != null) {
            interfaceC1445130nbI2.a8();
        }
        this.LIZIZ = null;
        if (C785730UlE.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1360670lP4(false, (String) null, (String) null, 14));
        }
    }

    @Override // X.InterfaceC701040RVb
    public final void LIZ(String panel) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNm1;
        Intrinsics.checkNotNullParameter(panel, "panel");
        PreviewStickerWidget previewStickerWidget = this.LIZJ;
        Lazy lazy = previewStickerWidget.B;
        KProperty<Object>[] kPropertyArr = PreviewStickerWidget.H;
        ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(lazy, previewStickerWidget, kPropertyArr[0])).bl1().setValue(0);
        C1437940nPh c1437940nPh = C1437940nPh.LIZ;
        Integer value = c1437940nPh.getValue();
        if (value != null && value.intValue() == 0) {
            InterfaceC1447900nfl interfaceC1447900nfl = this.LIZJ.G;
            if (interfaceC1447900nfl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
                interfaceC1447900nfl = null;
            }
            InterfaceC1438010nPo interfaceC1438010nPoLJIILJJIL = interfaceC1447900nfl.LJIILJJIL();
            if (interfaceC1438010nPoLJIILJJIL != null) {
                ((C1445180nbN) interfaceC1438010nPoLJIILJJIL).LIZ(true);
            }
            InterfaceC1445130nbI interfaceC1445130nbI = this.LIZJ.s;
            if (interfaceC1445130nbI != null) {
                interfaceC1445130nbI.Xl(true);
            }
        } else {
            PreviewStickerWidget previewStickerWidget2 = this.LIZJ;
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(previewStickerWidget2.D, previewStickerWidget2, kPropertyArr[2]);
            if (startLiveViewModel != null && (interfaceC1162204ZtNm1 = startLiveViewModel.nm1()) != null && !interfaceC1162204ZtNm1.getValue().booleanValue()) {
                InterfaceC1447900nfl interfaceC1447900nfl2 = this.LIZJ.G;
                if (interfaceC1447900nfl2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
                    interfaceC1447900nfl2 = null;
                }
                InterfaceC1438010nPo interfaceC1438010nPoLJIILJJIL2 = interfaceC1447900nfl2.LJIILJJIL();
                if (interfaceC1438010nPoLJIILJJIL2 != null) {
                    ((C1445180nbN) interfaceC1438010nPoLJIILJJIL2).LIZ(true);
                }
                InterfaceC1445130nbI interfaceC1445130nbI2 = this.LIZJ.s;
                if (interfaceC1445130nbI2 != null) {
                    interfaceC1445130nbI2.Xl(true);
                }
            }
        }
        Sticker sticker = this.LIZIZ;
        if (sticker != null) {
            PreviewStickerWidget previewStickerWidget3 = this.LIZJ;
            String str = this.LIZ;
            previewStickerWidget3.getClass();
            HashMap map = new HashMap();
            map.put("impr_position", String.valueOf(0));
            if (str == null) {
                str = "";
            }
            map.put("tab", str);
            map.put("sticker_id", String.valueOf(sticker.getId()));
            map.put("is_video_sticker", String.valueOf(sticker.isVideoUsedSticker() ? 1 : 0));
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_take";
            c274780Aj3.LJFF = "click";
            c274780Aj3.LIZIZ = "live_take_page";
            iLiveLoggerLIZLLL.sendLog("live_sticker_show", map, c274780Aj3);
        }
        if (C785730UlE.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1360670lP4(false, (String) null, (String) null, 14));
        }
        Integer value2 = c1437940nPh.getValue();
        if (value2 == null || value2.intValue() != 0) {
            RxBus.LIZJ().LIZ(new C1437970nPk(true));
        }
    }

    @Override // X.InterfaceC701040RVb
    public final void LIZIZ(Sticker sticker) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageModel imageModel;
        IImageModel iImageModelLJ;
        InterfaceC1162704Zy<Sticker> interfaceC1162704ZyEl1;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("sticker", MapsKt__MapsKt.mapOf(TuplesKt.to("id", String.valueOf(sticker.getId())), TuplesKt.to("name", sticker.getName())));
        PreviewWidgetContext previewWidgetContextJg = this.LIZJ.Jg();
        if (previewWidgetContextJg != null && (interfaceC1162704ZyEl1 = previewWidgetContextJg.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(sticker);
        }
        View view = this.LIZJ.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2h);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (imageView != null) {
            C1484910odS icon = sticker.getIcon();
            if (icon != null) {
                iImageModelLJ = icon.LJ();
            } else {
                iImageModelLJ = null;
            }
            ImageUtil.LJ(imageView, iImageModelLJ, R.drawable.__res_0x7f086bbb);
        }
        C1441490nVQ c1441490nVQ = this.LIZJ.h;
        if (c1441490nVQ != null) {
            C1484910odS icon2 = sticker.getIcon();
            if (icon2 != null) {
                imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, icon2.LJ());
            } else {
                imageModel = null;
            }
            c1441490nVQ.LJIIL(imageModel, R.drawable.__res_0x7f086bbb, null, false);
        }
        ViewGroup viewGroup = this.LIZJ.containerView;
        if (viewGroup != null) {
            new StringBuilder();
            viewGroup.setContentDescription(O.C(C1621630sBy.LJJIII(R.string.__res_0x7f11b009), " 已选中 ", sticker.getName()));
        }
        ViewGroup viewGroup2 = this.LIZJ.containerView;
        if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.dsq)) != null) {
            new StringBuilder();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setContentDescription(O.C(C1621630sBy.LJJIII(R.string.__res_0x7f11b009), " 已选中 ", sticker.getName()));
        }
        C1441490nVQ c1441490nVQ2 = this.LIZJ.h;
        if (c1441490nVQ2 != null) {
            new StringBuilder();
            BasePreviewToolbarItem.LJIIJJI(c1441490nVQ2, O.C(C1621630sBy.LJJIII(R.string.__res_0x7f11b009), " 已选中 ", sticker.getName()));
        }
        InterfaceC1445130nbI interfaceC1445130nbI = this.LIZJ.s;
        if (interfaceC1445130nbI != null) {
            interfaceC1445130nbI.qF(sticker, C1431860nFt.LIZJ);
        }
        List<String> types = sticker.getTypes();
        List<String> tags = sticker.getTags();
        if (tags == null) {
            tags = new ArrayList<>();
        }
        tags.contains("background_photo_for_live");
        if (types != null && (!types.isEmpty())) {
            InterfaceC1445130nbI interfaceC1445130nbI2 = this.LIZJ.s;
            if (interfaceC1445130nbI2 != null) {
                types.contains("TouchGes");
                interfaceC1445130nbI2.a8();
            }
        } else {
            InterfaceC1445130nbI interfaceC1445130nbI3 = this.LIZJ.s;
            if (interfaceC1445130nbI3 != null) {
                interfaceC1445130nbI3.a8();
            }
        }
        this.LIZIZ = sticker;
        if (C785730UlE.LIZ.getValue().booleanValue()) {
            if (!PreviewStickerWidget.Ah(sticker)) {
                RxBus.LIZJ().LIZ(new C1360670lP4(false, (String) null, (String) null, 14));
            } else {
                this.LIZJ.zh(sticker, new ALambdaS503S0200000_30(this, sticker, 42));
            }
        }
    }
}
