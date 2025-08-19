package X;

import Y.AObjectS155S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0S98, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S98 extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] F;
    public final AObjectS155S0100000_17 A;
    public final AObjectS155S0100000_17 B;
    public final AObjectS155S0100000_17 C;
    public final AObjectS155S0100000_17 D;
    public final AObjectS155S0100000_17 E;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2148m;
    public final LifecycleOwner n;
    public final InterfaceC716890RxU o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f2149t;
    public final C680150QfK u;
    public String v;
    public Drawable w;
    public boolean x;
    public boolean y;
    public final AObjectS155S0100000_17 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1160bd;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.MUSIC;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIL() {
        return this.x;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2148m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        String str = this.v;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return -1;
        }
        return R.string.__res_0x7f1160bd;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.p.getValue(this, F[0]);
    }

    public final InterfaceC719860S5l LJJJJI() {
        return (InterfaceC719860S5l) this.u.getValue(this, F[4]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (this.w != null) {
            return -1;
        }
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 2) {
            return R.drawable.__res_0x7f083269;
        }
        return R.drawable.__res_0x7f08326a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S98.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S98.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0S98.class, "editMusicCutApi", "getEditMusicCutApi()Lcom/ss/android/ugc/gamora/editor/cutmusic/EditCutMusicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0S98.class, "editMusicApi", "getEditMusicApi()Lcom/ss/android/ugc/gamora/editor/music/EditMusicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0S98.class, "oldEditToolbarApi", "getOldEditToolbarApi()Lcom/ss/android/ugc/gamora/editor/toolbar/EditToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        F = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJJJJI().o61().observe(this.n, this.z);
        LJJJJI().sU().observe(this.n, this.A);
        LJJJJI().nk1().observe(this.n, this.B);
        LJJJJI().Cx().observe(this.n, this.C);
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.MUSIC;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.D);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.E);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        if (view != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, 0.0f, -25.0f, 25.0f, 0.0f).setDuration(600L);
            duration.setStartDelay(200L);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, 0.0f, -25.0f, 25.0f, 0.0f).setDuration(600L);
            duration2.setStartDelay(500L);
            duration.setInterpolator(new InterpolatorC699070RNm(0.25f, 0.1f, 0.25f, 1.0f));
            duration2.setInterpolator(new InterpolatorC699070RNm(0.25f, 0.1f, 0.25f, 1.0f));
            animatorSet.play(duration2).after(duration);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0S99
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.y = false;
                }
            });
            animatorSet.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean z;
        List<String> listEmptyList;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        boolean z2 = true;
        if (LJJJJ().isImageEditMode()) {
            C680160QfL c680160QfL = this.f2149t;
            KProperty<?>[] kPropertyArr = F;
            InterfaceC716750RxG interfaceC716750RxG = (InterfaceC716750RxG) c680160QfL.getValue(this, kPropertyArr[3]);
            if (interfaceC716750RxG != null) {
                interfaceC716750RxG.LIZ(true);
            }
            ((InterfaceC716520Rwt) this.q.getValue(this, kPropertyArr[1])).tc(false, false, false);
        }
        if (VideoPublishEditModelExt.LJIIIZ()) {
            if (LJJJJ().isStickPointMode()) {
                if (!LJJJJ().fromDraft()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118629, LJI());
                    return;
                }
                return;
            }
            SocialData socialData = LJJJJ().getSocialData();
            if (socialData != null && socialData.getExtraSocialExpressType() == 5) {
                InterfaceC720390S7m interfaceC720390S7m = (InterfaceC720390S7m) this.r.getValue(this, F[2]);
                if (interfaceC720390S7m != null) {
                    interfaceC720390S7m.O2(false, true);
                }
            } else {
                InterfaceC716750RxG interfaceC716750RxG2 = (InterfaceC716750RxG) this.f2149t.getValue(this, F[3]);
                if (interfaceC716750RxG2 != null) {
                    interfaceC716750RxG2.LIZ(true);
                }
            }
            ((InterfaceC716520Rwt) this.q.getValue(this, F[1])).tc(false, false, false);
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                if (!aVMusic.isMvThemeMusic()) {
                    if (LJJJJ().isMvThemeVideoType()) {
                        MvCreateVideoData mvCreateVideoData = LJJJJ().mvCreateVideoData;
                        if (mvCreateVideoData == null || (listEmptyList = mvCreateVideoData.musicIds) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listEmptyList.contains(aVMusic.getMusicId())) {
                        }
                    }
                    z = false;
                }
                z = true;
            } else {
                z = false;
            }
            InterfaceC716890RxU interfaceC716890RxU = this.o;
            if (interfaceC716890RxU == null) {
                return;
            }
            if (!VideoPublishEditModelExt.LJIIJJI(LJJJJ()) || z) {
                z2 = false;
            }
            interfaceC716890RxU.Z5(z2);
            return;
        }
        if (LJJJJ().isStickPointMode()) {
            if (LJJJJ().fromDraft()) {
                return;
            }
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118629, LJI());
            return;
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.s.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.LJJIJLIJ();
        }
        ((InterfaceC716520Rwt) this.q.getValue(this, F[1])).Z31().setValue(C715290Ruu.LIZJ());
        InterfaceC716890RxU interfaceC716890RxU2 = this.o;
        if (interfaceC716890RxU2 != null) {
            interfaceC716890RxU2.e6(false, 0, null);
        }
        VideoEditPageMobHelper.LJJIJIIJIL(LJJJJ());
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.v;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return this.v;
        }
        return null;
    }

    public C0S98(ObjectContainer diContainer, LifecycleOwner lifecycleOwner, InterfaceC716890RxU interfaceC716890RxU) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2148m = diContainer;
        this.n = lifecycleOwner;
        this.o = interfaceC716890RxU;
        this.p = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC720390S7m.class);
        this.s = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.f2149t = C680170QfM.LIZIZ(diContainer, InterfaceC716750RxG.class);
        this.u = C680170QfM.LIZ(diContainer, InterfaceC719860S5l.class);
        this.z = new AObjectS155S0100000_17(this, 177);
        this.A = new AObjectS155S0100000_17(this, 174);
        this.B = new AObjectS155S0100000_17(this, 176);
        this.C = new AObjectS155S0100000_17(this, 175);
        this.D = new AObjectS155S0100000_17(this, 173);
        this.E = new AObjectS155S0100000_17(this, 178);
    }
}
