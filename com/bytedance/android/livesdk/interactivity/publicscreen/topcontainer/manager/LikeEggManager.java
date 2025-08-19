package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager;

import X.AnonymousClass0701;
import X.C1608130rqC;
import X.C1610530ru4;
import X.C268590AXu;
import X.C835030WiY;
import X.RunnableC1608090rq8;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.EasterEggAnimationDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class LikeEggManager implements IGuideViewManager {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final ViewGroup LIZ;
    public final DataCenter LIZIZ;
    public final IGuideTrayManager LIZJ;
    public C1610530ru4 LIZLLL;
    public final List<C268590AXu> LJ;
    public final RunnableC1608090rq8 LJFF;
    public CompositeImagePreviewDialog LJI;
    public Disposable LJII;

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideViewManager
    public final void init() {
        AnonymousClass0701.LJIIJ().LIZJ(this.LIZIZ, new ALambdaS916S0100000_32(this, 886));
        ALogger.i("LikeEggManager", "start listen wrds message");
        C835030WiY c835030WiY = EasterEggAnimationDialog.Companion;
        c835030WiY.getClass();
        EasterEggAnimationDialog.likeEggDialogCount.set(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("likeEggDialogCount: ");
        c835030WiY.getClass();
        sb.append(EasterEggAnimationDialog.likeEggDialogCount.get());
        ALogger.d("LikeEggManager", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideViewManager
    public final void destroy() {
        LikeEggHelper.LJII.clear();
        ((ArrayList) this.LJ).clear();
        C1610530ru4 c1610530ru4 = this.LIZLLL;
        if (c1610530ru4 != null) {
            TimonTransmit.android_view_View_removeCallbacks(c1610530ru4, this.LJFF);
        }
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        C1610530ru4 c1610530ru42 = this.LIZLLL;
        if (c1610530ru42 != null) {
            c1610530ru42.LIZLLL();
            HSImageView hSImageView = c1610530ru42.b;
            if (hSImageView != null) {
                hSImageView.setController(null);
            }
            HSImageView hSImageView2 = c1610530ru42.c;
            if (hSImageView2 != null) {
                hSImageView2.setController(null);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, this.LIZLLL);
        this.LIZLLL = null;
        ALogger.i("LikeEggManager", "destroy");
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideViewManager
    public final void notifyHighPriorityMsgFinish(GuideTray finish) {
        Intrinsics.checkNotNullParameter(finish, "finish");
        init();
    }

    public final void LIZ(C268590AXu c268590AXu) {
        this.LIZJ.prepareOnGuideTrayShow(GuideTray.LikeEgg);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sequence_type", "like_scene");
        C1608130rqC.LIZIZ("livesdk_live_message_collection_show", linkedHashMap);
        C1610530ru4 c1610530ru4 = this.LIZLLL;
        if (c1610530ru4 != null) {
            c1610530ru4.LIZJ(c268590AXu);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.IGuideViewManager
    public final void notifyHighPriorityMsgShow(GuideTray willShow) {
        Intrinsics.checkNotNullParameter(willShow, "willShow");
        ((ArrayList) this.LJ).clear();
        C1610530ru4 c1610530ru4 = this.LIZLLL;
        if (c1610530ru4 != null) {
            TimonTransmit.android_view_View_removeCallbacks(c1610530ru4, this.LJFF);
        }
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        C1610530ru4 c1610530ru42 = this.LIZLLL;
        if (c1610530ru42 != null) {
            c1610530ru42.LIZLLL();
        }
        ALogger.i("LikeEggManager", "stop for high priority msg");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0rq8] */
    public LikeEggManager(ViewGroup rootView, DataCenter dataCenter, IGuideTrayManager guideTrayManager) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(guideTrayManager, "guideTrayManager");
        this.LIZ = rootView;
        this.LIZIZ = dataCenter;
        this.LIZJ = guideTrayManager;
        this.LJ = new ArrayList();
        this.LJFF = new Runnable() { // from class: X.0rq8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((ArrayList) this.a.LJ).isEmpty()) {
                    ALogger.e("LikeEggManager", "waitingMsgRunnable run, but waitingMsgList is empty");
                    return;
                }
                C268590AXu c268590AXu = (C268590AXu) ((ArrayList) this.a.LJ).remove(0);
                LikeEggManager likeEggManager = this.a;
                C1610530ru4 c1610530ru4 = likeEggManager.LIZLLL;
                if (c1610530ru4 != null && c1610530ru4.g) {
                    ALogger.i("LikeEggManager", "waitingMsgRunnable run, but old message is running");
                } else {
                    likeEggManager.LIZ(c268590AXu);
                }
            }
        };
    }
}
