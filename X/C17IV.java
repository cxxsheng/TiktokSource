package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.config.MULTI_ANCHOR_BACKUP_STREAM_DISABLE;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaMuteCheckDialogFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17IV, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17IV implements C17IN {
    public InterfaceC21048517Ii LIZ;
    public C17JI LIZIZ;
    public IRoom LIZJ;
    public Context LIZLLL;
    public MediaMuteCheckDialogFragment LJI;
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final List<C17LJ> LJFF = new ArrayList();
    public final HashSet<String> LJII = new HashSet<>();
    public final boolean LJIIIIZZ = !MULTI_ANCHOR_BACKUP_STREAM_DISABLE.INSTANCE.getValue().booleanValue();

    public final void LJFF(C17LJ listenerMedia) {
        Intrinsics.checkNotNullParameter(listenerMedia, "listenerMedia");
        ((ArrayList) this.LJFF).remove(listenerMedia);
    }

    public final void LIZIZ(C17LJ listenerMedia) {
        Intrinsics.checkNotNullParameter(listenerMedia, "listenerMedia");
        if (((ArrayList) this.LJFF).contains(listenerMedia)) {
            return;
        }
        ((ArrayList) this.LJFF).add(listenerMedia);
    }

    public final AnchorLinkUser LIZLLL(String str, String str2) {
        List<AnchorLinkUser> onlineUserList;
        Object next;
        String idString;
        C17JI c17ji = this.LIZIZ;
        if (c17ji != null && (onlineUserList = c17ji.getOnlineUserList()) != null) {
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    User user = ((AnchorLinkUser) next).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) next;
            if (anchorLinkUser != null) {
                return anchorLinkUser;
            }
        }
        C17JI c17ji2 = this.LIZIZ;
        if (c17ji2 == null) {
            return null;
        }
        return c17ji2.LLILLL(str2, true);
    }

    public final boolean LJ(String uid, String str) {
        C20951116ry c20951116ryLJJIFFI;
        String interactId;
        Intrinsics.checkNotNullParameter(uid, "uid");
        AnchorLinkUser anchorLinkUserLIZLLL = LIZLLL(uid, str);
        InterfaceC21048517Ii interfaceC21048517Ii = this.LIZ;
        if (interfaceC21048517Ii != null && (c20951116ryLJJIFFI = interfaceC21048517Ii.LJJIFFI()) != null) {
            if (anchorLinkUserLIZLLL == null || (interactId = anchorLinkUserLIZLLL.getInteractId()) == null) {
                interactId = "";
            }
            C20951216rz c20951216rzLJ = c20951116ryLJJIFFI.LJ(interactId);
            if (c20951216rzLJ != null) {
                return c20951216rzLJ.LIZ.LJFF;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019 A[PHI: r4
      0x0019: PHI (r4v6 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[PHI: r4
      0x0025: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String), (r4v6 java.lang.String) binds: [B:10:0x0017, B:12:0x001d, B:14:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r12, boolean r13, X.C21044717Gw r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17IV.LIZJ(java.lang.String, boolean, X.17Gw):void");
    }

    public C17IV(InterfaceC21048517Ii interfaceC21048517Ii, C17JI c17ji, Room room, Context context) {
        this.LIZ = interfaceC21048517Ii;
        this.LIZIZ = c17ji;
        this.LIZJ = room;
        this.LIZLLL = context;
    }

    @Override // X.C17IN
    public final void LIZ(final String uid, String str, final boolean z, AbstractC21044617Gv source, boolean z2) {
        FragmentManager supportFragmentManager;
        MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment;
        String nickName;
        User user;
        MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(source, "source");
        if (z && LivePluginProperties.LIVE_INTERACT_LINK_MUTE_CONFIRM_DIALOG_SHOULD_SHOW.LIZ().booleanValue() && !z2) {
            MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment3 = this.LJI;
            if (mediaMuteCheckDialogFragment3 != null && mediaMuteCheckDialogFragment3.isShowing() && (mediaMuteCheckDialogFragment2 = this.LJI) != null) {
                mediaMuteCheckDialogFragment2.dismiss();
            }
            MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment4 = new MediaMuteCheckDialogFragment();
            this.LJI = mediaMuteCheckDialogFragment4;
            mediaMuteCheckDialogFragment4.setCheckMuteListener(new View.OnClickListener() { // from class: X.0B9i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC287710B9i.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC287710B9i viewOnClickListenerC287710B9i, View view) {
                    String simpleName;
                    MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment5 = viewOnClickListenerC287710B9i.a.LJI;
                    if (mediaMuteCheckDialogFragment5 != null) {
                        mediaMuteCheckDialogFragment5.dismiss();
                    }
                    viewOnClickListenerC287710B9i.a.LIZJ(uid, z, C21044717Gw.LIZ);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC287710B9i.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.MediaMultiLinkMuteManager$setMuteState$1", "com_bytedance_android_livesdk_interactivity_medialink_ui_MediaMultiLinkMuteManager$setMuteState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            AnchorLinkUser anchorLinkUserLIZLLL = LIZLLL(uid, str);
            MediaMuteCheckDialogFragment mediaMuteCheckDialogFragment5 = this.LJI;
            if (mediaMuteCheckDialogFragment5 != null) {
                if (anchorLinkUserLIZLLL == null || (user = anchorLinkUserLIZLLL.getUser()) == null || (nickName = user.getNickName()) == null) {
                    nickName = "";
                }
                mediaMuteCheckDialogFragment5.mTargetNickname = nickName;
            }
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.LIZLLL);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (mediaMuteCheckDialogFragment = this.LJI) != null) {
                mediaMuteCheckDialogFragment.show(supportFragmentManager, "");
                return;
            }
            return;
        }
        LIZJ(uid, z, C21044717Gw.LIZ);
    }
}
