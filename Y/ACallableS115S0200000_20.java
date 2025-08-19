package Y;

import X.AbstractC1316980kGb;
import X.C0WDY;
import X.C0XQ8;
import X.C0XQA;
import X.C1231970i3U;
import X.C2293841Ejj;
import X.C835040WiZ;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.qss.logger.LLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public class ACallableS115S0200000_20 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS115S0200000_20 aCallableS115S0200000_20) {
        ((C0XQA) aCallableS115S0200000_20.l0).LIZLLL.invoke((C0XQ8) aCallableS115S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS115S0200000_20 aCallableS115S0200000_20) throws Throwable {
        TokenCert tokenCert = LikeEggHelper.LIZ;
        Context context = (Context) aCallableS115S0200000_20.l0;
        C835040WiZ c835040WiZ = (C835040WiZ) aCallableS115S0200000_20.l1;
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3ef4, frameLayout, true);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u_c);
        if (imageView != null) {
            imageView.setImageBitmap(c835040WiZ.LIZIZ);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wt4);
        if (imageView2 != null) {
            imageView2.setImageBitmap(c835040WiZ.LIZ);
        }
        return frameLayout;
    }

    public static final Object call$1(ACallableS115S0200000_20 aCallableS115S0200000_20) {
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((Bitmap) aCallableS115S0200000_20.l0);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            C2293841Ejj.LIZJ((Bitmap) aCallableS115S0200000_20.l0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, ((AbstractC1316980kGb) aCallableS115S0200000_20.l1).getActivity(), 20);
            ((Bitmap) aCallableS115S0200000_20.l0).recycle();
            Task.call(new ACallableS103S0200000_3(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (AbstractC1316980kGb) aCallableS115S0200000_20.l1, 1), Task.UI_THREAD_EXECUTOR);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.AbsRemindFragment$syncPreviewActivityBackground$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                ((Bitmap) aCallableS115S0200000_20.l0).recycle();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS115S0200000_20 aCallableS115S0200000_20) {
        final C1231970i3U c1231970i3U = (C1231970i3U) aCallableS115S0200000_20.l0;
        AtomicBoolean atomicBoolean = (AtomicBoolean) aCallableS115S0200000_20.l1;
        c1231970i3U.getClass();
        atomicBoolean.set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_guide", 1).getBoolean("offline_guide_enter", false));
        if (!c1231970i3U.M && atomicBoolean.get()) {
            final boolean z = atomicBoolean.get();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = OfflineKevaUtils.LIZ;
            if (jCurrentTimeMillis - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("offline_bubble_show", 0L) >= c1231970i3U.I && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("offline_bubble_times", 0) < 3) {
                Task.call(new Callable() { // from class: X.0WcG
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1231970i3U c1231970i3U2 = c1231970i3U;
                        boolean z2 = z;
                        c1231970i3U2.getClass();
                        EzHomePage ezHomePage = EzHomePage.INSTANCE;
                        if (ezHomePage.getHomeSideBarEntranceAbility() != null && z2) {
                            Lazy lazy2 = OfflineKevaUtils.LIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeInt("offline_bubble_times", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getInt("offline_bubble_times", 0) + 1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).storeLong("offline_bubble_show", System.currentTimeMillis());
                            ezHomePage.getHomeSideBarEntranceAbility().showBubble("offline_mode", "已开启，这里找到离线模式", new IHomePageBubbleListener() { // from class: X.0WcH
                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onClick() {
                                }

                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onDismiss() {
                                }

                                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                                public final void onResult(int i) {
                                }
                            }, null);
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
            C0WDY.LIZ(false);
        }
        c1231970i3U.M = false;
        return null;
    }

    public static final Object call$4(ACallableS115S0200000_20 aCallableS115S0200000_20) throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) ((C0XQ8) aCallableS115S0200000_20.l0).LJ());
        lightenImageRequestBuilderLoad.with(((HomeSideBarEntryComponent) aCallableS115S0200000_20.l1).a.LIZ.getContext());
        lightenImageRequestBuilderLoad.callerId("sidebar_lottie");
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0X1Y
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                objectRef.element = bitmap;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C1BQX.LIZIZ.LIZ("HomeSideBarEntryComponent", "dark image load fail");
                countDownLatch.countDown();
            }
        });
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) ((C0XQ8) aCallableS115S0200000_20.l0).LJFF());
        lightenImageRequestBuilderLoad2.with(((HomeSideBarEntryComponent) aCallableS115S0200000_20.l1).a.LIZ.getContext());
        lightenImageRequestBuilderLoad2.callerId("sidebar_lottie");
        lightenImageRequestBuilderLoad2.loadBitmap(new DummyImageLoadListener() { // from class: X.0X1Z
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                objectRef2.element = bitmap;
                countDownLatch.countDown();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C1BQX.LIZIZ.LIZ("HomeSideBarEntryComponent", "light image load fail");
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        return new Pair(objectRef.element, objectRef2.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    public static final Object call$6(ACallableS115S0200000_20 aCallableS115S0200000_20) {
        Class cls = (Class) aCallableS115S0200000_20.l0;
        Class<?> cls2 = (Class) aCallableS115S0200000_20.l1;
        boolean zIsAssignableFrom = cls.isAssignableFrom(cls2);
        String str = "[createWithCheck] didn't match service:";
        if (!zIsAssignableFrom) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[createWithCheck] didn't match service:");
            sb.append(cls2.getSimpleName());
            LLog.LIZ("SpearReflectHelper", StringBuilderCache.release(sb), new Object[0]);
        } else {
            try {
                Object objNewInstance = cls2.newInstance();
                str = objNewInstance instanceof Object;
                if (str != 0) {
                    return objNewInstance;
                }
            } catch (Throwable unused) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(cls2.getSimpleName());
                LLog.LIZ("SpearReflectHelper", StringBuilderCache.release(sb2), new Object[0]);
                return null;
            }
        }
        return null;
    }

    public static final Object call$7(ACallableS115S0200000_20 aCallableS115S0200000_20) {
        Class cls = (Class) aCallableS115S0200000_20.l0;
        Class<?> cls2 = (Class) aCallableS115S0200000_20.l1;
        if (!cls.isAssignableFrom(cls2)) {
            com.bytedance.oscar.logger.LLog.LIZIZ("SpearReflectHelper", "[createWithCheck] didn't match service:".concat(cls2.getSimpleName()), new Object[0]);
        } else {
            try {
                Object objNewInstance = cls2.newInstance();
                if (objNewInstance instanceof Object) {
                    return objNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.spear.SpearReflectHelper", "createWithCheck", "java/lang/Throwable", ProfileManager.VERSION);
                com.bytedance.oscar.logger.LLog.LIZIZ("SpearReflectHelper", "[createWithCheck] didn't match service:".concat(cls2.getSimpleName()), new Object[0]);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #1 {all -> 0x009e, blocks: (B:15:0x0036, B:17:0x0049, B:18:0x004f, B:20:0x0053, B:24:0x005b, B:27:0x0068, B:30:0x0076), top: B:153:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS115S0200000_20 r14) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS115S0200000_20.call$3(Y.ACallableS115S0200000_20):java.lang.Object");
    }

    public ACallableS115S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
