package X;

import Y.AObjectS303S0100000_12;
import android.content.Context;
import android.util.Size;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IVESdkServiceForMiniApp;
import com.ss.android.ugc.aweme.services.external.IVideoEditorListener;

/* renamed from: X.0Jct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500280Jct implements IMergeMiniGameVideoEditorDepend {
    public IVESdkServiceForMiniApp LIZ;

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final boolean cancel() {
        this.LIZ.cancel();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final void destroy() {
        this.LIZ.destroy();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final int prepare() {
        return this.LIZ.prepare();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final void createVEEditor(String str) {
        this.LIZ = IExternalService.Companion.getOrDefault().veSdkServiceForMiniApp(str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final void initVesdk(Context context, String str) {
        this.LIZ.initVesdk(context, str);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final boolean compile(String str, Size size, final IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener iMiniGameVideoEditorListener) {
        return this.LIZ.compile(str, size, new IVideoEditorListener() { // from class: X.0Jcu
            @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
            public final void onCompileDone() {
                IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener iMiniGameVideoEditorListener2 = iMiniGameVideoEditorListener;
                if (iMiniGameVideoEditorListener2 != null) {
                    iMiniGameVideoEditorListener2.onCompileDone();
                }
                IVESdkServiceForMiniApp iVESdkServiceForMiniApp = this.LIZIZ.LIZ;
                if (iVESdkServiceForMiniApp != null) {
                    iVESdkServiceForMiniApp.destroy();
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
            public final void onProgress(float f) {
                IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener iMiniGameVideoEditorListener2 = iMiniGameVideoEditorListener;
                if (iMiniGameVideoEditorListener2 != null) {
                    iMiniGameVideoEditorListener2.onProgress(f);
                }
            }

            @Override // com.ss.android.ugc.aweme.services.external.IVideoEditorListener
            public final void onCompileError(int i, int i2, float f, String str2) {
                IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener iMiniGameVideoEditorListener2 = iMiniGameVideoEditorListener;
                if (iMiniGameVideoEditorListener2 != null) {
                    iMiniGameVideoEditorListener2.onCompileError(i, i2, f, str2);
                }
                IVESdkServiceForMiniApp iVESdkServiceForMiniApp = this.LIZIZ.LIZ;
                if (iVESdkServiceForMiniApp != null) {
                    iVESdkServiceForMiniApp.destroy();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final void createVEEditor(Context context, String str, IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorCreator iMiniGameVideoEditorCreator) {
        AsyncService asyncServiceFrom = AsyncService.from(IExternalService.class);
        asyncServiceFrom.withDialog(context);
        asyncServiceFrom.execute(new AObjectS303S0100000_12(iMiniGameVideoEditorCreator, 17));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final int addAudioTrack(String str, int i, int i2, int i3, int i4) {
        return this.LIZ.addAudioTrack(str, i, i2, i3, i4);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final int addImageSticker(String str, float f, float f2, float f3, float f4) {
        return this.LIZ.addImageSticker(str, f, f2, f3, f4);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend
    public final int initVideoEditor(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr) {
        return this.LIZ.init(strArr, iArr, iArr2, strArr2, fArr);
    }
}
