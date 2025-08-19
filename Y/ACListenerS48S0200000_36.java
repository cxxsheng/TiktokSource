package Y;

import X.C0B7U;
import X.C0FF8;
import X.C0XNL;
import X.C1056600dUd;
import X.C1246904nY;
import X.C1373505Ja;
import X.C16YO;
import X.C1726060uuP;
import X.C1730040v0p;
import X.C1736950vBy;
import X.C1754050vdY;
import X.C1812780xAH;
import X.C1812790xAI;
import X.C1813080xAl;
import X.C1814670xDK;
import X.C1817510xHu;
import X.C1827790xYU;
import X.C1833860xiH;
import X.C1833870xiI;
import X.C1838010xoy;
import X.C1838840xqJ;
import X.C1839430xrG;
import X.C1839560xrT;
import X.C1840170xsS;
import X.C1842120xvb;
import X.C1843850xyO;
import X.C1844660xzh;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1849870y86;
import X.C1850100y8T;
import X.C1850580y9F;
import X.C1850600y9H;
import X.C1850650y9M;
import X.C1850660y9N;
import X.C1850840y9f;
import X.C1851580yAr;
import X.C1854550yFe;
import X.C1857350yKA;
import X.C1858740yMP;
import X.C1866710yZG;
import X.C20835916Yo;
import X.C20836016Yp;
import X.C579310Mh4;
import X.C970390bFa;
import X.InterfaceC1740150vH8;
import X.InterfaceC1819490xL6;
import X.InterfaceC1820380xMX;
import X.InterfaceC1838040xp1;
import X.InterfaceC1838970xqW;
import X.InterfaceC1840180xsT;
import X.InterfaceC1844670xzi;
import X.InterfaceC1848850y6S;
import X.InterfaceC1849890y88;
import X.InterfaceC1849940y8D;
import X.InterfaceC1861250yQS;
import X.InterfaceC555920LkR;
import X.InterfaceC559030LpS;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.effect.XrGameExtra;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xr.widget.dialog.XrUserInfoDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.NoDoubleClickUtils;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.extension.group.GroupExtensionDialog;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.dialog.B2CModeGuideDialog;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.CommentSelectPublicGroupOtherGroupItemView;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.ImShareGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.TopRecommendOnlineUserListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.VirtualAvatarEntryViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.PromotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuide;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopRecommendOnlineUserListViewHolder;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchActivity;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.ss.android.ugc.aweme.im.search.ui.JumpToIntegratedSearchVH;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS27S2200000_36;
import kotlin.jvm.internal.ALambdaS32S2000000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.EventBus;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ACListenerS48S0200000_36 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException, PendingIntent.CanceledException {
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
        }
    }

    public static final void onClick$0(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$0(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$1(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$1(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$10(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$10(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$11(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$11(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$12(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$12(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$13(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$13(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$14(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$14(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$15(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$15(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$16(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$16(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$17(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$17(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$18(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$18(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$19(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$19(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$2(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$2(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$20(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$20(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$21(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$21(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$22(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$22(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$23(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$23(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$24(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$24(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$25(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) throws PendingIntent.CanceledException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$25(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$26(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$26(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$27(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        C1858740yMP c1858740yMP = (C1858740yMP) aCListenerS48S0200000_36.l0;
        C0B7U c0b7u = (C0B7U) aCListenerS48S0200000_36.l1;
        if (c1858740yMP.a != null && c0b7u != null) {
            c0b7u.LLILII(c1858740yMP.b, 2, view.getContext(), c1858740yMP.a);
        }
    }

    public static final void onClick$3(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$3(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$4(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$4(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$5(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$5(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$6(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$6(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$7(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$7(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$8(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$8(aCListenerS48S0200000_36, view);
        }
    }

    public static final void onClick$9(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS48S0200000_36, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS48S0200000_36.class.getName());
            LIZ$9(aCListenerS48S0200000_36, view);
        }
    }

    public static void LIZ$0(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) throws Resources.NotFoundException {
        XrGameExtra xrGameExtraLIZ;
        Integer numValueOf;
        C1813080xAl c1813080xAl = (C1813080xAl) aCListenerS48S0200000_36.l0;
        String simpleName = null;
        if (!c1813080xAl.LIZIZ) {
            C1812780xAH c1812780xAH = (C1812780xAH) aCListenerS48S0200000_36.l1;
            if (c1812780xAH.m2()) {
                c1812780xAH.a.LIZ(c1813080xAl);
            } else if (c1812780xAH.i != null) {
                synchronized (c1812780xAH) {
                    C1813080xAl c1813080xAl2 = c1812780xAH.i;
                    if (c1813080xAl2 != null) {
                        Intrinsics.checkNotNull(c1813080xAl2);
                        xrGameExtraLIZ = C1812790xAI.LIZ(c1813080xAl2.LIZ);
                    } else {
                        xrGameExtraLIZ = null;
                    }
                }
                String string = XQContext.INSTANCE.getContextSecurity().getResources().getString(R.string.__res_0x7f11ba89);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                if (xrGameExtraLIZ != null) {
                    numValueOf = Integer.valueOf(xrGameExtraLIZ.getMin_count());
                } else {
                    numValueOf = null;
                }
                objArr[0] = String.valueOf(numValueOf);
                String str = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                XrToast xrToast = XrToast.a;
                ToastType toastType = ToastType.TYPE_SHOW_GLOBAL;
                xrToast.getClass();
                XrToast.LIZJ(null, str, toastType, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.pa.v.XrGameListViewHolder$bindData$1", "com_bytedance_android_xr_business_effect_panel_view_XrGameListViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String enterMethodForFollow;
        XrEvnModel xrEvnModel;
        aCListenerS48S0200000_36.getClass();
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        Context context = ((XrUserInfoDialog) aCListenerS48S0200000_36.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1814670xDK c1814670xDK = (C1814670xDK) aCListenerS48S0200000_36.l1;
        String str = c1814670xDK.LIZ;
        String str2 = c1814670xDK.LIZIZ;
        XrUserInfoDialog xrUserInfoDialog = (XrUserInfoDialog) aCListenerS48S0200000_36.l0;
        String str3 = xrUserInfoDialog.FOLLOW_ONE;
        boolean zIsInFeedShare = xrUserInfoDialog.isInFeedShare();
        String simpleName = null;
        if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
            enterMethodForFollow = xrEvnModel.getEnterMethodForFollow();
        } else {
            enterMethodForFollow = null;
        }
        final XrUserInfoDialog xrUserInfoDialog2 = (XrUserInfoDialog) aCListenerS48S0200000_36.l0;
        XrHostUtils.LIZIZ(context, str, str2, str3, zIsInFeedShare, enterMethodForFollow, new InterfaceC1820380xMX<Integer>() { // from class: X.0xAN
            @Override // X.InterfaceC1820380xMX
            public final void onResult(Integer num) {
                Integer num2 = num;
                C1814670xDK c1814670xDK2 = XrUserManager.LIZIZ.get(xrUserInfoDialog2.getUid());
                if (c1814670xDK2 != null) {
                    c1814670xDK2.LJIIZILJ = 3;
                }
                if (num2 != null && num2.intValue() == 4) {
                    XrUserInfoDialog xrUserInfoDialog3 = xrUserInfoDialog2;
                    AppCompatButton appCompatButton = xrUserInfoDialog3.mConcern;
                    if (appCompatButton != null) {
                        appCompatButton.setText(xrUserInfoDialog3.getContext().getResources().getString(R.string.__res_0x7f11ba3a));
                    }
                } else {
                    XrUserInfoDialog xrUserInfoDialog4 = xrUserInfoDialog2;
                    AppCompatButton appCompatButton2 = xrUserInfoDialog4.mConcern;
                    if (appCompatButton2 != null) {
                        appCompatButton2.setText(xrUserInfoDialog4.getContext().getResources().getString(R.string.__res_0x7f11ba37));
                    }
                }
                AppCompatButton appCompatButton3 = xrUserInfoDialog2.mConcern;
                if (appCompatButton3 != null) {
                    appCompatButton3.setEnabled(false);
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.w.di.XrUserInfoDialog$initViewAndData$7", "com_bytedance_android_xr_widget_dialog_XrUserInfoDialog$initViewAndData$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String simpleName;
        aCListenerS48S0200000_36.getClass();
        C970390bFa.LIZ(((ImShareGroupDialog) aCListenerS48S0200000_36.l0).conversationId);
        IShareAbility share = PlatformAbility.LIZIZ.getShare();
        Context context = ((C1246904nY) aCListenerS48S0200000_36.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SharePackage sharePackage = ((ImShareGroupDialog) aCListenerS48S0200000_36.l0).sharePackage;
        Intrinsics.checkNotNull(sharePackage);
        share.executeSharePlatformQRCodeAction(context, sharePackage);
        ((ImShareGroupDialog) aCListenerS48S0200000_36.l0).logGroupInvitePanelClick("qrcode");
        ((ImShareGroupDialog) aCListenerS48S0200000_36.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.ImShareGroupDialog$getShareQrCodeView$1$1", "com_ss_android_ugc_aweme_im_sdk_group_ImShareGroupDialog$getShareQrCodeView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS48S0200000_36.l0)) {
            InterfaceC1861250yQS.LIZ.getClass();
            C1730040v0p.LIZ.getClass();
            SDKManager.o.getIMHandlerCenter().retryInitIM();
            BaseSessionListLogic baseSessionListLogic = ((RipsSessionListAdapter) aCListenerS48S0200000_36.l1).D;
            if (baseSessionListLogic == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listLogic");
                baseSessionListLogic = null;
            }
            baseSessionListLogic.resetInitLoadStatus();
            C1866710yZG.LJFF("homepage_message_load_fail_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("action_type", "api_fail")));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.RipsSessionListAdapter$getNewErrorText$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_list_RipsSessionListAdapter$getNewErrorText$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        aCListenerS48S0200000_36.getClass();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("awe_type", "avatar_guide");
        c1849320y7D.LJJIFFI("type", "business");
        c1849320y7D.LJJIFFI("click_type", "cell");
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ((VirtualAvatarGuide) aCListenerS48S0200000_36.l0));
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
        C1754050vdY.LJ().LIZ.storeBoolean("show_virtual_entrance_dot", false);
        VirtualAvatarEntryViewHolder virtualAvatarEntryViewHolder = (VirtualAvatarEntryViewHolder) aCListenerS48S0200000_36.l1;
        if (virtualAvatarEntryViewHolder.e) {
            ImageView imageView = virtualAvatarEntryViewHolder.j;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RemoteImageView remoteImageView = ((VirtualAvatarEntryViewHolder) aCListenerS48S0200000_36.l1).k;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            ((VirtualAvatarEntryViewHolder) aCListenerS48S0200000_36.l1).e = false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1740150vH8 interaction = platformAbility.getInteraction();
        Context context2 = ((VirtualAvatarEntryViewHolder) aCListenerS48S0200000_36.l1).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        interaction.LIZ(context2, "message", "online_board_guide", "im_emoji", platformAbility.getAccount().getCurUser(), false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS48S0200000_36.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.ada.VirtualAvatarEntryViewHolder$bind$3", "com_ss_android_ugc_aweme_im_sdk_relations_adapter_VirtualAvatarEntryViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String aweType;
        int iIntValue;
        aCListenerS48S0200000_36.getClass();
        String strLIZ = C1851580yAr.LIZ(((C1850100y8T) aCListenerS48S0200000_36.l0).LIZ);
        InterfaceC1849940y8D interfaceC1849940y8D = ((C1850100y8T) aCListenerS48S0200000_36.l0).LIZLLL;
        if (interfaceC1849940y8D == null || (aweType = interfaceC1849940y8D.getAweType()) == null) {
            aweType = "recommend";
        }
        Integer num = ((C1850100y8T) aCListenerS48S0200000_36.l0).LIZIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        C1848800y6N.LJJZ(iIntValue, aweType, strLIZ, C1736950vBy.LJIIIZ(activityLIZ));
        ((InterfaceC1849890y88) aCListenerS48S0200000_36.l1).LJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS48S0200000_36.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.fastreply.FastReplyComponent$setButtonEvent$1$1", "com_ss_android_ugc_aweme_im_sdk_relations_fastreply_FastReplyComponent$setButtonEvent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String aweType;
        int iIntValue;
        aCListenerS48S0200000_36.getClass();
        String strLIZ = C1851580yAr.LIZ(((C1849870y86) aCListenerS48S0200000_36.l0).LIZ);
        InterfaceC1849940y8D interfaceC1849940y8D = ((C1849870y86) aCListenerS48S0200000_36.l0).LIZLLL;
        if (interfaceC1849940y8D == null || (aweType = interfaceC1849940y8D.getAweType()) == null) {
            aweType = "live";
        }
        Integer num = (Integer) aCListenerS48S0200000_36.l1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        C1848800y6N.LJJZ(iIntValue, aweType, strLIZ, C1736950vBy.LJIIIZ(activityLIZ));
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) ((C1849870y86) aCListenerS48S0200000_36.l0).LIZ;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1850580y9F.LIZ(recommendFriendsInfo, context2, (Integer) aCListenerS48S0200000_36.l1, ((C1849870y86) aCListenerS48S0200000_36.l0).LJ, "", "");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS48S0200000_36.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.fastreply.LiveComponent$bindButtonClick$1", "com_ss_android_ugc_aweme_im_sdk_relations_fastreply_LiveComponent$bindButtonClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String str;
        C1839430xrG c1839430xrG;
        InterfaceC1840180xsT interfaceC1840180xsT;
        List<IMContact> listEmptyList;
        String str2;
        aCListenerS48S0200000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ContactSelectFragment contactSelectFragment = (ContactSelectFragment) aCListenerS48S0200000_36.l0;
            ContactParams contactParams = contactSelectFragment.r;
            if (contactParams != null && (c1839430xrG = contactParams.LJIILL) != null && (interfaceC1840180xsT = c1839430xrG.LJIIJJI) != null) {
                TextView textView = (TextView) aCListenerS48S0200000_36.l1;
                ContactSelectListViewModel contactSelectListViewModel = contactSelectFragment.Q;
                if (contactSelectListViewModel != null) {
                    listEmptyList = contactSelectListViewModel.ml1();
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ContactSelectFragment contactSelectFragment2 = (ContactSelectFragment) aCListenerS48S0200000_36.l0;
                BottomSheetDialog bottomSheetDialog = contactSelectFragment2.u;
                Intrinsics.checkNotNull(contactSelectFragment2.r);
                if (!interfaceC1840180xsT.LIZIZ(textView, listEmptyList, bottomSheetDialog)) {
                    ((ContactSelectFragment) aCListenerS48S0200000_36.l0).XV();
                    ContactSelectFragment contactSelectFragment3 = (ContactSelectFragment) aCListenerS48S0200000_36.l0;
                    Object tag = ((TextView) aCListenerS48S0200000_36.l1).getTag();
                    if (tag instanceof String) {
                        str2 = (String) tag;
                    } else {
                        str2 = null;
                    }
                    contactSelectFragment3.WV(str2);
                }
            } else {
                contactSelectFragment.XV();
                Object tag2 = ((TextView) aCListenerS48S0200000_36.l1).getTag();
                if (tag2 instanceof String) {
                    str = (String) tag2;
                } else {
                    str = null;
                }
                contactSelectFragment.WV(str);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.ContactSelectFragment$initMainBtn$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_ContactSelectFragment$initMainBtn$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String enterMethodForFollow;
        XrEvnModel xrEvnModel;
        aCListenerS48S0200000_36.getClass();
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        Context context = ((XrUserInfoDialog) aCListenerS48S0200000_36.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1814670xDK c1814670xDK = (C1814670xDK) aCListenerS48S0200000_36.l1;
        String str = c1814670xDK.LIZ;
        String str2 = c1814670xDK.LIZIZ;
        XrUserInfoDialog xrUserInfoDialog = (XrUserInfoDialog) aCListenerS48S0200000_36.l0;
        String str3 = xrUserInfoDialog.FOLLOW_NO;
        boolean zIsInFeedShare = xrUserInfoDialog.isInFeedShare();
        String simpleName = null;
        if (xrRoomInfoLIZJ != null && (xrEvnModel = xrRoomInfoLIZJ.LJI) != null) {
            enterMethodForFollow = xrEvnModel.getEnterMethodForFollow();
        } else {
            enterMethodForFollow = null;
        }
        final XrUserInfoDialog xrUserInfoDialog2 = (XrUserInfoDialog) aCListenerS48S0200000_36.l0;
        XrHostUtils.LIZIZ(context, str, str2, str3, zIsInFeedShare, enterMethodForFollow, new InterfaceC1820380xMX<Integer>() { // from class: X.0xAO
            @Override // X.InterfaceC1820380xMX
            public final void onResult(Integer num) {
                Integer num2 = num;
                C1814670xDK c1814670xDK2 = XrUserManager.LIZIZ.get(xrUserInfoDialog2.getUid());
                if (c1814670xDK2 != null) {
                    c1814670xDK2.LJIIZILJ = 3;
                }
                if (num2 != null && num2.intValue() == 4) {
                    XrUserInfoDialog xrUserInfoDialog3 = xrUserInfoDialog2;
                    AppCompatButton appCompatButton = xrUserInfoDialog3.mConcern;
                    if (appCompatButton != null) {
                        appCompatButton.setText(xrUserInfoDialog3.getContext().getResources().getString(R.string.__res_0x7f11ba3a));
                    }
                } else {
                    XrUserInfoDialog xrUserInfoDialog4 = xrUserInfoDialog2;
                    AppCompatButton appCompatButton2 = xrUserInfoDialog4.mConcern;
                    if (appCompatButton2 != null) {
                        appCompatButton2.setText(xrUserInfoDialog4.getContext().getResources().getString(R.string.__res_0x7f11ba30));
                    }
                }
                AppCompatButton appCompatButton3 = xrUserInfoDialog2.mConcern;
                if (appCompatButton3 != null) {
                    appCompatButton3.setEnabled(false);
                }
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.x.w.di.XrUserInfoDialog$initViewAndData$8", "com_bytedance_android_xr_widget_dialog_XrUserInfoDialog$initViewAndData$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        Activity activityLIZIZ;
        HashMap<String, String> map;
        C1840170xsS pageData;
        ContactParams contactParams;
        aCListenerS48S0200000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            Context context = ((View) aCListenerS48S0200000_36.l0).getContext();
            if (context != null && (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) != null) {
                InterfaceC1838970xqW interfaceC1838970xqW = (InterfaceC1838970xqW) aCListenerS48S0200000_36.l1;
                if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null) {
                    map = contactParams.LJIIJJI;
                } else {
                    map = null;
                }
                C1866710yZG.LJFF("my_groups_click", map);
                C1854550yFe.LIZJ = System.currentTimeMillis();
                EnterRelationParams.V2.getClass();
                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(2, null);
                builderLIZ.setEnterMethod("");
                EnterRelationParams enterRelationParams = builderLIZ.LIZ;
                enterRelationParams.f10894Y = -1;
                enterRelationParams.D = 224;
                C1838840xqJ.LIZIZ.create().LJ(activityLIZIZ, enterRelationParams);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.v.ent.EnteredGroupListEntrance$bindContentView$lambda$2$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_view_entrance_EnteredGroupListEntrance$bindContentView$lambda$2$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String simpleName;
        final Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(((View) aCListenerS48S0200000_36.l0).getContext());
        if (contextLJIIIIZZ instanceof ImSearchActivity) {
            String str = ((JumpToIntegratedSearchVH) aCListenerS48S0200000_36.l1).f.e;
            if (str == null) {
                str = "";
            }
            TimonTransmit.android_view_View_postDelayed((View) aCListenerS48S0200000_36.l0, new Runnable() { // from class: X.0yFa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((ImBaseSearchActivity) contextLJIIIIZZ).Z3().setText("");
                }
            }, 2000L);
            PlatformAbility.LIZIZ.getSearch().LIZIZ(str);
        }
        C1857350yKA c1857350yKA = C1857350yKA.LIZ;
        ImSearchViewModel imSearchViewModel = ((JumpToIntegratedSearchVH) aCListenerS48S0200000_36.l1).f;
        Integer numValueOf = Integer.valueOf(imSearchViewModel.f10885m);
        c1857350yKA.getClass();
        C1857350yKA.LIZJ(imSearchViewModel, 0, "general", null, null, null, null, null, null, numValueOf, null, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.ui.JumpToIntegratedSearchVH$1", "com_ss_android_ugc_aweme_im_search_ui_JumpToIntegratedSearchVH$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String name;
        IAVPublishExtension<?> iAVPublishExtension;
        ((GroupExtensionDialog) aCListenerS48S0200000_36.l0).dismiss();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub extension selected: ");
        C16YO<?> c16yo = ((C1827790xYU) aCListenerS48S0200000_36.l1).d;
        String simpleName = null;
        if (c16yo != null && (iAVPublishExtension = c16yo.LIZIZ) != null) {
            name = iAVPublishExtension.getName();
        } else {
            name = null;
        }
        sb.append(name);
        Logger.d("GroupExtensionDialog", StringBuilderCache.release(sb));
        C1827790xYU c1827790xYU = (C1827790xYU) aCListenerS48S0200000_36.l1;
        C16YO<?> c16yo2 = c1827790xYU.d;
        if (c16yo2 != null) {
            int i = c1827790xYU.e;
            IAVPublishExtension<?> iAVPublishExtension2 = c16yo2.LIZIZ;
            if (iAVPublishExtension2 instanceof IGroupPublishExtension.SubExtension) {
                ((IGroupPublishExtension.SubExtension) iAVPublishExtension2).onClick(i);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS48S0200000_36.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext1.gr.GroupExtensionDialog$TaskViewHolder$1", "com_ss_android_ugc_aweme_extension_group_GroupExtensionDialog$TaskViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String confirm;
        aCListenerS48S0200000_36.getClass();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        ConsultingModeGuideConfig consultingModeGuideConfig = (ConsultingModeGuideConfig) aCListenerS48S0200000_36.l0;
        String simpleName = null;
        if (consultingModeGuideConfig != null) {
            confirm = consultingModeGuideConfig.getConfirm();
        } else {
            confirm = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("button_name", confirm);
        C1866710yZG.LJFF("im_list_evLeadLayer_comBtn_mc", c1849320y7D.builder());
        if (!EnterpriseModeManager.LIZJ()) {
            EnterpriseModeManager.LJIIJ(true, true);
            Object obj = (FragmentCompactApi) RipsDslKt.getRipsService(((B2CModeGuideDialog) aCListenerS48S0200000_36.l1).getMContext(), FragmentCompactApi.class, RipsScene.SessionList);
            if (obj instanceof MessagesFragment3) {
                EnterpriseModeManager.LJII((Fragment) obj);
            }
        }
        B2CModeGuideDialog b2CModeGuideDialog = (B2CModeGuideDialog) aCListenerS48S0200000_36.l1;
        b2CModeGuideDialog.closeFromOp = true;
        b2CModeGuideDialog.dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.b2.di.B2CModeGuideDialog$initView$1", "com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String str;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        aCListenerS48S0200000_36.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1833870xiI c1833870xiI = new C1833870xiI();
            C1056600dUd p = ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).getP();
            String str5 = "";
            if (p == null || (str = p.LIZ) == null) {
                str = "";
            }
            c1833870xiI.LIZ.LIZ = str;
            C1056600dUd p2 = ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).getP();
            if (p2 == null || (str2 = p2.LIZIZ) == null) {
                str2 = "";
            }
            c1833870xiI.LIZ.LIZIZ = str2;
            String string = ((Context) aCListenerS48S0200000_36.l1).getString(R.string.__res_0x7f114515);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1833860xiH c1833860xiH = c1833870xiI.LIZ;
            c1833860xiH.LIZJ = string;
            c1833860xiH.LIZLLL = Integer.valueOf(R.drawable.im_bg_non_public_group_panel_radius8);
            C1056600dUd p3 = ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).getP();
            if (p3 != null) {
                numValueOf = Integer.valueOf(p3.LIZLLL);
            } else {
                numValueOf = null;
            }
            C1833860xiH c1833860xiH2 = c1833870xiI.LIZ;
            c1833860xiH2.LJ = numValueOf;
            C1839560xrT.LIZ(c1833860xiH2);
            String str6 = C1848800y6N.LIZ;
            C1056600dUd p4 = ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).getP();
            if (p4 == null || (str3 = p4.LIZ) == null) {
                str3 = "";
            }
            C1056600dUd p5 = ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).getP();
            if (p5 != null && (str4 = p5.LIZIZ) != null) {
                str5 = str4;
            }
            C1848800y6N.LJJLJLI(str3, str5, "click", ((CommentSelectPublicGroupOtherGroupItemView) aCListenerS48S0200000_36.l0).d);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.dis6.com4.CommentSelectPublicGroupOtherGroupItemView$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_dispatch_comment_CommentSelectPublicGroupOtherGroupItemView$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String str;
        Context context;
        SharePackage sharePackage;
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
        Conversation conversation;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS48S0200000_36.l0)) {
            C1838010xoy c1838010xoy = (C1838010xoy) aCListenerS48S0200000_36.l1;
            if (c1838010xoy.LIZIZ()) {
                ArrayList arrayList = new ArrayList();
                InterfaceC1838040xp1 interfaceC1838040xp1 = c1838010xoy.LIZ;
                if (interfaceC1838040xp1 != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        Object obj = ((C1842120xvb) it.next()).LIZJ;
                        if ((obj instanceof Conversation) && (conversation = (Conversation) obj) != null) {
                            arrayList.add(ConversationExtKt.LLLF(conversation));
                        }
                    }
                }
                c1838010xoy.LJFF = true;
                InterfaceC1848850y6S commonFeed = PlatformAbility.LIZIZ.getCommonFeed();
                ShareParams shareParams = c1838010xoy.LIZLLL;
                if (shareParams != null) {
                    str = shareParams.e;
                } else {
                    str = null;
                }
                InterfaceC1838040xp1 interfaceC1838040xp12 = c1838010xoy.LIZ;
                if (interfaceC1838040xp12 != null) {
                    context = interfaceC1838040xp12.context();
                } else {
                    context = null;
                }
                ShareParams shareParams2 = c1838010xoy.LIZLLL;
                if (shareParams2 != null) {
                    sharePackage = shareParams2.c;
                } else {
                    sharePackage = null;
                }
                commonFeed.LJJIJL(arrayList, str, context, sharePackage, null, null, new ALambdaS509S0200000_36(c1838010xoy, (C1838010xoy) arrayList, (List<IMContact>) 32));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.com4.Mention2GroupShareBottomPlaceRender$getPlaceItemView$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_comment_Mention2GroupShareBottomPlaceRender$getPlaceItemView$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String strLJFF;
        String strLIZLLL;
        RecommendFriendSubIcon recommendFriendSubIconLIZJ;
        Integer numLJI;
        String strReplace$default;
        RecommendFriendSubIcon recommendFriendSubIconLIZJ2;
        PromotInfo promotInfo = ((C1850660y9N) aCListenerS48S0200000_36.l0).f;
        String simpleName = null;
        if (promotInfo != null && (recommendFriendSubIconLIZJ2 = promotInfo.LIZJ()) != null) {
            strLJFF = recommendFriendSubIconLIZJ2.LJFF();
        } else {
            strLJFF = null;
        }
        Context context = ((View) aCListenerS48S0200000_36.l1).getContext();
        if (context != null) {
            C1850660y9N c1850660y9N = (C1850660y9N) aCListenerS48S0200000_36.l0;
            if (!TextUtils.isEmpty(strLJFF)) {
                PromotInfo promotInfo2 = c1850660y9N.f;
                if (promotInfo2 != null && (recommendFriendSubIconLIZJ = promotInfo2.LIZJ()) != null && (numLJI = recommendFriendSubIconLIZJ.LJI()) != null) {
                    if (numLJI.intValue() == 4) {
                        C1726060uuP.LIZIZ(strLJFF, "top_activity_list_item_click");
                    } else if (numLJI.intValue() == 2) {
                        Intent intent = new Intent();
                        intent.setAction(C1850660y9N.k);
                        if (strLJFF != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            DefaultFlavorService.LIZIZ().LJ();
                            sb.append("snssdk1128");
                            sb.append("://");
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJFF, "sslocal://", StringBuilderCache.release(sb), false, 4, (Object) null);
                        } else {
                            strReplace$default = null;
                        }
                        intent.putExtra("open_url", strReplace$default);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    }
                }
                EventBus.getDefault().post(new C1850650y9M(false, true));
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
                PromotInfo promotInfo3 = c1850660y9N.f;
                if (promotInfo3 != null) {
                    strLIZLLL = promotInfo3.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                sb2.append(strLIZLLL);
                String string = sb2.toString();
                c1754050vdYLJ.getClass();
                if (!TextUtils.isEmpty(string)) {
                    c1754050vdYLJ.LIZ.storeBoolean(string, true);
                }
                c1850660y9N.i2("online_board_cell_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.TopActivityListViewHolder$itemOnClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_TopActivityListViewHolder$itemOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$23(Y.ACListenerS48S0200000_36 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$23(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$25(Y.ACListenerS48S0200000_36 r15, android.view.View r16) throws android.app.PendingIntent.CanceledException {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$25(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    public static void LIZ$26(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String str;
        String str2;
        C20835916Yo c20835916Yo = ((C20836016Yp) aCListenerS48S0200000_36.l0).a;
        String simpleName = null;
        if (c20835916Yo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hotSpotTagSettingItem");
            c20835916Yo = null;
        }
        if (c20835916Yo.getNeedJump()) {
            C20836016Yp c20836016Yp = (C20836016Yp) aCListenerS48S0200000_36.l0;
            Object objMentionEditText = ((AVPublishExtensionComponent) aCListenerS48S0200000_36.l1).mentionEditText();
            Intrinsics.checkNotNull(objMentionEditText, "null cannot be cast to non-null type android.widget.EditText");
            c20836016Yp.h = ((EditText) objMentionEditText).getText().toString();
            ((C20836016Yp) aCListenerS48S0200000_36.l0).LIZJ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (((C20836016Yp) aCListenerS48S0200000_36.l0).f.length() > 0) {
                str2 = ((C20836016Yp) aCListenerS48S0200000_36.l0).f;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_topic", str2);
            eventMapBuilderNewBuilder.appendParam("click_type", "click");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_related_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension$onCreate$2", "com_ss_android_ugc_aweme_shortvideo_ui_HotSpotPublichExtension$onCreate$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            if (((C20836016Yp) aCListenerS48S0200000_36.l0).f.length() > 0) {
                str = ((C20836016Yp) aCListenerS48S0200000_36.l0).f;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder2.appendParam("trending_topic", str);
            eventMapBuilderNewBuilder2.appendParam("click_type", "cross");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_related_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension", "com.ss.android.ugc.aweme.shortvideo.ui.HotSpotPublichExtension$onCreate$2", "com_ss_android_ugc_aweme_shortvideo_ui_HotSpotPublichExtension$onCreate$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
            C20836016Yp c20836016Yp2 = (C20836016Yp) aCListenerS48S0200000_36.l0;
            c20836016Yp2.f = "";
            c20836016Yp2.g = "";
            c20836016Yp2.LIZLLL();
            c20836016Yp2.LJI();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.HotSpotPublichExtension$onCreate$2", "com_ss_android_ugc_aweme_shortvideo_ui_HotSpotPublichExtension$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        C1843850xyO c1843850xyO;
        final C1844660xzh c1844660xzh;
        String str;
        String str2;
        String uid;
        InterfaceC1844670xzi interfaceC1844670xzi;
        String secUid;
        Observable observableObserveOn;
        String simpleName = null;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS48S0200000_36.l0) && (c1844660xzh = (c1843850xyO = (C1843850xyO) aCListenerS48S0200000_36.l1).d) != null && !c1844660xzh.LIZIZ && (str = c1843850xyO.e) != null) {
            c1844660xzh.LIZIZ = true;
            c1843850xyO.h2(c1844660xzh);
            Map<String, String> map = ((C1843850xyO) aCListenerS48S0200000_36.l1).b;
            if (map != null) {
                str2 = map.get("enter_from");
            } else {
                str2 = null;
            }
            LifecycleOwner sharePackageLinker = ((C1843850xyO) aCListenerS48S0200000_36.l1).c;
            Intrinsics.checkNotNullParameter(sharePackageLinker, "sharePackageLinker");
            InterfaceC1844670xzi interfaceC1844670xzi2 = c1844660xzh.LIZ;
            if (interfaceC1844670xzi2 != null && (uid = interfaceC1844670xzi2.getUid()) != null && (interfaceC1844670xzi = c1844660xzh.LIZ) != null && (secUid = interfaceC1844670xzi.getSecUid()) != null) {
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.business.shareprofiledialog.ProfileSharer$checkUserSecret$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<String> emitter) {
                        String uid2;
                        InterfaceC1844670xzi interfaceC1844670xzi3;
                        InterfaceC1844670xzi interfaceC1844670xzi4;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        C0FF8 c0ff8 = new C0FF8();
                        C1844660xzh c1844660xzh2 = c1844660xzh;
                        String secUid2 = null;
                        if (c1844660xzh2 != null && (interfaceC1844670xzi4 = c1844660xzh2.LIZ) != null) {
                            uid2 = interfaceC1844670xzi4.getUid();
                        } else {
                            uid2 = null;
                        }
                        c0ff8.LIZ.LIZ = uid2;
                        C1844660xzh c1844660xzh3 = c1844660xzh;
                        if (c1844660xzh3 != null && (interfaceC1844670xzi3 = c1844660xzh3.LIZ) != null) {
                            secUid2 = interfaceC1844670xzi3.getSecUid();
                        }
                        c0ff8.LIZ.LIZIZ = secUid2;
                        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
                        UserRequestParam userRequestParam = c0ff8.LIZ;
                        userRequestParam.LJ = "ProfileSharer-checkUserSecret";
                        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS509S0200000_36((ObservableEmitter) emitter, (ObservableEmitter<String>) c1844660xzh, (C1844660xzh) 24));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                Observable observableFlatMap = observableCreate.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS468S0100000_36(new ALambdaS32S2000000_36(uid, secUid, 0), 1)).flatMap(new AFunctionS468S0100000_36(new ALambdaS27S2200000_36(c1844660xzh, str2, sharePackageLinker, str, 0), 1));
                if (observableFlatMap != null && (observableObserveOn = observableFlatMap.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new AConsumerS123S0100000_36((Function1) AFLambdaS365S0000000_12.get$arr$(369), 18), new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36((C1843850xyO) aCListenerS48S0200000_36.l1, c1844660xzh, 21), 18));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS48S0200000_36.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.shareprofiledialog.IMShareProfileViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_shareprofiledialog_IMShareProfileViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS48S0200000_36 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$7(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$10(Y.ACListenerS48S0200000_36 r19, android.view.View r20) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$10(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$11(Y.ACListenerS48S0200000_36 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$11(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$12(Y.ACListenerS48S0200000_36 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$12(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$13(Y.ACListenerS48S0200000_36 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$13(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    public static void LIZ$21(ACListenerS48S0200000_36 aCListenerS48S0200000_36, View view) {
        String string;
        String strLJIIIZ;
        String strLJIIIZ2;
        boolean z;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL;
        Long lLJIIIIZZ;
        String strReplace$default;
        String strLIZ;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL2;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL3;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL4;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL5;
        RecommendFriendsInfo recommendFriendsInfo = ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).l;
        String simpleName = null;
        if (recommendFriendsInfo != null && (recommendFriendSubIconLJIILJJIL5 = recommendFriendsInfo.LJIILJJIL()) != null) {
            string = recommendFriendSubIconLJIILJJIL5.LJFF();
        } else {
            string = null;
        }
        RecommendFriendsInfo recommendFriendsInfo2 = ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).l;
        if (recommendFriendsInfo2 != null && (recommendFriendSubIconLJIILJJIL4 = recommendFriendsInfo2.LJIILJJIL()) != null) {
            strLJIIIZ = recommendFriendSubIconLJIILJJIL4.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (string != null) {
            Uri uri = Uri.parse(string);
            uri.getQueryParameter("enter_from_merge");
            uri.getQueryParameter("enter_method");
        }
        TopRecommendOnlineUserListViewHolder topRecommendOnlineUserListViewHolder = (TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0;
        topRecommendOnlineUserListViewHolder.getClass();
        RecommendFriendsInfo recommendFriendsInfo3 = topRecommendOnlineUserListViewHolder.l;
        if (recommendFriendsInfo3 != null && (recommendFriendSubIconLJIILJJIL3 = recommendFriendsInfo3.LJIILJJIL()) != null) {
            strLJIIIZ2 = recommendFriendSubIconLJIILJJIL3.LJIIIZ();
        } else {
            strLJIIIZ2 = null;
        }
        if (Intrinsics.areEqual(strLJIIIZ2, "lianmai") || Intrinsics.areEqual(strLJIIIZ2, "live")) {
            topRecommendOnlineUserListViewHolder.o2("livesdk_rec_live_play");
        }
        if (!C1850600y9H.LIZ(strLJIIIZ)) {
            RecommendFriendsInfo recommendFriendsInfo4 = ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).l;
            if (recommendFriendsInfo4 != null && recommendFriendsInfo4.LJIL()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context = ((View) aCListenerS48S0200000_36.l1).getContext();
                Intent intent = new Intent();
                View view2 = (View) aCListenerS48S0200000_36.l1;
                TopRecommendOnlineUserListViewHolder topRecommendOnlineUserListViewHolder2 = (TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0;
                String packageName = view2.getContext().getPackageName();
                if (packageName == null) {
                    packageName = "com.ss.android.ugc.aweme";
                }
                intent.setPackage(packageName);
                DefaultFlavorService.LIZIZ().LJJJLL();
                intent.setAction("com.ss.android.sdk.snssdk1128");
                intent.putExtra("is_from_self", true);
                if (Intrinsics.areEqual(strLJIIIZ, "lianmai")) {
                    Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                    RecommendFriendsInfo recommendFriendsInfo5 = topRecommendOnlineUserListViewHolder2.l;
                    if (recommendFriendsInfo5 != null && (recommendFriendSubIconLJIILJJIL2 = recommendFriendsInfo5.LJIILJJIL()) != null) {
                        strLIZ = recommendFriendSubIconLJIILJJIL2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    builderBuildUpon.appendQueryParameter("link_user_id", strLIZ);
                    string = builderBuildUpon.build().toString();
                }
                if (string != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    DefaultFlavorService.LIZIZ().LJ();
                    sb.append("snssdk1128");
                    sb.append("://");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "sslocal://", StringBuilderCache.release(sb), false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                intent.putExtra("open_url", strReplace$default);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).getClass();
                EventBus.getDefault().post(new C1850650y9M(true, true));
            } else if (Intrinsics.areEqual(strLJIIIZ, "game_room")) {
                RecommendFriendsInfo recommendFriendsInfo6 = ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).l;
                if (recommendFriendsInfo6 != null && (recommendFriendSubIconLJIILJJIL = recommendFriendsInfo6.LJIILJJIL()) != null && (lLJIIIIZZ = recommendFriendSubIconLJIILJJIL.LJIIIIZZ()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    DefaultFlavorService.LIZIZ().LJ();
                    sb2.append("snssdk1128");
                    sb2.append("://social/game?api=joinRoom&room_id=");
                    sb2.append(lLJIIIIZZ);
                    sb2.append("&sec_uid=");
                    sb2.append(PlatformAbility.LIZIZ.getAccount().getCurSecUserId());
                    sb2.append("&from=click_head");
                    C1726060uuP.LIZJ(StringBuilderCache.release(sb2), "top_recommend_online", "smart_router");
                }
                ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).getClass();
                EventBus.getDefault().post(new C1850650y9M(true, true));
            } else {
                ((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).s.onClick(view);
            }
        }
        Boolean bool = TopRecommendOnlineUserListAdapter.h;
        TopRecommendOnlineUserListAdapter.i = Integer.valueOf(((TopRecommendOnlineUserListViewHolder) aCListenerS48S0200000_36.l0).h2());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS48S0200000_36.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.TopRecommendOnlineUserListViewHolder$itemOnClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_TopRecommendOnlineUserListViewHolder$itemOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS48S0200000_36 r19, android.view.View r20) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS48S0200000_36.LIZ$6(Y.ACListenerS48S0200000_36, android.view.View):void");
    }

    public ACListenerS48S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
