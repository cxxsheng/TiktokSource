package Y;

import X.AbstractC1022640cbr;
import X.C0XNL;
import X.C14E0;
import X.C1BTA;
import X.C20139813kP;
import X.C20166313og;
import X.C20187213s3;
import X.C20188513sG;
import X.C20189513sQ;
import X.C20234413zf;
import X.C20235513zq;
import X.C202601149c;
import X.C202603149e;
import X.C202610149l;
import X.C788130Up6;
import X.InterfaceC1146810fq8;
import X.InterfaceC1684230tow;
import X.InterfaceC20272714Dy;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeBottomPresenter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.offlinemode.OfflineNetUnavailViewHolder;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.homepage.tablandback.TabLandBackCloseReason;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.LongPressCheckImageView;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ACListenerS77S0100000_40 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
        }
    }

    public static final void onClick$10(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ((SearchPageActivity) aCListenerS77S0100000_40.l0).X3();
    }

    public ACListenerS77S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$6(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ((C20235513zq) aCListenerS77S0100000_40.l0).LIZIZ.nf(false);
    }

    public static final void onClick$0(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$0(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$1(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$1(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$11(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        SearchPageActivity searchPageActivity = (SearchPageActivity) aCListenerS77S0100000_40.l0;
        searchPageActivity.finish();
        searchPageActivity.overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    public static final void onClick$12(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        SearchPageActivity searchPageActivity = (SearchPageActivity) aCListenerS77S0100000_40.l0;
        searchPageActivity.Z3();
        searchPageActivity.finish();
        searchPageActivity.overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    public static final void onClick$2(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$2(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$3(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$3(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$4(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$4(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$5(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$5(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$7(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$6(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$8(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$7(aCListenerS77S0100000_40, view);
        }
    }

    public static final void onClick$9(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS77S0100000_40, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS77S0100000_40.class.getName());
            LIZ$8(aCListenerS77S0100000_40, view);
        }
    }

    public static void LIZ$0(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String simpleName;
        C202601149c c202601149c = (C202601149c) aCListenerS77S0100000_40.l0;
        C202603149e c202603149e = c202601149c.i;
        if (c202603149e != null) {
            int i = c202601149c.h;
            if (i >= 0) {
                c202601149c.a.LIZJ(i, c202603149e);
            }
            Context context = c202601149c.itemView.getContext();
            int adapterPosition = c202601149c.getAdapterPosition() + 1;
            if (context != null) {
                C202610149l c202610149l = new C202610149l("kol_video_click");
                c202610149l.LJ = c202603149e.LIZ;
                c202610149l.LJFF = Integer.valueOf(c202603149e.LIZIZ);
                c202610149l.LJII = c202603149e.LJIIIZ;
                c202610149l.LJI = Integer.valueOf(adapterPosition);
                c202610149l.LJIIIIZZ = c202603149e.LJIIJ;
                c202610149l.LJIIIZ = "head_kol_video_page";
                c202610149l.LJI();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eck.hea5.w.KolBottomCardViewHolder$1$1", "com_ss_android_ugc_aweme_commerce_sdk_eckolvideo_head_widget_KolBottomCardViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String simpleName;
        aCListenerS77S0100000_40.getClass();
        OfflineReportEvent.LJJIIJ = OfflineReportEvent.LJJIII;
        ImageView imageView = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox;
        Intrinsics.checkNotNull(imageView);
        if (!imageView.isSelected()) {
            ImageView imageView2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox;
            if (imageView2 != null) {
                imageView2.setSelected(true);
            }
            ImageView imageView3 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox150;
            if (imageView3 != null) {
                imageView3.setSelected(false);
            }
            ImageView imageView4 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox200;
            if (imageView4 != null) {
                imageView4.setSelected(false);
            }
            if (OfflineModeLiteExp.LIZ()) {
                C20188513sG settingDialogVM = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM != null) {
                    settingDialogVM.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount100 - 50);
                }
            } else {
                C20188513sG settingDialogVM2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM2 != null) {
                    settingDialogVM2.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount100);
                }
            }
            OfflineReportEvent.LJJIII = 1;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.OfflineModeSettingDialog$initView$1", "com_ss_android_ugc_aweme_feed_cache_offlinemode_OfflineModeSettingDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String simpleName;
        aCListenerS77S0100000_40.getClass();
        OfflineReportEvent.LJJIIJ = OfflineReportEvent.LJJIII;
        ImageView imageView = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox150;
        Intrinsics.checkNotNull(imageView);
        if (!imageView.isSelected()) {
            ImageView imageView2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox150;
            if (imageView2 != null) {
                imageView2.setSelected(true);
            }
            ImageView imageView3 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox;
            if (imageView3 != null) {
                imageView3.setSelected(false);
            }
            ImageView imageView4 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox200;
            if (imageView4 != null) {
                imageView4.setSelected(false);
            }
            if (OfflineModeLiteExp.LIZ()) {
                C20188513sG settingDialogVM = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM != null) {
                    settingDialogVM.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount150 - 50);
                }
            } else {
                C20188513sG settingDialogVM2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM2 != null) {
                    settingDialogVM2.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount150);
                }
            }
            OfflineReportEvent.LJJIII = 2;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.OfflineModeSettingDialog$initView$2", "com_ss_android_ugc_aweme_feed_cache_offlinemode_OfflineModeSettingDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String simpleName;
        aCListenerS77S0100000_40.getClass();
        OfflineReportEvent.LJJIIJ = OfflineReportEvent.LJJIII;
        ImageView imageView = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox200;
        Intrinsics.checkNotNull(imageView);
        if (!imageView.isSelected()) {
            ImageView imageView2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox200;
            if (imageView2 != null) {
                imageView2.setSelected(true);
            }
            ImageView imageView3 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox;
            if (imageView3 != null) {
                imageView3.setSelected(false);
            }
            ImageView imageView4 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCheckBox150;
            if (imageView4 != null) {
                imageView4.setSelected(false);
            }
            if (OfflineModeLiteExp.LIZ()) {
                C20188513sG settingDialogVM = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM != null) {
                    settingDialogVM.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount200 - 50);
                }
            } else {
                C20188513sG settingDialogVM2 = ((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).getSettingDialogVM();
                if (settingDialogVM2 != null) {
                    settingDialogVM2.Yk1(((OfflineModeSettingDialog) aCListenerS77S0100000_40.l0).mCacheCount200);
                }
            }
            OfflineReportEvent.LJJIII = 3;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.OfflineModeSettingDialog$initView$3", "com_ss_android_ugc_aweme_feed_cache_offlinemode_OfflineModeSettingDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        Boolean boolValueOf;
        C20188513sG settingDialogVM;
        C20188513sG settingDialogVM2;
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager2;
        aCListenerS77S0100000_40.getClass();
        OfflineReportEvent.LJJII = SystemClock.uptimeMillis();
        OfflineModeBottomPresenter offlineModeBottomPresenter = (OfflineModeBottomPresenter) aCListenerS77S0100000_40.l0;
        String simpleName = null;
        if (!offlineModeBottomPresenter.getDetailFeedContext().getActivity().isFinishing()) {
            if (offlineModeBottomPresenter.d == null) {
                Fragment fragmentP2 = offlineModeBottomPresenter.getDetailFeedContext().getFeedContext().getFragmentP();
                if (fragmentP2 != null && (childFragmentManager2 = fragmentP2.getChildFragmentManager()) != null) {
                    fragmentFindFragmentByTag = childFragmentManager2.findFragmentByTag("top_news_dialog");
                } else {
                    fragmentFindFragmentByTag = null;
                }
                OfflineModeSettingDialog offlineModeSettingDialog = (OfflineModeSettingDialog) fragmentFindFragmentByTag;
                offlineModeBottomPresenter.d = offlineModeSettingDialog;
                if (offlineModeSettingDialog == null) {
                    OfflineModeSettingDialog.Companion.getClass();
                    offlineModeBottomPresenter.d = new OfflineModeSettingDialog();
                }
                OfflineModeSettingDialog offlineModeSettingDialog2 = offlineModeBottomPresenter.d;
                if (offlineModeSettingDialog2 != null) {
                    offlineModeSettingDialog2.setFeedDetailContext(offlineModeBottomPresenter.getDetailFeedContext());
                }
            }
            OfflineModeSettingDialog offlineModeSettingDialog3 = offlineModeBottomPresenter.d;
            if (offlineModeSettingDialog3 != null) {
                Intrinsics.checkNotNull(offlineModeSettingDialog3);
                boolValueOf = Boolean.valueOf(offlineModeSettingDialog3.isDialogShowing(offlineModeSettingDialog3));
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && (fragmentP = offlineModeBottomPresenter.getDetailFeedContext().getFeedContext().getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
                try {
                    OfflineModeSettingDialog offlineModeSettingDialog4 = offlineModeBottomPresenter.d;
                    Intrinsics.checkNotNull(offlineModeSettingDialog4);
                    if (!offlineModeSettingDialog4.isAdded()) {
                        OfflineModeSettingDialog offlineModeSettingDialog5 = offlineModeBottomPresenter.d;
                        if (offlineModeSettingDialog5 != null) {
                            offlineModeSettingDialog5.showNow(childFragmentManager, "top_news_dialog");
                        }
                        OfflineReportEvent.LJJIFFI = SystemClock.uptimeMillis() - OfflineReportEvent.LJJII;
                        OfflineReportEvent.LJIIZILJ();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off26", "ssetlifr", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            OfflineModeSettingDialog offlineModeSettingDialog6 = offlineModeBottomPresenter.d;
            if (offlineModeSettingDialog6 != null && (settingDialogVM2 = offlineModeSettingDialog6.getSettingDialogVM()) != null) {
                settingDialogVM2.Yk1(OfflineKevaUtils.LIZLLL());
            }
            OfflineModeSettingDialog offlineModeSettingDialog7 = offlineModeBottomPresenter.d;
            if (offlineModeSettingDialog7 != null && (settingDialogVM = offlineModeSettingDialog7.getSettingDialogVM()) != null) {
                settingDialogVM.c.setValue(Boolean.valueOf(C20166313og.LIZ()));
            }
            OfflineModeSettingDialog offlineModeSettingDialog8 = offlineModeBottomPresenter.d;
            if (offlineModeSettingDialog8 != null) {
                offlineModeSettingDialog8.updateMemoryInfo(OfflineKevaUtils.LJ());
            }
            offlineModeBottomPresenter.T();
            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                OfflineModeSettingDialog offlineModeSettingDialog9 = offlineModeBottomPresenter.d;
                if (offlineModeSettingDialog9 != null) {
                    offlineModeSettingDialog9.setBtnClearView(true);
                }
            } else {
                OfflineModeSettingDialog offlineModeSettingDialog10 = offlineModeBottomPresenter.d;
                if (offlineModeSettingDialog10 != null) {
                    offlineModeSettingDialog10.setBtnClearView(false);
                }
            }
        }
        OfflineReportEvent.LJJI = 2;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ca.of.OfflineModeBottomPresenter$initView$1", "com_ss_android_ugc_aweme_feed_cache_offlinemode_OfflineModeBottomPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String simpleName;
        Fragment fragment = ((OfflineNetUnavailViewHolder) aCListenerS77S0100000_40.l0).h.LJ;
        if (fragment instanceof C20234413zf) {
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment");
            C20234413zf c20234413zf = (C20234413zf) fragment;
            if (!c20234413zf.L) {
                try {
                    c20234413zf.L = true;
                    FeedItemList feedItemListLJI = C20187213s3.LJI();
                    c20234413zf.f4122O = feedItemListLJI;
                    if (feedItemListLJI != null && feedItemListLJI.getItems() != null) {
                        List<Aweme> listSubList = C20187213s3.LJI().getItems().subList(((Keva) OfflineKevaUtils.LIZ.getValue()).getInt("current_position", 0) + 1, c20234413zf.f4122O.getItems().size());
                        InsertParam<Aweme> insertParam = new InsertParam<>(listSubList, c20234413zf.C + 1, true, listSubList.size());
                        T t2 = ((FeedFetchPresenter) c20234413zf.r).mModel;
                        if (t2 != 0) {
                            ((AbstractC1022640cbr) t2).LJJJJJ(insertParam, true);
                        }
                        c20234413zf.K = true;
                        c20234413zf.L = false;
                        c20234413zf.M = true;
                        Task.delay(500L).continueWith(new AContinuationS685S0100000_40(c20234413zf, 1));
                        c20234413zf.FR(c20234413zf.N);
                        if (c20234413zf.C == 0) {
                            OfflineReportEvent.LJJJZ = "net_status_page_launch";
                        } else {
                            OfflineReportEvent.LJJJZ = "net_status_page_feed";
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee21", "intoffite", "java/lang/Exception", ProfileManager.VERSION);
                    c20234413zf.L = false;
                    CrashlyticsWrapper.catchException(e);
                }
            }
            OfflineReportEvent.LJJZ = SystemClock.elapsedRealtime();
            ((OfflineNetUnavailViewHolder) aCListenerS77S0100000_40.l0).l.setClickable(false);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "OfflineNetUnavailViewHolder$enableInsertOffline$1_com_ss_android_ugc_aweme_feed_offlinemode_OfflineNetUnavailViewHolder$enableInsertOffline$1__onClick$___twin___");
            final OfflineNetUnavailViewHolder offlineNetUnavailViewHolder = (OfflineNetUnavailViewHolder) aCListenerS77S0100000_40.l0;
            transmitHandler.postDelayed(new Runnable() { // from class: X.0WO0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    offlineNetUnavailViewHolder.l.setClickable(true);
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.of.OfflineNetUnavailViewHolder$enableInsertOffline$1", "com_ss_android_ugc_aweme_feed_offlinemode_OfflineNetUnavailViewHolder$enableInsertOffline$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.14Dz] */
    public static void LIZ$6(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        String str;
        String str2;
        boolean z = true;
        ((MPFTabLandBackComponent) aCListenerS77S0100000_40.l0).g = true;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C14E0 c14e0 = ((MPFTabLandBackComponent) aCListenerS77S0100000_40.l0).c;
        String str3 = null;
        if (c14e0 != null) {
            str = c14e0.LIZ;
        } else {
            str = null;
        }
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (!z && C1BTA.LIZIZ.LJIJJ(str)) {
            MPFTabLandBackComponent mPFTabLandBackComponent = (MPFTabLandBackComponent) aCListenerS77S0100000_40.l0;
            mPFTabLandBackComponent.getClass();
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = mPFTabLandBackComponent.getActivity();
            c788130Up6.getClass();
            InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity);
            if (interfaceC1146810fq8 != null) {
                Bundle bundle = new Bundle();
                bundle.putString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.TabId), str);
                bundle.putString("enter_method", "click_return_button");
                bundle.putString("enter_from", "click_return_button");
                bundle.putString("route_cid", "MPFTabLandBackComponent_landTargetTab");
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                interfaceC1146810fq8.PR(bundle, mPFTabLandBackComponent.getActivity(), new ALambdaS474S0200000_1(mPFTabLandBackComponent, booleanRef2, 23));
                z2 = booleanRef2.element;
            }
            booleanRef.element = z2;
            InterfaceC20272714Dy interfaceC20272714Dy = ((MPFTabLandBackComponent) aCListenerS77S0100000_40.l0).d;
            if (interfaceC20272714Dy != null) {
                interfaceC20272714Dy.LIZJ();
            }
        } else {
            InterfaceC20272714Dy interfaceC20272714Dy2 = ((MPFTabLandBackComponent) aCListenerS77S0100000_40.l0).d;
            if (interfaceC20272714Dy2 != 0) {
                interfaceC20272714Dy2.LIZLLL(new Object() { // from class: X.14Dz
                });
            }
        }
        C14E0 c14e02 = ((MPFTabLandBackComponent) aCListenerS77S0100000_40.l0).c;
        if (c14e02 != null) {
            str2 = c14e02.LIZLLL;
            str3 = c14e02.LIZIZ;
        } else {
            str2 = null;
        }
        Integer numValueOf = Integer.valueOf(booleanRef.element ? 1 : 0);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("target_page", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("return_result", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_tap_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.land.back.TabLandBackMobHelper", "com.ss.android.ugc.aweme.homepage.tab.land.back.TabLandBackMobHelper", "mobClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
        MPFTabLandBackComponent mPFTabLandBackComponent2 = (MPFTabLandBackComponent) aCListenerS77S0100000_40.l0;
        Intrinsics.checkNotNull(view);
        mPFTabLandBackComponent2.LLI(view, TabLandBackCloseReason.CLICK);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS77S0100000_40.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tet.bas8.mai6.MPFTabLandBackComponent$setOnClickListener$1", "com_ss_android_ugc_aweme_homepage_tetris_basebusiness_mainfragment_MPFTabLandBackComponent$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        int level;
        Drawable background;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        final ListenAwemeFastForwardPresenter listenAwemeFastForwardPresenter = (ListenAwemeFastForwardPresenter) aCListenerS77S0100000_40.l0;
        ListenAwemeNewPlayer listenAwemeNewPlayerX = listenAwemeFastForwardPresenter.X();
        String simpleName = null;
        if (listenAwemeNewPlayerX != null) {
            if (listenAwemeNewPlayerX.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow = listenAwemeNewPlayerX.LJI;
                if (interfaceC1684230tow == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow = null;
                }
                long currentPosition = interfaceC1684230tow.getPlayer().getCurrentPosition();
                InterfaceC1684230tow interfaceC1684230tow2 = listenAwemeNewPlayerX.LJI;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                Long lValueOf = Long.valueOf(interfaceC1684230tow2.getPlayer().getDuration());
                if (lValueOf.longValue() > 0) {
                    float fLongValue = lValueOf.longValue();
                    float fMin = (Math.min(currentPosition + 15000.0f, fLongValue) / fLongValue) * 100;
                    InterfaceC1684230tow interfaceC1684230tow3 = listenAwemeNewPlayerX.LJI;
                    if (interfaceC1684230tow3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow3 = null;
                    }
                    interfaceC1684230tow3.getPlayer().seek(fMin);
                }
            } else {
                ISimPlayer iSimPlayer = listenAwemeNewPlayerX.LJFF;
                if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                    long currentPosition2 = videoInfoProvider.getCurrentPosition();
                    ISimPlayer.IVideoInfoProvider videoInfoProvider2 = listenAwemeNewPlayerX.LJFF.getVideoInfoProvider();
                    if (videoInfoProvider2 != null) {
                        Long lValueOf2 = Long.valueOf(videoInfoProvider2.getDuration());
                        if (lValueOf2.longValue() > 0) {
                            float fLongValue2 = lValueOf2.longValue();
                            listenAwemeNewPlayerX.LJFF.seek((Math.min(currentPosition2 + 15000.0f, fLongValue2) / fLongValue2) * 100);
                        }
                    }
                }
            }
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = listenAwemeFastForwardPresenter.X();
        if (listenAwemeNewPlayerX2 != null && listenAwemeNewPlayerX2.LJI()) {
            listenAwemeNewPlayerX2.LJIIJJI();
        }
        LongPressCheckImageView longPressCheckImageView = listenAwemeFastForwardPresenter.i;
        if (longPressCheckImageView != null && (background = longPressCheckImageView.getBackground()) != null) {
            level = background.getLevel();
        } else {
            level = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(level, 10000);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS224S0100000_40(listenAwemeFastForwardPresenter, 1));
        valueAnimatorOfInt.setDuration(700L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.13sS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Drawable background2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LongPressCheckImageView longPressCheckImageView2 = listenAwemeFastForwardPresenter.i;
                if (longPressCheckImageView2 != null && (background2 = longPressCheckImageView2.getBackground()) != null) {
                    background2.setLevel(0);
                }
            }
        });
        valueAnimatorOfInt.start();
        ValueAnimator valueAnimator = listenAwemeFastForwardPresenter.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        listenAwemeFastForwardPresenter.j = valueAnimatorOfInt;
        ListenAwemeFragmentVM listenAwemeFragmentVMU = listenAwemeFastForwardPresenter.U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LIZLLL(listenAwemeFragmentVMU, "front", "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.con7.ListenAwemeFastForwardPresenter$onBind$1", "com_ss_android_ugc_aweme_listen_v2_presenter_control_ListenAwemeFastForwardPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS77S0100000_40 aCListenerS77S0100000_40, View view) {
        int level;
        Drawable background;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        final C20189513sQ c20189513sQ = (C20189513sQ) aCListenerS77S0100000_40.l0;
        ListenAwemeNewPlayer listenAwemeNewPlayerX = c20189513sQ.X();
        String simpleName = null;
        if (listenAwemeNewPlayerX != null) {
            if (listenAwemeNewPlayerX.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow = listenAwemeNewPlayerX.LJI;
                if (interfaceC1684230tow == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow = null;
                }
                long currentPosition = interfaceC1684230tow.getPlayer().getCurrentPosition();
                InterfaceC1684230tow interfaceC1684230tow2 = listenAwemeNewPlayerX.LJI;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                if (Long.valueOf(interfaceC1684230tow2.getPlayer().getDuration()).longValue() > 0) {
                    float fMax = (Math.max(currentPosition - 15000, 0L) / r1.longValue()) * 100;
                    InterfaceC1684230tow interfaceC1684230tow3 = listenAwemeNewPlayerX.LJI;
                    if (interfaceC1684230tow3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow3 = null;
                    }
                    interfaceC1684230tow3.getPlayer().seek(fMax);
                }
            } else {
                ISimPlayer iSimPlayer = listenAwemeNewPlayerX.LJFF;
                if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                    long currentPosition2 = videoInfoProvider.getCurrentPosition();
                    ISimPlayer.IVideoInfoProvider videoInfoProvider2 = listenAwemeNewPlayerX.LJFF.getVideoInfoProvider();
                    if (videoInfoProvider2 != null) {
                        if (Long.valueOf(videoInfoProvider2.getDuration()).longValue() > 0) {
                            listenAwemeNewPlayerX.LJFF.seek((Math.max(currentPosition2 - 15000, 0L) / r1.longValue()) * 100);
                        }
                    }
                }
            }
        }
        ListenAwemeNewPlayer listenAwemeNewPlayerX2 = c20189513sQ.X();
        if (listenAwemeNewPlayerX2 != null && listenAwemeNewPlayerX2.LJI()) {
            listenAwemeNewPlayerX2.LJIIJJI();
        }
        DuxImageView duxImageView = c20189513sQ.i;
        if (duxImageView != null && (background = duxImageView.getBackground()) != null) {
            level = background.getLevel();
        } else {
            level = 0;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(level, 10000);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS224S0100000_40(c20189513sQ, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.13sR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Drawable background2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                DuxImageView duxImageView2 = c20189513sQ.i;
                if (duxImageView2 != null && (background2 = duxImageView2.getBackground()) != null) {
                    background2.setLevel(0);
                }
            }
        });
        valueAnimatorOfInt.setDuration(700L);
        valueAnimatorOfInt.start();
        ValueAnimator valueAnimator = c20189513sQ.j;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        c20189513sQ.j = valueAnimatorOfInt;
        ListenAwemeFragmentVM listenAwemeFragmentVMU = c20189513sQ.U();
        if (listenAwemeFragmentVMU != null) {
            C20139813kP.LIZLLL(listenAwemeFragmentVMU, "back", "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS77S0100000_40.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.pre.con7.ListenAwemeRewindPresenter$onBind$1", "com_ss_android_ugc_aweme_listen_v2_presenter_control_ListenAwemeRewindPresenter$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
