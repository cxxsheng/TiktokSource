package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterEditIChapterBarView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectFeatureView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoControlView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoTrackView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterSmartActionView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0zN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897600zN5 extends AbstractC770800U5j implements InterfaceC1897890zNY {
    public static final /* synthetic */ KProperty<Object>[] q;
    public ChapterEditIChapterBarView b;
    public ChapterSmartActionView c;
    public ChapterInjectFeatureView d;
    public ChapterInjectVideoControlView e;
    public ChapterInjectVideoTrackView f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f3859m;
    public GenerateSmartChapterWithFlowHelper n;
    public boolean o;
    public final C1897610zN6 p;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    public final InterfaceC548100LUv LLJJIJIIJIL() {
        return (InterfaceC548100LUv) this.k.getValue(this, q[4]);
    }

    public final C1897580zN3 LLJJIJIL() {
        return (C1897580zN3) this.f3859m.getValue(this, q[6]);
    }

    public final IChapterEditData LLJJJ() {
        return (IChapterEditData) this.h.getValue(this, q[1]);
    }

    public final InterfaceC548090LUu LLJJJIL() {
        return (InterfaceC548090LUu) this.i.getValue(this, q[2]);
    }

    public final VideoChapterManager LLJJL() {
        return (VideoChapterManager) this.g.getValue(this, q[0]);
    }

    public final ChapterMob LLJLIL() {
        return (ChapterMob) this.l.getValue(this, q[5]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper;
        FrameHorizontalScrollView frameHorizontalScrollView;
        VideoFrameCache videoFrameCache;
        super.onDestroyView();
        ChapterInjectVideoTrackView chapterInjectVideoTrackView = this.f;
        if (chapterInjectVideoTrackView != null && (videoFrameCache = (frameHorizontalScrollView = chapterInjectVideoTrackView.a).e) != null) {
            videoFrameCache.LJIIIIZZ(frameHorizontalScrollView.b);
        }
        if (SyncSmartChapterNonBlockExperiment.LIZIZ() && (generateSmartChapterWithFlowHelper = this.n) != null) {
            generateSmartChapterWithFlowHelper.LJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1897600zN5.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1897600zN5.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1897600zN5.class, "chapterGenerateApiComponent", "getChapterGenerateApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1897600zN5.class, "chapterGenerateAsyncApiComponent", "getChapterGenerateAsyncApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1897600zN5.class, "chapterBrowseApiComponent", "getChapterBrowseApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/browse/ChapterBrowseApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1897600zN5.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C1897600zN5.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        if (!this.o) {
            return;
        }
        if (totalChapters.isEmpty()) {
            VI(false);
            LLJLLIL(true);
        } else {
            VI(true);
            LLJLLIL(false);
        }
    }

    public final void VI(boolean z) {
        if (z) {
            ChapterInjectFeatureView chapterInjectFeatureView = this.d;
            if (chapterInjectFeatureView != null) {
                ViewExtensionsKt.LJIIIIZZ(chapterInjectFeatureView);
                return;
            }
            return;
        }
        ChapterInjectFeatureView chapterInjectFeatureView2 = this.d;
        if (chapterInjectFeatureView2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(chapterInjectFeatureView2);
    }

    public final void LLJLLIL(boolean z) {
        if (!this.o) {
            return;
        }
        if (z) {
            if (LLJJJ() instanceof InfiniChapterEditData) {
                IChapterEditData iChapterEditDataLLJJJ = LLJJJ();
                Intrinsics.checkNotNull(iChapterEditDataLLJJJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData");
                if (((InfiniChapterEditData) iChapterEditDataLLJJJ).getChapterReeditData() != null) {
                    ChapterInjectFeatureView chapterInjectFeatureView = this.d;
                    if (chapterInjectFeatureView != null) {
                        ViewExtensionsKt.LJIIIIZZ(chapterInjectFeatureView);
                    }
                    ChapterSmartActionView chapterSmartActionView = this.c;
                    if (chapterSmartActionView != null) {
                        ViewExtensionsKt.makeGone(chapterSmartActionView);
                        return;
                    }
                    return;
                }
            }
            ChapterSmartActionView chapterSmartActionView2 = this.c;
            if (chapterSmartActionView2 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(chapterSmartActionView2);
            return;
        }
        ChapterSmartActionView chapterSmartActionView3 = this.c;
        if (chapterSmartActionView3 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(chapterSmartActionView3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0zN6] */
    public C1897600zN5(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.g = C680170QfM.LIZ(this.a, VideoChapterManager.class);
        this.h = C680170QfM.LIZ(this.a, IChapterEditData.class);
        this.i = C680170QfM.LIZ(this.a, InterfaceC548090LUu.class);
        this.j = C680170QfM.LIZ(this.a, InterfaceC1897630zN8.class);
        this.k = C680170QfM.LIZ(this.a, InterfaceC548100LUv.class);
        this.l = C680170QfM.LIZ(this.a, ChapterMob.class);
        this.f3859m = C680170QfM.LIZ(this.a, C1897580zN3.class);
        this.p = new InterfaceC1897590zN4() { // from class: X.0zN6
            @Override // X.InterfaceC1897590zN4
            public final void LIZ() {
                InterfaceC1897540zMz onChapterEditFeatureListener;
                ChapterInjectFeatureView chapterInjectFeatureView = this.LIZ.d;
                if (chapterInjectFeatureView != null && (onChapterEditFeatureListener = chapterInjectFeatureView.getOnChapterEditFeatureListener()) != null) {
                    onChapterEditFeatureListener.m8();
                }
            }

            @Override // X.InterfaceC1897590zN4
            public final void LIZIZ() {
                this.LIZ.LLJLIL().LJIL();
                if (this.LIZ.LLJJIJIL().LJ == VideoSmartChapterType.Sync) {
                    this.LIZ.LLJJJIL().Gi();
                    this.LIZ.LLJJJIL().T1(0);
                    C1897600zN5 c1897600zN5 = this.LIZ;
                    GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = c1897600zN5.n;
                    if (generateSmartChapterWithFlowHelper != null) {
                        generateSmartChapterWithFlowHelper.LJIILIIL(LifecycleOwnerKt.getLifecycleScope(c1897600zN5));
                        return;
                    }
                    return;
                }
                if (this.LIZ.LLJJIJIL().LJ != VideoSmartChapterType.Async) {
                    return;
                }
                C1897600zN5 c1897600zN52 = this.LIZ;
                ((InterfaceC1897630zN8) c1897600zN52.j.getValue(c1897600zN52, C1897600zN5.q[3])).Gi();
            }
        };
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZIZ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZ(chapterDetail, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0240  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r12, android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1897600zN5.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d018d, container, false);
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
