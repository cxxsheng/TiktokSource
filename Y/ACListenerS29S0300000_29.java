package Y;

import X.AbstractC2194381Anh;
import X.C08PN;
import X.C0XNL;
import X.C1230950i1q;
import X.C1363560lTj;
import X.C1371690lgq;
import X.C1371700lgr;
import X.C1383010lz6;
import X.C1400380mR7;
import X.C1400400mR9;
import X.C20140813kZ;
import X.C2189241AfP;
import X.C2189291AfU;
import X.C2193351Am2;
import X.C2194691AoC;
import X.C2277641Dyh;
import X.C759580Tk9;
import X.C969500bE9;
import X.C969510bEA;
import X.InterfaceC2193541AmL;
import X.InterfaceC741680SwN;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.search.api.back.SearchBackData;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorContentCorrectionManager;
import com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem;
import com.ss.android.ugc.aweme.textcorrection.TextCorrectionApi;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.jingxuan.preview.video.ExpandableButtonView;
import com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ACListenerS29S0300000_29 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$0(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$1(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$1(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$10(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$10(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$2(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$2(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$3(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$3(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$4(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$4(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$5(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$5(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$6(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$6(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$7(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$7(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$8(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$8(aCListenerS29S0300000_29, view);
        }
    }

    public static final void onClick$9(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS29S0300000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS29S0300000_29.class.getName());
            LIZ$9(aCListenerS29S0300000_29, view);
        }
    }

    public static void LIZ$3(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS29S0300000_29.l0).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter = MiniLunaDiversionPopupCenter.LIZ;
        IPlayable iPlayable = (IPlayable) aCListenerS29S0300000_29.l1;
        DirectToLunaClickArea directToLunaClickArea = DirectToLunaClickArea.CLOSE;
        miniLunaDiversionPopupCenter.getClass();
        MiniLunaLoggerUtil.LJIJI(C2189291AfU.LIZ((PageContext) aCListenerS29S0300000_29.l2, DspType.MINI), MiniLunaDiversionPopupCenter.LIZ(iPlayable, directToLunaClickArea), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.div.MiniLunaDiversionPopupCenter$showVipDiversionNotice$1$3$1", "com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionPopupCenter$showVipDiversionNotice$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        HashMap<C969500bE9, C1230950i1q> map;
        Context context;
        Activity activity;
        SearchBackServiceImpl searchBackServiceImpl = (SearchBackServiceImpl) aCListenerS29S0300000_29.l0;
        Activity activity2 = (Activity) aCListenerS29S0300000_29.l1;
        C1230950i1q c1230950i1q = (C1230950i1q) aCListenerS29S0300000_29.l2;
        searchBackServiceImpl.getClass();
        SearchBackServiceImpl.LJFF(activity2, c1230950i1q);
        C969510bEA<C1230950i1q> c969510bEA = ((SearchBackServiceImpl) aCListenerS29S0300000_29.l0).LIZLLL;
        if (c969510bEA != null) {
            c969510bEA.LIZ((Activity) aCListenerS29S0300000_29.l1);
        }
        SearchBackServiceImpl searchBackServiceImpl2 = (SearchBackServiceImpl) aCListenerS29S0300000_29.l0;
        searchBackServiceImpl2.getClass();
        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(searchBackServiceImpl2.LJIIIZ);
        searchBackServiceImpl2.LJIIIZ.a = false;
        C969510bEA<C1230950i1q> c969510bEA2 = searchBackServiceImpl2.LIZLLL;
        String simpleName = null;
        if (c969510bEA2 != null && (map = c969510bEA2.LIZIZ) != null) {
            Iterator<Map.Entry<C969500bE9, C1230950i1q>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                C1230950i1q value = it.next().getValue();
                C1230950i1q c1230950i1q2 = value;
                if (c1230950i1q2 != null) {
                    context = c1230950i1q2.getContext();
                } else {
                    context = null;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                Intrinsics.checkNotNull(value);
                SearchBackServiceImpl.LJFF(activity, c1230950i1q2);
            }
        }
        C969510bEA<C1230950i1q> c969510bEA3 = searchBackServiceImpl2.LIZLLL;
        if (c969510bEA3 != null) {
            c969510bEA3.LIZIZ.clear();
        }
        searchBackServiceImpl2.LIZLLL = null;
        SearchBackData searchBackData = searchBackServiceImpl2.LIZ;
        if (searchBackData != null) {
            searchBackServiceImpl2.LIZ = new SearchBackData(searchBackData.getBackUrl(), searchBackData.getBtnName(), searchBackData.getDialogTitle(), searchBackData.getDialogStayName(), searchBackData.getDialogBackName(), false, searchBackData.getEnableBackDialog(), searchBackData.getEnableBackPress(), false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.bac4.SearchBackServiceImpl$addListener$2", "com_ss_android_ugc_aweme_search_back_SearchBackServiceImpl$addListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        String simpleName;
        C759580Tk9 c759580Tk9 = ((EditorItem) aCListenerS29S0300000_29.l0).b;
        C1383010lz6 c1383010lz6 = (C1383010lz6) aCListenerS29S0300000_29.l1;
        if (c759580Tk9.LIZIZ(c1383010lz6.LIZJ, c1383010lz6.LIZLLL, c1383010lz6.LIZ)) {
            C759580Tk9 c759580Tk92 = ((EditorItem) aCListenerS29S0300000_29.l0).b;
            C1383010lz6 c1383010lz62 = (C1383010lz6) aCListenerS29S0300000_29.l1;
            String text = c1383010lz62.LIZIZ;
            int i = c1383010lz62.LIZJ;
            int i2 = c1383010lz62.LIZLLL;
            c759580Tk92.getClass();
            Intrinsics.checkNotNullParameter(text, "text");
            Editable text2 = c759580Tk92.LIZ.getText();
            if (text2 != null) {
                text2.replace(i, i2, text);
            }
        }
        EditorItem editorItem = (EditorItem) aCListenerS29S0300000_29.l0;
        C1383010lz6 errorData = (C1383010lz6) aCListenerS29S0300000_29.l1;
        editorItem.getClass();
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        synchronized (editorItem.k) {
            ((HashSet) editorItem.j).remove(errorData);
        }
        editorItem.LIZLLL();
        ((EditorContentCorrectionManager) aCListenerS29S0300000_29.l2).LIZ();
        EditorContentCorrectionManager editorContentCorrectionManager = (EditorContentCorrectionManager) aCListenerS29S0300000_29.l2;
        ContentCorrectionMobUtils contentCorrectionMobUtils = editorContentCorrectionManager.c;
        String str = editorContentCorrectionManager.b;
        C1383010lz6 c1383010lz63 = (C1383010lz6) aCListenerS29S0300000_29.l1;
        contentCorrectionMobUtils.getClass();
        ContentCorrectionMobUtils.LIZ(str, "replace", c1383010lz63);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.textcorrection.EditorContentCorrectionManager$popupWindowShow$1", "com_ss_android_ugc_aweme_shortvideo_util_textcorrection_EditorContentCorrectionManager$popupWindowShow$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        EditorContentCorrectionManager editorContentCorrectionManager = (EditorContentCorrectionManager) aCListenerS29S0300000_29.l0;
        C1383010lz6 c1383010lz6 = (C1383010lz6) aCListenerS29S0300000_29.l1;
        int i = c1383010lz6.LIZJ;
        String str = c1383010lz6.LIZ;
        editorContentCorrectionManager.getClass();
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        String simpleName = null;
        ((TextCorrectionApi) CreativeNetworkFactory.LIZ(strLIZIZ, TextCorrectionApi.class, 1119, null)).setIgnoreText(i, str).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(Functions.LIZLLL, Functions.LJ);
        EditorItem editorItem = (EditorItem) aCListenerS29S0300000_29.l2;
        C1383010lz6 errorData = (C1383010lz6) aCListenerS29S0300000_29.l1;
        editorItem.getClass();
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        synchronized (editorItem.k) {
            ((HashSet) editorItem.j).remove(errorData);
        }
        editorItem.LIZLLL();
        ((EditorContentCorrectionManager) aCListenerS29S0300000_29.l0).LIZ();
        EditorContentCorrectionManager editorContentCorrectionManager2 = (EditorContentCorrectionManager) aCListenerS29S0300000_29.l0;
        ContentCorrectionMobUtils contentCorrectionMobUtils = editorContentCorrectionManager2.c;
        String str2 = editorContentCorrectionManager2.b;
        C1383010lz6 c1383010lz62 = (C1383010lz6) aCListenerS29S0300000_29.l1;
        contentCorrectionMobUtils.getClass();
        ContentCorrectionMobUtils.LIZ(str2, "ignore", c1383010lz62);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.textcorrection.EditorContentCorrectionManager$popupWindowShow$2", "com_ss_android_ugc_aweme_shortvideo_util_textcorrection_EditorContentCorrectionManager$popupWindowShow$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS29S0300000_29 r8, android.view.View r9) {
        /*
            java.lang.Object r2 = r8.l0
            android.view.View r2 = (android.view.View) r2
            r0 = 300(0x12c, double:1.48E-321)
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.LIZ(r2, r0)
            r4 = 0
            if (r0 != 0) goto L8e
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer$VideoCoverHolder r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer.VideoCoverHolder) r0
            X.0SwN r3 = r0.i
            if (r3 == 0) goto L8e
            java.lang.Object r0 = r8.l2
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer) r0
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailRecyclerView r7 = r0.f13547m
            if (r7 != 0) goto L23
            java.lang.String r0 = "mRecyclerView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r7 = r4
        L23:
            java.lang.Object r0 = r8.l2
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer) r0
            X.0lvc r0 = r0.getImagesAdapter()
            java.util.List<X.0SwN> r0 = r0.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r6 = r0.indexOf(r3)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r7.getLayoutManager()
            boolean r0 = r2 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L86
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
            r5 = 0
            if (r2 == 0) goto L86
            int r1 = r2.findFirstVisibleItemPosition()
            int r0 = r2.findLastVisibleItemPosition()
            if (r1 > r6) goto L86
            if (r6 > r0) goto L86
            android.view.View r1 = r2.findViewByPosition(r6)
            if (r1 == 0) goto L86
            r0 = 2
            int[] r0 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r1, r0)
            int r2 = r1.getWidth()
            int r1 = r7.getWidth()
            r0 = r0[r5]
            if (r0 < 0) goto L86
            int r0 = r0 + r2
            if (r0 > r1) goto L86
            java.lang.Object r1 = r8.l2
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r1 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer) r1
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer$VideoCoverHolder r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer.VideoCoverHolder) r0
            android.view.View r0 = r0.c
            boolean r0 = com.im.infra.utils.IMExtKt.LJIIIIZZ(r0)
            r0 = r0 ^ 1
            r1.LJI(r3, r0)
        L7a:
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer$VideoCoverHolder r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer.VideoCoverHolder) r0
            X.08PN r0 = r0.h
            if (r0 == 0) goto L8e
            r0.LIZ(r3)
            goto L8e
        L86:
            java.lang.Object r0 = r8.l2
            com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer r0 = (com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer) r0
            r0.LIZ(r3)
            goto L7a
        L8e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lda
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lda
            if (r0 == 0) goto Le6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lda
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lda
            if (r0 == 0) goto Le6
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lda
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lda
            r2.<init>()     // Catch: java.lang.Exception -> Lda
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lda
            r2.append(r0)     // Catch: java.lang.Exception -> Lda
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lda
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> Lda
            r2.append(r0)     // Catch: java.lang.Exception -> Lda
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lda
            if (r9 == 0) goto Lc7
            java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> Lda
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lda
        Lc7:
            r2.append(r4)     // Catch: java.lang.Exception -> Lda
            r2.append(r1)     // Catch: java.lang.Exception -> Lda
            r2.append(r3)     // Catch: java.lang.Exception -> Lda
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lda
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lda
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lda
            return
        Lda:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.thu.w.ui.InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS29S0300000_29.LIZ$8(Y.ACListenerS29S0300000_29, android.view.View):void");
    }

    public static void LIZ$9(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        String simpleName;
        InterfaceC741680SwN interfaceC741680SwN;
        int itemCount;
        Object objCreateFailure;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS29S0300000_29.l0, 300L) && (interfaceC741680SwN = ((InfiniThumbnailContainer.VideoCoverHolder) aCListenerS29S0300000_29.l1).i) != null) {
            if (QuickSwitchEditMultiMaterial.LIZ()) {
                itemCount = ((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).getAdapter().getBasicItemCount();
            } else {
                itemCount = ((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).getAdapter().getItemCount();
            }
            if (itemCount > ((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).v) {
                C08PN c08pn = ((InfiniThumbnailContainer.VideoCoverHolder) aCListenerS29S0300000_29.l1).h;
                if (c08pn != null) {
                    c08pn.LIZJ(InfiniThumbnailContainer.DeleteWay.CLICK_BTN, interfaceC741680SwN);
                }
            } else {
                try {
                    CreativeMonitorExperiment.LJ("show_least_pic_cnt_popup");
                    Context context = ((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).getContext();
                    String string = ((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).getResources().getString(R.string.__res_0x7f114dd1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((InfiniThumbnailContainer) aCListenerS29S0300000_29.l2).v)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    objCreateFailure = CreativeStyleToastFactory.LIZJ(context, str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.thu.w.ui.InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$3", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$3__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.thu.w.ui.InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$3", "com_ss_android_ugc_aweme_tools_infini_thumb_widget_ui_InfiniThumbnailContainer$VideoCoverHolder$special$$inlined$setThumbDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        C2277641Dyh c2277641Dyh;
        C2277641Dyh c2277641Dyh2;
        int adapterPosition = ((C1371700lgr) aCListenerS29S0300000_29.l0).getAdapterPosition();
        C2277641Dyh c2277641Dyh3 = (C2277641Dyh) aCListenerS29S0300000_29.l1;
        String simpleName = null;
        if (c2277641Dyh3 != null && c2277641Dyh3.LIZIZ() != null && adapterPosition != -1) {
            C1371690lgq c1371690lgq = (C1371690lgq) aCListenerS29S0300000_29.l2;
            if (adapterPosition < c1371690lgq.e) {
                int i = c1371690lgq.d;
                if (adapterPosition == i) {
                    c1371690lgq.d = -1;
                    c1371690lgq.notifyItemChanged(i);
                    C2277641Dyh c2277641Dyh4 = (C2277641Dyh) ((ArrayList) ((C1371690lgq) aCListenerS29S0300000_29.l2).c).get(adapterPosition);
                    if (c2277641Dyh4 != null) {
                        c2277641Dyh4.LJIIIIZZ = false;
                    }
                    C1371690lgq c1371690lgq2 = (C1371690lgq) aCListenerS29S0300000_29.l2;
                    IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi = c1371690lgq2.a;
                    if (iFormatLiveConvContentPlayerApi != null) {
                        iFormatLiveConvContentPlayerApi.setPlayBackground(c1371690lgq2.h);
                    }
                } else {
                    int size = ((ArrayList) c1371690lgq.c).size();
                    C1371690lgq c1371690lgq3 = (C1371690lgq) aCListenerS29S0300000_29.l2;
                    int i2 = c1371690lgq3.d;
                    if (i2 >= 0 && i2 < size && (c2277641Dyh2 = (C2277641Dyh) ((ArrayList) c1371690lgq3.c).get(i2)) != null) {
                        c2277641Dyh2.LJIIIIZZ = false;
                    }
                    C1371690lgq c1371690lgq4 = (C1371690lgq) aCListenerS29S0300000_29.l2;
                    c1371690lgq4.d = adapterPosition;
                    c1371690lgq4.notifyItemChanged(i);
                    C1371690lgq c1371690lgq5 = (C1371690lgq) aCListenerS29S0300000_29.l2;
                    c1371690lgq5.notifyItemChanged(c1371690lgq5.d);
                    if (adapterPosition < ((ArrayList) ((C1371690lgq) aCListenerS29S0300000_29.l2).c).size() && (c2277641Dyh = (C2277641Dyh) ((ArrayList) ((C1371690lgq) aCListenerS29S0300000_29.l2).c).get(adapterPosition)) != null) {
                        c2277641Dyh.LJIIIIZZ = true;
                    }
                    IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi2 = ((C1371690lgq) aCListenerS29S0300000_29.l2).a;
                    if (iFormatLiveConvContentPlayerApi2 != null) {
                        iFormatLiveConvContentPlayerApi2.setPlayBackground((C2277641Dyh) aCListenerS29S0300000_29.l1);
                    }
                    ((C1371690lgq) aCListenerS29S0300000_29.l2).b.invoke();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.pre2.bac2.FormatLivePreviewBgEditAdapter$ImageViewHolder$bind$2", "com_bytedance_android_format_live_preview_background_FormatLivePreviewBgEditAdapter$ImageViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS29S0300000_29 r82, android.view.View r83) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS29S0300000_29.LIZ$1(Y.ACListenerS29S0300000_29, android.view.View):void");
    }

    public static void LIZ$10(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        String simpleName;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS29S0300000_29.l0)) {
            if (Intrinsics.areEqual(((Button) aCListenerS29S0300000_29.l1).getText().toString(), "倍速")) {
                ((VideoPreviewScene) aCListenerS29S0300000_29.l2).getUiActions().LJFF.invoke(Float.valueOf(1.0f));
            } else {
                ((VideoPreviewScene) aCListenerS29S0300000_29.l2).getUiActions().LJFF.invoke(Float.valueOf(Float.parseFloat(StringsKt__StringsJVMKt.replace$default(((Button) aCListenerS29S0300000_29.l1).getText().toString(), "x", "", false, 4, (Object) null))));
            }
            final ExpandableButtonView expandableButtonViewLLJJJ = ((VideoPreviewScene) aCListenerS29S0300000_29.l2).LLJJJ();
            if (expandableButtonViewLLJJJ != null) {
                if (expandableButtonViewLLJJJ.f) {
                    expandableButtonViewLLJJJ.f = false;
                    expandableButtonViewLLJJJ.g = 1;
                    expandableButtonViewLLJJJ.LIZJ();
                }
                int dpInt = UtilityKotlinExtentionsKt.getDpInt(226);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(expandableButtonViewLLJJJ, BuildConfig.VERSION_CODE));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lSi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        expandableButtonViewLLJJJ.getButtonCollapsed().setClickable(false);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        expandableButtonViewLLJJJ.getButtonCollapsed().setVisibility(8);
                    }
                });
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(200L);
                for (final Button button : expandableButtonViewLLJJJ.e) {
                    button.setAlpha(0.0f);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS190S0100000_2(button, 45));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0BGG
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            button.setClickable(true);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            button.setClickable(false);
                            button.setVisibility(0);
                        }
                    });
                }
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
                animatorSet.start();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableButtonViewLLJJJ.getWidth(), dpInt);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(expandableButtonViewLLJJJ, 202));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0lSg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        expandableButtonViewLLJJJ.getButtonCollapsed().setClickable(true);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Handler handler = expandableButtonViewLLJJJ.getHandler();
                        final AnimatorSet animatorSet2 = animatorSet;
                        handler.postDelayed(new Runnable() { // from class: X.0lB2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                animatorSet2.start();
                            }
                        }, 100L);
                    }
                });
                valueAnimatorOfInt.setDuration(150L);
                valueAnimatorOfInt.start();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.jin1.pre2.vi.VideoPreviewScene$initView$lambda$7$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_jingxuan_preview_video_VideoPreviewScene$initView$lambda$7$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) {
        Aweme aweme;
        String str;
        String aid;
        String uid;
        String str2;
        User author;
        String str3;
        Context context;
        C1400380mR7 c1400380mR7 = (C1400380mR7) aCListenerS29S0300000_29.l0;
        C1400400mR9 c1400400mR9 = (C1400400mR9) aCListenerS29S0300000_29.l1;
        c1400380mR7.getClass();
        boolean z = !c1400400mR9.g;
        Lazy lazy = ListenAwemeKVUtils.LIZ;
        ListenAwemeKVUtils.LIZJ(Boolean.valueOf(z), "manual_radio_mode");
        c1400400mR9.g = z;
        ListenAwemeNewPlayer listenAwemeNewPlayerX = c1400380mR7.X();
        if (listenAwemeNewPlayerX != null) {
            listenAwemeNewPlayerX.LJIIZILJ(z);
        }
        c1400380mR7.d0(z);
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = c1400380mR7.X();
        String simpleName = null;
        if (listenAwemeNewPlayerX2 != null) {
            ListenAwemeNewPlayer.LJIIIIZZ(listenAwemeNewPlayerX2, null, null, 7);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manual_radio_mode_click_toast_");
        sb.append(z);
        if (!((Boolean) ListenAwemeKVUtils.LIZIZ(StringBuilderCache.release(sb), Boolean.FALSE)).booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("manual_radio_mode_click_toast_");
            sb2.append(z);
            ListenAwemeKVUtils.LIZJ(Boolean.TRUE, StringBuilderCache.release(sb2));
            if (z) {
                str3 = "进入音频播放模式，更省流量";
            } else {
                str3 = "进入视频播放模式";
            }
            Fragment fragment = c1400380mR7.getFragment();
            if (fragment != null && (context = fragment.getContext()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str3, 1));
            }
        }
        ListenAwemeFragmentVM listenAwemeFragmentVMU = ((C1400380mR7) aCListenerS29S0300000_29.l0).U();
        C20140813kZ c20140813kZ = (C20140813kZ) aCListenerS29S0300000_29.l2;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        boolean z2 = ((C1400400mR9) aCListenerS29S0300000_29.l1).g;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (listenAwemeFragmentVMU != null) {
            str = listenAwemeFragmentVMU.e;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilder.appendParam("author_id", uid);
        if (z2) {
            str2 = "audio";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilder.appendParam("to_mode", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_page_mode_btn_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "radioModeClickEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", ProfileManager.VERSION);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS29S0300000_29.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.cov.ListenAwemeRadioModePresenter$onBind$2", "com_ss_android_ugc_aweme_listen_v2_presenter_cover_ListenAwemeRadioModePresenter$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS29S0300000_29 aCListenerS29S0300000_29, View view) throws Resources.NotFoundException {
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        PlayMode playMode;
        boolean z;
        PlayMode playMode2;
        String string;
        Object objCreateFailure;
        PageContext pageContextLJIILIIL;
        MiniLunaPlayParams miniLunaPlayParams;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL3;
        C2189241AfP playListType;
        C2193351Am2 c2193351Am2 = (C2193351Am2) aCListenerS29S0300000_29.l0;
        String simpleName = null;
        if (c2193351Am2.g && (interfaceC2193541AmL = c2193351Am2.a) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null && (playMode = abstractC2194381AnhLJLLLL.getPlayMode()) != null) {
            C2193351Am2 c2193351Am22 = (C2193351Am2) aCListenerS29S0300000_29.l0;
            DuxImageView duxImageView = (DuxImageView) aCListenerS29S0300000_29.l1;
            Context context = (Context) aCListenerS29S0300000_29.l2;
            InterfaceC2193541AmL interfaceC2193541AmL2 = c2193351Am22.a;
            if (interfaceC2193541AmL2 != null && (playListType = interfaceC2193541AmL2.getPlayListType()) != null && playListType.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                int i = C1363560lTj.LIZ[playMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            playMode2 = PlayMode.LIST_LOOP;
                        } else {
                            playMode2 = PlayMode.LIST_LOOP;
                        }
                    } else {
                        playMode2 = PlayMode.SHUFFLE;
                    }
                } else {
                    playMode2 = PlayMode.SINGLE_LOOP;
                }
            } else {
                playMode2 = PlayMode.SINGLE_LOOP;
                if (playMode == playMode2) {
                    playMode2 = PlayMode.SEQUENCE;
                }
            }
            InterfaceC2193541AmL interfaceC2193541AmL3 = c2193351Am22.a;
            if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL3 = interfaceC2193541AmL3.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL3.LJJI(playMode2, true);
            }
            int i2 = C1363560lTj.LIZ[playMode2.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        string = context.getResources().getString(R.string.__res_0x7f11574d);
                    } else {
                        string = context.getResources().getString(R.string.__res_0x7f11574e);
                    }
                } else {
                    string = duxImageView.getResources().getString(R.string.__res_0x7f11574c);
                }
            } else {
                string = context.getResources().getString(R.string.__res_0x7f11574d);
            }
            Intrinsics.checkNotNull(string);
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            try {
                objCreateFailure = context.getResources().getString(R.string.__res_0x7f11574b, string);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.MDLunaPlayerView$3$1$2", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$3$1$2__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                DuxToast.showText(context, str);
            }
            InterfaceC2193541AmL interfaceC2193541AmL4 = c2193351Am22.a;
            if (interfaceC2193541AmL4 != null) {
                pageContextLJIILIIL = interfaceC2193541AmL4.LJIILIIL();
            } else {
                pageContextLJIILIIL = null;
            }
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
            miniLunaCommonParamsLIZ.LIZIZ = c2193351Am22.getMiniSceneName();
            InterfaceC2193541AmL interfaceC2193541AmL5 = c2193351Am22.a;
            if (interfaceC2193541AmL5 == null || (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL5.LJLLLL()) == null || (miniLunaPlayParams = abstractC2194381AnhLJLLLL2.LJIIJJI()) == null) {
                miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
            }
            HashMap<? extends String, ? extends String> map = new HashMap<>();
            map.put("mode_status", C2194691AoC.LJFF(playMode2));
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, miniLunaCommonParamsLIZ);
            MiniLunaLoggerUtil.LJFF(eventMapBuilder, miniLunaPlayParams);
            eventMapBuilder.appendParam(map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("play_mode", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logPlayMode", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;Ljava/util/HashMap;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS29S0300000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView$3$1$2", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$3$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS29S0300000_29(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS29S0300000_29(com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorContentCorrectionManager r2, com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem r3, X.C1383010lz6 r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            int r5 = 6 - r5
            if (r5 == 0) goto L11
            r0 = r1
            r0.l0 = r2
            r0.l1 = r4
            r0.l2 = r3
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS29S0300000_29.<init>(com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorContentCorrectionManager, com.ss.android.ugc.aweme.shortvideo.util.textcorrection.EditorItem, X.0lz6, int):void");
    }
}
