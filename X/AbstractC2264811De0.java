package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.bean.HostThemeMode;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerPlayFailOptExperiment;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.activity.CastInnerActivity;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.view.SVCastSearchDialog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1De0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2264811De0 extends CastSourceUIDepend {
    public final C2264901De9 a;

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isInAutoPlay() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public boolean searchNeedStartControl() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportReconnect() {
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public String getAlbumId() {
        return this.a.LJII;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getSceneId() {
        return this.a.LJI;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getTrackSceneId() {
        return this.a.LJIIL;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isRealPlay() {
        return this.a.LJIILIIL;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Activity getActivityContext() {
        WeakReference<FragmentActivity> weakReference = this.a.LIZLLL;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final HostThemeMode getThemeMode() {
        if (TiktokSkinHelper.isNightMode()) {
            return HostThemeMode.DARK_MODE;
        }
        return HostThemeMode.LIGHT_MODE;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getUISettings() {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        return CastSettingHelper.LIZIZ(this.a);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getVideoId() {
        String aid;
        Aweme aweme = this.a.LIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Boolean isLandscape() {
        return Boolean.valueOf(this.a.LJIIJ);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Integer getSearchViewTargetHeight() {
        WeakReference<C2264991DeI> weakReference;
        C2264991DeI c2264991DeI;
        C2264901De9 c2264901De9 = this.a;
        if (c2264901De9 != null && (weakReference = c2264901De9.LJIIIZ) != null && (c2264991DeI = weakReference.get()) != null) {
            c2264991DeI.LIZIZ();
            return 0;
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onExitCasting() throws JSONException {
        DetailActivity detailActivity;
        super.onExitCasting();
        C2264761Ddv.LJI("close_button_clicked");
        C2264931DeC<Boolean> c2264931DeC = C2264881De7.LJIILJJIL;
        if (c2264931DeC != null) {
            c2264931DeC.setValue(Boolean.FALSE);
        }
        C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIL;
        if (c2264931DeC2 != null) {
            c2264931DeC2.setValue(null);
        }
        C2264931DeC<Boolean> c2264931DeC3 = C2264881De7.LJIIIZ;
        Boolean bool = Boolean.FALSE;
        c2264931DeC3.setValue(bool);
        C20848816bT<Integer> c20848816bT = C2264881De7.LJI;
        if (c20848816bT != null) {
            c20848816bT.setValue(3);
        }
        C2264881De7.LIZLLL.setValue(bool);
        C2264881De7.LJII.setValue(null);
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
            CastInnerDataHelper.LJIIJ = "close_button_clicked";
            C2264801Ddz.LJFF.setValue(Boolean.TRUE);
            Activity resumedActivity = ActivityStack.getResumedActivity();
            if ((resumedActivity instanceof CastInnerActivity) && (detailActivity = (DetailActivity) resumedActivity) != null) {
                detailActivity.finish();
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public void onChangeResolution(ResolutionInfo resolutionInfo) {
        ICastService iCastService = CastDataHelper.LIZ;
        if (resolutionInfo != null) {
            resolutionInfo.getResolution();
        }
    }

    public AbstractC2264811De0(C2264901De9 castParams) {
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        this.a = castParams;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void appendLogExtra(JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        super.appendLogExtra(params);
        C2264761Ddv.LIZ(params, this.a);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onCtrlViewStatusChanged(int i) {
        if (i != 4 || !((Boolean) CastInnerPlayFailOptExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        C2264801Ddz c2264801Ddz = C2264801Ddz.LIZ;
        C2264801Ddz.LJIIJ.setValue(5);
        CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
        CastInnerDataHelper.LJIIJ = "cast_status_failed";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onContinuousPlaySwitched(boolean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L35
            X.1DeC<X.1De9> r3 = X.C2264881De7.LJII
            if (r3 == 0) goto L5c
            java.lang.Object r0 = r3.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto L5c
            boolean r1 = r0.isCopyRightLongVideo()
            r0 = 1
            if (r1 != r0) goto L5c
        L19:
            r2 = 0
            if (r0 == 0) goto L36
            X.1DeC<java.lang.String> r1 = X.C2264881De7.LJIIL
            if (r1 == 0) goto L35
            int r0 = X.C20123913hq.LIZ
            if (r3 == 0) goto L2e
            java.lang.Object r0 = r3.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZ
        L2e:
            java.lang.String r0 = X.C20123913hq.LIZ(r2)
            r1.setValue(r0)
        L35:
            return
        L36:
            X.1DeC<java.lang.String> r1 = X.C2264881De7.LJIIL
            if (r1 == 0) goto L35
            if (r3 == 0) goto L58
            java.lang.Object r0 = r3.getValue()
            X.1De9 r0 = (X.C2264901De9) r0
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getPlayAddr()
            if (r0 == 0) goto L58
            java.lang.String r2 = r0.getOriginUri()
        L58:
            r1.setValue(r2)
            return
        L5c:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2264811De0.onContinuousPlaySwitched(boolean):void");
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean showHostPortraitSearchDialog(View view) {
        Fragment fragment;
        FragmentManager fragmentManager;
        SVCastSearchDialog sVCastSearchDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<Fragment> weakReference = this.a.LIZIZ;
        if (weakReference != null && (fragment = weakReference.get()) != null && (fragmentManager = fragment.getFragmentManager()) != null) {
            SVCastSearchDialog.Companion.getClass();
            try {
                WeakReference<SVCastSearchDialog> weakReference2 = SVCastSearchDialog.dialogInst;
                if (weakReference2 != null && (sVCastSearchDialog = weakReference2.get()) != null) {
                    sVCastSearchDialog.dismiss();
                }
                WeakReference<SVCastSearchDialog> weakReference3 = new WeakReference<>(new SVCastSearchDialog());
                SVCastSearchDialog.dialogInst = weakReference3;
                SVCastSearchDialog sVCastSearchDialog2 = weakReference3.get();
                if (sVCastSearchDialog2 != null) {
                    sVCastSearchDialog2.setContentView(view);
                    sVCastSearchDialog2.show(fragmentManager, "");
                    return true;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.v.sv", "s", "java/lang/Throwable", ProfileManager.VERSION);
                CastSourceUILog.INSTANCE.e("SVCastSearchDialog", "SVCastSearchDialog.show() error, e=" + th);
                return true;
            }
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean hostShowToast(String toast, int i) {
        Context context;
        Context context2;
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 1) {
            WeakReference<Context> weakReference = this.a.LIZJ;
            if (weakReference != null && (context2 = weakReference.get()) != null) {
                DuxToast.showText(context2, toast, 17, 0, 0, -1, 0);
            }
        } else {
            WeakReference<Context> weakReference2 = this.a.LIZJ;
            if (weakReference2 != null && (context = weakReference2.get()) != null) {
                DuxToast.showText(context, toast);
                return true;
            }
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("16451842", intent);
        HashMap map = new HashMap();
        map.put("scene_id", String.valueOf(this.a.LJI));
        String str = this.a.LJ;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, map);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onOpenWebPageClick(String url, boolean z, int i) {
        C20848816bT<Boolean> c20848816bT;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        super.onOpenWebPageClick(url, z, i);
        if (z) {
            C2264901De9 c2264901De9 = this.a;
            if (c2264901De9.LJIIJ) {
                WeakReference<FragmentActivity> weakReference = c2264901De9.LIZLLL;
                if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
                    fragmentActivity.finish();
                }
                C2264881De7 c2264881De7 = C2264881De7.LIZ;
                C20848816bT<Boolean> c20848816bT2 = C2264881De7.LIZJ;
                if (c20848816bT2 != null && Intrinsics.areEqual(c20848816bT2.getValue(), Boolean.TRUE) && (c20848816bT = C2264881De7.LJIIZILJ) != null) {
                    c20848816bT.setValue(Boolean.TRUE);
                }
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice newDevice) {
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.onDeviceSelected(z, iCastSourceUIDevice, newDevice);
        ICastInnerService.Companion companion = ICastInnerService.LIZ;
        if (companion.getInstance().LIZ()) {
            C2264861De5 c2264861De5 = C2264861De5.a;
            CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
            C2264831De2 c2264831De2 = C2264861De5.b;
            castSourceUIManager.removeGlobalPlayListener(c2264831De2);
            castSourceUIManager.addGlobalPlayListener(c2264831De2);
            if (!companion.getInstance().LJII()) {
                C2264801Ddz.LJ.setValue(Boolean.TRUE);
                return;
            }
            CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) CastInnerDataHelper.LIZJ, this.a.LIZ);
            ((ArrayList) CastInnerPlayInfoHelper.LIZ).clear();
            Aweme aweme = this.a.LIZ;
            if (aweme == null) {
                return;
            }
            CastInnerDataHelper.LIZ(iIndexOf, aweme);
            companion.getInstance().LJ(aweme, null, false);
            return;
        }
        C2264881De7.LJIIJ.setValue(C2264881De7.LJIIJJI.getValue());
        CastDataHelper.LIZ();
        C2264881De7.LJII.setValue(this.a);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onSearchPageClose(Context context, boolean z, int i) {
        SVCastSearchDialog sVCastSearchDialog;
        super.onSearchPageClose(context, z, i);
        SVCastSearchDialog.Companion.getClass();
        try {
            WeakReference<SVCastSearchDialog> weakReference = SVCastSearchDialog.dialogInst;
            if (weakReference != null && (sVCastSearchDialog = weakReference.get()) != null) {
                sVCastSearchDialog.dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.v.sv", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            CastSourceUILog.INSTANCE.e("SVCastSearchDialog", "SVCastSearchDialog.dismiss() error, e=" + th);
        }
        C2264881De7.LIZJ.setValue(Boolean.FALSE);
    }
}
