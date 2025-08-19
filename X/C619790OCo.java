package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.cmtmanager.adapter.CmtManagerFilterItemAdapter;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtSearchAndSelectPresenter;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619790OCo extends PopupWindow {
    public final Context LIZ;
    public final InterfaceC1046940dF3 LIZIZ;
    public View LIZJ;
    public RecyclerView LIZLLL;
    public GridSpacingItemDecoration LJ;
    public CmtManagerFilterItemAdapter LJFF;
    public boolean LJI;
    public int LJII;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJI) {
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
    }

    public C619790OCo(Context context, CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(context);
        this.LIZ = context;
        this.LIZIZ = cmtSearchAndSelectPresenter;
        if (context != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d049d, null, false);
            setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            setWidth(-1);
            setHeight(-1);
            setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.Transparent)));
            setOutsideTouchable(true);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zl2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 482));
            }
            RecyclerView recyclerView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.in5) : null;
            this.LIZLLL = recyclerView;
            if (recyclerView != null) {
                CmtManagerFilterItemAdapter cmtManagerFilterItemAdapter = new CmtManagerFilterItemAdapter(cmtSearchAndSelectPresenter);
                this.LJFF = cmtManagerFilterItemAdapter;
                RecyclerView recyclerView2 = this.LIZLLL;
                if (recyclerView2 != null) {
                    recyclerView2.setAdapter(cmtManagerFilterItemAdapter);
                }
            }
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, C619790OCo.class.getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ(this, view);
        }
        LIZ(this, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
