package com.bytedance.android.live.profile.seeselftransition;

import X.C957460auj;
import X.InterfaceC2244641CmZ;
import Y.AActionS412S0200000_22;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.NewProfileDialogLauncher;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewProfileSeeSelfTransitionDialogLauncher {
    public static final /* synthetic */ int LIZLLL = 0;
    public NewProfileDialogLauncher LIZ;
    public NewProfileDialogLauncher LIZIZ;
    public NewProfileTransitionDialogManager LIZJ;

    public final void LIZ() {
        if (this.LIZJ == null) {
            NewProfileTransitionDialogManager newProfileTransitionDialogManager = new NewProfileTransitionDialogManager();
            newProfileTransitionDialogManager.a = new NewProfileSeeSelfTransitionDialogLauncher$ensureTransitionDialogHolder$1$1(this);
            this.LIZJ = newProfileTransitionDialogManager;
        }
    }

    public final void LIZJ(ProfileMode profileMode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request error: ");
        sb.append(profileMode);
        ALogger.e("TransitionDialogLauncher", StringBuilderCache.release(sb));
        LIZ();
        NewProfileTransitionDialogManager newProfileTransitionDialogManager = this.LIZJ;
        if (newProfileTransitionDialogManager != null) {
            newProfileTransitionDialogManager.destroy();
        }
    }

    public final void LIZIZ(ProfileMode profileMode, InterfaceC2244641CmZ interfaceC2244641CmZ, FragmentManager fragmentManager) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialog created: ");
        if (interfaceC2244641CmZ != null) {
            string = interfaceC2244641CmZ.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", mode: ");
        sb.append(profileMode);
        ALogger.i("TransitionDialogLauncher", StringBuilderCache.release(sb));
        LIZ();
        if (interfaceC2244641CmZ != null && fragmentManager != null) {
            int i = C957460auj.LIZ[profileMode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    NewProfileTransitionDialogManager newProfileTransitionDialogManager = this.LIZJ;
                    if (newProfileTransitionDialogManager != null) {
                        newProfileTransitionDialogManager.destroy();
                        return;
                    }
                    return;
                }
                NewProfileTransitionDialogManager newProfileTransitionDialogManager2 = this.LIZJ;
                if (newProfileTransitionDialogManager2 == null) {
                    return;
                }
                newProfileTransitionDialogManager2.LIZLLL(interfaceC2244641CmZ, fragmentManager);
                return;
            }
            NewProfileTransitionDialogManager newProfileTransitionDialogManager3 = this.LIZJ;
            if (newProfileTransitionDialogManager3 == null) {
                return;
            }
            newProfileTransitionDialogManager3.LIZJ(interfaceC2244641CmZ, fragmentManager);
            return;
        }
        NewProfileTransitionDialogManager newProfileTransitionDialogManager4 = this.LIZJ;
        if (newProfileTransitionDialogManager4 != null) {
            newProfileTransitionDialogManager4.destroy();
        }
    }

    public final Disposable LIZLLL(ProfileMonitor profileMonitor, FragmentActivity fragmentActivity, IRoom room, DataCenter dataCenter, boolean z, IBaseUser iBaseUser, String str, UserProfileEvent event) {
        Disposable disposableLJFF;
        Intrinsics.checkNotNullParameter(profileMonitor, "profileMonitor");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(event, "event");
        ALogger.i("TransitionDialogLauncher", "prepareTransitionDialogRequest");
        if (this.LIZ == null) {
            this.LIZ = new NewProfileDialogLauncher();
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new NewProfileDialogLauncher();
        }
        NewProfileDialogLauncher newProfileDialogLauncher = this.LIZ;
        if (newProfileDialogLauncher != null && (disposableLJFF = newProfileDialogLauncher.LJFF(profileMonitor, fragmentActivity, room, dataCenter, z, iBaseUser, str, event, ProfileMode.USER_BEFORE, 1L, new NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$showToHideDisposable$1(this), new NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$showToHideDisposable$2(this), false)) != null) {
            NewProfileDialogLauncher newProfileDialogLauncher2 = this.LIZIZ;
            if (newProfileDialogLauncher2 != null) {
                ProfileMonitor profileMonitor2 = new ProfileMonitor(profileMonitor.LIZ);
                profileMonitor2.LIZJ.putAll(profileMonitor.LIZJ);
                Disposable disposableLJFF2 = newProfileDialogLauncher2.LJFF(profileMonitor2, fragmentActivity, room, dataCenter, z, iBaseUser, str, event, ProfileMode.USER_CURRENT, 2L, new NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$1(this), new NewProfileSeeSelfTransitionDialogLauncher$prepareTransitionDialogRequest$hideToShowDisposable$2(this), false);
                if (disposableLJFF2 != null) {
                    LIZ();
                    return Disposables.LIZ(new AActionS412S0200000_22(disposableLJFF, disposableLJFF2, 3));
                }
            }
            disposableLJFF.dispose();
            return null;
        }
        return null;
    }
}
