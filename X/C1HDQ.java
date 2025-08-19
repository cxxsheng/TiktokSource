package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager;
import com.bytedance.android.gamecp.business.gallery.view.indicator.NumberIndicator;
import com.bytedance.android.gamecp.business.gallery.view.indicator.TitleIndicator;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.1HDQ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDQ extends FrameLayout implements InterfaceC291290BNc {
    public C2358461HDt a;
    public BounceBackViewPager b;
    public C1HDS c;
    public C1HDW d;
    public InterfaceC2358441HDr e;
    public final Set<Integer> f;
    public final Context g;
    public final int h;
    public float i;
    public boolean j;
    public C2358311HDe k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C2358331HDg f4965m;
    public final C2358391HDm n;
    public final C1HDX o;

    public Context getActivityContext() {
        return this.g;
    }

    public AbstractC2358361HDj getTransAdapter() {
        return this.c;
    }

    public C1HDW getTransConfig() {
        return this.d;
    }

    public InterfaceC2358501HDx getTransListener() {
        return this.o;
    }

    public C1HDW getTransferConfig() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public int getCurrentPosition() {
        BounceBackViewPager bounceBackViewPager = this.b;
        if (bounceBackViewPager != null && this.d != null) {
            return bounceBackViewPager.getCurrentItem() % this.d.LJIJI;
        }
        return -1;
    }

    public final void LJFF() {
        C2358351HDi c2358351HDi;
        View view;
        ViewGroup viewGroup;
        this.j = false;
        Set<Integer> set = this.f;
        if (set != null) {
            ((HashSet) set).clear();
        }
        C1HDW c1hdw = this.d;
        if (c1hdw != null && (c2358351HDi = c1hdw.LJIIJJI) != null && (view = c2358351HDi.LIZ) != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c2358351HDi.LIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        InterfaceC2358441HDr interfaceC2358441HDr = this.e;
        if (interfaceC2358441HDr != null) {
            C1HDR c1hdr = (C1HDR) interfaceC2358441HDr;
            try {
                AlertDialog alertDialog = c1hdr.b;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.tra37", "ores6", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c1hdr.e = false;
        }
    }

    public final void LIZ() throws Throwable {
        C2358351HDi c2358351HDi;
        C1HDW c1hdw = this.d;
        if (c1hdw != null && (c2358351HDi = c1hdw.LJIIJJI) != null) {
            if (c1hdw.LJIJI >= 1 || c1hdw.LJIILJJIL) {
                c2358351HDi.LIZLLL = this;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1403, this, false);
                c2358351HDi.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                c2358351HDi.LIZIZ = (NumberIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uin);
                TitleIndicator titleIndicator = (TitleIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2358351HDi.LIZ, R.id.uk__res_0x7f0a8722);
                c2358351HDi.LIZJ = titleIndicator;
                titleIndicator.setMovementMethod(ScrollingMovementMethod.getInstance());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                addView(c2358351HDi.LIZ, layoutParams);
                BounceBackViewPager bounceBackViewPager = this.b;
                View view = c2358351HDi.LIZ;
                if (view != null && c2358351HDi.LIZIZ != null && c2358351HDi.LIZLLL != null) {
                    view.setVisibility(0);
                    int i = ((C1HDQ) c2358351HDi.LIZLLL).getTransferConfig().LJIJI;
                    c2358351HDi.LIZIZ.setRealSize(i);
                    c2358351HDi.LIZIZ.setViewPager(bounceBackViewPager);
                    if (i <= 1) {
                        c2358351HDi.LIZIZ.setVisibility(8);
                    } else {
                        c2358351HDi.LIZIZ.setVisibility(0);
                    }
                    TitleIndicator titleIndicator2 = c2358351HDi.LIZJ;
                    if (titleIndicator2 != null) {
                        InterfaceC291290BNc interfaceC291290BNc = c2358351HDi.LIZLLL;
                        titleIndicator2.setTextSize(17.0f);
                        titleIndicator2.a = interfaceC291290BNc;
                        if (bounceBackViewPager != null && bounceBackViewPager.getAdapter() != null && titleIndicator2.a != null) {
                            titleIndicator2.setVisibility(0);
                            bounceBackViewPager.removeOnPageChangeListener(titleIndicator2.b);
                            bounceBackViewPager.addOnPageChangeListener(titleIndicator2.b);
                            titleIndicator2.b.onPageSelected(bounceBackViewPager.getCurrentItem());
                        }
                    }
                }
            }
        }
    }

    public void setOnLayoutResetListener(InterfaceC2358441HDr interfaceC2358441HDr) {
        this.e = interfaceC2358441HDr;
    }

    public final int LIZJ(float f) {
        C1HDW c1hdw = this.d;
        if (c1hdw == null) {
            return 0;
        }
        int i = c1hdw.LIZJ;
        return Color.argb(Math.round(f), Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1HDg] */
    public C1HDQ(Context context) {
        super(context);
        this.h = 1;
        this.l = true;
        this.f4965m = new ViewPager.SimpleOnPageChangeListener() { // from class: X.1HDg
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1HDQ c1hdq = this.a;
                C1HDW c1hdw = c1hdq.d;
                if (c1hdw == null) {
                    return;
                }
                int i2 = c1hdw.LJIJI;
                int i3 = 1;
                if (i == i2) {
                    c1hdq.LIZIZ(i - 1);
                    return;
                }
                c1hdw.LIZ = i % i2;
                if (!c1hdw.LJ) {
                    while (true) {
                        C1HDQ c1hdq2 = this.a;
                        if (i3 > c1hdq2.h) {
                            break;
                        }
                        c1hdq2.LJ(i, i3);
                        i3++;
                    }
                } else {
                    c1hdq.LJ(i, 0);
                }
                this.a.d.getClass();
            }
        };
        this.n = new C2358391HDm(this);
        this.o = new C1HDX(this);
        this.g = context;
        this.f = new HashSet();
    }

    public final boolean LIZIZ(int i) {
        C2358461HDt c2358461HDt;
        C1HDW c1hdw;
        C2358351HDi c2358351HDi;
        View view;
        if (this.j || (((c2358461HDt = this.a) != null && c2358461HDt.getState() == 2) || (c1hdw = this.d) == null)) {
            return false;
        }
        InterfaceC2358411HDo interfaceC2358411HDo = c1hdw.LJIILL;
        if (interfaceC2358411HDo != null) {
            interfaceC2358411HDo.LIZ(i);
        }
        int i2 = this.d.LJFF;
        C2358461HDt c2358461HDtLIZ = null;
        if (i2 > 0 && i >= i2) {
            this.a = null;
        } else {
            C1HDV c1hdv = new C1HDV(this);
            C1HDW transConfig = getTransConfig();
            if (transConfig != null) {
                List arrayList = transConfig.LJI;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList.size() > i && arrayList.get(i) != null) {
                    c2358461HDtLIZ = c1hdv.LIZ((ImageView) arrayList.get(i));
                    c1hdv.LIZJ(transConfig.LJIIIIZZ.get(i), c2358461HDtLIZ, false);
                    addView(c2358461HDtLIZ, 1);
                }
            }
            this.a = c2358461HDtLIZ;
        }
        if (this.a == null) {
            LJFF();
        } else {
            this.b.setVisibility(4);
        }
        C1HDW c1hdw2 = this.d;
        if (c1hdw2 != null && (c2358351HDi = c1hdw2.LJIIJJI) != null && ((c1hdw2.LJIJI >= 2 || c1hdw2.LJIILJJIL) && (view = c2358351HDi.LIZ) != null)) {
            view.setVisibility(8);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C2358461HDt c2358461HDt;
        C2358311HDe c2358311HDe;
        boolean zOnInterceptTouchEvent = true;
        if (motionEvent.getPointerCount() == 1 && (c2358461HDt = this.a) != null && !c2358461HDt.v && !c2358461HDt.w && this.l && (c2358311HDe = this.k) != null && motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2 || motionEvent.getRawY() - c2358311HDe.LIZLLL <= c2358311HDe.LJFF) {
                    }
                } else {
                    c2358311HDe.LIZLLL = 0.0f;
                }
            } else {
                c2358311HDe.LIZJ = motionEvent.getRawX();
                c2358311HDe.LIZLLL = motionEvent.getRawY();
                VelocityTracker velocityTracker = c2358311HDe.LIZIZ;
                if (velocityTracker == null) {
                    c2358311HDe.LIZIZ = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                VelocityTracker velocityTracker2 = c2358311HDe.LIZIZ;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.TransferLayout", "com_bytedance_android_gamecp_business_gallery_transfer_TransferLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [X.0Ftv] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.1HDd] */
    public final void LIZLLL(int i) {
        List<String> list;
        C1HDW transConfig;
        InterfaceC2358401HDn interfaceC2358401HDnLIZ;
        C2358381HDl c2358381HDl;
        ImageRequest[] imageRequestArr;
        C1HDW c1hdw = this.d;
        if (c1hdw != null && (list = c1hdw.LJII) != null) {
            int size = i % list.size();
            C1HDV c1hdv = new C1HDV(this);
            AbstractC2358361HDj transAdapter = getTransAdapter();
            if (transAdapter != null && (transConfig = getTransConfig()) != null) {
                C1HDS c1hds = (C1HDS) transAdapter;
                FrameLayout frameLayout = c1hds.e.get(size);
                if (frameLayout != null) {
                    int childCount = frameLayout.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = frameLayout.getChildAt(i2);
                        if (childAt instanceof ImageView) {
                            C2358461HDt c2358461HDt = (C2358461HDt) childAt;
                            if (c2358461HDt != null && (interfaceC2358401HDnLIZ = transConfig.LIZ()) != null && (c2358381HDl = transConfig.LJIIJ) != null) {
                                FrameLayout frameLayout2 = c1hds.e.get(size);
                                Context context = frameLayout2.getContext();
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                DouyinLoadingLayout douyinLoadingLayout = new DouyinLoadingLayout(context);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(douyinLoadingLayout, layoutParams);
                                frameLayout2.addView(douyinLoadingLayout, frameLayout2.getChildCount());
                                c2358381HDl.LIZ.put(size, douyinLoadingLayout);
                                douyinLoadingLayout.setVisibility(0);
                                if (transConfig.LJ) {
                                    c1hdv.LIZLLL(c2358461HDt.getDrawable(), size, c2358461HDt, c2358381HDl);
                                    return;
                                }
                                List<String> list2 = transConfig.LJIIIIZZ;
                                if (list2 == null) {
                                    return;
                                }
                                final C1776930wES c1776930wES = (C1776930wES) interfaceC2358401HDnLIZ;
                                if (c1776930wES.LIZIZ(list2.get(size))) {
                                    final C2358341HDh c2358341HDh = new C2358341HDh(size, c2358381HDl, c1hdv, transConfig, c2358461HDt);
                                    ?? r3 = new Object() { // from class: X.0Ftv

                                        @SerializedName("uri")
                                        public String LIZ;

                                        @SerializedName("url_list")
                                        public List<String> LIZIZ;

                                        public final List<String> LIZ() {
                                            return this.LIZIZ;
                                        }

                                        public final String toString() {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("UrlStruct{uri='");
                                            sb.append(this.LIZ);
                                            sb.append('\'');
                                            sb.append(", urlList=");
                                            sb.append(this.LIZIZ);
                                            sb.append('}');
                                            return StringBuilderCache.release(sb);
                                        }
                                    };
                                    final ?? r4 = new InterfaceC1618920s7b() { // from class: X.1HDd
                                        @Override // X.InterfaceC1618920s7b
                                        public final void accept(Object obj) {
                                            C1776930wES c1776930wES2 = c1776930wES;
                                            InterfaceC2358431HDq interfaceC2358431HDq = c2358341HDh;
                                            Bitmap bitmap = (Bitmap) obj;
                                            c1776930wES2.getClass();
                                            if (interfaceC2358431HDq != null) {
                                                if (bitmap != null && !bitmap.isRecycled()) {
                                                    C2358341HDh c2358341HDh2 = (C2358341HDh) interfaceC2358431HDq;
                                                    c2358341HDh2.LIZ.LIZLLL(new BitmapDrawable(C1776930wES.LJ(bitmap)), c2358341HDh2.LIZJ, c2358341HDh2.LIZLLL, c2358341HDh2.LJ);
                                                    return;
                                                }
                                                C2358341HDh c2358341HDh3 = (C2358341HDh) interfaceC2358431HDq;
                                                C1HDV c1hdv2 = c2358341HDh3.LIZ;
                                                C1HDW c1hdw2 = c2358341HDh3.LIZIZ;
                                                int i3 = c2358341HDh3.LIZJ;
                                                C2358461HDt c2358461HDt2 = c2358341HDh3.LIZLLL;
                                                C2358381HDl c2358381HDl2 = c2358341HDh3.LJ;
                                                c1hdv2.getClass();
                                                c1hdv2.LIZLLL(c1hdw2.LIZIZ(), i3, c2358461HDt2, c2358381HDl2);
                                            }
                                        }
                                    };
                                    ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
                                    Priority priority = Priority.MEDIUM;
                                    Bitmap.Config config = Bitmap.Config.RGB_565;
                                    if (r3.LIZ() != null && r3.LIZ().size() != 0) {
                                        ArrayList arrayList = new ArrayList();
                                        for (String str : r3.LIZ()) {
                                            if (!StringUtils.isEmpty(str)) {
                                                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                                                imageDecodeOptionsBuilder.setBitmapConfig(config);
                                                imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                                                imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                                                ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                                                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                                                imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                                                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                                                arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                                            }
                                        }
                                        if (arrayList.size() == 0) {
                                            imageRequestArr = new ImageRequest[0];
                                        } else {
                                            imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
                                        }
                                    } else {
                                        imageRequestArr = new ImageRequest[0];
                                    }
                                    if (imageRequestArr.length == 0) {
                                        return;
                                    }
                                    final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArr[0], null);
                                    dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0s7c
                                        @Override // com.facebook.datasource.BaseDataSubscriber
                                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                            if (dataSource != null) {
                                                dataSource.close();
                                            }
                                            r4.accept(null);
                                        }

                                        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                                        public final void onNewResultImpl(Bitmap bitmap) {
                                            if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                                                r4.accept(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                                                dataSourceFetchDecodedImage.close();
                                                return;
                                            }
                                            r4.accept(null);
                                        }
                                    }, CallerThreadExecutor.getInstance());
                                    return;
                                }
                                c1hdv.LIZLLL(transConfig.LIZIZ(), size, c2358461HDt, c2358381HDl);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        BounceBackViewPager bounceBackViewPager;
        BounceBackViewPager bounceBackViewPager2;
        VelocityTracker velocityTracker;
        C2358311HDe c2358311HDe = this.k;
        if (c2358311HDe != null && this.l) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = c2358311HDe.LIZIZ) != null) {
                            velocityTracker.recycle();
                            c2358311HDe.LIZIZ = null;
                        }
                    } else {
                        VelocityTracker velocityTracker2 = c2358311HDe.LIZIZ;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        C1HDQ c1hdq = c2358311HDe.LIZ;
                        if (c1hdq != null && c1hdq.getTransferConfig() != null && c2358311HDe.LIZ.getTransferConfig().LJIIJJI != null) {
                            float rawX = motionEvent.getRawX() - c2358311HDe.LIZJ;
                            float rawY = motionEvent.getRawY() - c2358311HDe.LIZLLL;
                            float fAbs = Math.abs(rawY);
                            float fMax = Math.max(1.0f - ((fAbs / c2358311HDe.LIZ.getHeight()) * 1.2f), 0.6f);
                            c2358311HDe.LJ = fMax;
                            float f = 1.0f - fMax;
                            float height = f * f * c2358311HDe.LIZ.getHeight() * 0.5f;
                            c2358311HDe.LIZ.i = 255.0f - (Math.min((fAbs / r1.getHeight()) * 2.4f, 0.8f) * 255.0f);
                            C1HDQ c1hdq2 = c2358311HDe.LIZ;
                            float f2 = c1hdq2.i;
                            if (f2 < 0.0f) {
                                f2 = 0.0f;
                            }
                            c1hdq2.i = f2;
                            BounceBackViewPager bounceBackViewPager3 = c1hdq2.b;
                            if (bounceBackViewPager3 != null) {
                                if (bounceBackViewPager3.getTranslationY() >= 0.0f) {
                                    C1HDQ c1hdq3 = c2358311HDe.LIZ;
                                    c1hdq3.setBackgroundColor(c1hdq3.LIZJ(c1hdq3.i));
                                    C2358351HDi c2358351HDi = c2358311HDe.LIZ.getTransferConfig().LJIIJJI;
                                    int iRound = Math.round(c2358311HDe.LIZ.i);
                                    View view = c2358351HDi.LIZ;
                                    if (view != null) {
                                        view.setAlpha(iRound / 255.0f);
                                    }
                                    bounceBackViewPager3.setTranslationX(rawX);
                                    bounceBackViewPager3.setTranslationY(rawY - height);
                                    bounceBackViewPager3.setScaleX(c2358311HDe.LJ);
                                    bounceBackViewPager3.setScaleY(c2358311HDe.LJ);
                                } else if (c2358311HDe.LIZ.getTransConfig() != null) {
                                    C1HDQ c1hdq4 = c2358311HDe.LIZ;
                                    c1hdq4.setBackgroundColor(c1hdq4.getTransConfig().LIZJ);
                                    View view2 = c2358311HDe.LIZ.getTransferConfig().LJIIJJI.LIZ;
                                    if (view2 != null) {
                                        view2.setAlpha(255 / 255.0f);
                                    }
                                    bounceBackViewPager3.setTranslationX(rawX);
                                    bounceBackViewPager3.setTranslationY(rawY);
                                }
                            }
                        }
                    }
                } else {
                    VelocityTracker velocityTracker3 = c2358311HDe.LIZIZ;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEvent);
                        c2358311HDe.LIZIZ.computeCurrentVelocity(1000);
                    }
                    C1HDQ c1hdq5 = c2358311HDe.LIZ;
                    if (c1hdq5 != null && (bounceBackViewPager = c1hdq5.b) != null) {
                        if (bounceBackViewPager.getTranslationY() > 0.0f) {
                            C1HDQ c1hdq6 = c2358311HDe.LIZ;
                            c1hdq6.LIZIZ(c1hdq6.getCurrentPosition());
                        } else {
                            C1HDQ c1hdq7 = c2358311HDe.LIZ;
                            if (c1hdq7 != null && (bounceBackViewPager2 = c1hdq7.b) != null) {
                                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bounceBackViewPager2, "scaleX", bounceBackViewPager2.getScaleX(), 1.0f);
                                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bounceBackViewPager2, "scaleY", bounceBackViewPager2.getScaleX(), 1.0f);
                                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(bounceBackViewPager2, "translationX", bounceBackViewPager2.getTranslationX(), 0.0f);
                                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(bounceBackViewPager2, "translationY", bounceBackViewPager2.getTranslationY(), 0.0f);
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                                animatorSet.start();
                            }
                        }
                    }
                    c2358311HDe.LIZJ = 0.0f;
                    c2358311HDe.LIZLLL = 0.0f;
                }
            } else {
                c2358311HDe.LIZJ = motionEvent.getRawX();
                c2358311HDe.LIZLLL = motionEvent.getRawY();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.TransferLayout", "com_bytedance_android_gamecp_business_gallery_transfer_TransferLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(int i, int i2) {
        List<String> list;
        int i3 = i - i2;
        int i4 = i2 + i;
        LIZLLL(i);
        ((HashSet) this.f).add(Integer.valueOf(i));
        if (i3 >= 0) {
            if (!((HashSet) this.f).contains(Integer.valueOf(i3))) {
                LIZLLL(i3);
                ((HashSet) this.f).add(Integer.valueOf(i3));
            }
        }
        C1HDW c1hdw = this.d;
        if (c1hdw != null && (list = c1hdw.LJII) != null && i4 < list.size()) {
            if (!((HashSet) this.f).contains(Integer.valueOf(i4))) {
                LIZLLL(i4);
                ((HashSet) this.f).add(Integer.valueOf(i4));
            }
        }
    }
}
