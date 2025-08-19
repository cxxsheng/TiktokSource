package com.bytedance.android.live.browser;

import X.C07F3;
import X.C07YI;
import X.C1460470o02;
import X.C1614630s0g;
import X.C1621630sBy;
import X.C273420Agr;
import X.C944710aaA;
import X.InterfaceC1030760cox;
import X.InterfaceC1484970odY;
import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class BrowserServiceImpl$showHybridDialog$2$1 implements HybridDialog.IDialogActionListener {
    public final Lazy LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 16));
    public final Lazy LIZJ;
    public final /* synthetic */ Uri LIZLLL;
    public final /* synthetic */ HybridDialog LJ;
    public final /* synthetic */ Ref.BooleanRef LJFF;
    public final /* synthetic */ BrowserServiceImpl LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ DialogInterface.OnDismissListener LJIIIIZZ;
    public final /* synthetic */ boolean LJIIIZ;

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final void onDismiss() {
        IStreamAutoAdapterService iStreamAutoAdapterServiceStreamAutoAdapterService;
        IFloatWindowDegradeManager iFloatWindowDegradeManager;
        String str = (String) this.LIZ.getValue();
        if (str != null && (iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class)) != null) {
            iFloatWindowDegradeManager.checkRecoverForHybrid(str, "dismiss");
        }
        DialogInterface.OnDismissListener onDismissListener = this.LJIIIIZZ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this.LJ.getDialog());
        }
        InterfaceC1030760cox interfaceC1030760cox = (InterfaceC1030760cox) this.LIZIZ.getValue();
        if (interfaceC1030760cox != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("schema", this.LIZLLL);
            interfaceC1030760cox.onDismiss(linkedHashMap);
        }
        C07F3.LIZLLL().LJFF();
        C07F3 c07f3LIZLLL = C07F3.LIZLLL();
        Object value = this.LIZ.getValue();
        if (value == null) {
            c07f3LIZLLL.getClass();
        } else {
            ((HashMap) c07f3LIZLLL.LJFF).remove(value);
        }
        C07F3.LIZLLL().LJI(this.LJII);
        if (this.LJFF.element || this.LJIIIZ) {
            MatchRoomLandScapeAnimUtil.LIZ.LJI(this.LJII);
        }
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iStreamAutoAdapterServiceStreamAutoAdapterService = iLivePlatformPlayerService.streamAutoAdapterService()) != null) {
            LivePanelEvent livePanelEvent = new LivePanelEvent();
            Uri uri = this.LIZLLL;
            LivePanelEvent.Companion companion = LivePanelEvent.LJIIIZ;
            String queryParameter = uri.getQueryParameter("panel_scene");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("business_type");
            }
            livePanelEvent.LIZ(companion.translateToPanelTypeForAnnie(queryParameter));
            if (livePanelEvent.LIZ == LivePanelType.UN_KNOW) {
                String string = Uri.parse(uri.getQueryParameter("url")).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                livePanelEvent.LJIIIIZZ = string;
            }
            livePanelEvent.LIZIZ = "close";
            iStreamAutoAdapterServiceStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(null, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(((InterfaceC1484970odY) this.LIZJ.getValue()).LIZIZ(), (InterfaceC1484970odY) this.LIZJ.getValue());
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final void onShow() throws NumberFormatException {
        IStreamAutoAdapterService iStreamAutoAdapterServiceStreamAutoAdapterService;
        float f;
        long jLIZJ;
        Long lSafeToLong;
        int measuredWidth;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        IFloatWindowDegradeManager iFloatWindowDegradeManager;
        String str = (String) this.LIZ.getValue();
        if (str != null && (iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class)) != null) {
            iFloatWindowDegradeManager.checkDegradeForHybrid(str);
        }
        if (this.LJ.getDialog() == null) {
            return;
        }
        C07F3.LIZLLL().LIZ();
        RxBus.LIZJ().LIZ(new C944710aaA(this.LIZLLL.getQueryParameter("url")));
        if (this.LJFF.element && !this.LJI.getFixLandScale()) {
            if (TextUtils.equals(ExtKt.safeGetQueryParameter(this.LIZLLL, "unit"), "px")) {
                String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(this.LIZLLL, "horizontal_width");
                if (strSafeGetQueryParameter != null) {
                    jLIZJ = Long.parseLong(strSafeGetQueryParameter);
                } else {
                    jLIZJ = -1;
                }
            } else {
                String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(this.LIZLLL, "horizontal_width");
                if (strSafeGetQueryParameter2 != null) {
                    f = Float.parseFloat(strSafeGetQueryParameter2);
                } else {
                    f = -1.0f;
                }
                jLIZJ = C1621630sBy.LIZJ(f);
            }
            String strSafeGetQueryParameter3 = ExtKt.safeGetQueryParameter(this.LIZLLL, "horizontal_width_percent");
            if (strSafeGetQueryParameter3 != null) {
                lSafeToLong = ExtKt.safeToLong(strSafeGetQueryParameter3);
            } else {
                lSafeToLong = null;
            }
            if (jLIZJ <= 0 && lSafeToLong != null && lSafeToLong.longValue() > 0) {
                FragmentActivity activity = this.LJ.getActivity();
                if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    measuredWidth = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth();
                } else {
                    measuredWidth = 0;
                }
                jLIZJ = (measuredWidth * lSafeToLong.longValue()) / 100;
            }
            MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
            String str2 = this.LJII;
            Dialog dialog = this.LJ.getDialog();
            Integer numValueOf = Integer.valueOf((int) jLIZJ);
            matchRoomLandScapeAnimUtil.getClass();
            MatchRoomLandScapeAnimUtil.LJIJI(str2, dialog, numValueOf);
        }
        C07F3.LIZLLL().LIZIZ(this.LJ.getDialog(), this.LJII);
        InterfaceC1030760cox interfaceC1030760cox = (InterfaceC1030760cox) this.LIZIZ.getValue();
        if (interfaceC1030760cox != null) {
            interfaceC1030760cox.onShow(this.LJII);
        }
        LivePanelEvent livePanelEvent = new LivePanelEvent();
        Uri uri = this.LIZLLL;
        HybridDialog hybridDialog = this.LJ;
        LivePanelEvent.Companion companion = LivePanelEvent.LJIIIZ;
        String queryParameter = uri.getQueryParameter("panel_scene");
        if (queryParameter == null) {
            queryParameter = uri.getQueryParameter("business_type");
        }
        livePanelEvent.LIZ(companion.translateToPanelTypeForAnnie(queryParameter));
        if (livePanelEvent.LIZ == LivePanelType.UN_KNOW) {
            String string = Uri.parse(uri.getQueryParameter("url")).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            livePanelEvent.LJIIIIZZ = string;
        }
        livePanelEvent.LIZIZ = "open";
        livePanelEvent.LIZLLL = new WeakReference<>(hybridDialog.getDialog());
        livePanelEvent.LIZJ = companion.getCustomPanelHeightForAnnie(livePanelEvent.LIZ);
        livePanelEvent.LJ = R.id.kww;
        if (hybridDialog.isAnnieXDialog()) {
            livePanelEvent.LJ = R.id.ay8;
        } else {
            livePanelEvent.LJ = R.id.kww;
        }
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iStreamAutoAdapterServiceStreamAutoAdapterService = iLivePlatformPlayerService.streamAutoAdapterService()) != null) {
            iStreamAutoAdapterServiceStreamAutoAdapterService.notifyPanelEvent(livePanelEvent);
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(null, 0L);
        if (c07yiLIZ != null) {
            c07yiLIZ.Nl(((InterfaceC1484970odY) this.LIZJ.getValue()).LIZIZ(), (InterfaceC1484970odY) this.LIZJ.getValue());
        }
        if (C273420Agr.LIZ.getValue().booleanValue()) {
            C1614630s0g.LIZ(this.LJ.getView());
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final void onScroll(int i) {
        InterfaceC1030760cox interfaceC1030760cox = (InterfaceC1030760cox) this.LIZIZ.getValue();
        if (interfaceC1030760cox != null) {
            interfaceC1030760cox.onScroll(i);
        }
    }

    public BrowserServiceImpl$showHybridDialog$2$1(final Uri uri, HybridDialog hybridDialog, Ref.BooleanRef booleanRef, BrowserServiceImpl browserServiceImpl, String str, DialogInterface.OnDismissListener onDismissListener, boolean z) {
        this.LIZLLL = uri;
        this.LJ = hybridDialog;
        this.LJFF = booleanRef;
        this.LJI = browserServiceImpl;
        this.LJII = str;
        this.LJIIIIZZ = onDismissListener;
        this.LJIIIZ = z;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.live.browser.BrowserServiceImpl$showHybridDialog$2$1$listenerKey$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                try {
                    return Uri.parse(uri.getQueryParameter("url")).getPath();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.BrowserServiceImpl$showHybridDialog$2$1$listenerKey$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            }
        });
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS555S0200000_30(uri, hybridDialog, 73));
    }
}
