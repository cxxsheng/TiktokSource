package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721400SBj extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] y;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2153m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public boolean q;
    public final Lazy r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2154t;
    public final AObjectS287S0100000_17 u;
    public final AObjectS287S0100000_17 v;
    public final AObjectS155S0100000_17 w;
    public final AObjectS155S0100000_17 x;

    public static String LJJJJIZL(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "STATE_DISABLE_UNCHECKED" : "STATE_ENABLE_CHECKED" : "STATE_DISABLE_CHECKED" : "STATE_ENABLE_UNCHECKED";
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11212b;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11212b;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.IMAGE_BEAT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2153m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (LJJJJI().isImageEditMode()) {
            return true;
        }
        return false;
    }

    public final InterfaceC721410SBk LJJJJ() {
        return (InterfaceC721410SBk) this.p.getValue(this, y[1]);
    }

    public final VideoPublishEditModel LJJJJI() {
        return (VideoPublishEditModel) this.o.getValue(this, y[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C721400SBj.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C721400SBj.class, "imagesEditSwitchApi", "getImagesEditSwitchApi()Lcom/ss/android/ugc/aweme/image/ImagesEditSwitchApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        InterfaceC721410SBk interfaceC721410SBkLJJJJ = LJJJJ();
        if (interfaceC721410SBkLJJJJ == null) {
            return;
        }
        interfaceC721410SBkLJJJJ.xo0().observe(this.n, this.u);
        interfaceC721410SBkLJJJJ.U91().observe(this.n, this.v);
        interfaceC721410SBkLJJJJ.Tb1().observe(this.n, this.w);
        interfaceC721410SBkLJJJJ.BO().observe(this.n, this.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Integer num;
        Integer num2 = (Integer) this.b.getValue();
        if ((num2 != null && num2.intValue() == 3) || ((num = (Integer) this.b.getValue()) != null && num.intValue() == 2)) {
            C1370670lfC tag = C1370670lfC.LIZIZ;
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return R.drawable.__res_0x7f083318;
        }
        C1370670lfC tag2 = C1370670lfC.LIZIZ;
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag2, "tag");
        return R.drawable.__res_0x7f083317;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        boolean z;
        boolean zBooleanValue;
        InterfaceC721410SBk interfaceC721410SBkLJJJJ = LJJJJ();
        int i = 0;
        if (interfaceC721410SBkLJJJJ == null) {
            return 0;
        }
        Boolean bool = (Boolean) interfaceC721410SBkLJJJJ.Tb1().getValue();
        if (bool != null && bool.booleanValue() && LJJJI()) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool2 = (Boolean) interfaceC721410SBkLJJJJ.BO().getValue();
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (z) {
            if (zBooleanValue) {
                i = 3;
            } else {
                i = 1;
            }
        } else if (zBooleanValue) {
            i = 2;
        }
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageBeatConfig:provideDefaultState] state: ");
        sb.append(LJJJJIZL(i));
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return i;
    }

    public final void LJJJJJ(int i) {
        ImageBeatModel imageBeatModel = LJJJJI().getEditImportModel().getImageBeatModel();
        if (imageBeatModel == null) {
            imageBeatModel = new ImageBeatModel(0);
        }
        imageBeatModel.setImageBeatState(i);
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageBeatConfig:updateImageBeatState] imageBeatState: ");
        sb.append(i);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJJJJI().getEditImportModel().setImageBeatModel(imageBeatModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r5) {
        /*
            r4 = this;
            super.onClick(r5)
            boolean r0 = r4.q
            if (r0 != 0) goto L8
            return
        L8:
            r0 = 0
            r4.q = r0
            kotlin.Lazy r0 = r4.r
            java.lang.Object r3 = r0.getValue()
            android.os.Handler r3 = (android.os.Handler) r3
            kotlin.Lazy r0 = r4.f2154t
            java.lang.Object r2 = r0.getValue()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            long r0 = r4.s
            r3.postDelayed(r2, r0)
            X.0lfC r2 = X.C1370670lfC.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[ImageBeatConfig:onClick] curState: "
            r1.append(r0)
            androidx.lifecycle.MutableLiveData r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ", curStateName: "
            r1.append(r0)
            androidx.lifecycle.MutableLiveData r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lab
            int r0 = r0.intValue()
        L47:
            java.lang.String r0 = LJJJJIZL(r0)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C1G59.LIZ
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.lifecycle.MutableLiveData r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r2 = 1
            r1 = 3
            if (r0 == 0) goto L6a
            int r0 = r0.intValue()
            if (r0 == r1) goto Lad
        L6a:
            androidx.lifecycle.MutableLiveData r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L7a
            int r0 = r0.intValue()
            if (r0 == r2) goto Lad
        L7a:
            X.0RXo r0 = X.C701690RXo.LJ()
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r0.LIZ
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LJJJJI()
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r0.getImageAlbumData()
            if (r0 == 0) goto La7
            java.util.List r0 = r0.getImageAlbumItems()
            if (r0 == 0) goto La7
            int r0 = r0.size()
            if (r0 != r2) goto La7
            r0 = 2131829076(0x7f112154, float:1.929111E38)
        L9b:
            androidx.fragment.app.FragmentActivity r1 = r4.LJI()
            java.lang.String r0 = X.C739390Ssg.LIZJ(r0)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
        La6:
            return
        La7:
            r0 = 2131829075(0x7f112153, float:1.9291109E38)
            goto L9b
        Lab:
            r0 = 0
            goto L47
        Lad:
            X.0SBk r3 = r4.LJJJJ()
            if (r3 != 0) goto Lb4
            return
        Lb4:
            androidx.lifecycle.MutableLiveData r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lec
            int r0 = r0.intValue()
            if (r0 != r1) goto Lec
            r2 = 1
        Lc5:
            boolean r0 = r3.FD0(r2)
            if (r0 == 0) goto Le8
            r1 = r2 ^ 1
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LJJJJI()
            X.C0SA6.LJFF(r0, r1)
            if (r2 == 0) goto Le8
            r0 = 2131829077(0x7f112155, float:1.9291113E38)
        Ld9:
            androidx.fragment.app.FragmentActivity r1 = r4.LJI()
            java.lang.String r0 = X.C739390Ssg.LIZJ(r0)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r1, r0)
            r3.Sg1()
            return
        Le8:
            r0 = 2131829074(0x7f112152, float:1.9291107E38)
            goto Ld9
        Lec:
            r2 = 0
            goto Lc5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C721400SBj.onClick(android.view.View):void");
    }

    public C721400SBj(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2153m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC721410SBk.class);
        this.q = true;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(289));
        this.s = 300L;
        this.f2154t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1055));
        this.u = new AObjectS287S0100000_17(this, 175);
        this.v = new AObjectS287S0100000_17(this, 174);
        this.w = new AObjectS155S0100000_17(this, 148);
        this.x = new AObjectS155S0100000_17(this, 151);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        Integer num;
        Integer num2 = (Integer) this.b.getValue();
        if ((num2 != null && num2.intValue() == 2) || ((num = (Integer) this.b.getValue()) != null && num.intValue() == 0)) {
            if (smartImageView != null) {
                smartImageView.setAlpha(0.5f);
            }
        } else {
            if (smartImageView == null) {
                return;
            }
            smartImageView.setAlpha(1.0f);
        }
    }
}
