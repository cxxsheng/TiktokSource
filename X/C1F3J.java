package X;

import X.InterfaceC706600Rgt;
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

/* renamed from: X.1F3J, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3J<T extends InterfaceC706600Rgt> extends LogicComponent<T> implements InterfaceC706600Rgt {
    public final C694510R5y<C0FQ8> a = new C694510R5y<>();
    public final C694510R5y<C706630Rgw> b;
    public final C694510R5y<Float> c;
    public final C694510R5y<C2301301Evl> d;
    public final C1F3J e;
    public final C694510R5y<C706630Rgw> f;

    @Override // X.InterfaceC706600Rgt
    public final C694510R5y<C706630Rgw> LLZLLIL() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    public C1F3J() {
        C694510R5y<C706630Rgw> c694510R5y = new C694510R5y<>();
        this.b = c694510R5y;
        this.c = new C694510R5y<>();
        this.d = new C694510R5y<>();
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ecommerce.edit.compile.ECommerceCompileComponent");
        this.e = this;
        this.f = c694510R5y;
    }

    @Override // X.InterfaceC706600Rgt
    public final void p00(C706710Rh4 previewParams, C706610Rgu settings) {
        Intrinsics.checkNotNullParameter(previewParams, "previewParams");
        Intrinsics.checkNotNullParameter(settings, "settings");
        final C1F3K c1f3k = new C1F3K();
        Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
        c1f3k.LIZIZ = settings;
        VideoEditorConfigure videoEditorConfigure = new VideoEditorConfigure();
        videoEditorConfigure.LIZ(AFLambdaS348S0000000_50.get$arr$(311));
        C717330RyC c717330RyC = new C717330RyC(videoEditorConfigure);
        c717330RyC.LJJII(null, previewParams, null, this);
        c1f3k.LIZ = c717330RyC;
        c1f3k.LIZJ.add(new C1F3P(this) { // from class: X.0Rh1
            public final /* synthetic */ C1F3J<InterfaceC706600Rgt> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C1F3P
            public final void onComplete(String outputVideoPath) {
                Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
                this.LIZ.b.LJFF(new C706630Rgw(outputVideoPath));
            }
        });
        c1f3k.LJFF.add(new InterfaceC2301481Ew3(this) { // from class: X.1Evu
            public final /* synthetic */ C1F3J<InterfaceC706600Rgt> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301481Ew3
            public final void onProgress(float f) {
                this.LIZ.c.LJFF(Float.valueOf(f));
            }
        });
        c1f3k.LJ.add(new InterfaceC2301461Ew1(this) { // from class: X.1Evn
            public final /* synthetic */ C1F3J<InterfaceC706600Rgt> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301461Ew1
            public final void LIZ(int i, int i2, float f, String str) {
                C694510R5y<C2301301Evl> c694510R5y = this.LIZ.d;
                C2301301Evl c2301301Evl = C2301301Evl.LJ;
                if (c2301301Evl != null) {
                    c2301301Evl.LIZ = i;
                    c2301301Evl.LIZIZ = i2;
                    c2301301Evl.LIZJ = f;
                    c2301301Evl.LIZLLL = str;
                } else {
                    c2301301Evl = new C2301301Evl(i, i2, f, str);
                    C2301301Evl.LJ = c2301301Evl;
                    Intrinsics.checkNotNull(c2301301Evl, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ecommerce.edit.compile.ECommerceCompileInfoEvent");
                }
                c694510R5y.LJFF(c2301301Evl);
            }
        });
        c1f3k.LIZLLL.add(new InterfaceC2301451Ew0(this) { // from class: X.1Evx
            public final /* synthetic */ C1F3J<InterfaceC706600Rgt> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC2301451Ew0
            public final void LIZ(int i, int i2, float f, String str) {
                this.LIZ.a.LJFF(new C0FQ8(i, i2, f, str));
            }
        });
        C717330RyC c717330RyC2 = c1f3k.LIZ;
        if (c717330RyC2 != null) {
            VEListener.VEEditorCompileListener vEEditorCompileListener = new VEListener.VEEditorCompileListener() { // from class: X.1F3L
                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileDone() {
                    C1F3K c1f3k2 = c1f3k;
                    C706610Rgu c706610Rgu = c1f3k2.LIZIZ;
                    if (c706610Rgu == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                        c706610Rgu = null;
                    }
                    String str = c706610Rgu.LJ;
                    if (!c1f3k2.LJII.get()) {
                        Iterator<C1F3P> it = c1f3k2.LIZJ.iterator();
                        while (it.hasNext()) {
                            it.next().onComplete(str);
                        }
                    }
                    c1f3k.LIZ();
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileProgress(float f) {
                    C1F3K c1f3k2 = c1f3k;
                    if (!c1f3k2.LJII.get()) {
                        Iterator<InterfaceC2301481Ew3> it = c1f3k2.LJFF.iterator();
                        while (it.hasNext()) {
                            it.next().onProgress(f);
                        }
                    }
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileError(int i, int i2, float f, String str) {
                    C1F3K c1f3k2 = c1f3k;
                    if (!c1f3k2.LJII.get()) {
                        Iterator<InterfaceC2301451Ew0> it = c1f3k2.LIZLLL.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(i, i2, f, str);
                        }
                    }
                    c1f3k.LIZ();
                }
            };
            c717330RyC2.LJJ().LJJJI(new VECommonCallback() { // from class: X.1F3M
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    C1F3K c1f3k2 = c1f3k;
                    if (!c1f3k2.LJII.get()) {
                        Iterator<InterfaceC2301461Ew1> it = c1f3k2.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(i, i2, f, str);
                        }
                    }
                }
            });
            c717330RyC2.LJJ().LJJJLZIJ(new InterfaceC1114790f0U() { // from class: X.1F3N
                @Override // X.InterfaceC1114790f0U
                public final void onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                    C1F3K c1f3k2 = c1f3k;
                    Intrinsics.checkNotNull(bArr);
                    if (!c1f3k2.LJII.get()) {
                        Iterator<C1F3O> it = c1f3k2.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(bArr);
                        }
                    }
                }
            });
            C0S1H c0s1hLJJ = c717330RyC2.LJJ();
            C706610Rgu c706610Rgu = c1f3k.LIZIZ;
            if (c706610Rgu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                c706610Rgu = null;
            }
            String str = c706610Rgu.LJ;
            C706610Rgu c706610Rgu2 = c1f3k.LIZIZ;
            if (c706610Rgu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("compileSettings");
                c706610Rgu2 = null;
            }
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
            c706610Rgu2.getClass();
            builder.setGopSize(35);
            builder.setVideoRes(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
            builder.setResizeMode(c706610Rgu2.LIZ);
            builder.setSupportHwEnc(true);
            builder.setBps(c706610Rgu2.LIZJ);
            builder.setEncodeProfile(c706610Rgu2.LIZLLL);
            builder.setFps(c706610Rgu2.LIZIZ);
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "with(...)");
            c0s1hLJJ.LJLLILLLL(str, null, vEVideoEncodeSettingsBuild, vEEditorCompileListener);
            return;
        }
        this.a.LJFF(new C0FQ8(-2, -4, 0.0f, null));
    }
}
