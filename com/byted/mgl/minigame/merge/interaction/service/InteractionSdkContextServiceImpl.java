package com.byted.mgl.minigame.merge.interaction.service;

import X.C484670Iso;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.interaction.game.api.container.IGameContainerDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionSdkContextServiceImpl extends InteractionSdkService {
    public final String TAG;
    public IGameContainerDelegate delegate;
    public final InteractionSdkContextServiceImpl$fragmentLifecycle$1 fragmentLifecycle;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService
    public void postEnterBackGroundEvent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delegate:");
        sb.append(this.delegate);
        sb.append(" postEnterBackGroundEvent");
        BdpLogger.e("InteractionGameActivityProxy", StringBuilderCache.release(sb));
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.postEnterBackGroundEvent();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService
    public void postEnterForegroundEvent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delegate:");
        sb.append(this.delegate);
        sb.append(" postEnterForegroundEvent");
        BdpLogger.e("InteractionGameActivityProxy", StringBuilderCache.release(sb));
        IGameContainerDelegate iGameContainerDelegate = this.delegate;
        if (iGameContainerDelegate != null) {
            iGameContainerDelegate.postEnterForegroundEvent();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService
    public void unRegisterDelegate() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        BdpLogger.e("InteractionGameActivityProxy", "unRegisterDelegate");
        this.delegate = null;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.fragmentLifecycle);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.byted.mgl.minigame.merge.interaction.service.InteractionSdkContextServiceImpl$fragmentLifecycle$1] */
    public InteractionSdkContextServiceImpl(C484670Iso bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.TAG = "InteractionSdkContextServiceImpl";
        this.fragmentLifecycle = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.byted.mgl.minigame.merge.interaction.service.InteractionSdkContextServiceImpl$fragmentLifecycle$1
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDestroyed(fm, f);
                if (Intrinsics.areEqual("Merge_Minigame_ExcitingVideoFragment", f.getTag())) {
                    BdpLogger.i(this.this$0.TAG, "video ad fragment enter foreground!!!");
                    this.this$0.postEnterForegroundEvent();
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public void onFragmentResumed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentResumed(fm, f);
                if (Intrinsics.areEqual("Merge_Minigame_ExcitingVideoFragment", f.getTag())) {
                    BdpLogger.i(this.this$0.TAG, "video ad fragment enter foreground!!!");
                    this.this$0.postEnterBackGroundEvent();
                }
            }
        };
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.InteractionSdkService
    public void registerDelegate(Object obj) {
        IGameContainerDelegate iGameContainerDelegate;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        BdpLogger.e("InteractionGameActivityProxy", "registerDelegate");
        if (obj instanceof IGameContainerDelegate) {
            iGameContainerDelegate = (IGameContainerDelegate) obj;
        } else {
            iGameContainerDelegate = null;
        }
        this.delegate = iGameContainerDelegate;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            supportFragmentManager.registerFragmentLifecycleCallbacks(this.fragmentLifecycle, true);
        }
    }
}
