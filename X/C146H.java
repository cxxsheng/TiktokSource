package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.view.FeedHorizontalViewPager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.146H, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C146H extends AbstractC202471144c {
    public final View g;
    public final InterfaceC202478144j h;
    public final FeedHorizontalViewPager i;
    public final C202521146a j;
    public final C1665210tKG k;
    public final C20167713ou l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f4137m;
    public final ArrayList<PhotoModel> n;
    public int o;
    public int p;
    public boolean q;
    public final C146I r;

    @Override // X.AbstractC202471144c, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
    }

    @Override // X.C146V
    public final void LLZLL(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPausePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedRecyclerPhotosViewHolder", StringBuilderCache.release(sb));
        this.l.LJI();
        this.l.LJFF();
    }

    @Override // X.C146V
    public final void f2(boolean z) {
        C147P.LIZ("FeedRecyclerPhotosViewHolder", "onDestroy onDestroy");
        this.d = false;
        this.k.getClass();
        C146I c146i = this.r;
        c146i.g = false;
        c146i.i = 0L;
        c146i.getClass();
        QmiHandler.removeMessages2(c146i.a, 10001);
    }

    @Override // X.C146V
    public final void C0(Aweme aweme) {
        String aid;
        String aid2;
        Video video;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryResumePlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        String aid3 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        C147P.LIZ("FeedRecyclerPhotosViewHolder", StringBuilderCache.release(sb));
        String aid4 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid4, aid2)) {
            i2();
            Aweme aweme4 = this.b;
            if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                Aweme aweme5 = this.b;
                if (aweme5 != null) {
                    aid3 = aweme5.getAid();
                }
                video.setRationAndSourceId(aid3);
                this.l.LJIIJ(video);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C146H(View view, C146Q playStatusCallback) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super(view, playStatusCallback);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(playStatusCallback, "playStatusCallback");
        this.g = view;
        this.h = playStatusCallback;
        FeedHorizontalViewPager feedHorizontalViewPager = (FeedHorizontalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tb4);
        this.i = feedHorizontalViewPager;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C202521146a c202521146a = new C202521146a(context);
        this.j = c202521146a;
        C1665210tKG c1665210tKG = new C1665210tKG();
        this.k = c1665210tKG;
        C20167713ou c20167713ou = C20167913ow.LIZ;
        Intrinsics.checkNotNullExpressionValue(c20167713ou, "getInstance(...)");
        this.l = c20167713ou;
        this.f4137m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tia);
        this.n = new ArrayList<>();
        this.q = true;
        C146N c146n = new C146N() { // from class: X.146K
            @Override // X.C146N
            public final void checkTaskEnable() {
            }

            @Override // X.C146N
            public final void LIZ() throws Resources.NotFoundException {
                C146H c146h = this.LIZ;
                int i = c146h.p + 1;
                if (i >= c146h.k.LJJI()) {
                    C146H c146h2 = this.LIZ;
                    C202521146a c202521146a2 = c146h2.j;
                    c202521146a2.LIZJ = false;
                    c202521146a2.LIZ.LIZLLL = false;
                    c146h2.i.setCurrentItem(0, false);
                    return;
                }
                C146H c146h3 = this.LIZ;
                C202521146a c202521146a3 = c146h3.j;
                c202521146a3.LIZJ = true;
                c202521146a3.LIZ.LIZLLL = true;
                c146h3.i.setCurrentItem(i, true);
            }
        };
        C146I c146i = new C146I();
        c146i.f = c146n;
        this.r = c146i;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.146J
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        C202521146a c202521146a2 = this.a.j;
                        c202521146a2.LIZJ = false;
                        c202521146a2.LIZ.LIZLLL = false;
                        C1275880jCJ.LIZLLL("slides");
                        return;
                    }
                    return;
                }
                C202521146a c202521146a3 = this.a.j;
                c202521146a3.LIZJ = false;
                C1665680tL1 c1665680tL1 = c202521146a3.LIZ;
                c1665680tL1.LIZLLL = false;
                c1665680tL1.LIZ = 0;
                C1275880jCJ.LIZIZ("slides");
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                List<ImageUrlStruct> list;
                String aid;
                C146H c146h = this.a;
                if (c146h.q) {
                    InterfaceC202478144j interfaceC202478144j = c146h.h;
                    Aweme aweme = c146h.b;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    interfaceC202478144j.onRenderFirstFrame(aid);
                }
                this.a.p = i;
                AnonymousClass1477.E = i;
                BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
                if (bizMsgSynchronizer != null && (bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                    bizMsgSynchronizer.LJIILJJIL(new C202558147l(Boolean.TRUE, null, null, 6));
                }
                C146H c146h2 = this.a;
                if (c146h2.k.LJJI() > 0) {
                    i %= c146h2.k.LJJI();
                }
                c146h2.o = i;
                C146H c146h3 = this.a;
                FeedHorizontalViewPager feedHorizontalViewPager2 = c146h3.i;
                Aweme aweme2 = c146h3.b;
                if (aweme2 != null && (list = aweme2.images) != null) {
                    list.size();
                }
                feedHorizontalViewPager2.getClass();
                this.a.q = false;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                int iLJJI;
                C146H c146h = this.a;
                if (c146h.k.LJJI() > 0) {
                    iLJJI = i % c146h.k.LJJI();
                } else {
                    iLJJI = i;
                }
                if (i == 0 && f == 0.0f && this.a.q) {
                    onPageSelected(iLJJI);
                }
            }
        };
        feedHorizontalViewPager.setAdapter(c1665210tKG);
        feedHorizontalViewPager.addOnPageChangeListener(onPageChangeListener);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(feedHorizontalViewPager, c202521146a);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.fee188", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        feedHorizontalViewPager.setScrollInterceptor(new ScrollInterceptor() { // from class: X.146L
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final boolean interceptLastSlideLeft() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor
            public final void onInterceptLastSlideLeft() {
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                if (this.LIZ.o == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                int size;
                List<ImageUrlStruct> list;
                C146H c146h = this.LIZ;
                int i = c146h.o;
                Aweme aweme = c146h.b;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i != size - 1) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor, com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                C146H c146h = this.LIZ;
                int i = c146h.o;
                if (i == 0 || i == c146h.k.LJJI() - 1) {
                    return true;
                }
                return false;
            }
        });
        feedHorizontalViewPager.setISlidesPhotosViewPagerInterceptor(new ISlidesPhotosViewPagerInterceptor() { // from class: X.146G
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
            public final boolean interceptInFirstPage() {
                if (this.LIZ.o == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
            public final boolean interceptInLastPage() {
                int size;
                List<ImageUrlStruct> list;
                C146H c146h = this.LIZ;
                int i = c146h.o;
                Aweme aweme = c146h.b;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i != size - 1) {
                    return false;
                }
                return true;
            }
        });
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null && (bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
            C146I c146i2 = this.r;
            C146N c146n2 = c146i2.f;
            if (c146n2 != null) {
                c146n2.checkTaskEnable();
            }
            c146i2.g = false;
            c146i2.i = 0L;
            c146i2.getClass();
            QmiHandler.removeMessages2(c146i2.a, 10001);
            if (!c146i2.g) {
                c146i2.e = true;
                c146i2.b = PageSessionHandleDelay.DEFAULT;
                c146i2.d = (c146i2.c / PageSessionHandleDelay.DEFAULT) * 100.0f;
                c146i2.g = true;
                QmiHandler.removeMessages2(c146i2.a, 10001);
                c146i2.i = System.currentTimeMillis();
                Message messageObtain = Message.obtain();
                messageObtain.what = 10001;
                messageObtain.obj = Float.valueOf(0.0f);
                c146i2.a.sendMessage(messageObtain);
            }
        }
    }

    @Override // X.C146V
    public final void LLJJIJI(int i, final int i2, Aweme aweme) {
        String aid;
        String aid2;
        Video video;
        String aid3;
        String aid4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay aweme.aid = ");
        sb.append(aweme.getAid());
        sb.append(", mAweme.aid = ");
        Aweme aweme2 = this.b;
        Boolean boolValueOf = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", photoPosition = ");
        sb.append(i2);
        C147P.LIZ("FeedRecyclerPhotosViewHolder", StringBuilderCache.release(sb));
        h2(aweme);
        String aid5 = aweme.getAid();
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        if (Intrinsics.areEqual(aid5, aid2)) {
            this.n.clear();
            this.n.addAll(PhotosService.LIZIZ.LJJL(aweme));
            C1665210tKG c1665210tKG = this.k;
            ArrayList<PhotoModel> arrayList = this.n;
            ((ArrayList) c1665210tKG.b).clear();
            if (arrayList != null) {
                ((ArrayList) c1665210tKG.b).addAll(arrayList);
            }
            c1665210tKG.notifyDataSetChanged();
            C202521146a c202521146a = this.j;
            final boolean z = false;
            c202521146a.LIZJ = false;
            c202521146a.LIZ.LIZLLL = false;
            TimonTransmit.android_view_View_postDelayed(this.i, new Runnable() { // from class: X.146M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.i.setCurrentItem(i2, z);
                }
            }, 300L);
            Aweme aweme4 = this.b;
            if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                C2193408bp.LIZ(this.f4137m);
                this.l.LIZ(this);
                Aweme aweme5 = this.b;
                if (aweme5 != null) {
                    aid3 = aweme5.getAid();
                } else {
                    aid3 = null;
                }
                video.setRationAndSourceId(aid3);
                C20167713ou c20167713ou = this.l;
                Aweme aweme6 = this.b;
                if (aweme6 != null) {
                    aid4 = aweme6.getAid();
                } else {
                    aid4 = null;
                }
                Aweme aweme7 = this.b;
                if (aweme7 != null) {
                    boolValueOf = Boolean.valueOf(aweme7.isMeteor());
                }
                c20167713ou.LJII(video, aid4, boolValueOf, 0);
            }
        }
    }
}
