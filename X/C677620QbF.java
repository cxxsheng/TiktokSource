package X;

import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677620QbF {
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0Rh6] */
    public static final C706730Rh6 LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        final String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "";
        }
        final float[] fArr = new float[list.size()];
        final int[] iArr = new int[list.size()];
        final int[] iArr2 = new int[list.size()];
        final int[] iArr3 = new int[list.size()];
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MediaModel mediaModel = (MediaModel) obj;
            String relativePath = mediaModel.getRelativePath();
            Intrinsics.checkNotNullExpressionValue(relativePath, "getRelativePath(...)");
            strArr[i2] = relativePath;
            fArr[i2] = 1.0f;
            iArr[i2] = 0;
            iArr2[i2] = mediaModel.getStartTime();
            iArr3[i2] = mediaModel.getEndTime();
            i2 = i3;
        }
        return new InterfaceC714950RuM(strArr, fArr, iArr, iArr2, iArr3) { // from class: X.0Rh6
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
            public boolean f2090m;

            @Override // X.InterfaceC714950RuM
            public final double getDbRange() {
                return 0.0d;
            }

            @Override // X.InterfaceC714950RuM
            public final long getEditorHandler() {
                return 0L;
            }

            @Override // X.InterfaceC714950RuM
            public final boolean getEnableAutoStart() {
                return false;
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
            public final int getFps() {
                return this.h;
            }

            @Override // X.InterfaceC714950RuM
            public final boolean getLoadMixImageOptimizeByVEUserConfig() {
                return this.f2090m;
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
                this.f2090m = true;
            }

            {
                Intrinsics.checkNotNullParameter(strArr, "videoPaths");
                Intrinsics.checkNotNullParameter(fArr, "speedArray");
                Intrinsics.checkNotNullParameter(iArr, "rotateArray");
                Intrinsics.checkNotNullParameter(iArr2, "vTrimIn");
                Intrinsics.checkNotNullParameter(iArr3, "vTrimOut");
                this.a = strArr;
                this.b = null;
                this.c = fArr;
                this.d = iArr;
                this.e = iArr2;
                this.f = iArr3;
                String path = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C704300RdB.LIZIZ()), "edit").getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                this.g = path;
                this.h = 30;
                this.i = 576;
                this.j = 1024;
                this.k = OpenOptimizeTakePhotoMaxW.OPTION_W;
                this.l = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
        };
    }
}
