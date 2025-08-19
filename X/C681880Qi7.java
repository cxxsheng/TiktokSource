package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.recorder.dockbar.v2.InjectHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qi7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681880Qi7 extends AbstractC687310Qqs implements InterfaceC1363420lTV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final InterfaceC681900Qi9 b;
    public View c;
    public ViewStub d;
    public InjectHelper e;
    public FrameLayout f;
    public boolean g;
    public int h;
    public final C680160QfL i;

    @Override // X.AbstractC687310Qqs
    public final String getTag() {
        return "TextRecorderScene";
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) {
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC687310Qqs
    public final void hide() {
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.b;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZIZ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681880Qi7.class, "newBottomTabRootApi", "getNewBottomTabRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04f0 A[PHI: r3 r5
      0x04f0: PHI (r3v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r3v2 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r3v13 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:312:0x04ec, B:136:0x023a] A[DONT_GENERATE, DONT_INLINE]
      0x04f0: PHI (r5v4 int) = (r5v3 int), (r5v15 int) binds: [B:312:0x04ec, B:136:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04f5 A[PHI: r3 r5 r10
      0x04f5: PHI (r3v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r3v3 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r3v12 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:315:0x04f1, B:139:0x0244] A[DONT_GENERATE, DONT_INLINE]
      0x04f5: PHI (r5v5 int) = (r5v4 int), (r5v14 int) binds: [B:315:0x04f1, B:139:0x0244] A[DONT_GENERATE, DONT_INLINE]
      0x04f5: PHI (r10v3 int) = (r10v2 int), (r10v11 int) binds: [B:315:0x04f1, B:139:0x0244] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04fa A[PHI: r3 r4 r5 r10
      0x04fa: PHI (r3v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r3v4 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r3v11 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:318:0x04f6, B:142:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x04fa: PHI (r4v6 int) = (r4v5 int), (r4v23 int) binds: [B:318:0x04f6, B:142:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x04fa: PHI (r5v6 int) = (r5v5 int), (r5v13 int) binds: [B:318:0x04f6, B:142:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x04fa: PHI (r10v4 int) = (r10v3 int), (r10v10 int) binds: [B:318:0x04f6, B:142:0x024e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04ff A[PHI: r3 r4 r5 r9 r10
      0x04ff: PHI (r3v6 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r3v5 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r3v10 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:321:0x04fb, B:145:0x0258] A[DONT_GENERATE, DONT_INLINE]
      0x04ff: PHI (r4v7 int) = (r4v6 int), (r4v22 int) binds: [B:321:0x04fb, B:145:0x0258] A[DONT_GENERATE, DONT_INLINE]
      0x04ff: PHI (r5v7 int) = (r5v6 int), (r5v12 int) binds: [B:321:0x04fb, B:145:0x0258] A[DONT_GENERATE, DONT_INLINE]
      0x04ff: PHI (r9v2 int) = (r9v1 int), (r9v6 int) binds: [B:321:0x04fb, B:145:0x0258] A[DONT_GENERATE, DONT_INLINE]
      0x04ff: PHI (r10v5 int) = (r10v4 int), (r10v9 int) binds: [B:321:0x04fb, B:145:0x0258] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0504 A[PHI: r1 r3 r4 r5 r9 r10
      0x0504: PHI (r1v23 int) = (r1v22 int), (r1v27 int) binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r3v7 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl) = 
      (r3v6 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
      (r3v9 com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl)
     binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r4v8 int) = (r4v7 int), (r4v21 int) binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r5v8 int) = (r5v7 int), (r5v11 int) binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r9v3 int) = (r9v2 int), (r9v5 int) binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r10v6 int) = (r10v5 int), (r10v8 int) binds: [B:324:0x0500, B:148:0x0262] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x058e  */
    /* JADX WARN: Type inference failed for: r0v174, types: [T, kotlin.Unit] */
    @Override // X.AbstractC687310Qqs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C681880Qi7.show():void");
    }

    public C681880Qi7(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = null;
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
    }

    @Override // X.AbstractC687310Qqs, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e88, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wwf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
