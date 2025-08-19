package com.bytedance.android.ecom.arch.slice.render.util;

import X.C0DZ4;
import X.C0DZ5;
import X.C1870860yfx;
import X.C1870910yg2;
import X.C1884750z2M;
import X.C1895560zJn;
import X.C1895570zJo;
import X.C1895590zJq;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcViewExtensionsKt {
    public static final HashMap<String, WeakReference<Bitmap>> LIZ = new HashMap<>();

    public static final boolean LIZ(View view) {
        if (view.getVisibility() != 0 && view.getAnimation() == null) {
            return false;
        }
        return true;
    }

    public static final void LJII(ISlcViewManager iSlcViewManager) {
        if (!iSlcViewManager.getView().isLayoutRequested()) {
            iSlcViewManager.getView().requestLayout();
        }
    }

    public static final ISlcViewManager LIZJ(View view) {
        ISlcViewManager iSlcViewManagerLIZJ;
        Object tag = view.getTag(R.id.t1y);
        if (!(tag instanceof ISlcViewManager)) {
            tag = null;
        }
        ISlcViewManager iSlcViewManager = (ISlcViewManager) tag;
        if (iSlcViewManager != null) {
            return iSlcViewManager;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null && (iSlcViewManagerLIZJ = LIZJ(childAt)) != null) {
                    return iSlcViewManagerLIZJ;
                }
            }
        }
        return null;
    }

    public static final ISlcViewManager getSlcViewManager(View view) {
        Object tag = view.getTag(R.id.t1y);
        if (!(tag instanceof ISlcViewManager)) {
            tag = null;
        }
        ISlcViewManager iSlcViewManager = (ISlcViewManager) tag;
        if (iSlcViewManager != null) {
            return iSlcViewManager;
        }
        Object parent = view.getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        View view2 = (View) parent;
        if (view2 == null) {
            return null;
        }
        return getSlcViewManager(view2);
    }

    public static final void LJIIJ(BaseSlcViewManager<?> baseSlcViewManager, IAction iAction) {
        if (iAction != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(baseSlcViewManager.getView(), new SlcViewExtensionsKt$setSlcClickAction$1(baseSlcViewManager, iAction));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(baseSlcViewManager.getView(), null);
            baseSlcViewManager.getView().setClickable(false);
        }
    }

    public static final View LIZLLL(View view, String str) {
        View viewLIZLLL;
        Object tag = view.getTag(R.id.t1y);
        if (!(tag instanceof ISlcViewManager)) {
            tag = null;
        }
        ISlcViewManager iSlcViewManager = (ISlcViewManager) tag;
        if (iSlcViewManager != null && Intrinsics.areEqual(iSlcViewManager.getKey(), str)) {
            return iSlcViewManager.getView();
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null && (viewLIZLLL = LIZLLL(childAt, str)) != null) {
                    return viewLIZLLL;
                }
            }
        }
        return null;
    }

    public static final boolean LJI(View view, MotionEvent motionEvent) {
        float rawX;
        float rawY;
        int actionIndex = motionEvent.getActionIndex();
        if (Build.VERSION.SDK_INT >= 29) {
            rawX = motionEvent.getRawX(actionIndex);
            rawY = motionEvent.getRawY(actionIndex);
        } else {
            rawX = motionEvent.getRawX();
            rawY = motionEvent.getRawY();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        return LJFF(rawX, rawY, view);
    }

    public static final void LJIIL(final BaseSlcViewManager<?> baseSlcViewManager, final IAction iAction) {
        if (baseSlcViewManager.getView() instanceof EditText) {
            return;
        }
        if (iAction != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(baseSlcViewManager.getView(), new View.OnLongClickListener() { // from class: X.0CfP
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC323480CfP.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC323480CfP viewOnLongClickListenerC323480CfP, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC323480CfP.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.uti.SlcViewExtensionsKt$setSlcLongClickAction$1", "com_bytedance_android_ecom_arch_slice_render_util_SlcViewExtensionsKt$setSlcLongClickAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    baseSlcViewManager.getTemplateContext().dispatchAction(iAction, view, baseSlcViewManager.getDataCtx(), null);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(baseSlcViewManager.getView(), null);
            baseSlcViewManager.getView().setLongClickable(false);
        }
    }

    public static final void LJIIIIZZ(BaseSlcViewManager<?> baseSlcViewManager, List<Float> list) {
        float fSlcDp;
        float fSlcDp2;
        float fSlcDp3;
        float fSlcDp4;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        fSlcDp = SlcDimensExtensionsKt.slcDp(list.get(0), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp3 = SlcDimensExtensionsKt.slcDp(list.get(1), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp2 = SlcDimensExtensionsKt.slcDp(list.get(2), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp4 = SlcDimensExtensionsKt.slcDp(list.get(3), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                    } else {
                        fSlcDp = SlcDimensExtensionsKt.slcDp(list.get(0), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp3 = SlcDimensExtensionsKt.slcDp(list.get(1), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp2 = SlcDimensExtensionsKt.slcDp(list.get(2), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                        fSlcDp4 = fSlcDp3;
                    }
                } else {
                    fSlcDp2 = SlcDimensExtensionsKt.slcDp(list.get(0), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                    fSlcDp3 = SlcDimensExtensionsKt.slcDp(list.get(1), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
                    fSlcDp4 = fSlcDp3;
                    fSlcDp = fSlcDp2;
                }
                YogaNode yogaNode = baseSlcViewManager.f;
                yogaNode.setPadding(YogaEdge.TOP, fSlcDp);
                yogaNode.setPadding(YogaEdge.RIGHT, fSlcDp3);
                yogaNode.setPadding(YogaEdge.BOTTOM, fSlcDp2);
                yogaNode.setPadding(YogaEdge.LEFT, fSlcDp4);
                LJII(baseSlcViewManager);
            }
            fSlcDp = SlcDimensExtensionsKt.slcDp(list.get(0), baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
        } else {
            fSlcDp = 0.0f;
        }
        fSlcDp2 = fSlcDp;
        fSlcDp3 = fSlcDp;
        fSlcDp4 = fSlcDp;
        YogaNode yogaNode2 = baseSlcViewManager.f;
        yogaNode2.setPadding(YogaEdge.TOP, fSlcDp);
        yogaNode2.setPadding(YogaEdge.RIGHT, fSlcDp3);
        yogaNode2.setPadding(YogaEdge.BOTTOM, fSlcDp2);
        yogaNode2.setPadding(YogaEdge.LEFT, fSlcDp4);
        LJII(baseSlcViewManager);
    }

    public static final void LJIILIIL(BaseSlcViewManager<?> baseSlcViewManager, List<?> list) {
        C1870910yg2 c1870910yg2LJI;
        C1870910yg2 c1870910yg2LJI2;
        C1870910yg2 c1870910yg2LJI3;
        C1870910yg2 c1870910yg2LJI4;
        ViewGroup.LayoutParams layoutParams = baseSlcViewManager.getView().getLayoutParams();
        if ((baseSlcViewManager.f.getOwner() == null || SlcDebug.isDebug()) && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            setSlcMargin((ViewGroup.MarginLayoutParams) layoutParams, baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics(), list);
        }
        YogaNode yogaNode = baseSlcViewManager.f;
        SlcDisplayMetrics templateDisplayMetrics = baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        c1870910yg2LJI = C1870860yfx.LJI(templateDisplayMetrics, list.get(0));
                        c1870910yg2LJI3 = C1870860yfx.LJI(templateDisplayMetrics, list.get(1));
                        c1870910yg2LJI4 = C1870860yfx.LJI(templateDisplayMetrics, list.get(2));
                        c1870910yg2LJI2 = C1870860yfx.LJI(templateDisplayMetrics, list.get(3));
                    } else {
                        c1870910yg2LJI = C1870860yfx.LJI(templateDisplayMetrics, list.get(0));
                        c1870910yg2LJI3 = C1870860yfx.LJI(templateDisplayMetrics, list.get(1));
                        c1870910yg2LJI4 = C1870860yfx.LJI(templateDisplayMetrics, list.get(2));
                    }
                } else {
                    c1870910yg2LJI = C1870860yfx.LJI(templateDisplayMetrics, list.get(0));
                    c1870910yg2LJI3 = C1870860yfx.LJI(templateDisplayMetrics, list.get(1));
                    c1870910yg2LJI4 = c1870910yg2LJI;
                }
                c1870910yg2LJI2 = c1870910yg2LJI3;
            } else {
                c1870910yg2LJI = C1870860yfx.LJI(templateDisplayMetrics, list.get(0));
                c1870910yg2LJI2 = c1870910yg2LJI;
                c1870910yg2LJI3 = c1870910yg2LJI;
                c1870910yg2LJI4 = c1870910yg2LJI;
            }
            C1870860yfx.LJIIZILJ(yogaNode, YogaEdge.TOP, c1870910yg2LJI);
            C1870860yfx.LJIIZILJ(yogaNode, YogaEdge.RIGHT, c1870910yg2LJI3);
            C1870860yfx.LJIIZILJ(yogaNode, YogaEdge.BOTTOM, c1870910yg2LJI4);
            C1870860yfx.LJIIZILJ(yogaNode, YogaEdge.LEFT, c1870910yg2LJI2);
        } else {
            yogaNode.setMargin(YogaEdge.TOP, 0.0f);
            yogaNode.setMargin(YogaEdge.RIGHT, 0.0f);
            yogaNode.setMargin(YogaEdge.BOTTOM, 0.0f);
            yogaNode.setMargin(YogaEdge.LEFT, 0.0f);
        }
        LJII(baseSlcViewManager);
    }

    public static final void LJIILL(C1895570zJo c1895570zJo, String str) {
        boolean z;
        final List listEmptyList;
        Bitmap bitmap;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            c1895570zJo.LJIIJJI(null);
            return;
        }
        WeakReference<Bitmap> weakReference = LIZ.get(str);
        if (weakReference != null && (bitmap = weakReference.get()) != null) {
            c1895570zJo.LJIIJJI(bitmap);
            return;
        }
        C1884750z2M c1884750z2M = C1884750z2M.LIZ;
        final ALambdaS162S1100000_37 aLambdaS162S1100000_37 = new ALambdaS162S1100000_37(c1895570zJo, str, 7);
        c1884750z2M.getClass();
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        if (listListOf != null) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : listListOf) {
                if (str2.length() != 0) {
                    arrayList.add(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2)).build());
                }
            }
            int size = arrayList.size();
            listEmptyList = arrayList;
            if (size == 0) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        BaseBitmapDataSubscriber baseBitmapDataSubscriber = new BaseBitmapDataSubscriber() { // from class: X.0adO
            public int LIZ = 1;

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap2) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                Function1 function1 = aLambdaS162S1100000_37;
                if (bitmap2 != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                function1.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                C1884750z2M c1884750z2M2 = C1884750z2M.LIZ;
                ImagePipeline imagePipeline2 = imagePipeline;
                List list = listEmptyList;
                int i = this.LIZ;
                this.LIZ = i + 1;
                c1884750z2M2.getClass();
                if (i >= list.size()) {
                    aLambdaS162S1100000_37.invoke(null);
                } else {
                    imagePipeline2.fetchDecodedImage((ImageRequest) list.get(i), null).subscribe(this, UiThreadImmediateExecutorService.getInstance());
                }
            }
        };
        if (listEmptyList.size() > 0) {
            imagePipeline.fetchDecodedImage((ImageRequest) listEmptyList.get(0), null).subscribe(baseBitmapDataSubscriber, UiThreadImmediateExecutorService.getInstance());
        }
    }

    public static final void LJIIJJI(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        int i;
        YogaNode yogaNode = baseSlcViewManager.f;
        SlcDisplayMetrics templateDisplayMetrics = baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics();
        try {
            if (obj == null) {
                yogaNode.setHeightAuto();
            } else if (obj instanceof Number) {
                yogaNode.setHeight(SlcDimensExtensionsKt.slcDp((Number) obj, templateDisplayMetrics));
            } else if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setHeightPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                } else if ("auto".equals(obj)) {
                    yogaNode.setHeightAuto();
                } else if ("stretch".equals(obj)) {
                    yogaNode.setHeightPercent(100.0f);
                } else {
                    yogaNode.setHeight(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), templateDisplayMetrics));
                }
            } else if ((obj instanceof C0DZ5) && (i = ((C0DZ5) obj).LIZIZ) != 0) {
                if (i != 1) {
                    if (i != 2) {
                        yogaNode.setHeightAuto();
                    } else {
                        yogaNode.setHeightPercent(((C0DZ5) obj).LIZ);
                    }
                } else {
                    yogaNode.setHeight(((C0DZ5) obj).LIZ);
                }
            } else {
                yogaNode.setHeightAuto();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcHeight$slice_render_release", "java/lang/Exception", ProfileManager.VERSION);
            yogaNode.setHeightAuto();
        }
        LJII(baseSlcViewManager);
        if (baseSlcViewManager.f.getOwner() != null && !SlcDebug.isDebug()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = baseSlcViewManager.getView().getLayoutParams();
        if (layoutParams == null) {
            SlcDebug.assertNotPossible(null, (SlcViewExtensionsKt$setSlcHeight$1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt$setSlcHeight$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return "setSlcHeight: layoutParam is null";
                }
            });
            layoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(baseSlcViewManager.getView(), layoutParams);
        }
        layoutParams.height = C0DZ4.LJIIIIZZ(obj, baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
    }

    public static final void LJIILJJIL(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        int i;
        YogaNode yogaNode = baseSlcViewManager.f;
        SlcDisplayMetrics templateDisplayMetrics = baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics();
        try {
            if (obj == null) {
                yogaNode.setWidthAuto();
            } else if (obj instanceof Number) {
                yogaNode.setWidth(SlcDimensExtensionsKt.slcDp((Number) obj, templateDisplayMetrics));
            } else if (obj instanceof String) {
                int length = ((String) obj).length();
                if (length > 0 && ((String) obj).charAt(length - 1) == '%') {
                    yogaNode.setWidthPercent(Float.parseFloat(((String) obj).substring(0, ((String) obj).length() - 1)));
                } else if ("auto".equals(obj)) {
                    yogaNode.setWidthAuto();
                } else if ("stretch".equals(obj)) {
                    yogaNode.setWidthPercent(100.0f);
                } else {
                    yogaNode.setWidth(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) obj)), templateDisplayMetrics));
                }
            } else if ((obj instanceof C0DZ5) && (i = ((C0DZ5) obj).LIZIZ) != 0) {
                if (i != 1) {
                    if (i != 2) {
                        yogaNode.setWidthAuto();
                    } else {
                        yogaNode.setWidthPercent(((C0DZ5) obj).LIZ);
                    }
                } else {
                    yogaNode.setWidth(((C0DZ5) obj).LIZ);
                }
            } else {
                yogaNode.setWidthAuto();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcWidth$slice_render_release", "java/lang/Exception", ProfileManager.VERSION);
            yogaNode.setWidthAuto();
        }
        LJII(baseSlcViewManager);
        if (baseSlcViewManager.f.getOwner() != null && !SlcDebug.isDebug()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = baseSlcViewManager.getView().getLayoutParams();
        if (layoutParams == null) {
            SlcDebug.assertNotPossible(null, (SlcViewExtensionsKt$setSlcWidth$1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt$setSlcWidth$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return "setSlcWidth: layoutParam is null";
                }
            });
            layoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(baseSlcViewManager.getView(), layoutParams);
        }
        layoutParams.width = C0DZ4.LJIIIIZZ(obj, baseSlcViewManager.getTemplateContext().getTemplateDisplayMetrics());
    }

    public static final boolean LJFF(float f, float f2, View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (f < iArr[0] || f2 <= iArr[1] || f > r2 + view.getWidth() || f2 > iArr[1] + view.getHeight()) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(View view, Canvas canvas, Function0<Unit> function0) {
        Drawable background = view.getBackground();
        if (!(background instanceof C1895570zJo)) {
            background = null;
        }
        C1895570zJo c1895570zJo = (C1895570zJo) background;
        if (c1895570zJo == null) {
            function0.invoke();
            return;
        }
        C1895560zJn c1895560zJn = c1895570zJo.LJI;
        if (c1895560zJn != null && (C1895570zJo.LJIILJJIL || !c1895560zJn.LJII ? !(!c1895560zJn.LJIIIIZZ || !c1895560zJn.LJ) : !(!c1895560zJn.LJIIIIZZ || !c1895560zJn.LJ || c1895560zJn.LJIIIZ <= 0))) {
            c1895560zJn.LIZJ(view);
            Path pathLIZIZ = c1895560zJn.LIZIZ();
            int iSave = canvas.save();
            canvas.clipPath(pathLIZIZ);
            try {
                function0.invoke();
                return;
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        function0.invoke();
    }

    public static final void LJIIIZ(BaseSlcViewManager<?> baseSlcViewManager, SlcDisplayMetrics slcDisplayMetrics, String str) {
        boolean z;
        DashPathEffect dashPathEffect;
        C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release = baseSlcViewManager.ensureBgDrawable$slice_render_release();
        if (str != null && str.hashCode() == -1338941519 && str.equals("dashed")) {
            z = true;
        } else {
            z = false;
        }
        C1895560zJn c1895560zJnLIZIZ = c1895570zJoEnsureBgDrawable$slice_render_release.LIZIZ();
        if (z) {
            c1895570zJoEnsureBgDrawable$slice_render_release.LIZIZ();
            dashPathEffect = new DashPathEffect(new float[]{SlcDimensExtensionsKt.slcDpFloat(Double.valueOf(1.5d), slcDisplayMetrics), SlcDimensExtensionsKt.slcDpFloat(Double.valueOf(0.5d), slcDisplayMetrics)}, 0.0f);
        } else {
            dashPathEffect = null;
        }
        c1895560zJnLIZIZ.LJIIJJI = dashPathEffect;
        c1895570zJoEnsureBgDrawable$slice_render_release.LJFF().setPathEffect(c1895560zJnLIZIZ.LJIIJJI);
        if (c1895560zJnLIZIZ.LJIIIZ > 0) {
            c1895570zJoEnsureBgDrawable$slice_render_release.invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public static final void setSlcMargin(ViewGroup.MarginLayoutParams marginLayoutParams, SlcDisplayMetrics slcDisplayMetrics, List<?> list) {
        ?? EmptyList;
        try {
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    EmptyList.add(Float.valueOf(C0DZ4.LIZJ(0.0f, it.next())));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.uti.ExtensionsKt", "toFloatList", "java/lang/Throwable", ProfileManager.VERSION);
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        marginLayoutParams.leftMargin = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIIIZ(EmptyList)), slcDisplayMetrics);
        marginLayoutParams.rightMargin = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIILJJIL(EmptyList)), slcDisplayMetrics);
        marginLayoutParams.topMargin = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIIZILJ(EmptyList)), slcDisplayMetrics);
        marginLayoutParams.bottomMargin = SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LIZIZ(EmptyList)), slcDisplayMetrics);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILLIIL(android.view.View r13, X.C1895570zJo r14, com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r15, java.util.List<?> r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt.LJIILLIIL(android.view.View, X.0zJo, com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics, java.util.List, boolean):void");
    }

    public static final void LJIIZILJ(BaseSlcViewManager<?> baseSlcViewManager, IAction iAction, View view, BaseSlcViewManager<?> baseSlcViewManager2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        SlcTemplateContext templateContext = baseSlcViewManager.getTemplateContext();
        if (view == null) {
            view = baseSlcViewManager.getView();
        }
        if (templateContext.dispatchAction(iAction, view, map, map2) == 1 && baseSlcViewManager.getTemplateContext().getRenderContext().fixConsumeDisableClick) {
            for (BaseSlcViewManager<?> parent = baseSlcViewManager2; parent != null; parent = parent.getParent()) {
                if (parent.getClickAction$slice_render_release() != null) {
                    IAction clickAction$slice_render_release = parent.getClickAction$slice_render_release();
                    if (clickAction$slice_render_release != null) {
                        LJIIZILJ(parent, clickAction$slice_render_release, parent.getView(), parent.getParent(), parent.getDataCtx(), null);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void LJ(BaseSlcViewManager<?> baseSlcViewManager, IAction iAction, View view, BaseSlcViewManager<?> baseSlcViewManager2, Function0<? extends Map<String, ? extends Object>> function0, Function0<? extends Map<String, ? extends Object>> function02) {
        boolean clickDebounceDefaultValue;
        Map<String, ? extends Object> dataCtx;
        Map<String, ? extends Object> mapInvoke;
        Object objLIZ = baseSlcViewManager.LIZ("enable_click_debounce");
        if (objLIZ != null) {
            clickDebounceDefaultValue = C0DZ4.LIZ(objLIZ);
        } else {
            clickDebounceDefaultValue = baseSlcViewManager.getTemplateContext().getRenderContext().getClickDebounceDefaultValue();
        }
        if (clickDebounceDefaultValue) {
            C1895590zJq c1895590zJq = C1895590zJq.LIZJ;
            final int clickInterval = baseSlcViewManager.getTemplateContext().getRenderContext().getClickInterval();
            c1895590zJq.getClass();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            SlcLogUtil.INSTANCE.d(new Function1<SlcLogBuilder, Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.util.SlcClickDebounceUtil$isValidClick$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SlcLogBuilder slcLogBuilder) {
                    int iIntValue;
                    SlcLogBuilder slcLogBuilder2 = slcLogBuilder;
                    slcLogBuilder2.setTag("SlcClickDebounceUtil");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isValidClick:");
                    long j = jCurrentTimeMillis - C1895590zJq.LIZIZ;
                    Integer num = C1895590zJq.LIZ;
                    boolean z = false;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (j >= iIntValue) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(",currentTime-lastTime:");
                    sb.append(jCurrentTimeMillis - C1895590zJq.LIZIZ);
                    sb.append(",currentTime:");
                    sb.append(jCurrentTimeMillis);
                    sb.append(",lastTime:");
                    sb.append(C1895590zJq.LIZIZ);
                    sb.append(",clickInterval:");
                    sb.append(clickInterval);
                    slcLogBuilder2.setMsg(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
            if (C1895590zJq.LIZ != null && jCurrentTimeMillis - C1895590zJq.LIZIZ < r0.intValue()) {
                baseSlcViewManager.getTemplateContext().getRenderContext().logEvent$slice_render_release("slice_hit_click_debounce", new ALambdaS156S0400000_37(baseSlcViewManager, iAction, function0, function02, 0));
                if (SlcDebug.isDebug()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(baseSlcViewManager.getTemplateContext().getContext(), "Slice:点击被拦截，命中防暴击", 0));
                    return;
                }
                return;
            }
            C1895590zJq.LIZ = Integer.valueOf(clickInterval);
            C1895590zJq.LIZIZ = jCurrentTimeMillis;
        }
        if (function0 == null || (dataCtx = function0.invoke()) == null) {
            dataCtx = baseSlcViewManager.getDataCtx();
        }
        if (function02 != null) {
            mapInvoke = function02.invoke();
        } else {
            mapInvoke = null;
        }
        LJIIZILJ(baseSlcViewManager, iAction, view, baseSlcViewManager2, dataCtx, mapInvoke);
    }
}
