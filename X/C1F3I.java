package X;

import X.InterfaceC431250Goq;
import com.bytedance.als.LogicComponent;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F3I, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3I<T extends InterfaceC431250Goq> extends LogicComponent<T> implements InterfaceC431250Goq {
    public final C694510R5y<C706660Rgz> a;
    public final C694510R5y<C431260Gor> b;
    public final C694510R5y<Float> c;
    public final C694510R5y<C2301331Evo> d;
    public final C1F3I e;
    public final C694510R5y<C431260Gor> f;
    public final C694510R5y<C706660Rgz> g;

    @Override // X.InterfaceC431250Goq
    public final C694510R5y<C431260Gor> LLZLLIL() {
        return this.f;
    }

    @Override // X.InterfaceC431250Goq
    public final C694510R5y<C706660Rgz> W5() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    public C1F3I() {
        C694510R5y<C706660Rgz> c694510R5y = new C694510R5y<>();
        this.a = c694510R5y;
        C694510R5y<C431260Gor> c694510R5y2 = new C694510R5y<>();
        this.b = c694510R5y2;
        this.c = new C694510R5y<>();
        this.d = new C694510R5y<>();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ecommerce.im.edit.compile.ECommerceIMCompileComponent");
        this.e = this;
        this.f = c694510R5y2;
        this.g = c694510R5y;
    }

    @Override // X.InterfaceC431250Goq
    public final void qu(C706720Rh5 previewParams, C431240Gop settings) {
        Intrinsics.checkNotNullParameter(previewParams, "previewParams");
        Intrinsics.checkNotNullParameter(settings, "settings");
        final C1F3E c1f3e = new C1F3E();
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        c1f3e.LIZIZ = settings;
        VideoEditorConfigure videoEditorConfigure = new VideoEditorConfigure();
        videoEditorConfigure.LIZ(AFLambdaS348S0000000_50.get$arr$(312));
        C717380RyH c717380RyH = new C717380RyH(videoEditorConfigure);
        int iLJJII = c717380RyH.LJJII(null, previewParams, null, this);
        c1f3e.LIZ = c717380RyH;
        if (iLJJII == 0) {
            iLJJII = 0;
        }
        if (iLJJII != 0) {
            this.a.LJFF(new C706660Rgz(-1, iLJJII, 0.0f, null));
            return;
        }
        c1f3e.LIZJ.add(new InterfaceC2301511Ew6(this) { // from class: X.1Evw
            public final /* synthetic */ C1F3I<InterfaceC431250Goq> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301511Ew6
            public final void onComplete(String outputVideoPath) {
                Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
                this.LIZ.b.LJFF(new C431260Gor(outputVideoPath));
            }
        });
        c1f3e.LJFF.add(new InterfaceC2301501Ew5(this) { // from class: X.1Evv
            public final /* synthetic */ C1F3I<InterfaceC431250Goq> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301501Ew5
            public final void onProgress(float f) {
                this.LIZ.c.LJFF(Float.valueOf(f));
            }
        });
        c1f3e.LJ.add(new InterfaceC2301491Ew4(this) { // from class: X.1Evp
            public final /* synthetic */ C1F3I<InterfaceC431250Goq> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301491Ew4
            public final void LIZ(int i, int i2, float f, String str) {
                C694510R5y<C2301331Evo> c694510R5y = this.LIZ.d;
                C2301331Evo c2301331Evo = C2301331Evo.LJ;
                if (c2301331Evo != null) {
                    c2301331Evo.LIZ = i;
                    c2301331Evo.LIZIZ = i2;
                    c2301331Evo.LIZJ = f;
                    c2301331Evo.LIZLLL = str;
                } else {
                    c2301331Evo = new C2301331Evo(i, i2, f, str);
                    C2301331Evo.LJ = c2301331Evo;
                    Intrinsics.checkNotNull(c2301331Evo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ecommerce.im.edit.compile.ECommerceIMCompileInfoEvent");
                }
                c694510R5y.LJFF(c2301331Evo);
            }
        });
        c1f3e.LIZLLL.add(new InterfaceC2301531Ew8(this) { // from class: X.0Rh3
            public final /* synthetic */ C1F3I<InterfaceC431250Goq> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301531Ew8
            public final void LIZ(int i, int i2, float f, String str) {
                this.LIZ.a.LJFF(new C706660Rgz(i, i2, f, str));
            }
        });
        C717380RyH c717380RyH2 = c1f3e.LIZ;
        if (c717380RyH2 != null) {
            VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: X.1F3D
                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileDone() {
                    C1F3E c1f3e2 = c1f3e;
                    C431240Gop c431240Gop = c1f3e2.LIZIZ;
                    if (c431240Gop == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                        c431240Gop = null;
                    }
                    String str = c431240Gop.LJ;
                    if (!c1f3e2.LJII.get()) {
                        Iterator<InterfaceC2301511Ew6> it = c1f3e2.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().onComplete(str);
                        }
                    }
                    c1f3e.LIZ();
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileProgress(float f) {
                    C1F3E c1f3e2 = c1f3e;
                    if (!c1f3e2.LJII.get()) {
                        Iterator<InterfaceC2301501Ew5> it = c1f3e2.LJFF.iterator();
                        while (it.hasNext()) {
                            it.next().onProgress(f);
                        }
                    }
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileError(int i, int i2, float f, String str) {
                    C1F3E c1f3e2 = c1f3e;
                    if (!c1f3e2.LJII.get()) {
                        Iterator<InterfaceC2301531Ew8> it = c1f3e2.LIZLLL.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(i, i2, f, str);
                        }
                    }
                    c1f3e.LIZ();
                }
            };
            c717380RyH2.LJJ().LJJJI(new VECommonCallback() { // from class: X.1F3H
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    C1F3E c1f3e2 = c1f3e;
                    if (!c1f3e2.LJII.get()) {
                        Iterator<InterfaceC2301491Ew4> it = c1f3e2.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(i, i2, f, str);
                        }
                    }
                }
            });
            c717380RyH2.LJJ().LJJJLZIJ(new InterfaceC1114790f0U() { // from class: X.1F3G
                @Override // X.InterfaceC1114790f0U
                public final void onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                    C1F3E c1f3e2 = c1f3e;
                    Intrinsics.checkNotNull(bArr);
                    if (!c1f3e2.LJII.get()) {
                        Iterator<C1F3F> it = c1f3e2.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(bArr);
                        }
                    }
                }
            });
            C0S1H c0s1hLJJ = c717380RyH2.LJJ();
            C431240Gop c431240Gop = c1f3e.LIZIZ;
            if (c431240Gop == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                c431240Gop = null;
            }
            String str = c431240Gop.LJ;
            C431240Gop c431240Gop2 = c1f3e.LIZIZ;
            if (c431240Gop2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                c431240Gop2 = null;
            }
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            c431240Gop2.getClass();
            builder.setGopSize(35);
            builder.setVideoRes(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
            builder.setResizeMode(c431240Gop2.LIZ);
            builder.setSupportHwEnc(true);
            builder.setBps(c431240Gop2.LIZJ);
            builder.setEncodeProfile(c431240Gop2.LIZLLL);
            builder.setFps(c431240Gop2.LIZIZ);
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "with(...)");
            c0s1hLJJ.LJLLILLLL(str, null, vEVideoEncodeSettingsBuild, vEEditorCompileListener);
            return;
        }
        this.a.LJFF(new C706660Rgz(-2, -4, 0.0f, null));
    }
}
