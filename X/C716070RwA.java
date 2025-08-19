package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.brush.BrushMobHelpKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716070RwA extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2112m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public boolean q;
    public final Lazy r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2113t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129d2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0805ce;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129d2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.BRUSH;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2112m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716070RwA.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716070RwA.class, "mPublishEditModel", "getMPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.BRUSH;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2113t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportFeature: ----brushApi: ");
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = u;
        if (c680160QfL.getValue(this, kPropertyArr[0]) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        boolean zLJJIJIL = VideoPublishEditModelExt.LJJIJIL((VideoPublishEditModel) this.p.getValue(this, kPropertyArr[1]));
        boolean zIsMvThemeVideoType = ((VideoPublishEditModel) this.p.getValue(this, kPropertyArr[1])).isMvThemeVideoType();
        if (!zLJJIJIL && !zIsMvThemeVideoType) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!this.q || this.o.getValue(this, kPropertyArr[0]) == null || !((Boolean) this.r.getValue()).booleanValue() || !z2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C680150QfK c680150QfK = this.p;
        KProperty<?>[] kPropertyArr = u;
        BrushMobHelpKt.LJFF((VideoPublishEditModel) c680150QfK.getValue(this, kPropertyArr[1]));
        super.onClick(view);
        InterfaceC717540RyX interfaceC717540RyX = (InterfaceC717540RyX) this.o.getValue(this, kPropertyArr[0]);
        if (interfaceC717540RyX != null) {
            interfaceC717540RyX.F8();
        }
    }

    public C716070RwA(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2112m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC717540RyX.class);
        this.p = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.q = true;
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(383));
        this.s = new AObjectS155S0100000_17(this, 145);
        this.f2113t = new AObjectS155S0100000_17(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
    }
}
