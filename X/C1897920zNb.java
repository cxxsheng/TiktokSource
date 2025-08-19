package X;

import android.animation.Animator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciViewPositionRect;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import com.ss.ugc.aweme.creative.ChapterToolsInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0zNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897920zNb extends LogicComponent<InterfaceC763980TrF> implements InterfaceC680210QfQ, InterfaceC763980TrF {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public DavinciTransitionController h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final AbstractActivityC763900Tr7 s0() {
        return (AbstractActivityC763900Tr7) this.b.getValue(this, i[0]);
    }

    public final IChapterEditData t0() {
        return (IChapterEditData) this.d.getValue(this, i[2]);
    }

    public final InterfaceC1897500zMv u0() {
        return (InterfaceC1897500zMv) this.c.getValue(this, i[1]);
    }

    public final C1897580zN3 x0() {
        return (C1897580zN3) this.g.getValue(this, i[5]);
    }

    public final String H40() {
        Intent intentV4 = s0().v4();
        if (intentV4 != null) {
            return intentV4.getStringExtra("entrance_text");
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1897920zNb.class, "activity", "getActivity()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1897920zNb.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1897920zNb.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1897920zNb.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1897920zNb.class, "downLoadComponent", "getDownLoadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/reedit/ChapterVideoDownLoadComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1897920zNb.class, "videoEditChapterContext", "getVideoEditChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void finish() {
        if (x0().LIZ) {
            C752070TVi.LIZIZ(s0(), true);
            return;
        }
        InterfaceC1897460zMr interfaceC1897460zMr = (InterfaceC1897460zMr) this.a.LJIILIIL(null, InterfaceC1897460zMr.class);
        if (interfaceC1897460zMr != null) {
            interfaceC1897460zMr.pause();
            interfaceC1897460zMr.LJII(6, 0L);
        }
        View viewFindViewById = s0().findViewById(R.id.fx3);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        ImageView imageView = (ImageView) s0().findViewById(R.id.ugf);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DavinciTransitionController davinciTransitionController = this.h;
        if (davinciTransitionController == null) {
            C752070TVi.LIZIZ(s0(), false);
        } else {
            davinciTransitionController.LIZJ(new InterfaceC1898360zOJ() { // from class: X.0SeO
                @Override // X.InterfaceC1898360zOJ
                public final void LIZIZ(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZLLL(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZ() {
                    Bitmap bitmap = C752070TVi.LIZIZ;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    C752070TVi.LIZIZ = null;
                    C752070TVi.LIZIZ(this.LIZ.s0(), false);
                }

                @Override // X.InterfaceC1898360zOJ
                public final void LIZJ() {
                    EventBus.getDefault().post(new C0SMT(true));
                    View viewFindViewById2 = this.LIZ.s0().findViewById(R.id.zj9);
                    if (viewFindViewById2 != null) {
                        ViewExtensionsKt.LJIIIZ(viewFindViewById2);
                    }
                    View viewFindViewById3 = this.LIZ.s0().findViewById(R.id.tym);
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(4);
                    }
                    View viewFindViewById4 = this.LIZ.s0().findViewById(R.id.hen);
                    if (viewFindViewById4 != null) {
                        viewFindViewById4.setVisibility(4);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC763980TrF
    public final void Ss0() {
        if (this.h == null) {
            t0().videoWidth();
            t0().videoHeight();
            C0SM2 c0sm2 = new C0SM2();
            View viewFindViewById = s0().findViewById(R.id.ugf);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            c0sm2.LIZ = viewFindViewById;
            View viewFindViewById2 = s0().findViewById(R.id.fx3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            c0sm2.LIZIZ = viewFindViewById2;
            c0sm2.LIZJ = 500L;
            c0sm2.LIZLLL = new InterpolatorC729360ScV();
            DavinciTransitionController davinciTransitionControllerLIZ = c0sm2.LIZ();
            davinciTransitionControllerLIZ.LJ = new DavinciViewPositionRect(0, 0, 0, 0, -1.0f);
            this.h = davinciTransitionControllerLIZ;
        }
        final Bitmap bitmap = C752070TVi.LIZIZ;
        final AbstractActivityC763900Tr7 abstractActivityC763900Tr7S0 = s0();
        if (abstractActivityC763900Tr7S0 != null) {
            if (bitmap != null && !bitmap.isRecycled() && !x0().LIZ) {
                View viewFindViewById3 = abstractActivityC763900Tr7S0.findViewById(R.id.awd);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(4);
                }
                View viewFindViewById4 = abstractActivityC763900Tr7S0.findViewById(R.id.fx3);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setVisibility(0);
                }
                View viewFindViewById5 = abstractActivityC763900Tr7S0.findViewById(R.id.tym);
                if (viewFindViewById5 != null) {
                    viewFindViewById5.setVisibility(4);
                }
                View viewFindViewById6 = abstractActivityC763900Tr7S0.findViewById(R.id.hen);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(4);
                }
                final ImageView imageView = (ImageView) abstractActivityC763900Tr7S0.findViewById(R.id.ugf);
                DavinciTransitionController davinciTransitionController = this.h;
                if (davinciTransitionController != null) {
                    davinciTransitionController.LJFF = false;
                    davinciTransitionController.LIZIZ(new InterfaceC1898360zOJ() { // from class: X.0SeN
                        @Override // X.InterfaceC1898360zOJ
                        public final void LIZIZ(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // X.InterfaceC1898360zOJ
                        public final void LIZLLL(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // X.InterfaceC1898360zOJ
                        public final void LIZJ() {
                            EventBus.getDefault().post(new C0SMT(false));
                            C501510Jes.LIZ(0L, new ALambdaS287S0300000_13(imageView, bitmap, abstractActivityC763900Tr7S0, 15));
                        }

                        @Override // X.InterfaceC1898360zOJ
                        public final void LIZ() {
                            View viewFindViewById7 = abstractActivityC763900Tr7S0.findViewById(R.id.fx3);
                            if (viewFindViewById7 != null) {
                                viewFindViewById7.setVisibility(4);
                            }
                            View viewFindViewById8 = abstractActivityC763900Tr7S0.findViewById(R.id.ugf);
                            if (viewFindViewById8 != null) {
                                viewFindViewById8.setVisibility(4);
                            }
                            View viewFindViewById9 = abstractActivityC763900Tr7S0.findViewById(R.id.tym);
                            if (viewFindViewById9 != null) {
                                viewFindViewById9.setVisibility(0);
                            }
                            View viewFindViewById10 = abstractActivityC763900Tr7S0.findViewById(R.id.hen);
                            if (viewFindViewById10 != null) {
                                viewFindViewById10.setVisibility(0);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            View viewFindViewById7 = abstractActivityC763900Tr7S0.findViewById(R.id.fx3);
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(4);
            }
            View viewFindViewById8 = abstractActivityC763900Tr7S0.findViewById(R.id.ugf);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(4);
            }
            View viewFindViewById9 = abstractActivityC763900Tr7S0.findViewById(R.id.awd);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
            View viewFindViewById10 = abstractActivityC763900Tr7S0.findViewById(R.id.tym);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
            View viewFindViewById11 = abstractActivityC763900Tr7S0.findViewById(R.id.hen);
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(0);
            }
            View viewFindViewById12 = abstractActivityC763900Tr7S0.findViewById(R.id.hen);
            if (viewFindViewById12 == null) {
                return;
            }
            viewFindViewById12.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(abstractActivityC763900Tr7S0, R.color.__res_0x7f060523));
        }
    }

    @Override // X.InterfaceC763980TrF
    public final void LLLIIIL() {
        boolean z;
        String aid;
        InfiniChapterEditData infiniChapterEditData;
        ChapterReeditData chapterReeditData;
        ChapterToolsInfo chapterToolsInfo;
        List<ChapterDetail> chapterRecommendDetail;
        List<ChapterDetail> listLJIIIZ = u0().LJIIIZ();
        Chapter chapter = new Chapter(CollectionsKt___CollectionsKt.toMutableList((Collection) listLJIIIZ), Integer.valueOf(u0().LJIILIIL() ? 1 : 0), u0().LJI(), null, new ArrayList());
        t0().setDraftChapter(chapter);
        if (s0().isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        if ((!chapter.getChapterDetails().isEmpty()) && (chapterToolsInfo = chapter.getChapterToolsInfo()) != null && (chapterRecommendDetail = chapterToolsInfo.getChapterRecommendDetail()) != null && chapterRecommendDetail.isEmpty()) {
            t0().getPublishModel().setChapterRecommendSource(3);
        }
        intent.putExtra("chapter_recommend_source", t0().getPublishModel().getChapterRecommendSource());
        intent.putExtra("recommend_chapter_apply_status", t0().getPublishModel().getRecommendChapterApplyStatus());
        if (t0() instanceof VideoPublishChapterEditData) {
            IChapterEditData iChapterEditDataT0 = t0();
            Intrinsics.checkNotNull(iChapterEditDataT0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData");
            VideoPublishEditModel model = ((VideoPublishChapterEditData) iChapterEditDataT0).getModel();
            Intrinsics.checkNotNull(model, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("edit_model", (Serializable) model);
        } else if (t0() instanceof InfiniChapterEditData) {
            IChapterEditData iChapterEditDataT02 = t0();
            Intrinsics.checkNotNull(iChapterEditDataT02, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData");
            CreationData creationData = ((InfiniChapterEditData) iChapterEditDataT02).getCreationData();
            Intrinsics.checkNotNull(creationData, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("edit_creation_model", (Serializable) creationData);
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            AbstractActivityC763900Tr7 abstractActivityC763900Tr7S0 = s0();
            largeTransaction.getClass();
            LargeTransaction.LJII(abstractActivityC763900Tr7S0, -1, intent);
        } else {
            s0().setResult(-1, intent);
        }
        if (x0().LIZIZ) {
            x0().LIZLLL.LIZIZ(R.string.__res_0x7f1111e7);
        }
        ChapterMob chapterMob = (ChapterMob) this.e.getValue(this, i[3]);
        String strLJIILLIIL = u0().LJIILLIIL();
        String strH40 = H40();
        if ((listLJIIIZ instanceof Collection) && listLJIIIZ.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLJIIIZ.iterator();
            while (it.hasNext()) {
                List<ChapterPoint> points = ((ChapterDetail) it.next()).getPoints();
                if (points != null && !points.isEmpty()) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        int size = listLJIIIZ.size();
        IChapterEditData iChapterEditDataT03 = t0();
        if ((iChapterEditDataT03 instanceof InfiniChapterEditData) && (infiniChapterEditData = (InfiniChapterEditData) iChapterEditDataT03) != null && (chapterReeditData = infiniChapterEditData.getChapterReeditData()) != null) {
            aid = chapterReeditData.getAid();
        } else {
            aid = null;
        }
        chapterMob.LJIILIIL(strLJIILLIIL, null, null, null, strH40, z, size, aid);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011b  */
    @Override // X.InterfaceC763980TrF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCancel() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1897920zNb.onCancel():void");
    }

    public C1897920zNb(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, AbstractActivityC763900Tr7.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1897500zMv.class);
        this.d = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.e = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.f = C680170QfM.LIZ(diContainer, ChapterVideoDownLoadComponent.class);
        this.g = C680170QfM.LIZ(diContainer, C1897580zN3.class);
    }
}
