package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.VideoChapterProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS14S0100200_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0zNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897980zNh extends AbstractC770800U5j implements InterfaceC1897890zNY {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public SurfaceView g;
    public VideoChapterProgressBar h;
    public ChapterOuterSeekBar i;
    public View j;
    public View k;

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        LLJJJIL(CollectionsKt__CollectionsKt.emptyList());
        ChapterOuterSeekBar chapterOuterSeekBar = this.i;
        if (chapterOuterSeekBar != null) {
            chapterOuterSeekBar.clearChapterList();
        }
    }

    public final IChapterEditData LLJJIJIIJIL() {
        return (IChapterEditData) this.b.getValue(this, l[0]);
    }

    public final InterfaceC1897460zMr LLJJIJIL() {
        return (InterfaceC1897460zMr) this.c.getValue(this, l[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1897980zNh.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1897980zNh.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1897980zNh.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1897980zNh.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1897980zNh.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
        LLJJL(z);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    public final float LLJJJ(ChapterDetail chapterDetail) {
        long videoDurationMS = LLJJIJIIJIL().getVideoDurationMS();
        if (videoDurationMS == 0) {
            return 0.0f;
        }
        return chapterDetail.getTimestamp() / videoDurationMS;
    }

    public final void LLJJL(boolean z) {
        if (z) {
            ChapterOuterSeekBar chapterOuterSeekBar = this.i;
            if (chapterOuterSeekBar != null) {
                C759160TjT.LJ(chapterOuterSeekBar);
            }
            VideoChapterProgressBar videoChapterProgressBar = this.h;
            if (videoChapterProgressBar != null) {
                C759160TjT.LIZ(videoChapterProgressBar);
                return;
            }
            return;
        }
        ChapterOuterSeekBar chapterOuterSeekBar2 = this.i;
        if (chapterOuterSeekBar2 != null) {
            C759160TjT.LIZ(chapterOuterSeekBar2);
        }
        VideoChapterProgressBar videoChapterProgressBar2 = this.h;
        if (videoChapterProgressBar2 == null) {
            return;
        }
        C759160TjT.LJ(videoChapterProgressBar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897980zNh(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = C680170QfM.LIZ(this.a, IChapterEditData.class);
        this.c = C680170QfM.LIZ(this.a, InterfaceC1897460zMr.class);
        this.d = C680170QfM.LIZ(this.a, InterfaceC1897500zMv.class);
        this.e = C680170QfM.LIZ(this.a, ChapterMob.class);
        this.f = C680170QfM.LIZ(this.a, C1897580zN3.class);
    }

    public final void LLJJJIL(List<? extends ChapterDetail> list) {
        VideoChapterProgressBar videoChapterProgressBar = this.h;
        if (videoChapterProgressBar != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ChapterDetail) it.next()).getTimestamp()));
            }
            videoChapterProgressBar.LIZ(arrayList);
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LLJJJIL(totalChapters);
        ChapterOuterSeekBar chapterOuterSeekBar = this.i;
        if (chapterOuterSeekBar != null) {
            chapterOuterSeekBar.removeChapterPoint(LLJJJ(chapter));
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        LLJJJIL(totalChapters);
        ChapterOuterSeekBar chapterOuterSeekBar = this.i;
        if (chapterOuterSeekBar != null) {
            float fLLJJJ = LLJJJ(chapter);
            String desc = chapter.getDesc();
            if (desc == null) {
                desc = "";
            }
            chapterOuterSeekBar.addChapterPoint(fLLJJJ, desc);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.zj9);
        this.g = surfaceView;
        boolean z = true;
        if (surfaceView != null) {
            surfaceView.setZOrderMediaOverlay(true);
        }
        this.h = (VideoChapterProgressBar) findViewById(R.id._4ax_res_0x7f0ac4cd);
        this.i = (ChapterOuterSeekBar) findViewById(R.id._4ay_res_0x7f0ac4ce);
        this.j = findViewById(R.id.fx3);
        float screenWidth = UIUtils.getScreenWidth(getActivity());
        int iLIZIZ = ((C305410BrM.LIZIZ(getActivity()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 288, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - UIUtils.getStatusBarHeight(getActivity())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        View viewFindViewById = findViewById(R.id.ugk);
        this.k = findViewById(R.id.zj7);
        float f = iLIZIZ;
        float f2 = screenWidth / f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPreviewViewLayout videoWidth = ");
        sb.append(LLJJIJIIJIL().videoWidth());
        sb.append(",height= ");
        sb.append(LLJJIJIIJIL().videoHeight());
        sb.append(' ');
        C1115310f1K.LIZ("ChapterPreviewScene", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initPreviewViewLayout previewSize =");
        sb2.append(screenWidth);
        sb2.append(',');
        sb2.append(iLIZIZ);
        sb2.append(' ');
        C1115310f1K.LIZ("ChapterPreviewScene", StringBuilderCache.release(sb2));
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.height = iLIZIZ;
                layoutParams3.width = (int) screenWidth;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        float fVideoWidth = LLJJIJIIJIL().videoWidth() / LLJJIJIIJIL().videoHeight();
        if (fVideoWidth < f2) {
            View view2 = this.k;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = iLIZIZ;
                    layoutParams4.width = ((int) (f * fVideoWidth)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            SurfaceView surfaceView2 = this.g;
            if (surfaceView2 != null) {
                float f3 = 2;
                C679090Qdc.LIZJ(surfaceView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            VideoChapterProgressBar videoChapterProgressBar = this.h;
            if (videoChapterProgressBar != null) {
                float f4 = 2;
                videoChapterProgressBar.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            }
        } else {
            if (fVideoWidth > 1.0f) {
                View view3 = this.k;
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
                    if (layoutParams5 != null) {
                        layoutParams5.width = (int) screenWidth;
                        layoutParams5.height = ((int) (screenWidth / fVideoWidth)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams5);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                SurfaceView surfaceView3 = this.g;
                if (surfaceView3 != null) {
                    float f5 = 0;
                    C679090Qdc.LIZJ(surfaceView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                VideoChapterProgressBar videoChapterProgressBar2 = this.h;
                if (videoChapterProgressBar2 != null) {
                    float f6 = 0;
                    C679090Qdc.LIZJ(videoChapterProgressBar2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                ChapterOuterSeekBar chapterOuterSeekBar = this.i;
                if (chapterOuterSeekBar != null) {
                    chapterOuterSeekBar.setThumbVisible(true);
                }
                ArrayList arrayList = new ArrayList();
                for (ChapterDetail chapterDetail : LLJJIJIIJIL().getDraftChapter().getChapterDetails()) {
                    float fLLJJJ = LLJJJ(chapterDetail);
                    String desc = chapterDetail.getDesc();
                    if (desc == null) {
                        desc = "";
                    }
                    arrayList.add(new ChapterOuterSeekBar.ChapterBean(fLLJJJ, desc));
                }
                ChapterOuterSeekBar chapterOuterSeekBar2 = this.i;
                if (chapterOuterSeekBar2 != null) {
                    chapterOuterSeekBar2.updateChapterList(arrayList);
                }
                Integer chapterType = LLJJIJIIJIL().getDraftChapter().getChapterType();
                if ((chapterType != null && chapterType.intValue() == 0) || ((C1897580zN3) this.f.getValue(this, l[4])).LIZJ) {
                    z = false;
                }
                LLJJL(z);
            } else {
                View view4 = this.k;
                if (view4 != null) {
                    ViewGroup.LayoutParams layoutParams6 = view4.getLayoutParams();
                    if (layoutParams6 != null) {
                        layoutParams6.width = (int) screenWidth;
                        layoutParams6.height = ((int) (screenWidth / fVideoWidth)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams6);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                SurfaceView surfaceView4 = this.g;
                if (surfaceView4 != null) {
                    float f7 = 0;
                    C679090Qdc.LIZJ(surfaceView4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
            }
            VideoChapterProgressBar videoChapterProgressBar3 = this.h;
            if (videoChapterProgressBar3 != null) {
                videoChapterProgressBar3.setPadding(0, 0, 0, 0);
            }
        }
        StringBuilder sb3 = new StringBuilder("initPreviewViewLayout surfaceContainer  = ");
        SurfaceView surfaceView5 = this.g;
        Integer numValueOf2 = null;
        if (surfaceView5 != null && (layoutParams2 = surfaceView5.getLayoutParams()) != null) {
            numValueOf = Integer.valueOf(layoutParams2.width);
        } else {
            numValueOf = null;
        }
        sb3.append(numValueOf);
        sb3.append(',');
        SurfaceView surfaceView6 = this.g;
        if (surfaceView6 != null && (layoutParams = surfaceView6.getLayoutParams()) != null) {
            numValueOf2 = Integer.valueOf(layoutParams.height);
        }
        sb3.append(numValueOf2);
        C1115310f1K.LIZ("ChapterPreviewScene", sb3.toString());
        if (viewFindViewById != null) {
            viewFindViewById.requestLayout();
        }
        SurfaceView surfaceView7 = this.g;
        if (surfaceView7 != null) {
            LLJJIJIL().LIZ(surfaceView7);
            LLJJIJIL().LIZJ(new InterfaceC1115300f1J() { // from class: X.0zNi
                @Override // X.InterfaceC1115300f1J
                public final void onDestroy() {
                }

                @Override // X.InterfaceC1115300f1J
                public final void onPause() {
                }

                @Override // X.InterfaceC1115300f1J
                public final void onPlay() {
                }

                @Override // X.InterfaceC1115300f1J
                public final void onFirstFrame() {
                    this.a.LLJJIJIL().pause();
                    this.a.LLJJIJIL().LJII(7, 0L);
                    C1897980zNh c1897980zNh = this.a;
                    ((ChapterMob) c1897980zNh.e.getValue(c1897980zNh, C1897980zNh.l[3])).LJIIIZ();
                }

                @Override // X.InterfaceC1115300f1J
                public final void LLJJIJIIJIL(int i, long j, long j2) {
                    C1395270mIs.LIZLLL(0L, new ALambdaS14S0100200_37(j, this.a, j2, 1));
                }
            });
            VideoChapterProgressBar videoChapterProgressBar4 = this.h;
            if (videoChapterProgressBar4 != null) {
                videoChapterProgressBar4.LJJJLIIL(LLJJIJIL().LIZIZ());
            }
            LLJJJIL(((InterfaceC1897500zMv) this.d.getValue(this, l[2])).LJIIIZ());
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0zNj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJJIJIL().play(true);
                }
            });
        }
        ((InterfaceC1897500zMv) this.d.getValue(this, l[2])).LIZIZ(this);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        ChapterOuterSeekBar chapterOuterSeekBar = this.i;
        if (chapterOuterSeekBar != null) {
            float fLLJJJ = LLJJJ(chapter);
            String desc = chapter.getDesc();
            if (desc == null) {
                desc = "";
            }
            chapterOuterSeekBar.updateChapterItem(i, new ChapterOuterSeekBar.ChapterBean(fLLJJJ, desc));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Application application;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            C0SYK.LIZIZ(application);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0197, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LJ(this, chapterDetail, i, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LIZLLL(chapterDetail, list, list2);
    }
}
