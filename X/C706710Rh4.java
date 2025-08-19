package X;

import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706710Rh4 implements InterfaceC714950RuM {
    public final String[] a;
    public final String[] b;
    public final float[] c;
    public final int[] d;
    public final int[] e;
    public final int[] f;
    public final String g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2088m;
    public boolean n;
    public MultiEditVideoStatusRecordData o;

    @Override // X.InterfaceC714950RuM
    public final double getDbRange() {
        return 0.0d;
    }

    @Override // X.InterfaceC714950RuM
    public final long getEditorHandler() {
        return 0L;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getInterceptAutoPlay() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getLoadImageOptimizeByVEUserConfig() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final MultiSegmentPropExtra getMultiSegmentPropInfo() {
        return null;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getNeedTemplateExtra() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getNeedVEUserConfig() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getUseVEPublic() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final IAudioEffectParam getVeAudioEffectParam() {
        return null;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean isCanvasVEEditorType() {
        return false;
    }

    @Override // X.InterfaceC714950RuM
    public final String[] getAudioPaths() {
        return this.b;
    }

    @Override // X.InterfaceC714950RuM
    public final int getCanvasHeight() {
        return this.j;
    }

    @Override // X.InterfaceC714950RuM
    public final int getCanvasWidth() {
        return this.i;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getEnableAutoStart() {
        return this.f2088m;
    }

    @Override // X.InterfaceC714950RuM
    public final int getFps() {
        return this.h;
    }

    @Override // X.InterfaceC714950RuM
    public final boolean getLoadMixImageOptimizeByVEUserConfig() {
        return this.n;
    }

    @Override // X.InterfaceC714950RuM
    public final int getPreviewHeight() {
        return this.l;
    }

    @Override // X.InterfaceC714950RuM
    public final int getPreviewWidth() {
        return this.k;
    }

    @Override // X.InterfaceC714950RuM
    public final int[] getRotateArray() {
        return this.d;
    }

    @Override // X.InterfaceC714950RuM
    public final float[] getSpeedArray() {
        return this.c;
    }

    @Override // X.InterfaceC714950RuM
    public final int[] getVTrimIn() {
        return this.e;
    }

    @Override // X.InterfaceC714950RuM
    public final int[] getVTrimOut() {
        return this.f;
    }

    @Override // X.InterfaceC714950RuM
    public final String[] getVideoPaths() {
        return this.a;
    }

    @Override // X.InterfaceC714950RuM
    public final String getWorkspace() {
        return this.g;
    }

    @Override // X.InterfaceC714950RuM
    public final void setLoadMixImageOptimizeByVEUserConfig(boolean z) {
        this.n = true;
    }

    public C706710Rh4(String[] videoPaths, String[] strArr, float[] speedArray, int[] rotateArray, int[] vTrimIn, int[] vTrimOut) {
        Intrinsics.checkNotNullParameter(videoPaths, "videoPaths");
        Intrinsics.checkNotNullParameter(speedArray, "speedArray");
        Intrinsics.checkNotNullParameter(rotateArray, "rotateArray");
        Intrinsics.checkNotNullParameter(vTrimIn, "vTrimIn");
        Intrinsics.checkNotNullParameter(vTrimOut, "vTrimOut");
        this.a = videoPaths;
        this.b = strArr;
        this.c = speedArray;
        this.d = rotateArray;
        this.e = vTrimIn;
        this.f = vTrimOut;
        String path = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C704300RdB.LIZIZ()), "edit").getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        this.g = path;
        this.h = 30;
        this.i = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.j = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.k = OpenOptimizeTakePhotoMaxW.OPTION_W;
        this.l = OpenOptimizeTakePhotoMaxH.OPTION_H;
        this.f2088m = true;
    }
}
