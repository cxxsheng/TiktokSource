package X;

import O.O;
import android.content.Context;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.highlight.HighlightData;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.HighlightPreviewDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585050rEy extends AbstractC1581920r9v {
    public final AbstractC1582200rAN c;
    public final int d;
    public final int e;
    public final RecyclerView f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final HSImageView j;
    public final LiveDoubleColorBallAnimationView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final C1295004vJ f3463m;
    public Disposable n;
    public Disposable o;
    public final CompositeDisposable p;
    public HighlightPreviewDialog q;
    public List<HighlightData> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f3464t;
    public final C1585080rF1 u;
    public final String v;

    public final IBaseUser LJII() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b.LJJIJLIJ(), 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            return value.getOwner();
        }
        return null;
    }

    public final void LJIIIZ(boolean z) {
        if (z) {
            HSImageView publishLoading = this.j;
            Intrinsics.checkNotNullExpressionValue(publishLoading, "publishLoading");
            UtilityKotlinExtentionsKt.LJIL(publishLoading);
            this.l.setClickable(false);
            LinearLayout goPublish = this.l;
            Intrinsics.checkNotNullExpressionValue(goPublish, "goPublish");
            UtilityKotlinExtentionsKt.LJIJJ(goPublish);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setDuration(400L);
            this.j.startAnimation(rotateAnimation);
            this.s = true;
            return;
        }
        this.j.clearAnimation();
        HSImageView publishLoading2 = this.j;
        Intrinsics.checkNotNullExpressionValue(publishLoading2, "publishLoading");
        UtilityKotlinExtentionsKt.LJIJI(publishLoading2);
        this.l.setClickable(true);
        LinearLayout goPublish2 = this.l;
        Intrinsics.checkNotNullExpressionValue(goPublish2, "goPublish");
        UtilityKotlinExtentionsKt.LJIL(goPublish2);
        this.s = false;
    }

    public final void LJIIJ(int i) {
        if (i == 0) {
            RecyclerView rv = this.f;
            Intrinsics.checkNotNullExpressionValue(rv, "rv");
            UtilityKotlinExtentionsKt.LJIL(rv);
            LinearLayout noMoreLayout = this.g;
            Intrinsics.checkNotNullExpressionValue(noMoreLayout, "noMoreLayout");
            UtilityKotlinExtentionsKt.LJIJI(noMoreLayout);
            this.k.stopAnimate();
            LinearLayout loadingLayout = this.h;
            Intrinsics.checkNotNullExpressionValue(loadingLayout, "loadingLayout");
            UtilityKotlinExtentionsKt.LJIJI(loadingLayout);
            LinearLayout publishLayout = this.i;
            Intrinsics.checkNotNullExpressionValue(publishLayout, "publishLayout");
            UtilityKotlinExtentionsKt.LJIL(publishLayout);
            return;
        }
        if (i == this.d) {
            RecyclerView rv2 = this.f;
            Intrinsics.checkNotNullExpressionValue(rv2, "rv");
            UtilityKotlinExtentionsKt.LJIJI(rv2);
            LinearLayout noMoreLayout2 = this.g;
            Intrinsics.checkNotNullExpressionValue(noMoreLayout2, "noMoreLayout");
            UtilityKotlinExtentionsKt.LJIJI(noMoreLayout2);
            LinearLayout loadingLayout2 = this.h;
            Intrinsics.checkNotNullExpressionValue(loadingLayout2, "loadingLayout");
            UtilityKotlinExtentionsKt.LJIL(loadingLayout2);
            this.k.startAnimate();
            LinearLayout publishLayout2 = this.i;
            Intrinsics.checkNotNullExpressionValue(publishLayout2, "publishLayout");
            UtilityKotlinExtentionsKt.LJIJI(publishLayout2);
            return;
        }
        RecyclerView rv3 = this.f;
        Intrinsics.checkNotNullExpressionValue(rv3, "rv");
        UtilityKotlinExtentionsKt.LJIJI(rv3);
        LinearLayout noMoreLayout3 = this.g;
        Intrinsics.checkNotNullExpressionValue(noMoreLayout3, "noMoreLayout");
        UtilityKotlinExtentionsKt.LJIL(noMoreLayout3);
        this.k.stopAnimate();
        LinearLayout loadingLayout3 = this.h;
        Intrinsics.checkNotNullExpressionValue(loadingLayout3, "loadingLayout");
        UtilityKotlinExtentionsKt.LJIJI(loadingLayout3);
        LinearLayout publishLayout3 = this.i;
        Intrinsics.checkNotNullExpressionValue(publishLayout3, "publishLayout");
        UtilityKotlinExtentionsKt.LJIJI(publishLayout3);
    }

    public final void LJIIIIZZ(boolean z) {
        InterfaceC639450Ovs pushLiveStream;
        InterfaceC639450Ovs pushLiveStream2;
        if (z) {
            IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService != null) {
                iInteractivityInjectService.muteLivePlayerClient();
            }
        } else {
            IInteractivityInjectService iInteractivityInjectService2 = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
            if (iInteractivityInjectService2 != null) {
                iInteractivityInjectService2.unmuteLivePlayerClient();
            }
        }
        Boolean bool = C279850ArE.LIZ;
        if (C279850ArE.LIZIZ.booleanValue() && C0C7H.LJIIJ().LJIIL()) {
            if (z) {
                IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
                if (iPushStreamService != null && (pushLiveStream2 = iPushStreamService.getPushLiveStream()) != null) {
                    pushLiveStream2.pause("live highlight preview");
                    return;
                }
                return;
            }
            IPushStreamService iPushStreamService2 = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
            if (iPushStreamService2 == null || (pushLiveStream = iPushStreamService2.getPushLiveStream()) == null) {
                return;
            }
            if (!HeliosOptimize.shouldSkip(9200004, pushLiveStream)) {
                Object[] objArr = {"live highlight preview"};
                if (!HeliosOptimize.shouldSkip(9200004, pushLiveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(417503495);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", pushLiveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            pushLiveStream.resume("live highlight preview");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0rF1] */
    public C1585050rEy(View view, AbstractC1582200rAN panelBridge) {
        String absolutePath;
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.c = panelBridge;
        this.d = 1;
        this.e = 2;
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.knp);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_b_res_0x7f0a78ad);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mub);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.t_z_res_0x7f0a84e2);
        this.j = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6k);
        this.k = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pw_);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j3d);
        this.f3463m = new C1295004vJ(this);
        this.p = new CompositeDisposable();
        this.f3464t = new ArrayList();
        this.u = new InterfaceC1585090rF2() { // from class: X.0rF1
            @Override // X.InterfaceC1585090rF2
            public final void onShow() {
                this.LIZ.LJIIIIZZ(true);
            }

            @Override // X.InterfaceC1585090rF2
            public final void onDismiss() {
                this.LIZ.LJIIIIZZ(false);
                this.LIZ.q = null;
            }
        };
        Context contextLJJIJL = panelBridge.LJJIJL();
        String str = null;
        if (contextLJJIJL != null) {
            try {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJJIJL);
                if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLJJIJL)) != null) && (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath()) != null) {
                    new StringBuilder();
                    String strC = O.C(absolutePath, File.separator, "highlight");
                    File file = new File(strC);
                    if (!file.exists() || !file.isDirectory()) {
                        if (!file.exists() || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                            if (!file.mkdirs()) {
                            }
                        }
                    }
                    str = strC;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.ut.highlight.HighlightBacktrackFileUtils", "gbac5cafipat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.v = str;
    }
}
