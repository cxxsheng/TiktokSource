package X;

import Y.ACListenerS21S0300000_20;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxLayoutParams;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxManagerLayoutParams;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0c5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1002860c5x<T extends View> extends AbsElement<T> {
    public C992650bpU LJIILIIL;
    public ViewTreeObserver.OnGlobalLayoutListener LJIILJJIL;
    public ViewTreeObserver.OnScrollChangedListener LJIILL;
    public ViewTreeObserver LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final void LIZIZ() {
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
        super.LIZIZ();
    }

    public final Float LJJII() {
        return (Float) LJ("border-radius");
    }

    public final int LJJIIJ() {
        Object objLJ = LJ("overflow");
        if (objLJ == null) {
            objLJ = 1;
        }
        return ((Number) objLJ).intValue();
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public void LJIJ() {
        String strLJII;
        AbsElement<?> absElement = this.LIZJ;
        if (absElement != null) {
            strLJII = absElement.LJII();
        } else {
            strLJII = null;
        }
        if (Intrinsics.areEqual(strLJII, "flex")) {
            this.LIZLLL = true;
        } else if (Intrinsics.areEqual(strLJII, "grid")) {
            this.LJ = true;
        }
        if (C993500bqr.LIZ(this)) {
            C992650bpU c992650bpU = new C992650bpU(SystemClock.elapsedRealtime());
            String strLJIILL = LJIILL();
            Intrinsics.checkNotNullParameter(strLJIILL, "<set-?>");
            c992650bpU.LIZJ = strLJIILL;
            this.LJIILIIL = c992650bpU;
        }
        super.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public void LJIJI() {
        super.LJIJI();
        ViewTreeObserver viewTreeObserver = this.LJIILLIIL;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            ViewTreeObserver viewTreeObserver2 = this.LJIILLIIL;
            if (viewTreeObserver2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this.LJIILJJIL);
            }
            ViewTreeObserver viewTreeObserver3 = this.LJIILLIIL;
            if (viewTreeObserver3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver3, this.LJIILL);
            }
            this.LJIILJJIL = null;
            this.LJIILL = null;
        }
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
    }

    public final Float LJJIII() {
        Float f = (Float) LJ("border-width");
        if (f == null) {
            if (LJJII() != null) {
                return Float.valueOf(C983060ba1.LIZ(Float.valueOf(0.5f)));
            }
            return null;
        }
        return f;
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final void LIZ(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJJ(view);
        LJJI(view);
        if (C993500bqr.LIZ(this)) {
            SharkMobHelper.LIZIZ(LJFF(), LJIILL());
        }
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public void LJIJJ(T view) {
        C992540bpJ c992540bpJ;
        InterfaceC992670bpW interfaceC992670bpW;
        Intrinsics.checkNotNullParameter(view, "view");
        LJJ(view);
        LJJI(view);
        if (Intrinsics.areEqual(LJII(), "none")) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
        if (C993500bqr.LIZ(this)) {
            SharkMobHelper.LIZIZ(LJFF(), LJIILL());
            C992650bpU c992650bpU = this.LJIILIIL;
            if (c992650bpU != null) {
                c992650bpU.LIZLLL = Intrinsics.areEqual(view, LJIILLIIL()) ? 1 : 0;
            }
            C992650bpU c992650bpU2 = this.LJIILIIL;
            if (c992650bpU2 != null) {
                c992650bpU2.LJ = SystemClock.elapsedRealtime();
            }
            AbstractC992620bpR abstractC992620bpR = this.LJIIIZ;
            if (abstractC992620bpR != null && (c992540bpJ = abstractC992620bpR.LJIIIZ) != null && (interfaceC992670bpW = c992540bpJ.LJ) != null) {
                interfaceC992670bpW.LIZIZ(this, this.LJIILIIL);
            }
            ((InterfaceC992670bpW) SharkMobHelper.LIZ.getValue()).LIZIZ(this, this.LJIILIIL);
        }
        super.LJIJJ(view);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public void LJJI(final T view) {
        AbstractC1002860c5x abstractC1002860c5x;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
        this.LJIILLIIL = viewTreeObserver2;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.LJIILJJIL;
        if (onGlobalLayoutListener != null && viewTreeObserver2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, onGlobalLayoutListener);
        }
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.LJIILL;
        if (onScrollChangedListener != null && (viewTreeObserver = this.LJIILLIIL) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, onScrollChangedListener);
        }
        this.LJIILJJIL = new ViewTreeObserver.OnGlobalLayoutListener(view, this) { // from class: X.0c5v
            public final WeakReference<T> a;
            public final /* synthetic */ AbstractC1002860c5x<T> b;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.get() != null) {
                    this.b.LJIL(C1002920c63.LIZ((View) this.a.get()));
                }
            }

            /* JADX WARN: Incorrect types in method signature: (TT;LX/0c5x<TT;>;)V */
            {
                this.b = this;
                this.a = new WeakReference<>(view);
            }
        };
        ViewTreeObserver viewTreeObserver3 = this.LJIILLIIL;
        if (viewTreeObserver3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver3, this.LJIILJJIL);
        }
        AbsElement<?> absElement = this.LIZJ;
        if ((absElement instanceof AbstractC1002860c5x) && (abstractC1002860c5x = (AbstractC1002860c5x) absElement) != null && abstractC1002860c5x.LJJIIJ() == 2 && (this.LIZLLL || this.LJ)) {
            this.LJIILL = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0c5w
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    this.LJIL(C1002920c63.LIZ(view));
                }
            };
            ViewTreeObserver viewTreeObserver4 = this.LJIILLIIL;
            if (viewTreeObserver4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver4, this.LJIILL);
            }
        }
        for (final Map.Entry entry : ((LinkedHashMap) this.LJFF).entrySet()) {
            String str = (String) entry.getKey();
            switch (str.hashCode()) {
                case -1484261086:
                    if (str.equals("__hide")) {
                        break;
                    }
                case -1483933987:
                    if (str.equals("__show")) {
                        break;
                    }
                case 3529469:
                    if (str.equals("show")) {
                        break;
                    }
                case 94750088:
                    if (str.equals("click")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS21S0300000_20(view, entry, this, 7));
                    } else {
                        continue;
                    }
                case 102022252:
                    if (str.equals("longClick")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0521
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view2) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    return LIZ(this, view2);
                                }
                                OperateMonitor.onLongClick(view2, AnonymousClass0521.class.getName());
                                return LIZ(this, view2);
                            }

                            public static boolean LIZ(AnonymousClass0521 anonymousClass0521, View view2) {
                                String simpleName;
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",3,");
                                        sb.append(anonymousClass0521.toString());
                                        sb.append(',');
                                        if (view2 == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view2.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.api.mo.ViewElement$bindEvent$5$2", "com_ss_android_ugc_aweme_basicmodule_shark_api_model_ViewElement$bindEvent$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                Iterator<T> it = entry.getValue().iterator();
                                while (it.hasNext()) {
                                    ((C0WXG) it.next()).LIZIZ();
                                }
                                if (Boolean.TRUE != null) {
                                    return true;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }
                        });
                    } else {
                        continue;
                    }
            }
            ((CopyOnWriteArrayList) this.LIZIZ).add(new InterfaceC993400bqh() { // from class: X.0WoM
                @Override // X.InterfaceC993400bqh
                public final void LIZ(boolean z) {
                    if ((Intrinsics.areEqual(entry.getKey(), "__show") && z) || ((Intrinsics.areEqual(entry.getKey(), "show") && z) || (Intrinsics.areEqual(entry.getKey(), "__hide") && !z))) {
                        Iterator<T> it = entry.getValue().iterator();
                        while (it.hasNext()) {
                            ((C0WXG) it.next()).LIZIZ();
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        r2 = ((java.util.ArrayList) r7.LJIJ).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r2.hasNext() == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r1 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if ((r1 instanceof X.C993530bqu) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r1 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexAbsoluteLayoutParam LJJIFFI(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1002860c5x.LJJIFFI(android.view.View):com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexAbsoluteLayoutParam");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v94, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxManagerLayoutParams] */
    public void LJJ(T view) {
        Integer numValueOf;
        Integer numValueOf2;
        ViewGroup.MarginLayoutParams marginLayoutParamsLJJIFFI;
        FlexboxLayoutParams flexboxLayoutParams;
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        String str = "";
        Integer num = 0;
        if (this.LIZLLL) {
            ?? LJ = LJ("position");
            if (LJ != 0) {
                str = LJ;
            }
            if (Intrinsics.areEqual(str, "absolute")) {
                marginLayoutParamsLJJIFFI = LJJIFFI(view);
            } else {
                if (LJJIIJ() == 2) {
                    flexboxLayoutParams = new FlexboxManagerLayoutParams(LJIILJJIL(), LJIIJ());
                } else {
                    flexboxLayoutParams = new FlexboxLayoutParams(LJIILJJIL(), LJIIJ());
                }
                flexboxLayoutParams.setMargins(C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().left)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().top)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().right)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().bottom)));
                Integer num2 = (Integer) LJ("align-self");
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = -1;
                }
                flexboxLayoutParams.zI(iIntValue);
                if (LJIIIIZZ() >= 0.0f) {
                    flexboxLayoutParams.ax(LJIIIIZZ());
                    flexboxLayoutParams.rU(LJIIIIZZ());
                    flexboxLayoutParams.s6(LJIIIZ());
                }
                Float f = (Float) LJ("flex-shrink");
                if (f != null) {
                    flexboxLayoutParams.rU(f.floatValue());
                }
                Float f2 = (Float) LJ("flex-grow");
                if (f2 != null) {
                    flexboxLayoutParams.ax(f2.floatValue());
                }
                float fLJIIIZ = LJIIIZ();
                marginLayoutParamsLJJIFFI = flexboxLayoutParams;
                if (0.0f <= fLJIIIZ) {
                    marginLayoutParamsLJJIFFI = flexboxLayoutParams;
                    if (fLJIIIZ <= 1.0f) {
                        flexboxLayoutParams.s6(LJIIIZ());
                        marginLayoutParamsLJJIFFI = flexboxLayoutParams;
                    }
                }
            }
        } else if (this.LJ) {
            ?? LJ2 = LJ("position");
            if (LJ2 != 0) {
                str = LJ2;
            }
            if (Intrinsics.areEqual(str, "absolute")) {
                marginLayoutParamsLJJIFFI = LJJIFFI(view);
            } else {
                C1002890c60 c1002890c60 = new C1002890c60(LJIILJJIL(), LJIIJ());
                c1002890c60.setMargins(C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().left)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().top)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().right)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().bottom)));
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!(layoutParams instanceof GridLayoutManager.LayoutParams)) {
                    layoutParams = null;
                }
                GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
                if (layoutParams2 == null || (numValueOf = Integer.valueOf(layoutParams2.getSpanIndex())) == null) {
                    numValueOf = num;
                }
                c1002890c60.a = numValueOf.intValue();
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (!(layoutParams3 instanceof GridLayoutManager.LayoutParams)) {
                    layoutParams3 = null;
                }
                GridLayoutManager.LayoutParams layoutParams4 = (GridLayoutManager.LayoutParams) layoutParams3;
                if (layoutParams4 != null && (numValueOf2 = Integer.valueOf(layoutParams4.getSpanSize())) != null) {
                    num = numValueOf2;
                }
                c1002890c60.b = num.intValue();
                marginLayoutParamsLJJIFFI = c1002890c60;
            }
        } else if (view instanceof ViewGroup) {
            ?? __generateDefaultLayoutParams = EasyReflectKt.__generateDefaultLayoutParams(view);
            ((ViewGroup.LayoutParams) __generateDefaultLayoutParams).width = LJIILJJIL();
            ((ViewGroup.LayoutParams) __generateDefaultLayoutParams).height = LJIIJ();
            boolean z = __generateDefaultLayoutParams instanceof ViewGroup.MarginLayoutParams;
            marginLayoutParamsLJJIFFI = __generateDefaultLayoutParams;
            if (z) {
                ((ViewGroup.MarginLayoutParams) __generateDefaultLayoutParams).setMargins(C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().left)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().top)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().right)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().bottom)));
                marginLayoutParamsLJJIFFI = __generateDefaultLayoutParams;
            }
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(LJIILJJIL(), LJIIJ());
            marginLayoutParams.setMargins(C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().left)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().top)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().right)), C983060ba1.LIZIZ(Integer.valueOf(LJIIJJI().bottom)));
            marginLayoutParamsLJJIFFI = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParamsLJJIFFI);
        view.setPadding(C983060ba1.LIZIZ(Integer.valueOf(LJIIL().left)), C983060ba1.LIZIZ(Integer.valueOf(LJIIL().top)), C983060ba1.LIZIZ(Integer.valueOf(LJIIL().right)), C983060ba1.LIZIZ(Integer.valueOf(LJIIL().bottom)));
        if (LJ("background_url") != null) {
            final String str2 = (String) LJ("background_url");
            final ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23((View) view, (View) this, (AbstractC1002860c5x<View>) 28);
            final ALambdaS496S0200000_23 aLambdaS496S0200000_232 = new ALambdaS496S0200000_23((View) view, (View) this, (AbstractC1002860c5x<View>) 29);
            SharkMobHelper.LJ("element_image_load", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sdk_version", "0.0.3")));
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[background] loadImage: start load ");
                sb.append(str2);
                StringBuilderCache.release(sb);
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
                final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), view.getContext());
                try {
                    dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0c6t
                        @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                        public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            super.onCancellation(dataSource);
                            if (dataSource != null) {
                                dataSource.close();
                            }
                        }

                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                            RuntimeException runtimeException = new RuntimeException("fetch image failed!");
                            Function1<Throwable, Unit> function1 = aLambdaS496S0200000_232;
                            if (function1 != null) {
                                function1.invoke(runtimeException);
                            }
                            AbstractC1002860c5x<View> abstractC1002860c5x = this;
                            String str3 = str2;
                            abstractC1002860c5x.getClass();
                            AbstractC1002860c5x.LJJIIJZLJL(runtimeException, str3);
                            if (dataSource != null) {
                                dataSource.close();
                            }
                        }

                        @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                        public final void onNewResultImpl(Bitmap bitmap) {
                            Bitmap bitmapCopy;
                            if (bitmap != null) {
                                bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
                            } else {
                                bitmapCopy = null;
                            }
                            aLambdaS496S0200000_23.invoke(bitmapCopy);
                            dataSourceFetchDecodedImage.close();
                        }
                    }, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.api.mo.ViewElement", "loim", "java/lang/Exception", ProfileManager.VERSION);
                    aLambdaS496S0200000_232.invoke(e);
                    LJJIIJZLJL(e, str2);
                }
            } else {
                RuntimeException runtimeException = new RuntimeException("image src is null");
                aLambdaS496S0200000_232.invoke(runtimeException);
                LJJIIJZLJL(runtimeException, str2);
            }
        } else if (LJ("background-color") != null) {
            C1002910c62 c1002910c62 = (C1002910c62) LJ("background-color");
            Intrinsics.checkNotNull(c1002910c62);
            if (c1002910c62.LIZIZ) {
                view.setBackground(c1002910c62.LIZ());
            } else {
                view.setBackgroundColor(c1002910c62.LIZJ);
            }
        }
        Float fLJJII = LJJII();
        if (fLJJII != null) {
            final float fFloatValue = fLJJII.floatValue();
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JJ
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View v, Outline outline) {
                    Drawable background;
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (v.getMeasuredWidth() > 0 && (background = v.getBackground()) != null && background.isVisible()) {
                        if (outline != null) {
                            outline.setRoundRect(0, 0, v.getMeasuredWidth(), v.getMeasuredHeight(), fFloatValue);
                        }
                        v.setClipToOutline(true);
                    }
                }
            });
        }
    }

    public static void LJJIIJZLJL(Exception exc, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url: {");
        sb.append(str);
        sb.append("}, message: {");
        sb.append(exc.getMessage());
        sb.append('}');
        SharkMobHelper.LIZJ("load_image_failed", "", StringBuilderCache.release(sb), null);
    }
}
