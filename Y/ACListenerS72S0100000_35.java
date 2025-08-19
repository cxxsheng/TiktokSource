package Y;

import X.AbstractC1805820wz3;
import X.C0JML;
import X.C0LWE;
import X.C0XNL;
import X.C1363180lT7;
import X.C1770180w3Z;
import X.C1771850w6G;
import X.C1772060w6b;
import X.C1774490wAW;
import X.C1774500wAX;
import X.C1777140wEn;
import X.C1777160wEp;
import X.C1777370wFA;
import X.C1778370wGm;
import X.C1781620wM1;
import X.C1781670wM6;
import X.C1781680wM7;
import X.C1782000wMd;
import X.C1782170wMu;
import X.C1797150wl4;
import X.C1798580wnN;
import X.C1803300wuz;
import X.C1803310wv0;
import X.C1803320wv1;
import X.C1803330wv2;
import X.C20626615gj;
import X.C20627515gs;
import X.C2150408Nv;
import X.C2208811BQe;
import X.C2317371Fga;
import X.C482310Ip0;
import X.C496360JRv;
import X.C942740aWz;
import X.InterfaceC1731420v33;
import X.InterfaceC1845690y1M;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.Location;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.byted.mgl.merge.service.model.BdpMap;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.publish.ratio.PublishRatioComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog;
import com.bytedance.bdp.app.miniapp.se.share.ShareConfirmDialog;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.locate.map.BdpMapActivity;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ixigua.commonui.uikit.dialog.XGAlertDialog;
import com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$findViews$1$1$call$1;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserActivity;
import com.ixigua.xgmediachooser.other.BucketType;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.minigame.merge.miniapp.game.announcement.ui.AncDialog;
import com.minigame.merge.miniapp.map.AppbrandChooseLocationActivity;
import com.minigame.merge.miniapp.map.AppbrandMapActivity;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CancelCollectFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.mlbbpage.SharePopDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.minigame.merge.reenter.ReenterGameDialog;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggAudioView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.tt.miniapp.event.InnerEventHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class ACListenerS72S0100000_35 implements View.OnClickListener {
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
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
        }
    }

    public ACListenerS72S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$0(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$1(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$1(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$13(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$10(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$14(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$11(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$15(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$12(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$16(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$13(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$17(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$14(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$18(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$15(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$19(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$16(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$2(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$2(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$20(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$17(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$21(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$18(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$22(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$19(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$23(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$20(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$24(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$21(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$25(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$22(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$26(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$23(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$27(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$24(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$28(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$25(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$29(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$26(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$3(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$3(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$30(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$27(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$31(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$28(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$32(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$29(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$33(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$30(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$34(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$31(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$35(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$32(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$36(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$33(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$39(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$34(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$4(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$4(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$40(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$35(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$41(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$36(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$42(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$37(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$5(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$5(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$6(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$6(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$7(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$7(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$8(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$8(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$9(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS72S0100000_35, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
            LIZ$9(aCListenerS72S0100000_35, view);
        }
    }

    public static final void onClick$10(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        throw null;
    }

    public static final void onClick$11(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        throw null;
    }

    public static final void onClick$12(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
            ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
            throw null;
        }
        OperateMonitor.onClick(view, ACListenerS72S0100000_35.class.getName());
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        ((ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        throw null;
    }

    public static final void onClick$37(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aCListenerS72S0100000_35.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(appbrandLiveWindow.LJJIIJ, appbrandLiveWindow.LJJIIJZLJL);
        appbrandLiveWindow.LJJIFFI = true;
        MiniGameEventBridge.INSTANCE.dispatchEventAsync(appbrandLiveWindow.LJFF.getAppInfo().getAppId(), "on_live_little_window_close", null);
        appbrandLiveWindow.LIZ(false);
        appbrandLiveWindow.LJFF(new C1363180lT7(appbrandLiveWindow, "close"));
    }

    public static final void onClick$38(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String str;
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aCListenerS72S0100000_35.l0;
        VideoLiveManager videoLiveManager = appbrandLiveWindow.LJIJI;
        if (videoLiveManager != null) {
            boolean z = !appbrandLiveWindow.LJJIII;
            appbrandLiveWindow.LJJIII = z;
            videoLiveManager.setMute(Boolean.valueOf(z));
            appbrandLiveWindow.LJIIZILJ.setSelected(appbrandLiveWindow.LJJIII);
            if (appbrandLiveWindow.LJJIII) {
                str = "volume_close";
            } else {
                str = "volume_open";
            }
            appbrandLiveWindow.LJFF(new C1363180lT7(appbrandLiveWindow, str));
        }
    }

    public static void LIZ$27(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        C1798580wnN c1798580wnN = (C1798580wnN) ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        C482310Ip0.LJJIJIL(c1798580wnN.LIZJ.LIZ, "close", AbstractC1805820wz3.LJIJJ);
        c1798580wnN.LIZJ.LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.ShareConfirmDialog$onCreate$3", "com_minigame_merge_miniapp_share_ShareConfirmDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        C2208811BQe c2208811BQe = new C2208811BQe(((C1778370wGm) aCListenerS72S0100000_35.l0).c, 0);
        C2208811BQe.LIZIZ(R.string.__res_0x7f114ea7, 0, 6, c2208811BQe);
        c2208811BQe.LJI = 0;
        c2208811BQe.LIZ(2, R.string.__res_0x7f11b71c, new DialogInterface.OnClickListener() { // from class: X.0wGl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        String simpleName = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new XGAlertDialog(c2208811BQe));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$0(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
        C1803320wv1 c1803320wv1 = bdpMapActivity.p;
        C1803320wv1 c1803320wv12 = bdpMapActivity.q;
        if (c1803320wv1 != null && c1803320wv12 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amapuri://route/plan/?sourceApplication=");
            sb.append(C1803310wv0.LIZIZ(bdpMapActivity));
            sb.append("&sname=");
            sb.append(c1803320wv1.LIZ);
            sb.append("&slat=");
            sb.append(c1803320wv1.LIZIZ.latitude);
            sb.append("&slon=");
            sb.append(c1803320wv1.LIZIZ.longitude);
            sb.append("&dname=");
            sb.append(c1803320wv12.LIZ);
            sb.append("&dlat=");
            sb.append(c1803320wv12.LIZIZ.latitude);
            sb.append("&dlon=");
            sb.append(c1803320wv12.LIZIZ.longitude);
            sb.append("&dev=0&t=2");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(bdpMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((BdpMapActivity) aCListenerS72S0100000_35.l0).h.isShowing()) {
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).h.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$10", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
        C1803320wv1 c1803320wv1 = bdpMapActivity.p;
        C1803320wv1 c1803320wv12 = bdpMapActivity.q;
        if (c1803320wv1 != null && c1803320wv12 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("baidumap://map/direction?coord_type=gcj02&origin_region=");
            sb.append(c1803320wv1.LIZ);
            sb.append("&origin=name:");
            sb.append(c1803320wv1.LIZ);
            sb.append("|latlng:");
            sb.append(c1803320wv1.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803320wv1.LIZIZ.longitude);
            sb.append("&destination_region=");
            sb.append(c1803320wv12.LIZ);
            sb.append("&destination=name:");
            sb.append(c1803320wv12.LIZ);
            sb.append("|latlng:");
            sb.append(c1803320wv12.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803320wv12.LIZIZ.longitude);
            sb.append("&mode=walking");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(bdpMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((BdpMapActivity) aCListenerS72S0100000_35.l0).h.isShowing()) {
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).h.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$11", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        Resources resources;
        Configuration configuration;
        aCListenerS72S0100000_35.getClass();
        String simpleName = null;
        if (C2150408Nv.LIZ()) {
            C1777140wEn c1777140wEn = (C1777140wEn) aCListenerS72S0100000_35.l0;
            FragmentActivity activity = c1777140wEn.getActivity();
            if (activity != null && (resources = activity.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                configuration.orientation = 1;
            }
            String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f11b8fd);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1777140wEn.vV(string);
            C1777160wEp c1777160wEp = c1777140wEn.j;
            if (c1777160wEp == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCoverEditPresenter");
                c1777160wEp = null;
            }
            String str = c1777140wEn.u;
            c1777160wEp.getClass();
            if (str != null && !TextUtils.isEmpty(str)) {
                c1777160wEp.LIZIZ.LIZIZ(new C1777370wFA(str), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$11(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        aCListenerS72S0100000_35.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "video_edit_page");
        bundle.putString("element_from", "click_edit_my_video_cover");
        TextView textView = ((C1770180w3Z) aCListenerS72S0100000_35.l0).v;
        Intrinsics.checkNotNull(textView);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C1770180w3Z c1770180w3Z = (C1770180w3Z) aCListenerS72S0100000_35.l0;
        C0LWE c0lwe = new C0LWE<List<? extends VideoAttachment>, Activity>() { // from class: X.0LVr
            @Override // X.C0LWE
            public final void LIZ(Object obj, FragmentActivity fragmentActivity) {
                Uri uri;
                List list = (List) obj;
                if (!list.isEmpty() && (uri = ((VideoAttachment) CollectionsKt___CollectionsKt.first(list)).h) != null) {
                    VideoAttachment videoAttachment = c1770180w3Z.k;
                    if (videoAttachment != null) {
                        videoAttachment.h = uri;
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new XGVideoCutFragment$findViews$1$1$call$1(C0LW6.LIZ(), c1770180w3Z, uri, null), 3, null);
                }
            }
        };
        C1774490wAW c1774490wAW = new C1774490wAW();
        BucketType mediaType = BucketType.VIDEO;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        GalleryRequest galleryRequest = c1774490wAW.LIZ;
        galleryRequest.getClass();
        galleryRequest.LIZJ = mediaType;
        c1774490wAW.LIZ.LIZLLL = false;
        GalleryRequest galleryRequest2 = c1774490wAW.LIZ;
        galleryRequest2.LIZ = c0lwe;
        C1774500wAX.LIZ = galleryRequest2;
        Intent intent = new Intent(context, (Class<?>) NewXGMediaChooserActivity.class);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        if (!bundle.isEmpty()) {
            intent.putExtras(bundle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$12(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        int i;
        String simpleName;
        ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.LIZLLL();
        BdpAppContext bdpAppContext = ((AncDialog) aCListenerS72S0100000_35.l0).appContext;
        if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
            i = 1;
        } else {
            i = 2;
        }
        C482310Ip0.LJIIJJI(bdpAppContext, i, "intercept", "link");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initInterceptView$1", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initInterceptView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.clickConfirmBtn();
        AncDialog ancDialog = (AncDialog) aCListenerS72S0100000_35.l0;
        int i = 1;
        if (ancDialog.anc.LJIIJJI == 1) {
            ancDialog.ancItemClickCallBack.LIZ();
        }
        BdpAppContext bdpAppContext = ((AncDialog) aCListenerS72S0100000_35.l0).appContext;
        if (!((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
            i = 2;
        }
        C482310Ip0.LJIIJJI(bdpAppContext, i, "intercept", "close");
        ((AncDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initInterceptView$2", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initInterceptView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String str;
        int i;
        String simpleName;
        String str2 = ((AncDialog) aCListenerS72S0100000_35.l0).anc.LJII;
        if (Intrinsics.areEqual(str2, "mgl_reboot")) {
            ((AncDialog) aCListenerS72S0100000_35.l0).dismiss();
            ((LaunchAppService) ((AncDialog) aCListenerS72S0100000_35.l0).appContext.getService(LaunchAppService.class)).restartApp(false, "try again later");
            str = "reboot";
        } else if (Intrinsics.areEqual(str2, "mgl_exit")) {
            ((AncDialog) aCListenerS72S0100000_35.l0).dismiss();
            ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.LIZ();
            str = "close";
        } else {
            ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.LIZLLL();
            str = "link";
        }
        BdpAppContext bdpAppContext = ((AncDialog) aCListenerS72S0100000_35.l0).appContext;
        if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
            i = 1;
        } else {
            i = 2;
        }
        C482310Ip0.LJIIJJI(bdpAppContext, i, LiveAudienceAvatarConfig.DEFAULT, str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initNormalView$1", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initNormalView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.clickConfirmBtn();
        AncDialog ancDialog = (AncDialog) aCListenerS72S0100000_35.l0;
        int i = 2;
        if (ancDialog.anc.LJIIJJI == 1) {
            ancDialog.ancItemClickCallBack.LIZ();
            BdpAppContext bdpAppContext = ((AncDialog) aCListenerS72S0100000_35.l0).appContext;
            if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
                i = 1;
            }
            C482310Ip0.LJIIJJI(bdpAppContext, i, LiveAudienceAvatarConfig.DEFAULT, "close");
        } else {
            BdpAppContext bdpAppContext2 = ancDialog.appContext;
            if (((AnnouncementService) bdpAppContext2.getService(AnnouncementService.class)).isFirstFrameReady()) {
                i = 1;
            }
            C482310Ip0.LJIIJJI(bdpAppContext2, i, LiveAudienceAvatarConfig.DEFAULT, "confirm");
        }
        ((AncDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initNormalView$2", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initNormalView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        int i;
        String simpleName;
        ((AncDialog) aCListenerS72S0100000_35.l0).ancItemClickCallBack.LIZ();
        BdpAppContext bdpAppContext = ((AncDialog) aCListenerS72S0100000_35.l0).appContext;
        if (((AnnouncementService) bdpAppContext.getService(AnnouncementService.class)).isFirstFrameReady()) {
            i = 1;
        } else {
            i = 2;
        }
        C482310Ip0.LJIIJJI(bdpAppContext, i, "privacy", "close");
        ((AncDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.ui.AncDialog$initPrivacyView$4", "com_minigame_merge_miniapp_game_announcement_ui_AncDialog$initPrivacyView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        if (Intrinsics.areEqual(((TextView) ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0)._$_findCachedViewById(R.id.nld)).getText(), ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).getString(R.string.__res_0x7f11596f))) {
            AppbrandChooseLocationActivity appbrandChooseLocationActivity = (AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0;
            BdpPoiInfo bdpPoiInfo = appbrandChooseLocationActivity.f8307t;
            if (bdpPoiInfo != null) {
                Intent intent = new Intent();
                intent.putExtra("poi", bdpPoiInfo);
                appbrandChooseLocationActivity.setResult(-1, intent);
            } else {
                appbrandChooseLocationActivity.setResult(0);
            }
            appbrandChooseLocationActivity.finish();
        } else {
            TimonTransmit.android_view_View_removeCallbacks(((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0)._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).y);
            BdpLocator.ISearchTask iSearchTask = ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).w;
            if (iSearchTask != null) {
                iSearchTask.cancel();
            }
            AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = (AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0;
            appbrandChooseLocationActivity2.transitionScene(appbrandChooseLocationActivity2.g);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandChooseLocationActivity$initListener$2", "com_minigame_merge_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandChooseLocationActivity appbrandChooseLocationActivity = (AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0;
        Location location = appbrandChooseLocationActivity.q;
        if (location != null) {
            Intrinsics.checkNotNull(location);
            double latitude = location.getLatitude();
            Location location2 = ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).q;
            Intrinsics.checkNotNull(location2);
            appbrandChooseLocationActivity.X3(new BdpLatLng(latitude, location2.getLongitude()), true, true);
        }
        BdpMap bdpMap = ((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).l;
        Intrinsics.checkNotNull(bdpMap);
        bdpMap.setScale(((AppbrandChooseLocationActivity) aCListenerS72S0100000_35.l0).j);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandChooseLocationActivity$initListener$3", "com_minigame_merge_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
        C1803330wv2 c1803330wv2 = appbrandMapActivity.v;
        C1803330wv2 c1803330wv22 = appbrandMapActivity.w;
        if (c1803330wv2 != null && c1803330wv22 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amapuri://route/plan/?sourceApplication=");
            sb.append(C1803300wuz.LIZIZ(appbrandMapActivity));
            sb.append("&sname=");
            sb.append(c1803330wv2.LIZ);
            sb.append("&slat=");
            sb.append(c1803330wv2.LIZIZ.latitude);
            sb.append("&slon=");
            sb.append(c1803330wv2.LIZIZ.longitude);
            sb.append("&dname=");
            sb.append(c1803330wv22.LIZ);
            sb.append("&dlat=");
            sb.append(c1803330wv22.LIZIZ.latitude);
            sb.append("&dlon=");
            sb.append(c1803330wv22.LIZIZ.longitude);
            sb.append("&dev=0&t=2");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appbrandMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.isShowing()) {
            ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$10", "com_minigame_merge_miniapp_map_AppbrandMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
        C1803330wv2 c1803330wv2 = appbrandMapActivity.v;
        C1803330wv2 c1803330wv22 = appbrandMapActivity.w;
        if (c1803330wv2 != null && c1803330wv22 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("baidumap://map/direction?coord_type=gcj02&origin_region=");
            sb.append(c1803330wv2.LIZ);
            sb.append("&origin=name:");
            sb.append(c1803330wv2.LIZ);
            sb.append("|latlng:");
            sb.append(c1803330wv2.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803330wv2.LIZIZ.longitude);
            sb.append("&destination_region=");
            sb.append(c1803330wv22.LIZ);
            sb.append("&destination=name:");
            sb.append(c1803330wv22.LIZ);
            sb.append("|latlng:");
            sb.append(c1803330wv22.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803330wv22.LIZIZ.longitude);
            sb.append("&mode=walking");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appbrandMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.isShowing()) {
            ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$11", "com_minigame_merge_miniapp_map_AppbrandMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
        appbrandMapActivity.s = true;
        if (appbrandMapActivity.f8309t != null) {
            Location location = appbrandMapActivity.x;
            if (location != null) {
                appbrandMapActivity.z.showLocateBluePoint(location);
            }
            AppbrandMapActivity appbrandMapActivity2 = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
            appbrandMapActivity2.z.moveCameraToLatLng(appbrandMapActivity2.f8309t);
            ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).z.setScale(r0.y);
            if (!Objects.equals(((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable((AppbrandMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f084844).getConstantState())) {
                ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.setImageResource(R.drawable.__res_0x7f084844);
            }
        }
        ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).z.startLocation();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$6", "com_minigame_merge_miniapp_map_AppbrandMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
        C1803330wv2 c1803330wv2 = appbrandMapActivity.v;
        C1803330wv2 c1803330wv22 = appbrandMapActivity.w;
        if (c1803330wv2 != null && c1803330wv22 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qqmap://map/routeplan?referer=");
            sb.append(C1803300wuz.LIZIZ(appbrandMapActivity));
            sb.append("&type=walk&from=");
            sb.append(c1803330wv2.LIZ);
            sb.append("&fromcoord=");
            sb.append(c1803330wv2.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803330wv2.LIZIZ.longitude);
            sb.append("&to=");
            sb.append(c1803330wv22.LIZ);
            sb.append("&tocoord=");
            sb.append(c1803330wv22.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803330wv22.LIZIZ.longitude);
            sb.append("&policy=0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(appbrandMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.isShowing()) {
            ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$9", "com_minigame_merge_miniapp_map_AppbrandMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        C1798580wnN c1798580wnN = (C1798580wnN) ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        AbstractC1805820wz3 abstractC1805820wz3 = c1798580wnN.LIZJ;
        Activity activity = c1798580wnN.LIZ;
        ShareInfoModel shareInfoModel = c1798580wnN.LIZIZ;
        abstractC1805820wz3.getClass();
        Boolean bool = Boolean.TRUE;
        shareInfoModel.shareDirect = bool;
        abstractC1805820wz3.LJIJI = bool;
        abstractC1805820wz3.LIZ(activity, shareInfoModel);
        C482310Ip0.LJJIJIL(c1798580wnN.LIZJ.LIZ, "quick", AbstractC1805820wz3.LJIJJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.ShareConfirmDialog$onCreate$1", "com_minigame_merge_miniapp_share_ShareConfirmDialog$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).dismiss();
        C1798580wnN c1798580wnN = (C1798580wnN) ((com.minigame.merge.miniapp.share.ShareConfirmDialog) aCListenerS72S0100000_35.l0).getShareConfirmListener();
        c1798580wnN.LIZJ.LIZ(c1798580wnN.LIZ, c1798580wnN.LIZIZ);
        C482310Ip0.LJJIJIL(c1798580wnN.LIZJ.LIZ, LiveAudienceAvatarConfig.DEFAULT, AbstractC1805820wz3.LJIJJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.ShareConfirmDialog$onCreate$2", "com_minigame_merge_miniapp_share_ShareConfirmDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String str;
        String str2;
        Integer num;
        Boolean bool;
        Integer num2;
        ((CancelCollectFragment) aCListenerS72S0100000_35.l0).deleteCollectedProduct();
        C20627515gs params = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        String simpleName = null;
        if (params != null) {
            str = params.LJIIJJI;
        } else {
            str = null;
        }
        C20627515gs params2 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params2 != null) {
            str2 = params2.LIZIZ;
        } else {
            str2 = null;
        }
        C20627515gs params3 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params3 != null) {
            num = params3.LIZ;
        } else {
            num = null;
        }
        C20627515gs params4 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params4 != null) {
            bool = params4.LIZLLL;
        } else {
            bool = null;
        }
        C20627515gs params5 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params5 != null) {
            num2 = params5.LIZJ;
        } else {
            num2 = null;
        }
        C20626615gj.LIZIZ(bool, num, num2, str, str2, "delete");
        ((CancelCollectFragment) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CancelCollectFragment$onViewCreated$1", "com_ss_android_ugc_aweme_commerce_sdk_collection_CancelCollectFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String str;
        String str2;
        Integer num;
        Boolean bool;
        Integer num2;
        aCListenerS72S0100000_35.getClass();
        C20627515gs params = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        String simpleName = null;
        if (params != null) {
            str = params.LJIIJJI;
        } else {
            str = null;
        }
        C20627515gs params2 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params2 != null) {
            str2 = params2.LIZIZ;
        } else {
            str2 = null;
        }
        C20627515gs params3 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params3 != null) {
            num = params3.LIZ;
        } else {
            num = null;
        }
        C20627515gs params4 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params4 != null) {
            bool = params4.LIZLLL;
        } else {
            bool = null;
        }
        C20627515gs params5 = ((CancelCollectFragment) aCListenerS72S0100000_35.l0).getParams();
        if (params5 != null) {
            num2 = params5.LIZJ;
        } else {
            num2 = null;
        }
        C20626615gj.LIZIZ(bool, num, num2, str, str2, "cancel");
        ((CancelCollectFragment) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.CancelCollectFragment$onViewCreated$2", "com_ss_android_ugc_aweme_commerce_sdk_collection_CancelCollectFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
        bdpMapActivity.f7428m = true;
        if (bdpMapActivity.n != null) {
            Location location = bdpMapActivity.r;
            if (location != null) {
                bdpMapActivity.f7429t.showLocateBluePoint(location);
            }
            BdpMapActivity bdpMapActivity2 = (BdpMapActivity) aCListenerS72S0100000_35.l0;
            bdpMapActivity2.f7429t.moveCameraToLatLng(bdpMapActivity2.n);
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).f7429t.setScale(r0.s);
            if (!Objects.equals(((BdpMapActivity) aCListenerS72S0100000_35.l0).b.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable((BdpMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f0809de).getConstantState())) {
                ((BdpMapActivity) aCListenerS72S0100000_35.l0).b.setImageResource(R.drawable.__res_0x7f0809de);
            }
        }
        try {
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).f7429t.startLocation();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$5", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$5__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.loc7.map.BdpMapActivity$5", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String uid;
        aCListenerS72S0100000_35.getClass();
        InterfaceC1845690y1M openPlatform = PlatformAbility.LIZIZ.getOpenPlatform();
        String simpleName = ((SharePopDialog) aCListenerS72S0100000_35.l0).getActivity().getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        openPlatform.LJFF(simpleName);
        ((SharePopDialog) aCListenerS72S0100000_35.l0).dismiss();
        InterfaceC1731420v33<Boolean> callback = ((SharePopDialog) aCListenerS72S0100000_35.l0).getCallback();
        if (callback != null) {
            callback.onResult(Boolean.FALSE);
        }
        SharePopDialog sharePopDialog = (SharePopDialog) aCListenerS72S0100000_35.l0;
        IMUser user = sharePopDialog.getUser();
        String simpleName2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sharePopDialog.logGameInvitePopup(String.valueOf(uid), "cancel", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
                sb.append(',');
                if (view != null) {
                    simpleName2 = view.getClass().getSimpleName();
                }
                sb.append(simpleName2);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mlbbpage.SharePopDialog$initListener$2", "com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String uid;
        Editable text;
        String str;
        ((SharePopDialog) aCListenerS72S0100000_35.l0).sendMsg();
        ((SharePopDialog) aCListenerS72S0100000_35.l0).dismiss();
        InterfaceC1731420v33<Boolean> callback = ((SharePopDialog) aCListenerS72S0100000_35.l0).getCallback();
        if (callback != null) {
            callback.onResult(Boolean.TRUE);
        }
        SharePopDialog sharePopDialog = (SharePopDialog) aCListenerS72S0100000_35.l0;
        IMUser user = sharePopDialog.getUser();
        String simpleName = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        String strValueOf = String.valueOf(uid);
        EditText editText = ((SharePopDialog) aCListenerS72S0100000_35.l0).leaveMsg;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        if (TextUtils.isEmpty(text)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sharePopDialog.logGameInvitePopup(strValueOf, "send", str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mlbbpage.SharePopDialog$initListener$3", "com_ss_android_ugc_aweme_im_business_mlbbpage_SharePopDialog$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        Object obj;
        String simpleName;
        ReenterGameDialog reenterGameDialog = (ReenterGameDialog) aCListenerS72S0100000_35.l0;
        reenterGameDialog.mpReenterDialogResult(reenterGameDialog.mDialogType, reenterGameDialog.isCheckSubscribe, reenterGameDialog.isCheckOfficialAccount, reenterGameDialog.countOfClickFollowOfficialAccount, "allow");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "checked";
        if (((ReenterGameDialog) aCListenerS72S0100000_35.l0).isCheckOfficialAccount) {
            obj = "checked";
        } else {
            obj = "not_check";
        }
        linkedHashMap.put("official", obj);
        linkedHashMap.put("sec_uid", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mAwemeSecId);
        linkedHashMap.put("uid", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mAwemeUid);
        if (!((ReenterGameDialog) aCListenerS72S0100000_35.l0).isCheckSubscribe) {
            str = "not_check";
        }
        linkedHashMap.put("subscribe", str);
        linkedHashMap.put("template_id", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mSubscribeTemplateId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(((ReenterGameDialog) aCListenerS72S0100000_35.l0).mSubscribeAction);
        linkedHashMap.put("action", StringBuilderCache.release(sb));
        ReenterGameDialog reenterGameDialog2 = (ReenterGameDialog) aCListenerS72S0100000_35.l0;
        ((C0JML) reenterGameDialog2.mListener).LIZ(linkedHashMap, reenterGameDialog2.mDialogType);
        ((ReenterGameDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ree1.ReenterGameDialog$1", "com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        ReenterGameDialog reenterGameDialog = (ReenterGameDialog) aCListenerS72S0100000_35.l0;
        reenterGameDialog.mpReenterDialogResult(reenterGameDialog.mDialogType, reenterGameDialog.isCheckSubscribe, reenterGameDialog.isCheckOfficialAccount, reenterGameDialog.countOfClickFollowOfficialAccount, "deny");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("subscribe", "not_check");
        linkedHashMap.put("sec_uid", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mAwemeSecId);
        linkedHashMap.put("uid", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mAwemeUid);
        linkedHashMap.put("official", "not_check");
        linkedHashMap.put("template_id", ((ReenterGameDialog) aCListenerS72S0100000_35.l0).mSubscribeTemplateId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(((ReenterGameDialog) aCListenerS72S0100000_35.l0).mSubscribeAction);
        linkedHashMap.put("action", StringBuilderCache.release(sb));
        ReenterGameDialog reenterGameDialog2 = (ReenterGameDialog) aCListenerS72S0100000_35.l0;
        ((C0JML) reenterGameDialog2.mListener).LIZ(linkedHashMap, reenterGameDialog2.mDialogType);
        ((ReenterGameDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ree1.ReenterGameDialog$2", "com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        final C1782170wMu c1782170wMu = ((C1781680wM7) aCListenerS72S0100000_35.l0).b;
        int i = c1782170wMu.h;
        if (i == 1) {
            C1781670wM6.LIZIZ(c1782170wMu.a, new BdpActivityResultRequest.Callback() { // from class: X.0wM8
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent) {
                    BdpActivityResultRequest.Callback callback = c1782170wMu.g;
                    if (callback != null) {
                        callback.onActivityResult(i2, i3, intent);
                    }
                }
            });
        } else if (i == 2) {
            C1781670wM6.LIZJ(c1782170wMu.a, 60, new BdpActivityResultRequest.Callback() { // from class: X.0wM9
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent) {
                    BdpActivityResultRequest.Callback callback = c1782170wMu.g;
                    if (callback != null) {
                        callback.onActivityResult(i2, i3, intent);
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
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.ada.BdpMediaGridAdapter$CameraHolder$1", "com_bytedance_bdp_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        C1782000wMd c1782000wMd = ((C1781620wM1) aCListenerS72S0100000_35.l0).b;
        int i = c1782000wMd.f;
        if (i == 1) {
            final Activity activity = (Activity) c1782000wMd.b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add("android.permission.CAMERA");
            if (Build.VERSION.SDK_INT < 33) {
                linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(activity, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.c_s.chooser"), linkedHashSet, new AbsPermitListener() { // from class: X.0wM0
                public final /* synthetic */ int LIZIZ = 10;

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onDenied(List<PermitResult> list) {
                }

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onGranted() {
                    Uri uriFromFile;
                    File extCacheDir = MglStorageUtils.getExtCacheDir(activity.getApplicationContext(), "image");
                    if (extCacheDir.exists() || extCacheDir.mkdirs()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(System.currentTimeMillis());
                        sb.append("-tmp.jpg");
                        File file = new File(extCacheDir, StringBuilderCache.release(sb));
                        C1781640wM3.LIZIZ = file.getAbsolutePath();
                        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        if (Build.VERSION.SDK_INT >= 24) {
                            uriFromFile = FileProvider.getUriForFile(activity, HostAppInfoUtil.getInstance().getFileProvider(), file);
                        } else {
                            uriFromFile = Uri.fromFile(file);
                        }
                        intent.putExtra("output", uriFromFile);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, this.LIZIZ);
                    }
                }
            });
        } else if (i == 2) {
            final Activity activity2 = (Activity) c1782000wMd.b;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add("android.permission.CAMERA");
            if (Build.VERSION.SDK_INT < 33) {
                linkedHashSet2.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(activity2, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.c_s.chooser"), linkedHashSet2, new AbsPermitListener() { // from class: X.0wLz
                public final /* synthetic */ int LIZIZ = 9;

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onDenied(List<PermitResult> list) {
                }

                @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                public final void onGranted() {
                    Uri uriFromFile;
                    Intent intent = new Intent();
                    intent.setAction("android.media.action.VIDEO_CAPTURE");
                    intent.addCategory("android.intent.category.DEFAULT");
                    Context applicationContext = activity2.getApplicationContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video/");
                    sb.append(System.currentTimeMillis());
                    sb.append(".3pg");
                    File extCacheDir = MglStorageUtils.getExtCacheDir(applicationContext, StringBuilderCache.release(sb));
                    if (!extCacheDir.getParentFile().exists()) {
                        extCacheDir.getParentFile().mkdirs();
                    }
                    C1781640wM3.LIZ = extCacheDir.getAbsolutePath();
                    if (Build.VERSION.SDK_INT >= 24) {
                        uriFromFile = FileProvider.getUriForFile(activity2, HostAppInfoUtil.getInstance().getFileProvider(), extCacheDir);
                    } else {
                        uriFromFile = Uri.fromFile(extCacheDir);
                    }
                    intent.putExtra("output", uriFromFile);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, this.LIZIZ);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.ada.MediaGridAdapter$CamerHolder$1", "com_minigame_merge_miniapp_chooser_adapter_MediaGridAdapter$CamerHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
        C1803320wv1 c1803320wv1 = bdpMapActivity.p;
        C1803320wv1 c1803320wv12 = bdpMapActivity.q;
        if (c1803320wv1 != null && c1803320wv12 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qqmap://map/routeplan?referer=");
            sb.append(C1803310wv0.LIZIZ(bdpMapActivity));
            sb.append("&type=walk&from=");
            sb.append(c1803320wv1.LIZ);
            sb.append("&fromcoord=");
            sb.append(c1803320wv1.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803320wv1.LIZIZ.longitude);
            sb.append("&to=");
            sb.append(c1803320wv12.LIZ);
            sb.append("&tocoord=");
            sb.append(c1803320wv12.LIZIZ.latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(c1803320wv12.LIZIZ.longitude);
            sb.append("&policy=0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(bdpMapActivity, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
        if (((BdpMapActivity) aCListenerS72S0100000_35.l0).h.isShowing()) {
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).h.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$9", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        NowPublishViewModel nowPublishViewModel;
        NowCameraRatio nowCameraRatioZk1;
        String simpleName;
        NowPublishViewModel nowPublishViewModel2 = ((PublishRatioComponent) aCListenerS72S0100000_35.l0).LIZIZ;
        if ((nowPublishViewModel2 == null || !nowPublishViewModel2.j.LIZIZ()) && (nowPublishViewModel = ((PublishRatioComponent) aCListenerS72S0100000_35.l0).LIZIZ) != null && (nowCameraRatioZk1 = nowPublishViewModel.Zk1()) != null) {
            NowCameraRatio nowCameraRatio = NowCameraRatio.One2One;
            if (nowCameraRatioZk1 == nowCameraRatio) {
                nowCameraRatio = NowCameraRatio.Four2Three;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch ratio afterRatio = ");
            sb.append(nowCameraRatio);
            C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
            ((LiveData) ((PublishRatioComponent) aCListenerS72S0100000_35.l0).LIZIZ.f5244m.getValue()).setValue(new Pair(nowCameraRatioZk1, nowCameraRatio));
            C1772060w6b c1772060w6b = C1772060w6b.LIZ;
            String mobDesc = nowCameraRatio.getMobDesc();
            c1772060w6b.getClass();
            C1772060w6b.LJFF(mobDesc, "upload");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS72S0100000_35.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.pu.ratio.PublishRatioComponent$initView$1", "com_bytedance_alligator_tools_now_camera_publish_ratio_PublishRatioComponent$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        InnerEventHelper.mpAwemeFollowPopupClick(((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAppContext(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getUid(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAwemeId(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getName(), "nick_name");
        ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).openProfileForResult();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.aw.AwemeFollowDialog$4", "com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        InnerEventHelper.mpAwemeFollowPopupClick(((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAppContext(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getUid(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAwemeId(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getName(), "head");
        ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).openProfileForResult();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.aw.AwemeFollowDialog$5", "com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        InnerEventHelper.mpAwemeFollowPopupClick(((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAppContext(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getUid(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAwemeId(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getName(), "closed");
        InnerEventHelper.mpAwemeFollowPopupClickResult(((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAppContext(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getUid(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAwemeId(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getName(), "fail");
        FollowAwemeCallback callback = ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getCallback();
        if (callback != null) {
            callback.onFailure(-4, "user cancel");
        }
        InnerEventHelper.mpAwemeFollowResult(((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAppContext(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getAwemeId(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getName(), ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).getUid(), Boolean.FALSE, ProfileManager.VERSION, "user_cancel", "cp_function_api");
        ((AwemeFollowDialog) aCListenerS72S0100000_35.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.aw.AwemeFollowDialog$6", "com_bytedance_bdp_app_miniapp_se_business_aweme_AwemeFollowDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(final ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        com.bytedance.bdp.service.plug.map.model.BdpLatLng bdpLatLng;
        if (TextUtils.equals(((BdpMapActivity) aCListenerS72S0100000_35.l0).g.getText(), ((BdpMapActivity) aCListenerS72S0100000_35.l0).getResources().getString(R.string.__res_0x7f110ca4))) {
            BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
            com.bytedance.bdp.service.plug.map.model.BdpLatLng bdpLatLng2 = bdpMapActivity.o;
            if (bdpLatLng2 != null && (bdpLatLng = bdpMapActivity.n) != null) {
                bdpMapActivity.f7429t.searchRouteAndShowOverlay(bdpLatLng, bdpLatLng2, new BdpMap.SearchRouteCompleteListener() { // from class: X.0wv3
                    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.SearchRouteCompleteListener
                    public final void onSearchRouteComplete() {
                        BdpMapActivity bdpMapActivity2 = (BdpMapActivity) this.LIZ.l0;
                        TextView textView = bdpMapActivity2.g;
                        if (textView != null) {
                            textView.setText(bdpMapActivity2.getResources().getString(R.string.__res_0x7f110ca5));
                        }
                    }
                });
            }
            if (!Objects.equals(((BdpMapActivity) aCListenerS72S0100000_35.l0).b.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable((BdpMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f0809dd).getConstantState())) {
                ((BdpMapActivity) aCListenerS72S0100000_35.l0).b.setImageResource(R.drawable.__res_0x7f0809dd);
            }
        } else {
            if (((BdpMapActivity) aCListenerS72S0100000_35.l0).f7429t.isRouteOverlayShowing()) {
                ((BdpMapActivity) aCListenerS72S0100000_35.l0).f7429t.removeRouteOverlay();
                BdpMapActivity bdpMapActivity2 = (BdpMapActivity) aCListenerS72S0100000_35.l0;
                bdpMapActivity2.g.setText(bdpMapActivity2.getResources().getString(R.string.__res_0x7f110ca4));
            }
            if (!Objects.equals(((BdpMapActivity) aCListenerS72S0100000_35.l0).b.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable((BdpMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f0809de).getConstantState())) {
                ((BdpMapActivity) aCListenerS72S0100000_35.l0).b.setImageResource(R.drawable.__res_0x7f0809dd);
            }
        }
        if (((BdpMapActivity) aCListenerS72S0100000_35.l0).h.isShowing()) {
            ((BdpMapActivity) aCListenerS72S0100000_35.l0).h.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$13", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(final ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpLatLng bdpLatLng;
        if (TextUtils.equals(((AppbrandMapActivity) aCListenerS72S0100000_35.l0).l.getText(), ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).getResources().getString(R.string.__res_0x7f115a1e))) {
            AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
            BdpLatLng bdpLatLng2 = appbrandMapActivity.u;
            if (bdpLatLng2 != null && (bdpLatLng = appbrandMapActivity.f8309t) != null) {
                appbrandMapActivity.z.searchRouteAndShowOverlay(bdpLatLng, bdpLatLng2, new BdpMap.SearchRouteCompleteListener() { // from class: X.0wuy
                    @Override // com.byted.mgl.merge.service.model.BdpMap.SearchRouteCompleteListener
                    public final void onSearchRouteComplete() {
                        AppbrandMapActivity appbrandMapActivity2 = (AppbrandMapActivity) this.LIZ.l0;
                        TextView textView = appbrandMapActivity2.l;
                        if (textView != null) {
                            textView.setText(appbrandMapActivity2.getResources().getString(R.string.__res_0x7f115a1f));
                        }
                    }
                });
            }
            if (!Objects.equals(((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable((AppbrandMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f084843).getConstantState())) {
                ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.setImageResource(R.drawable.__res_0x7f084843);
            }
        } else {
            if (((AppbrandMapActivity) aCListenerS72S0100000_35.l0).z.isRouteOverlayShowing()) {
                ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).z.removeRouteOverlay();
                AppbrandMapActivity appbrandMapActivity2 = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
                appbrandMapActivity2.l.setText(appbrandMapActivity2.getResources().getString(R.string.__res_0x7f115a1e));
            }
            if (!Objects.equals(((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable((AppbrandMapActivity) aCListenerS72S0100000_35.l0, R.drawable.__res_0x7f084844).getConstantState())) {
                ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).g.setImageResource(R.drawable.__res_0x7f084843);
            }
        }
        if (((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.isShowing()) {
            ((AppbrandMapActivity) aCListenerS72S0100000_35.l0).f8308m.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS72S0100000_35.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$13", "com_minigame_merge_miniapp_map_AppbrandMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        AppbrandMapActivity appbrandMapActivity = (AppbrandMapActivity) aCListenerS72S0100000_35.l0;
        BdpLatLng bdpLatLng = appbrandMapActivity.u;
        if (bdpLatLng != null) {
            appbrandMapActivity.w = new C1803330wv2(appbrandMapActivity.p, bdpLatLng);
        }
        try {
            if (appbrandMapActivity.f8308m == null) {
                ArrayList arrayList = new ArrayList(4);
                if (C1803300wuz.LIZ(appbrandMapActivity, "com.baidu.BaiduMap")) {
                    arrayList.add(ResUtils.getString(R.string.__res_0x7f115a1b));
                }
                if (C1803300wuz.LIZ(appbrandMapActivity, "com.autonavi.minimap")) {
                    arrayList.add(ResUtils.getString(R.string.__res_0x7f115a1d));
                }
                if (C1803300wuz.LIZ(appbrandMapActivity, "com.tencent.map")) {
                    arrayList.add(ResUtils.getString(R.string.__res_0x7f115a20));
                }
                Dialog dialog = new Dialog(appbrandMapActivity, R.style.mgl_i_dialog_bottom_option);
                appbrandMapActivity.f8308m = dialog;
                dialog.setCancelable(true);
                appbrandMapActivity.f8308m.setCanceledOnTouchOutside(true);
                appbrandMapActivity.f8308m.requestWindowFeature(1);
                View viewInflate = LayoutInflater.from(appbrandMapActivity).inflate(R.layout.__res_0x7f0d2598, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nst);
                appbrandMapActivity.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn1);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn3);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn4);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnz);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnx);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nny);
                if (arrayList.contains(appbrandMapActivity.getResources().getString(R.string.__res_0x7f115a20))) {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
                } else {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 8);
                }
                if (arrayList.contains(appbrandMapActivity.getResources().getString(R.string.__res_0x7f115a1d))) {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 0);
                } else {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 8);
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 8);
                }
                if (arrayList.contains(appbrandMapActivity.getResources().getString(R.string.__res_0x7f115a1b))) {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 0);
                } else {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 8);
                }
                if (arrayList.isEmpty()) {
                    C496360JRv.LJIJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                }
                appbrandMapActivity.f8308m.setContentView(viewInflate);
                Window window = appbrandMapActivity.f8308m.getWindow();
                if (window != null) {
                    window.setGravity(80);
                    window.setDimAmount(0.0f);
                    window.setBackgroundDrawableResource(R.color.__res_0x7f06136a);
                    if (!appbrandMapActivity.isFinishing()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appbrandMapActivity.f8308m);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(appbrandMapActivity, 1236));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS72S0100000_35(appbrandMapActivity, 27));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS72S0100000_35(appbrandMapActivity, 22));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS72S0100000_35(appbrandMapActivity, 23));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(appbrandMapActivity, 1234));
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS72S0100000_35.toString());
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
                    return;
                }
                return;
            }
            if (!appbrandMapActivity.isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appbrandMapActivity.f8308m);
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$7", "com_minigame_merge_miniapp_map_AppbrandMapActivity$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appbrandMapActivity.l, new ACListenerS72S0100000_35(appbrandMapActivity, 24));
    }

    public static void LIZ$34(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        Integer numValueOf;
        String simpleName = null;
        try {
            if (!((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getIvAudioSwitch().isSelected()) {
                String authorUid = ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getAuthorUid();
                if (authorUid != null) {
                    C942740aWz.LIZ(authorUid, "voice", "click_play");
                }
                if (((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).j.LIZIZ()) {
                    DmtToast.makeNeutralToast(((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getContext(), ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getContext().getString(R.string.__res_0x7f110b26)).show();
                    if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(aCListenerS72S0100000_35.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                        return;
                    }
                    return;
                }
                ThanksDiggAudioView thanksDiggAudioView = (ThanksDiggAudioView) aCListenerS72S0100000_35.l0;
                if (thanksDiggAudioView.f != null) {
                    if (thanksDiggAudioView.h == null) {
                        thanksDiggAudioView.h = (AudioManager) ContextCompat.getSystemService(AppContextManager.INSTANCE.getApplicationContext(), AudioManager.class);
                    }
                    if (!thanksDiggAudioView.g) {
                        if (thanksDiggAudioView.i == null) {
                            thanksDiggAudioView.i = new C1797150wl4(thanksDiggAudioView);
                        }
                        AudioManager audioManager = thanksDiggAudioView.h;
                        if (audioManager != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, thanksDiggAudioView.i, 3, 2))) != null && numValueOf.intValue() == 1) {
                            thanksDiggAudioView.g = true;
                        }
                    }
                    thanksDiggAudioView.getPlayer().play();
                }
            } else if (((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).LIZ()) {
                ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getPlayer().pause();
                ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).LIZIZ();
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tha.ThanksDiggAudioView$initListener$1", "com_ss_android_ugc_aweme_socialnotice_view_diyview_thanks_ThanksDiggAudioView$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getIvAudioSwitch().setSelected(true ^ ((ThanksDiggAudioView) aCListenerS72S0100000_35.l0).getIvAudioSwitch().isSelected());
    }

    public static void LIZ$4(ACListenerS72S0100000_35 aCListenerS72S0100000_35, View view) {
        String simpleName;
        BdpMapActivity bdpMapActivity = (BdpMapActivity) aCListenerS72S0100000_35.l0;
        com.bytedance.bdp.service.plug.map.model.BdpLatLng bdpLatLng = bdpMapActivity.o;
        if (bdpLatLng != null) {
            bdpMapActivity.q = new C1803320wv1(bdpMapActivity.j, bdpLatLng);
        }
        try {
            if (bdpMapActivity.h == null) {
                ArrayList arrayList = new ArrayList(4);
                if (C1803310wv0.LIZ(bdpMapActivity, "com.baidu.BaiduMap")) {
                    arrayList.add(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca1));
                }
                if (C1803310wv0.LIZ(bdpMapActivity, "com.autonavi.minimap")) {
                    arrayList.add(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca3));
                }
                if (C1803310wv0.LIZ(bdpMapActivity, "com.tencent.map")) {
                    arrayList.add(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca6));
                }
                Dialog dialog = new Dialog(bdpMapActivity, R.style.__res_0x7f12067d);
                bdpMapActivity.h = dialog;
                dialog.setCancelable(true);
                bdpMapActivity.h.setCanceledOnTouchOutside(true);
                bdpMapActivity.h.requestWindowFeature(1);
                View viewInflate = LayoutInflater.from(bdpMapActivity).inflate(R.layout.__res_0x7f0d0591, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.buo);
                bdpMapActivity.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bup);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.buq);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bur);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bus);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bum);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bun);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.buk);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bul);
                if (arrayList.contains(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca6))) {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
                } else {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 8);
                }
                if (arrayList.contains(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca3))) {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 0);
                } else {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 8);
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 8);
                }
                if (arrayList.contains(bdpMapActivity.getResources().getString(R.string.__res_0x7f110ca1))) {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 0);
                } else {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 8);
                }
                if (arrayList.isEmpty()) {
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                }
                bdpMapActivity.h.setContentView(viewInflate);
                Window window = bdpMapActivity.h.getWindow();
                if (window != null) {
                    window.setGravity(80);
                    window.setDimAmount(0.0f);
                    window.setBackgroundDrawableResource(R.color.__res_0x7f0604e6);
                    if (!bdpMapActivity.isFinishing()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bdpMapActivity.h);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(bdpMapActivity, 9));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS72S0100000_35(bdpMapActivity, 5));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS72S0100000_35(bdpMapActivity, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new ACListenerS72S0100000_35(bdpMapActivity, 1));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(bdpMapActivity, 7));
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS72S0100000_35.toString());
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
                    return;
                }
                return;
            }
            if (!bdpMapActivity.isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bdpMapActivity.h);
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$6", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bdpMapActivity.g, new ACListenerS72S0100000_35(bdpMapActivity, 2));
    }
}
