package X;

import android.app.Activity;
import android.content.Context;
import android.util.Size;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditor;
import com.byted.mgl.merge.service.api.host.BdpGameVideoEditorListener;
import com.byted.mgl.merge.service.api.host.BdpGameVideoService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.thread.ThreadUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807460x1h implements BdpGameVideoService {
    public final IMergeMiniGameVideoEditorDepend a = MiniGameService.inst().getVideoEditorDepend();
    public boolean b;

    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoService
    public final void uploadDouyinVideo(Activity activity, Object appInfo, Object params, UploadDouyinVideoCallback uploadDouyinVideoCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoService
    public final boolean queryVideoFeature(int i) {
        if (i == 241) {
            ThreadUtil.runNotOnUIThread(new Runnable() { // from class: X.0x1g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((MainHostIpcProvider) C485620IuL.LJFF(MainHostIpcProvider.class)).downloadPlugin("com.bytedance.aweme.intertrust.plugin");
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoService
    public final BdpGameVideoEditor getVideoEditor(Context context, String str) {
        this.a.createVEEditor(str);
        if (!this.b) {
            try {
                this.a.initVesdk(context, str);
                this.b = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.bd.se.vi.bdp100", "inves", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return new BdpGameVideoEditor() { // from class: X.0x1i
            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final int run(String str2, BdpGameVideoEditorListener bdpGameVideoEditorListener) {
                return 0;
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final void destroy() {
                this.LIZ.a.destroy();
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final boolean cancel() {
                return this.LIZ.a.cancel();
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final int prepare() {
                return this.LIZ.a.prepare();
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final boolean compile(String str2, Size size, final BdpGameVideoEditorListener bdpGameVideoEditorListener) {
                return this.LIZ.a.compile(str2, size, new IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener() { // from class: X.0x1j
                    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener
                    public final void onCompileDone() {
                        BdpGameVideoEditorListener bdpGameVideoEditorListener2 = bdpGameVideoEditorListener;
                        if (bdpGameVideoEditorListener2 != null) {
                            bdpGameVideoEditorListener2.onCompileDone();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener
                    public final void onProgress(float f) {
                        BdpGameVideoEditorListener bdpGameVideoEditorListener2 = bdpGameVideoEditorListener;
                        if (bdpGameVideoEditorListener2 != null) {
                            bdpGameVideoEditorListener2.onProgress(f);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorListener
                    public final void onCompileError(int i, int i2, float f, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        BdpGameVideoEditorListener bdpGameVideoEditorListener2 = bdpGameVideoEditorListener;
                        if (bdpGameVideoEditorListener2 != null) {
                            bdpGameVideoEditorListener2.onCompileError(i, i2, f, msg);
                        }
                    }
                });
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final int addAudioTrack(String str2, int i, int i2, int i3, int i4) {
                return this.LIZ.a.addAudioTrack(str2, i, i2, i3, i4);
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final int init(String[] strArr, int[] iArr, int[] iArr2, String[] strArr2, float[] fArr) {
                return this.LIZ.a.initVideoEditor(strArr, iArr, iArr2, strArr2, fArr);
            }

            @Override // com.byted.mgl.merge.service.api.host.BdpGameVideoEditor
            public final int addImageSticker(String str2, float f, float f2, float f3, float f4) {
                IMergeMiniGameVideoEditorDepend iMergeMiniGameVideoEditorDepend = this.LIZ.a;
                Intrinsics.checkNotNull(str2);
                return iMergeMiniGameVideoEditorDepend.addImageSticker(str2, f, f2, f3, f4);
            }
        };
    }
}
