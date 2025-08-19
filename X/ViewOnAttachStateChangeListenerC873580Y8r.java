package X;

import android.view.View;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.choose.mob.SearchChooseVideoResultShowTestEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewOnAttachStateChangeListenerC873580Y8r implements View.OnAttachStateChangeListener {
    public boolean a;
    public final /* synthetic */ C873560Y8p b;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r5 = this;
            X.0Y8p r1 = r5.b
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.v
            if (r4 != 0) goto L7
            return
        L7:
            boolean r0 = r5.a
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView r0 = r1.o
            r0.bind(r4)
            X.0Y8p r3 = r5.b
            com.bytedance.lighten.loader.SmartImageView r2 = r3.p
            com.ss.android.ugc.aweme.feed.model.Video r1 = r4.getVideo()
            java.lang.String r0 = "SearchMusicMultiVideoItemHolder"
            r3.h2(r4, r2, r1, r0)
            X.0Y8p r0 = r5.b
            X.0Y8u r1 = r0.l
            if (r1 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.v
            boolean r1 = r1.LIZ(r0)
            r0 = 1
            if (r1 != r0) goto L3d
        L2c:
            r3 = 0
            if (r0 == 0) goto L3f
            X.0Y8p r0 = r5.b
            r0.LJLJLLL(r3)
            X.0Y8p r0 = r5.b
            X.0Y8s r0 = r0.w
            r0.LIZ()
        L3c:
            return
        L3d:
            r0 = 0
            goto L2c
        L3f:
            X.0Y8p r0 = r5.b
            X.0Y8s r2 = r0.w
            r2.e = r3
            java.lang.ref.WeakReference<android.view.View> r0 = r2.b
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            r0 = 1065353216(0x3f800000, float:1.0)
            X.ChoreographerFrameCallbackC873590Y8s.LIZIZ(r0, r1)
            java.lang.ref.WeakReference<android.view.View> r0 = r2.c
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
            r0 = 0
            X.ChoreographerFrameCallbackC873590Y8s.LIZIZ(r0, r1)
            android.view.Choreographer r0 = r2.a
            r0.removeFrameCallback(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC873580Y8r.LIZ():void");
    }

    public ViewOnAttachStateChangeListenerC873580Y8r(C873560Y8p c873560Y8p) {
        this.b = c873560Y8p;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        ItemMobParam itemMobParam;
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = true;
        C873560Y8p c873560Y8p = this.b;
        if (c873560Y8p.getAdapterPosition() != -1) {
            SearchVideoDataProvider searchVideoDataProviderT0 = c873560Y8p.T0();
            if (searchVideoDataProviderT0 == null || (itemMobParam = searchVideoDataProviderT0.x) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            SearchChooseVideoResultShowTestEvent searchChooseVideoResultShowTestEventLIZ = C862690Xm4.LIZ(itemMobParam);
            searchChooseVideoResultShowTestEventLIZ.LJZ("music_with_video");
            SearchVideoDataProvider searchVideoDataProviderT02 = c873560Y8p.T0();
            if (searchVideoDataProviderT02 != null) {
                str = searchVideoDataProviderT02.y;
            } else {
                str = null;
            }
            searchChooseVideoResultShowTestEventLIZ.LJLI(str);
            searchChooseVideoResultShowTestEventLIZ.LJLLJ(UGCMonitor.TYPE_VIDEO);
            searchChooseVideoResultShowTestEventLIZ.LJLJL(Integer.valueOf(c873560Y8p.getAdapterPosition()));
            Aweme aweme = c873560Y8p.v;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            searchChooseVideoResultShowTestEventLIZ.LJLLILLLL(aid);
            searchChooseVideoResultShowTestEventLIZ.post();
        }
        LIZ();
    }
}
