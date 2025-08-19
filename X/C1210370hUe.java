package X;

import Y.AObjectS82S0200000_26;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneTipsPrefixDivider;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.TopOneTipsPrefixText;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.loading.GeneralStatus;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.SearchServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.EnableSearchAiLeftTab;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import com.ss.android.ugc.aweme.search.module.stream.AiStreamExternalState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210370hUe extends BaseModule implements InterfaceC1215000hc7 {
    public AiStreamExternalState d;
    public InterfaceC1191300gzt e;
    public LottieDrawable f;
    public boolean g;
    public final TransmitHandler h;
    public boolean i;
    public int j;
    public C1210410hUi k;
    public final RunnableC1210400hUh l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f3076m;
    public final C1210380hUf n;

    @Override // X.InterfaceC1215000hc7
    public final InterfaceC1191300gzt LLLLLJLJLL() {
        return this.e;
    }

    public final void I0() {
        if (this.i) {
            this.i = false;
            QmiHandler.removeCallbacks2(this.h, this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        I0();
        AnimatorSet animatorSet = this.f3076m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // X.InterfaceC1215000hc7
    public final void LJJIZ() {
        this.g = false;
        InterfaceC1191300gzt interfaceC1191300gzt = this.e;
        if (interfaceC1191300gzt != null) {
            C1191010gzQ c1191010gzQ = (C1191010gzQ) interfaceC1191300gzt;
            c1191010gzQ.getView();
            c1191010gzQ.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0hUh] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0hUf] */
    public C1210370hUe() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TopOneLoadingTipsModule_<init>_handler");
        this.h = transmitHandler;
        this.j = 1;
        this.k = new C1210410hUi(0);
        this.l = new Runnable() { // from class: X.0hUh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = new StringBuilder(this.a.k.LIZ);
                int i = this.a.j;
                for (int i2 = 0; i2 < i; i2++) {
                    sb.append(".");
                }
                InterfaceC1191300gzt interfaceC1191300gzt = this.a.e;
                if (interfaceC1191300gzt != null) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ((C1191010gzQ) interfaceC1191300gzt).LIZ(string);
                }
                C1210370hUe c1210370hUe = this.a;
                int i3 = c1210370hUe.j;
                if (i3 < 3) {
                    c1210370hUe.j = i3 + 1;
                } else {
                    c1210370hUe.j = 1;
                }
                c1210370hUe.h.postDelayed(this, 500L);
            }
        };
        this.n = new InterfaceC1205250hMO() { // from class: X.0hUf
            @Override // X.InterfaceC1205250hMO
            public final void LIZ(AiStreamExternalState aiStreamExternalState) {
                ImageView imageView;
                ViewGroup finishRootView;
                View loadingImageView;
                String strRelease;
                InterfaceC1191300gzt interfaceC1191300gzt;
                View loadingImageView2;
                final C1210370hUe c1210370hUe = this.LIZ;
                c1210370hUe.d = aiStreamExternalState;
                if (aiStreamExternalState != null) {
                    final View loadingImageView3 = null;
                    switch (C1205230hMM.LIZ[aiStreamExternalState.ordinal()]) {
                        case 1:
                        case 2:
                            if (!c1210370hUe.i) {
                                c1210370hUe.i = true;
                                c1210370hUe.h.post(c1210370hUe.l);
                            }
                            InterfaceC1191300gzt interfaceC1191300gzt2 = c1210370hUe.e;
                            if (interfaceC1191300gzt2 != null) {
                                loadingImageView3 = ((C1191010gzQ) interfaceC1191300gzt2).getLoadingImageView();
                            }
                            if ((loadingImageView3 instanceof ImageView) && (imageView = (ImageView) loadingImageView3) != null) {
                                imageView.setImageDrawable(c1210370hUe.f);
                                if (EnableSearchAiLeftTab.LIZ()) {
                                    imageView.setVisibility(0);
                                    InterfaceC1191300gzt interfaceC1191300gzt3 = c1210370hUe.e;
                                    if (interfaceC1191300gzt3 != null && (finishRootView = ((C1191010gzQ) interfaceC1191300gzt3).getFinishRootView()) != null) {
                                        LayoutParamsExtKt.LIZJ(finishRootView, (int) DuxUnitExtensionKt.LJ(4));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        case 3:
                        case 4:
                        case 5:
                            if (EnableSearchAiLeftTab.LIZ() && (interfaceC1191300gzt = c1210370hUe.e) != null && (loadingImageView2 = ((C1191010gzQ) interfaceC1191300gzt).getLoadingImageView()) != null) {
                                loadingImageView2.setVisibility(8);
                            }
                            c1210370hUe.I0();
                            if (EnableSearchAiLeftTab.LIZ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append((String) TopOneTipsPrefixText.LIZ.getValue());
                                sb.append((String) TopOneTipsPrefixDivider.LIZ.getValue());
                                sb.append(c1210370hUe.k.LIZIZ);
                                strRelease = StringBuilderCache.release(sb);
                            } else {
                                strRelease = c1210370hUe.k.LIZIZ;
                            }
                            InterfaceC1191300gzt interfaceC1191300gzt4 = c1210370hUe.e;
                            if (interfaceC1191300gzt4 != null) {
                                ((C1191010gzQ) interfaceC1191300gzt4).LIZ(strRelease);
                            }
                            c1210370hUe.K0();
                            c1210370hUe.J0(GeneralStatus.GENERATE_FAIL.getValue());
                            return;
                        case 6:
                            c1210370hUe.I0();
                            InterfaceC1191300gzt interfaceC1191300gzt5 = c1210370hUe.e;
                            if (interfaceC1191300gzt5 != null) {
                                loadingImageView = ((C1191010gzQ) interfaceC1191300gzt5).getLoadingImageView();
                            } else {
                                loadingImageView = null;
                            }
                            Intrinsics.checkNotNull(loadingImageView, "null cannot be cast to non-null type android.widget.ImageView");
                            final ImageView imageView2 = (ImageView) loadingImageView;
                            Intrinsics.checkNotNullParameter(imageView2, "imageView");
                            InterfaceC1191300gzt interfaceC1191300gzt6 = c1210370hUe.e;
                            if (interfaceC1191300gzt6 != null) {
                                loadingImageView3 = ((C1191010gzQ) interfaceC1191300gzt6).getFinishTextView();
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(loadingImageView3, "alpha", 1.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(150L);
                            objectAnimatorOfFloat.start();
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "scaleX", 1.0f, 0.0f);
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, "scaleY", 1.0f, 0.0f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                            animatorSet.setDuration(250L);
                            c1210370hUe.f3076m = animatorSet;
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0hUg
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                /* JADX WARN: Removed duplicated region for block: B:62:0x0192  */
                                @Override // android.animation.Animator.AnimatorListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onAnimationEnd(android.animation.Animator r11) {
                                    /*
                                        Method dump skipped, instructions count: 428
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1210390hUg.onAnimationEnd(android.animation.Animator):void");
                                }
                            });
                            animatorSet.start();
                            c1210370hUe.J0(GeneralStatus.GENERATE_SUCCEED.getValue());
                            return;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1215000hc7
    public final String LJJZ() {
        AiStreamExternalState aiStreamExternalState = this.d;
        if (aiStreamExternalState != null) {
            int i = C1205240hMN.LIZ[aiStreamExternalState.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return "";
                    }
                    return GeneralStatus.GENERATE_FAIL.getValue();
                }
                return GeneralStatus.GENERATE_SUCCEED.getValue();
            }
            return GeneralStatus.GENERATING.getValue();
        }
        return "";
    }

    public final void K0() {
        ImageView imageView;
        ImageView imageView2;
        Context context;
        ISearchAiUiService iSearchAiUiServiceLIZIZ;
        Drawable drawableLIZIZ;
        View loadingImageView;
        ImageView imageView3;
        C0ZHL c0zhlB0 = B0();
        View loadingImageView2 = null;
        if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null && (iSearchAiUiServiceLIZIZ = C1191840h0l.LIZIZ()) != null && (drawableLIZIZ = iSearchAiUiServiceLIZIZ.LIZIZ(context)) != null) {
            InterfaceC1191300gzt interfaceC1191300gzt = this.e;
            if (interfaceC1191300gzt != null) {
                loadingImageView = ((C1191010gzQ) interfaceC1191300gzt).getLoadingImageView();
            } else {
                loadingImageView = null;
            }
            if ((loadingImageView instanceof ImageView) && (imageView3 = (ImageView) loadingImageView) != null) {
                imageView3.setImageDrawable(drawableLIZIZ);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        if (Build.VERSION.SDK_INT > 23) {
            InterfaceC1191300gzt interfaceC1191300gzt2 = this.e;
            if (interfaceC1191300gzt2 != null) {
                loadingImageView2 = ((C1191010gzQ) interfaceC1191300gzt2).getLoadingImageView();
            }
            if ((loadingImageView2 instanceof ImageView) && (imageView2 = (ImageView) loadingImageView2) != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f083075);
                return;
            }
            return;
        }
        InterfaceC1191300gzt interfaceC1191300gzt3 = this.e;
        if (interfaceC1191300gzt3 != null) {
            loadingImageView2 = ((C1191010gzQ) interfaceC1191300gzt3).getLoadingImageView();
        }
        if (!(loadingImageView2 instanceof ImageView) || (imageView = (ImageView) loadingImageView2) == null) {
            return;
        }
        imageView.setImageResource(R.drawable.__res_0x7f083074);
    }

    @Override // X.InterfaceC1215000hc7
    public final void LLLLL() {
        C1191010gzQ c1191010gzQ;
        Integer numValueOf;
        AiStreamExternalState aiStreamExternalState = this.d;
        if (aiStreamExternalState != null) {
            int i = C1205240hMN.LIZ[aiStreamExternalState.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            this.g = true;
            InterfaceC1191300gzt interfaceC1191300gzt = this.e;
            if (interfaceC1191300gzt != null) {
                c1191010gzQ = (C1191010gzQ) interfaceC1191300gzt;
                c1191010gzQ.getView();
            } else {
                c1191010gzQ = null;
            }
            InterfaceC1191300gzt interfaceC1191300gzt2 = this.e;
            if (interfaceC1191300gzt2 != null) {
                ((C1191010gzQ) interfaceC1191300gzt2).LIZIZ(8);
            }
            if (c1191010gzQ == null || (numValueOf = Integer.valueOf(c1191010gzQ.getVisibility())) == null || numValueOf.intValue() != 8) {
                return;
            }
            InterfaceC1191300gzt interfaceC1191300gzt3 = this.e;
            if (interfaceC1191300gzt3 != null) {
                C1191010gzQ c1191010gzQ2 = (C1191010gzQ) interfaceC1191300gzt3;
                c1191010gzQ2.getView();
                c1191010gzQ2.setVisibility(0);
            }
            float height = c1191010gzQ.getHeight();
            if (height == 0.0f) {
                c1191010gzQ.measure(0, 0);
                height = c1191010gzQ.getMeasuredHeight();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1191010gzQ, "translationY", -height, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1191010gzQ, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(800L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.start();
            J0(GeneralStatus.GENERATING.getValue());
        }
    }

    @Override // X.InterfaceC1215000hc7
    public final void LJJJJZ(C1210410hUi config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.k = config;
        String str = config.LIZLLL;
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
            lightenImageRequestBuilderLoad.LIZIZ();
        }
        String str2 = config.LJ;
        if (str2 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str2);
            lightenImageRequestBuilderLoad2.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
            lightenImageRequestBuilderLoad2.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059 A[PHI: r7
      0x0059: PHI (r7v4 java.lang.Object) = (r7v0 java.lang.Object), (r7v5 java.lang.Object) binds: [B:29:0x0057, B:27:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061 A[PHI: r7
      0x0061: PHI (r7v3 java.lang.Object) = (r7v0 java.lang.Object), (r7v4 java.lang.Object) binds: [B:29:0x0057, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064 A[PHI: r7 r9
      0x0064: PHI (r7v1 java.lang.Object) = (r7v3 java.lang.Object), (r7v4 java.lang.Object) binds: [B:33:0x0062, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r9v0 java.lang.Object) = (r9v2 java.lang.Object), (r9v3 java.lang.Object) binds: [B:33:0x0062, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J0(final java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "status"
            r8 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6 = r11
            boolean r0 = r6.g
            if (r0 != 0) goto Lc
            return
        Lc:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            X.0ZHL r0 = r6.B0()
            r1 = 0
            if (r0 == 0) goto L4a
            java.lang.String r4 = X.C897930Z4i.LJIIIIZZ(r0)
            if (r4 == 0) goto L4a
            X.0ZHL r0 = r6.B0()
            if (r0 == 0) goto L4a
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L4a
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r3 = r0.iterator()
        L2f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r3.next()
            boolean r0 = r2 instanceof X.InterfaceC1208950hSM
            if (r0 == 0) goto L2f
        L3d:
            boolean r0 = r2 instanceof X.InterfaceC1208950hSM
            if (r0 != 0) goto L42
            r2 = r1
        L42:
            X.0hSM r2 = (X.InterfaceC1208950hSM) r2
            if (r2 == 0) goto L4a
            com.google.gson.JsonObject r1 = r2.LLJJI(r4)
        L4a:
            java.lang.String r10 = ""
            if (r1 == 0) goto L56
            java.lang.String r0 = "impr_id"
            com.google.gson.JsonElement r7 = r1.get(r0)
            if (r7 != 0) goto L59
        L56:
            r7 = r10
            if (r1 == 0) goto L61
        L59:
            java.lang.String r0 = "search_result_id"
            com.google.gson.JsonElement r9 = r1.get(r0)
            if (r9 != 0) goto L64
        L61:
            r9 = r10
            if (r1 == 0) goto L6d
        L64:
            java.lang.String r0 = "token_type"
            com.google.gson.JsonElement r0 = r1.get(r0)
            if (r0 == 0) goto L6d
            r10 = r0
        L6d:
            X.0YP4 r4 = new X.0YP4
            r4.<init>()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getBackgroundExecutor()
            bolts.Task.call(r4, r0)
            return
        L7a:
            r2 = r1
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1210370hUe.J0(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object next;
        InterfaceC1191300gzt interfaceC1191300gztLLLJIL;
        View arrowView;
        ImageView imageView;
        TextView textView;
        View finishTextView;
        TextView textView2;
        ViewGroup viewGroup;
        View loadingImageView;
        String str;
        final ImageView imageView2;
        LinearLayout.LayoutParams layoutParams;
        View loadingView;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View rootView;
        View queryTextView;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            marginLayoutParams = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS82S0200000_26(moduleContext, this, 24));
        }
        ISearchService iSearchServiceLJII = SearchServiceImpl.LJII();
        if (iSearchServiceLJII != null) {
            interfaceC1191300gztLLLJIL = iSearchServiceLJII.LLLJIL(moduleContext.LIZ);
        } else {
            interfaceC1191300gztLLLJIL = null;
        }
        this.e = interfaceC1191300gztLLLJIL;
        if (interfaceC1191300gztLLLJIL != null && (queryTextView = ((C1191010gzQ) interfaceC1191300gztLLLJIL).getQueryTextView()) != null) {
            queryTextView.setVisibility(8);
        }
        LJJIZ();
        InterfaceC1191300gzt interfaceC1191300gzt = this.e;
        if (interfaceC1191300gzt != null && (rootView = ((C1191010gzQ) interfaceC1191300gzt).getRootView()) != null) {
            int iDip2Px = (int) UIUtils.dip2Px(moduleContext.LIZ, 20.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(moduleContext.LIZ, 12.0f);
            rootView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
            rootView.setBackgroundResource(R.color.BGPrimary);
        }
        InterfaceC1191300gzt interfaceC1191300gzt2 = this.e;
        if (interfaceC1191300gzt2 != null && (loadingView = ((C1191010gzQ) interfaceC1191300gzt2).getLoadingView()) != null) {
            ViewGroup.LayoutParams layoutParams2 = loadingView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.topMargin = 0;
            }
        }
        InterfaceC1191300gzt interfaceC1191300gzt3 = this.e;
        if (interfaceC1191300gzt3 != null && (loadingImageView = ((C1191010gzQ) interfaceC1191300gzt3).getLoadingImageView()) != null) {
            if (C0Z8X.LIZ(moduleContext.LIZ)) {
                str = "search_ai_top_one_loading_dark.json";
            } else {
                str = "search_ai_top_one_loading_light.json";
            }
            if (EnableSearchAiLeftTab.LIZ()) {
                str = "search_ai_top_one_loading_v2.json";
            }
            if ((loadingImageView instanceof ImageView) && (imageView2 = (ImageView) loadingImageView) != null) {
                ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
                }
                LottieTask<LottieComposition> lottieTaskFromAsset = LottieCompositionFactory.fromAsset(moduleContext.LIZ, str);
                lottieTaskFromAsset.addListener(new LottieListener() { // from class: X.0hUl
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        LottieDrawable lottieDrawable = new LottieDrawable();
                        lottieDrawable.setComposition((LottieComposition) obj);
                        lottieDrawable.setRepeatCount(-1);
                        this.LIZ.f = lottieDrawable;
                        lottieDrawable.playAnimation();
                        imageView2.setImageDrawable(lottieDrawable);
                    }
                });
                lottieTaskFromAsset.addFailureListener(new LottieListener() { // from class: X.03uc
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
                    }
                });
            }
        }
        InterfaceC1191300gzt interfaceC1191300gzt4 = this.e;
        if (interfaceC1191300gzt4 != null) {
            String str2 = this.k.LIZ;
            C1191010gzQ c1191010gzQ = (C1191010gzQ) interfaceC1191300gzt4;
            TextView textView3 = c1191010gzQ.d;
            if (textView3 != null) {
                if (str2 == null) {
                    str2 = "";
                }
                textView3.setText(str2);
            }
            ThreadUtils.LIZ(null);
            View view = c1191010gzQ.g;
            if (view != null && (viewGroup = c1191010gzQ.h) != null) {
                int left = view.getLeft();
                viewGroup.measure(0, 0);
                view.setRight(left + viewGroup.getMeasuredWidth());
            }
        }
        InterfaceC1191300gzt interfaceC1191300gzt5 = this.e;
        if (interfaceC1191300gzt5 != null && (finishTextView = ((C1191010gzQ) interfaceC1191300gzt5).getFinishTextView()) != null && (finishTextView instanceof TextView) && (textView2 = (TextView) finishTextView) != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(moduleContext.LIZ, R.color.TextPrimary));
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        InterfaceC1191300gzt interfaceC1191300gzt6 = this.e;
        if (interfaceC1191300gzt6 != null && (textView = ((C1191010gzQ) interfaceC1191300gzt6).d) != null) {
            textView.setTextSize(2, 13.0f);
        }
        InterfaceC1191300gzt interfaceC1191300gzt7 = this.e;
        if (interfaceC1191300gzt7 != null) {
            arrowView = ((C1191010gzQ) interfaceC1191300gzt7).getArrowView();
        } else {
            arrowView = null;
        }
        if ((arrowView instanceof ImageView) && (imageView = (ImageView) arrowView) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f082a55);
            ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams.width = (int) UIUtils.dip2Px(moduleContext.LIZ, 12.0f);
                marginLayoutParams.height = (int) UIUtils.dip2Px(moduleContext.LIZ, 12.0f);
                marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(moduleContext.LIZ, 5.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
            imageView.setVisibility(8);
        }
    }
}
