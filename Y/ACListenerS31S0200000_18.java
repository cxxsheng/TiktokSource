package Y;

import X.C04AA;
import X.C04G0;
import X.C0TAY;
import X.C0TCY;
import X.C0TH7;
import X.C0THC;
import X.C0TIK;
import X.C0TKW;
import X.C0U4F;
import X.C0XNL;
import X.C2255641DAh;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C746330T9g;
import X.C749650TMa;
import X.C755570Tdg;
import X.InterfaceC766050Tua;
import android.app.Activity;
import android.app.Application;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PublishPermissionParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterReeditDownloadScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene;
import com.ss.android.ugc.aweme.video.hashtag.FakeHorizontalHashTagListModule;
import com.ss.android.ugc.aweme.video.hashtag.HorizontalHashTagListAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes11.dex */
public class ACListenerS31S0200000_18 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$1(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$0(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$2(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$1(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$3(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$2(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$4(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$3(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$6(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$4(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$7(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS31S0200000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS31S0200000_18.class.getName());
            LIZ$5(aCListenerS31S0200000_18, view);
        }
    }

    public static final void onClick$5(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        C0TH7 c0th7 = (C0TH7) aCListenerS31S0200000_18.l0;
        C04AA c04aa = (C04AA) aCListenerS31S0200000_18.l1;
        c0th7.getClass();
        c04aa.setVisibility(8);
        c0th7.b2.setValue(Boolean.TRUE);
        FakeHorizontalHashTagListModule fakeHorizontalHashTagListModule = c0th7.s.f2316t;
        if (fakeHorizontalHashTagListModule != null) {
            fakeHorizontalHashTagListModule.LIZJ(true);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(c0th7.getActivity());
        immersionBarWith.statusBarColor(R.color.__res_0x7f061bd2, Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0th7.getContext(), R.color.__res_0x7f061bd2)) / 255.0f);
        immersionBarWith.init();
    }

    public static void LIZ$0(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        int iDownload;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS31S0200000_18.l0)) {
            ((ChapterReeditDownloadScene) aCListenerS31S0200000_18.l1).LLJJIJIL();
            ChapterVideoDownLoadComponent chapterVideoDownLoadComponentLLJJIJIIJIL = ((ChapterReeditDownloadScene) aCListenerS31S0200000_18.l1).LLJJIJIIJIL();
            if (!chapterVideoDownLoadComponentLLJJIJIIJIL.f12419m) {
                chapterVideoDownLoadComponentLLJJIJIIJIL.f12419m = true;
                if (chapterVideoDownLoadComponentLLJJIJIIJIL.k > 0) {
                    DownloadServiceManager.INSTANCE.getDownloadService().restart(chapterVideoDownLoadComponentLLJJIJIIJIL.k);
                } else {
                    AbsDownloadTask absDownloadTask = chapterVideoDownLoadComponentLLJJIJIIJIL.j;
                    if (absDownloadTask != null) {
                        iDownload = absDownloadTask.download();
                    } else {
                        iDownload = 0;
                    }
                    chapterVideoDownLoadComponentLLJJIJIIJIL.k = iDownload;
                }
            }
            ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) aCListenerS31S0200000_18.l1;
            ViewGroup viewGroup = chapterReeditDownloadScene.h;
            if (viewGroup != null) {
                ViewExtensionsKt.makeGone(viewGroup);
            }
            ViewGroup viewGroup2 = chapterReeditDownloadScene.i;
            if (viewGroup2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroup2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.reedit.ChapterReeditDownloadScene$initView$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_reedit_ChapterReeditDownloadScene$initView$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS31S0200000_18.l0)) {
            NaviScene naviScene = (NaviScene) aCListenerS31S0200000_18.l1;
            if (!naviScene.r) {
                naviScene.r = true;
                naviScene.LLLII().Fv0(new ALambdaS143S1100000_18(NewCoverEditResUtils.LIZIZ(naviScene.LLJZIJLIL().LIZ), naviScene, 18));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nav.NaviScene$diagnoseInClip$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_navi_NaviScene$diagnoseInClip$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS31S0200000_18.l0)) {
            final NaviScene naviScene = (NaviScene) aCListenerS31S0200000_18.l1;
            naviScene.getClass();
            final String strLIZIZ = NewCoverEditResUtils.LIZIZ(naviScene.LLJZIJLIL().LIZ);
            naviScene.LLLII().lx().LJIILL(strLIZIZ, new InterfaceC766050Tua() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$onCoverReDiagnoseClick$1
                @Override // X.InterfaceC766050Tua
                public final void onFail(int i, String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                }

                @Override // X.InterfaceC766050Tua
                public final void LIZ(NleCoverEditExportModel nleCoverEditExportModel) {
                    Intrinsics.checkNotNullParameter(nleCoverEditExportModel, "nleCoverEditExportModel");
                    naviScene.z = nleCoverEditExportModel;
                    Keva keva = C04G0.LIZ;
                    String path = strLIZIZ;
                    Intrinsics.checkNotNullParameter(path, "path");
                    C04G0.LIZIZ = path;
                    Activity activity = naviScene.getActivity();
                    if (activity != null) {
                        NaviScene naviScene2 = naviScene;
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(naviScene2), null, null, new NaviScene$onCoverReDiagnoseClick$1$onSuccess$1$1(naviScene2, nleCoverEditExportModel, activity, strLIZIZ, null), 3, null);
                    }
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nav.NaviScene$initEditNaviGuide$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_navi_NaviScene$initEditNaviGuide$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        ((C746330T9g) aCListenerS31S0200000_18.l0).getClass();
        if (C746330T9g.LIZIZ()) {
            CreativeStyleToastFactory.LIZLLL(((LinearLayout) aCListenerS31S0200000_18.l1).getContext(), ((LinearLayout) aCListenerS31S0200000_18.l1).getContext().getString(R.string.__res_0x7f117778), CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            CommonItemView commonItemView = ((C746330T9g) aCListenerS31S0200000_18.l0).LIZJ;
            if (commonItemView != null) {
                commonItemView.setChecked(!commonItemView.LJIIIZ());
                C2317371Fga.LJIIL.getClass();
                new C0TCY().LIZIZ(Boolean.valueOf(commonItemView.LJIIIZ()));
                if (commonItemView.LJIIIZ()) {
                    C749650TMa c749650TMa = C749650TMa.LIZ;
                    commonItemView.getContext();
                    c749650TMa.getClass();
                    C749650TMa.LIZIZ("CheckDownload");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.PublishEnhancement$createDownloadItem$3", "com_ss_android_ugc_aweme_shortvideo_publish_PublishEnhancement$createDownloadItem$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        AspectRatio aspectRatio;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS31S0200000_18.l0)) {
            Function1<AspectRatio, Unit> function1 = ((CoverEditOperateScene) aCListenerS31S0200000_18.l1).getUiActions().LJIIIZ;
            if (((CoverEditOperateScene) aCListenerS31S0200000_18.l1).getUiStates().getState().LJIIIZ) {
                aspectRatio = AspectRatio.Ratio16_10.INSTANCE;
            } else {
                aspectRatio = AspectRatio.Ratio3_4.INSTANCE;
            }
            function1.invoke(aspectRatio);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.CoverEditOperateScene$initView$$inlined$setDebounceClickListener$5", "com_ss_android_ugc_aweme_tools_infini_cover_CoverEditOperateScene$initView$$inlined$setDebounceClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        String simpleName;
        AVChallenge aVChallenge;
        String str;
        AVChallenge aVChallenge2;
        String str2;
        if (((HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0).getAdapterPosition() != -1) {
            int iLIZ = HashTagCountLimitLevelExperiment.LIZ();
            if (iLIZ != 0 && iLIZ != 2) {
                if (iLIZ == 1) {
                    if (C0TKW.LIZIZ()) {
                        Application application = C2317371Fga.LIZ;
                        HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder horizontalHashTagListViewHolder = (HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0;
                        HashTagCountLimitLevelExperiment.LJFF(application, horizontalHashTagListViewHolder.c, horizontalHashTagListViewHolder.d);
                    } else {
                        HashTagMobHelper hashTagMobHelper = (HashTagMobHelper) ((HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0).e.getValue();
                        if (hashTagMobHelper != null) {
                            C0U4F c0u4f = (C0U4F) aCListenerS31S0200000_18.l1;
                            Integer numValueOf = Integer.valueOf(((HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0).getAdapterPosition());
                            HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder horizontalHashTagListViewHolder2 = (HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0;
                            hashTagMobHelper.cl1(c0u4f, numValueOf, horizontalHashTagListViewHolder2.c, Integer.valueOf(horizontalHashTagListViewHolder2.b));
                        }
                        HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder horizontalHashTagListViewHolder3 = (HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0;
                        Function2<Integer, AVChallenge, Unit> function2 = horizontalHashTagListViewHolder3.a;
                        Integer numValueOf2 = Integer.valueOf(horizontalHashTagListViewHolder3.getAdapterPosition());
                        AVChallenge aVChallenge3 = ((C0U4F) aCListenerS31S0200000_18.l1).LIZ;
                        Intrinsics.checkNotNullExpressionValue(aVChallenge3, "getChallenge(...)");
                        function2.invoke(numValueOf2, aVChallenge3);
                        C0U4F c0u4f2 = (C0U4F) aCListenerS31S0200000_18.l1;
                        HotSpotInfo hotSpotInfo = c0u4f2.LIZJ;
                        if (hotSpotInfo != null && (aVChallenge2 = c0u4f2.LIZ) != null && (str2 = aVChallenge2.challengeName) != null) {
                            C755570Tdg.LIZIZ(str2, hotSpotInfo);
                        }
                    }
                }
            } else {
                HashTagMobHelper hashTagMobHelper2 = (HashTagMobHelper) ((HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0).e.getValue();
                if (hashTagMobHelper2 != null) {
                    C0U4F c0u4f3 = (C0U4F) aCListenerS31S0200000_18.l1;
                    Integer numValueOf3 = Integer.valueOf(((HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0).getAdapterPosition());
                    HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder horizontalHashTagListViewHolder4 = (HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0;
                    hashTagMobHelper2.cl1(c0u4f3, numValueOf3, horizontalHashTagListViewHolder4.c, Integer.valueOf(horizontalHashTagListViewHolder4.b));
                }
                HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder horizontalHashTagListViewHolder5 = (HorizontalHashTagListAdapter.HorizontalHashTagListViewHolder) aCListenerS31S0200000_18.l0;
                Function2<Integer, AVChallenge, Unit> function22 = horizontalHashTagListViewHolder5.a;
                Integer numValueOf4 = Integer.valueOf(horizontalHashTagListViewHolder5.getAdapterPosition());
                AVChallenge aVChallenge4 = ((C0U4F) aCListenerS31S0200000_18.l1).LIZ;
                Intrinsics.checkNotNullExpressionValue(aVChallenge4, "getChallenge(...)");
                function22.invoke(numValueOf4, aVChallenge4);
                C0U4F c0u4f4 = (C0U4F) aCListenerS31S0200000_18.l1;
                HotSpotInfo hotSpotInfo2 = c0u4f4.LIZJ;
                if (hotSpotInfo2 != null && (aVChallenge = c0u4f4.LIZ) != null && (str = aVChallenge.challengeName) != null) {
                    C755570Tdg.LIZIZ(str, hotSpotInfo2);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS31S0200000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.has4.HorizontalHashTagListAdapter$HorizontalHashTagListViewHolder$bind$1", "com_ss_android_ugc_aweme_video_hashtag_HorizontalHashTagListAdapter$HorizontalHashTagListViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$0(ACListenerS31S0200000_18 aCListenerS31S0200000_18, View view) {
        PermissionPanelScene permissionPanelScene;
        boolean z;
        C0THC c0thc = (C0THC) aCListenerS31S0200000_18.l0;
        C0TAY c0tay = (C0TAY) aCListenerS31S0200000_18.l1;
        if (c0thc.LIZ != null) {
            C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
            int i = 0;
            if (currentUser != null && currentUser.LJII() && 5 != c0thc.LJFF) {
                VideoPublishEditModel videoPublishEditModel = c0thc.LJI;
                if (videoPublishEditModel != null && videoPublishEditModel.isXGUpdatedUserPublishVideo() && (!c0thc.LJI.isPublishDyStar() || currentUser.LJIIIIZZ())) {
                    z = true;
                } else {
                    z = false;
                }
                c0thc.LJIIIZ = z;
                VideoPublishEditModel videoPublishEditModel2 = c0thc.LJI;
                if (videoPublishEditModel2 != null && videoPublishEditModel2.getEditPermissionModel() != null && c0thc.LJI.getEditPermissionModel().getXgPrivateType() != null) {
                    c0thc.LJIIIIZZ = c0thc.LJI.getEditPermissionModel().getXgPrivateType().intValue();
                }
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJJJJZI()) {
                AObjectS190S0200000_18 aObjectS190S0200000_18 = new AObjectS190S0200000_18(c0thc, c0tay, 1);
                HashMap map = new HashMap();
                map.put("enter_from", "video_post_page");
                map.put("isPublish", Boolean.TRUE);
                map.put("isNewStory", Boolean.FALSE);
                map.put("enter_method", Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()));
                ArrayList arrayList = new ArrayList();
                PermissionSettingItem permissionSettingItem = c0thc.LIZJ;
                if (permissionSettingItem != null && permissionSettingItem.getExcludeUserList() != null) {
                    arrayList.addAll(c0thc.LIZJ.getExcludeUserList());
                }
                ArrayList arrayList2 = new ArrayList();
                PermissionSettingItem permissionSettingItem2 = c0thc.LIZJ;
                if (permissionSettingItem2 != null && permissionSettingItem2.getPartSeeUserList() != null) {
                    arrayList2.addAll(c0thc.LIZJ.getPartSeeUserList());
                }
                PublishPermissionParams.Builder builder = new PublishPermissionParams.Builder();
                builder.lifecycleOwner(c0thc.LIZ);
                int i2 = c0thc.LJFF;
                PermissionPanelScene[] permissionPanelSceneArr = (PermissionPanelScene[]) PermissionPanelScene.getEntries().toArray(new PermissionPanelScene[0]);
                int length = permissionPanelSceneArr.length;
                while (true) {
                    if (i < length) {
                        permissionPanelScene = permissionPanelSceneArr[i];
                        if (permissionPanelScene.getValue() == i2) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        permissionPanelScene = PermissionPanelScene.PUBLISH;
                        break;
                    }
                }
                builder.scene(permissionPanelScene);
                builder.initPermission(c0thc.LIZJ.getPermission());
                builder.excludeUserList(arrayList);
                builder.partSeeUserList(arrayList2);
                builder.isPaidToWatch(c0thc.LIZIZ());
                builder.extraMobMap(map);
                builder.onResultListener(aObjectS190S0200000_18);
                privacyPermissionService.LJJLIIIJILLIZJL(builder.build());
                return;
            }
            privacyPermissionService.LJJIIZ(c0thc.LIZ.getFragmentManager(), new C2255641DAh(c0thc.LJFF, c0thc.LIZJ.getPermission(), c0thc.LIZJ.getAllowRecommend(), c0thc.LIZJ.getExcludeUserList(), c0thc.LIZJ.getPartSeeUserList(), "", true, null, c0thc.LIZIZ(), c0thc.LJIIIIZZ, c0thc.LJIIIZ, c0thc.LJIIJ), null, new AObjectS190S0200000_18(c0thc, c0tay, 2));
        }
    }

    public ACListenerS31S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
