package X;

import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishPreviewRootScene;
import com.ss.android.ugc.aweme.tools.infini.core.audio.player.LifecycleAwareMusicPlayer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBP, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SBP implements View.OnClickListener {
    public boolean a;
    public final /* synthetic */ ImagesPublishPreviewRootScene b;

    public final void LIZIZ() {
        if (C676680QZj.LIZ()) {
            VideoPublishEditModel videoPublishEditModel = this.b.j;
            if (videoPublishEditModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("model");
                videoPublishEditModel = null;
            }
            if (!VideoPublishEditModelExt.LJJIJL(videoPublishEditModel)) {
                View view = this.b.h;
                if (view != null) {
                    view.setVisibility(8);
                }
                LifecycleAwareMusicPlayer lifecycleAwareMusicPlayer = this.b.q;
                if (lifecycleAwareMusicPlayer != null) {
                    lifecycleAwareMusicPlayer.onResume();
                }
                this.a = false;
            }
        }
    }

    public C0SBP(ImagesPublishPreviewRootScene imagesPublishPreviewRootScene) {
        this.b = imagesPublishPreviewRootScene;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0SBP.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C0SBP r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0SBP.LIZ(X.0SBP, android.view.View):void");
    }
}
