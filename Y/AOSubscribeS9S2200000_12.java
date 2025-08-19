package Y;

import X.C540660L2f;
import X.C542750LAg;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.share.DownloadImageAndMusicHelper;
import com.ss.android.ugc.aweme.infoSticker.customsticker.EditPreviewStickerViewModel;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S0002000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS9S2200000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS9S2200000_12 aOSubscribeS9S2200000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SPILoadTask sPILoadTaskLoadService = Hive.INSTANCE.loadService(IExternalService.class);
        final DownloadImageAndMusicHelper downloadImageAndMusicHelper = (DownloadImageAndMusicHelper) aOSubscribeS9S2200000_12.l2;
        final String str = aOSubscribeS9S2200000_12.s0;
        final String str2 = aOSubscribeS9S2200000_12.s1;
        final Function1 function1 = (Function1) aOSubscribeS9S2200000_12.l3;
        sPILoadTaskLoadService.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0KtI
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str3) {
                final DownloadImageAndMusicHelper downloadImageAndMusicHelper2 = downloadImageAndMusicHelper;
                Activity activity = downloadImageAndMusicHelper2.LIZ;
                final String str4 = str;
                final String str5 = str2;
                final ObservableEmitter<String> observableEmitter = it;
                final Function1<Float, Unit> function12 = function1;
                ((IExternalService) obj).asyncService(activity, "", new IExternalService.ServiceLoadCallback() { // from class: X.0KtJ
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Long lValueOf;
                        Intrinsics.checkNotNullParameter(service, "service");
                        C20726415wp c20726415wp = C20726415wp.LIZIZ;
                        ToolsLogUtil.i(c20726415wp, "[onLoad]");
                        if (FileUtils.LIZ(str4) && FileUtils.LIZ(str5) && !downloadImageAndMusicHelper2.LJIIIIZZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(downloadImageAndMusicHelper2.LIZJ);
                            sb.append(File.separator);
                            sb.append(downloadImageAndMusicHelper2.LJ);
                            final String strRelease = StringBuilderCache.release(sb);
                            if (FileUtils.LIZ(strRelease)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease));
                            }
                            IStoryService iStoryServiceStoryService = service.uiService().storyService();
                            Activity activity2 = downloadImageAndMusicHelper2.LIZ;
                            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity2;
                            String str6 = str4;
                            String str7 = str5;
                            if (downloadImageAndMusicHelper2.LIZIZ.getMusic() != null) {
                                lValueOf = Long.valueOf(r0.getDuration());
                            } else {
                                lValueOf = null;
                            }
                            long jMin = Math.min(C0G0D.LJII(lValueOf) * 1000, 30000);
                            final Function1<Float, Unit> function13 = function12;
                            final DownloadImageAndMusicHelper downloadImageAndMusicHelper3 = downloadImageAndMusicHelper2;
                            final ObservableEmitter<String> observableEmitter2 = observableEmitter;
                            iStoryServiceStoryService.convertImgToMp4(activity2, lifecycleOwner, str6, str7, jMin, strRelease, new IStoryService.OnMuxImgToMp4Callback() { // from class: X.0KtK
                                @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService.OnMuxImgToMp4Callback
                                public final void onProgress(float f) {
                                    function13.invoke(Float.valueOf(f / 2.0f));
                                }

                                @Override // com.ss.android.ugc.aweme.services.external.ui.IStoryService.OnMuxImgToMp4Callback
                                public final void onFinish(boolean z, int i, String str8) {
                                    C20726415wp c20726415wp2 = C20726415wp.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[convertImgToMp4] success:");
                                    sb2.append(z);
                                    sb2.append(" canceled:");
                                    sb2.append(downloadImageAndMusicHelper3.LJIIIIZZ);
                                    sb2.append(" errorCode");
                                    sb2.append(i);
                                    sb2.append(" errorMsg:");
                                    sb2.append(str8);
                                    ToolsLogUtil.i(c20726415wp2, StringBuilderCache.release(sb2));
                                    if (z && !downloadImageAndMusicHelper3.LJIIIIZZ) {
                                        observableEmitter2.onNext(strRelease);
                                        observableEmitter2.onComplete();
                                    } else {
                                        observableEmitter2.onNext("");
                                        observableEmitter2.onComplete();
                                    }
                                }
                            });
                            return;
                        }
                        observableEmitter.onNext("");
                        observableEmitter.onComplete();
                        ToolsLogUtil.i(c20726415wp, "[onLoad] failed, cause path not exist");
                    }
                });
            }
        }).requireByUser("convertImgToMp4");
    }

    public static final void subscribe$1(AOSubscribeS9S2200000_12 aOSubscribeS9S2200000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Bitmap bitmapLIZ = C540660L2f.LIZ(aOSubscribeS9S2200000_12.s0, (int[]) aOSubscribeS9S2200000_12.l2);
        EditPreviewStickerViewModel editPreviewStickerViewModel = (EditPreviewStickerViewModel) aOSubscribeS9S2200000_12.l3;
        int width = bitmapLIZ.getWidth();
        int height = bitmapLIZ.getHeight();
        editPreviewStickerViewModel.getClass();
        editPreviewStickerViewModel.setState(new ALambdaS12S0002000_46(width, height, 0));
        File fileLJ = C542750LAg.LJ(bitmapLIZ, aOSubscribeS9S2200000_12.s1, Bitmap.CompressFormat.PNG);
        if (fileLJ != null) {
            emitter.onNext(fileLJ);
        } else {
            emitter.tryOnError(new IllegalStateException("Compress Error"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS9S2200000_12(Object obj, DownloadImageAndMusicHelper downloadImageAndMusicHelper, String str, String str2, Function1<? super Float, Unit> function1) {
        this.$t = function1;
        this.l2 = obj;
        this.s0 = downloadImageAndMusicHelper;
        this.s1 = str;
        this.l3 = str2;
    }
}
