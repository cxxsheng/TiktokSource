package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterVideoDownLoadComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0zNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897930zNc extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        ((InterfaceC763980TrF) this.e.getValue(this, f[3])).Ss0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1897930zNc.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1897930zNc.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1897930zNc.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1897930zNc.class, "videoChapterNaviApiComponent", "getVideoChapterNaviApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1897930zNc.class, "downLoadComponent", "getDownLoadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/reedit/ChapterVideoDownLoadComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C1897930zNc(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.c = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.d = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC763980TrF.class);
        C680170QfM.LIZ(diContainer, ChapterVideoDownLoadComponent.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = findViewById(R.id.tym);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(view.getContext());
        ViewGroup.LayoutParams layoutParams = null;
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = statusBarHeight;
        }
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = f;
        ((VideoChapterManager) c680150QfK.getValue(this, kPropertyArr[0])).LJIJI((IChapterEditData) this.d.getValue(this, kPropertyArr[2]));
        C1897580zN3 c1897580zN3 = (C1897580zN3) this.c.getValue(this, kPropertyArr[1]);
        VideoSmartChapterType videoSmartChapterTypeLIZ = C1898070zNq.LIZ((IChapterEditData) this.d.getValue(this, kPropertyArr[2]));
        c1897580zN3.getClass();
        Intrinsics.checkNotNullParameter(videoSmartChapterTypeLIZ, "<set-?>");
        c1897580zN3.LJ = videoSmartChapterTypeLIZ;
        C2274291DtI.LIZIZ(this, false, AFLambdaS408S0000000_49.get$arr$(46), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS933S0100000_49(this, 230));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0198, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
