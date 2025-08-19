package X;

import android.graphics.Bitmap;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiMediaController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.asve.recorder.audio.IAudioController;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.listener.VEGetFrameCallback;
import com.ss.android.vesdk.listener.VERetCallback;
import java.util.HashMap;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759720vmh {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ULl] */
    public static final int LIZLLL(IVERecorderBusiness iVERecorderBusiness, IAudioController audioController, TokenCert tokenCert, boolean z, final Function1 function1) {
        Intrinsics.checkNotNullParameter(iVERecorderBusiness, "<this>");
        Intrinsics.checkNotNullParameter(audioController, "audioController");
        if (z) {
            audioController.LJ(tokenCert);
        }
        return iVERecorderBusiness.getRecordControl().LJJJJLI(new VERetCallback() { // from class: X.0ULl
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ULk] */
    public static final int LIZJ(IVERecorderBusiness iVERecorderBusiness, C1760450vns veRecordSettings, IAudioController audioController, boolean z, final Function1 function1) {
        Intrinsics.checkNotNullParameter(iVERecorderBusiness, "<this>");
        Intrinsics.checkNotNullParameter(veRecordSettings, "veRecordSettings");
        Intrinsics.checkNotNullParameter(audioController, "audioController");
        if (z) {
            audioController.startAudioCapture();
        }
        return iVERecorderBusiness.getRecordControl().LJJJJ(veRecordSettings, new VERetCallback() { // from class: X.0ULk
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        });
    }

    public static final C1759690vme LIZIZ(boolean z, boolean z2, BizApiMediaController bizApiMediaController, int i, TEFrameSizei tEFrameSizei, boolean z3, boolean z4) {
        VEGetFrameSettings.VEGetFrameType vEGetFrameType;
        C1759690vme c1759690vme = new C1759690vme();
        VEGetFrameSettings vEGetFrameSettings = c1759690vme.LIZ;
        vEGetFrameSettings.LJIILL = z;
        if (z2) {
            vEGetFrameType = VEGetFrameSettings.VEGetFrameType.HD_GET_FRAME_MODE;
        } else {
            vEGetFrameType = VEGetFrameSettings.VEGetFrameType.NORMAL_GET_FRAME_MODE;
        }
        vEGetFrameSettings.LIZ = vEGetFrameType;
        vEGetFrameSettings.LJI = VEGetFrameSettings.VEGetFrameFitMode.CENTER_CROP;
        VESize vESizeLJJLIL = bizApiMediaController.LJJLIL(i, tEFrameSizei.a, tEFrameSizei.b);
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vme.LIZ;
        vEGetFrameSettings2.LIZIZ = vESizeLJJLIL;
        vEGetFrameSettings2.LJIL = z3;
        vEGetFrameSettings2.LJIILJJIL = i;
        if (z4) {
            vEGetFrameSettings2.LIZLLL = true;
        }
        return c1759690vme;
    }

    public static final void LIZ(final BizApiMediaController bizApiMediaController, TEFrameSizei tEFrameSizei, final boolean z, final boolean z2, final boolean z3, final boolean z4, final Function2<? super VEFrame, ? super Integer, Unit> function2, final Function2<? super Bitmap, ? super Integer, Unit> function22, final InterfaceC1759540vmP interfaceC1759540vmP, final Function0<Unit> function0, final boolean z5, final Function0<Unit> function02, int i) {
        if (z) {
            C1759690vme c1759690vmeLIZIZ = LIZIZ(z2, z4, bizApiMediaController, i, tEFrameSizei, z5, z3);
            VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType = VEGetFrameSettings.VEGetFrameEffectType.NO_EFFECT;
            VEGetFrameSettings vEGetFrameSettings = c1759690vmeLIZIZ.LIZ;
            vEGetFrameSettings.LJ = vEGetFrameEffectType;
            vEGetFrameSettings.LJFF = false;
            if (z3) {
                c1759690vmeLIZIZ.LIZ.LIZJ = bizApiMediaController.LJJLIL(i, tEFrameSizei.a, tEFrameSizei.b);
            }
            C705580RfF.LIZ.logD("VEBusinessApi 开始抽原始帧");
            bizApiMediaController.LIZ.getPreviewControl().LJJIJIIJIL(c1759690vmeLIZIZ.LIZ, new VEGetFrameCallback(bizApiMediaController, function2, interfaceC1759540vmP) { // from class: X.0vmQ
                public final /* synthetic */ Function2<VEFrame, Integer, Unit> LIZ;
                public final /* synthetic */ InterfaceC1759540vmP LIZIZ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZ = function2;
                    this.LIZIZ = interfaceC1759540vmP;
                }

                @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
                public final void onGetFrame(VEFrame vEFrame, int i2) {
                    if (vEFrame != null) {
                        Function2<VEFrame, Integer, Unit> function23 = this.LIZ;
                        InterfaceC1759540vmP interfaceC1759540vmP2 = this.LIZIZ;
                        C705580RfF.LIZ.logD("VEBusinessApi internalTakePhoto 抽原始帧成功");
                        if (function23 != null) {
                            function23.invoke(vEFrame, Integer.valueOf(i2));
                        }
                        if (interfaceC1759540vmP2 != null) {
                            HashMap<String, String> metaData = vEFrame.getMetaData();
                            Intrinsics.checkNotNullExpressionValue(metaData, "getMetaData(...)");
                            interfaceC1759540vmP2.LIZ(metaData);
                            return;
                        }
                        return;
                    }
                    Function2<VEFrame, Integer, Unit> function24 = this.LIZ;
                    C705580RfF.LIZ.logD("VEBusinessApi internalTakePhoto 抽原始帧失败");
                    if (function24 == null) {
                        return;
                    }
                    function24.invoke(null, Integer.valueOf(i2));
                }
            });
        }
        C1759690vme c1759690vmeLIZIZ2 = LIZIZ(z2, z4, bizApiMediaController, i, tEFrameSizei, z5, z3);
        VEGetFrameSettings.VEGetFrameEffectType vEGetFrameEffectType2 = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        VEGetFrameSettings vEGetFrameSettings2 = c1759690vmeLIZIZ2.LIZ;
        vEGetFrameSettings2.LJ = vEGetFrameEffectType2;
        vEGetFrameSettings2.LJFF = true;
        if (z3) {
            c1759690vmeLIZIZ2.LIZ.LIZJ = bizApiMediaController.LJJLIL(i, tEFrameSizei.a, tEFrameSizei.b);
        }
        C705580RfF.LIZ.logD("VEBusinessApi 开始抽特效帧");
        final String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable());
        bizApiMediaController.LIZ.getPreviewControl().LJJIJIIJIL(c1759690vmeLIZIZ2.LIZ, new VEGetFrameCallback(bizApiMediaController, z, z2, z3, z4, z5, strStackTraceToString, function02, function22, function0, interfaceC1759540vmP) { // from class: X.0vmR
            public final /* synthetic */ boolean LIZ;
            public final /* synthetic */ boolean LIZIZ;
            public final /* synthetic */ boolean LIZJ;
            public final /* synthetic */ boolean LIZLLL;
            public final /* synthetic */ boolean LJ;
            public final /* synthetic */ String LJFF;
            public final /* synthetic */ Function0<Unit> LJI;
            public final /* synthetic */ Function2<Bitmap, Integer, Unit> LJII;
            public final /* synthetic */ Function0<Unit> LJIIIIZZ;
            public final /* synthetic */ InterfaceC1759540vmP LJIIIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = z;
                this.LIZIZ = z2;
                this.LIZJ = z3;
                this.LIZLLL = z4;
                this.LJ = z5;
                this.LJFF = strStackTraceToString;
                this.LJI = function02;
                this.LJII = function22;
                this.LJIIIIZZ = function0;
                this.LJIIIZ = interfaceC1759540vmP;
            }

            @Override // com.ss.android.vesdk.listener.VEGetFrameCallback
            public final void onGetFrame(VEFrame vEFrame, int i2) {
                if (vEFrame != null) {
                    boolean z6 = this.LIZ;
                    boolean z7 = this.LIZIZ;
                    boolean z8 = this.LIZJ;
                    boolean z9 = this.LIZLLL;
                    boolean z10 = this.LJ;
                    String str = this.LJFF;
                    Function0<Unit> function03 = this.LJI;
                    Function2<Bitmap, Integer, Unit> function23 = this.LJII;
                    Function0<Unit> function04 = this.LJIIIIZZ;
                    InterfaceC1759540vmP interfaceC1759540vmP2 = this.LJIIIZ;
                    C705580RfF c705580RfF = C705580RfF.LIZ;
                    c705580RfF.logD("VEBusinessApi internalTakePhoto 抽特效帧成功");
                    Bitmap bitmap = vEFrame.toBitmap();
                    if (bitmap == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("VEBusinessApi ");
                        sb.append(z6);
                        sb.append(", ");
                        sb.append(z7);
                        sb.append(", ");
                        sb.append(z8);
                        sb.append(", ");
                        sb.append(z9);
                        sb.append(", ");
                        sb.append(z10);
                        sb.append(", \n ");
                        sb.append(str);
                        c705580RfF.logE(StringBuilderCache.release(sb));
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                    function23.invoke(bitmap, Integer.valueOf(i2));
                    if (function04 != null) {
                        function04.invoke();
                    }
                    if (interfaceC1759540vmP2 != null) {
                        HashMap<String, String> metaData = vEFrame.getMetaData();
                        Intrinsics.checkNotNullExpressionValue(metaData, "getMetaData(...)");
                        interfaceC1759540vmP2.LIZ(metaData);
                        return;
                    }
                    return;
                }
                Function2<Bitmap, Integer, Unit> function24 = this.LJII;
                C705580RfF.LIZ.logD("VEBusinessApi internalTakePhoto 抽特效帧失败");
                function24.invoke(null, Integer.valueOf(i2));
            }
        });
    }
}
