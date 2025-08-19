package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInputView;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0zMD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897060zMD extends AbstractC770800U5j implements InterfaceC1897080zMF {
    public static final /* synthetic */ KProperty<Object>[] d;
    public ChapterInputView b;
    public final C680150QfK c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1897060zMD.class, "chapterEditApiComponent", "getChapterEditApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/edit/ChapterEditApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1897080zMF
    public final void l8(ChapterDetail chapterDetail) {
        Intrinsics.checkNotNullParameter(chapterDetail, "chapterDetail");
        ChapterInputView chapterInputView = this.b;
        if (chapterInputView != null) {
            chapterInputView.l8(chapterDetail);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897060zMD(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = C680170QfM.LIZ(this.a, InterfaceC1897690zNE.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ChapterInputView chapterInputView = (ChapterInputView) findViewById(R.id.dcy);
        this.b = chapterInputView;
        if (chapterInputView != null) {
            ObjectContainer diContainer = this.a;
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            chapterInputView.d = (InterfaceC1897500zMv) diContainer.LJII(null, InterfaceC1897500zMv.class);
            chapterInputView.c = (InterfaceC1897460zMr) diContainer.LJII(null, InterfaceC1897460zMr.class);
            chapterInputView.e = (ChapterMob) diContainer.LJII(null, ChapterMob.class);
            chapterInputView.h = (C1897580zN3) diContainer.LJII(null, C1897580zN3.class);
            chapterInputView.i = (InterfaceC548100LUv) diContainer.LJII(null, InterfaceC548100LUv.class);
        }
        ChapterInputView chapterInputView2 = this.b;
        if (chapterInputView2 != null) {
            ((InterfaceC1897690zNE) this.c.getValue(this, d[0])).f30(chapterInputView2);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0194, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
