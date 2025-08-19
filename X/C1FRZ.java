package X;

import Y.ACallableS22S1100000_37;
import Y.ACallableS9S2000000_37;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.io.FileInputStream;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS57S0201000_2;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1FRZ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRZ {
    public static final C1FRZ LIZ = new C1FRZ();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String str, boolean z) {
        T t2;
        if (str.length() == 0) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (z) {
                    t2 = "1325/gecko/resource/";
                } else {
                    t2 = "1324/gecko/resource/";
                }
                callResult.value = t2;
            }
            return (String) callScope.getCallResult().value;
        }
        return str;
    }

    public static void LJII(C1FRZ c1frz, final C19397810o1 c19397810o1) {
        c1frz.getClass();
        String path = LIZJ("aweme_profile_res", "profile_tab/collect_success_big_ani.zip", "").getPath();
        if (path != null) {
            try {
                if (new File(path).exists()) {
                    C0HV5<LottieComposition> c0hv5LIZ = C1900210zRI.LIZ(null, new ACallableS22S1100000_37(new ZipInputStream(new FileInputStream(path)), 8));
                    c0hv5LIZ.LIZIZ(new C0HV8() { // from class: X.1FRi
                        @Override // X.C0HV8
                        public final void onResult(Object obj) {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            InterfaceC2311041FRj interfaceC2311041FRj = c19397810o1;
                            if (interfaceC2311041FRj != null) {
                                Intrinsics.checkNotNull(lottieComposition);
                                interfaceC2311041FRj.LIZIZ(lottieComposition);
                            }
                        }
                    });
                    c0hv5LIZ.LIZ(new C0HV8() { // from class: X.1FRe
                        @Override // X.C0HV8
                        public final void onResult(Object obj) {
                            Throwable th = (Throwable) obj;
                            InterfaceC2311041FRj interfaceC2311041FRj = c19397810o1;
                            if (interfaceC2311041FRj != null) {
                                Intrinsics.checkNotNull(th);
                                interfaceC2311041FRj.onFailure(th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ge.com203", "lolotfzsy", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(th.getMessage());
            }
        }
    }

    public static String LIZIZ(String channelName, String resName, String prefix) {
        String strRelease;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(resName, "resName");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (C1532150pre.LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://tosv.byted.org/obj/gecko-internal/");
            sb.append(LIZ(prefix, false));
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/");
            sb2.append(LIZ(prefix, true));
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append('/');
        sb3.append(channelName);
        sb3.append('/');
        sb3.append(resName);
        return StringBuilderCache.release(sb3);
    }

    public static Uri LIZJ(String channelName, String resName, String prefix) throws JSONException {
        String filePath;
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(resName, "resName");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setChannel(channelName);
        taskConfig.setBundle(resName);
        taskConfig.setLoadRetryTimes(1);
        taskConfig.setDynamic(1);
        ResourceInfo resourceInfoLoadSync = ResourceLoader.INSTANCE.with("default_bid", "default_bid").loadSync(LIZIZ(channelName, resName, ""), taskConfig);
        if (resourceInfoLoadSync == null || (filePath = resourceInfoLoadSync.getFilePath()) == null || (uriFromFile = Uri.fromFile(new File(filePath))) == null) {
            Uri uri = Uri.parse(LIZIZ(channelName, resName, prefix));
            Intrinsics.checkNotNullExpressionValue(uri, "run(...)");
            return uri;
        }
        return uriFromFile;
    }

    public static void LIZLLL(C1FRZ c1frz, String channelName, String resName, DummyImageLoadListener dummyImageLoadListener) {
        c1frz.getClass();
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(resName, "resName");
        Lighten.LIZJ(LIZJ(channelName, resName, "")).loadBitmap(dummyImageLoadListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(String str, View view, int i, DummyImageDisplayListener dummyImageDisplayListener) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            File file = new File(str);
            if (file.exists()) {
                if (view instanceof ISmartImageView) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(file);
                    lightenImageRequestBuilderLoad.into((ISmartImageView) view);
                    lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
                    return;
                } else {
                    if (!(view instanceof ImageView)) {
                        return;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(file);
                    lightenImageRequestBuilderLoad2.intoImageView((ImageView) view);
                    lightenImageRequestBuilderLoad2.display(dummyImageDisplayListener);
                    return;
                }
            }
            ALog.d("CommonGeckoUtils", "load image failed, file not exist");
        } else {
            ALog.d("CommonGeckoUtils", "load image failed, filepath not exist");
        }
        if (i != -1) {
            if (view instanceof ISmartImageView) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(i);
                lightenImageRequestBuilderLoad3.into((ISmartImageView) view);
                lightenImageRequestBuilderLoad3.display(dummyImageDisplayListener);
            } else {
                if (!(view instanceof ImageView)) {
                    return;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(i);
                lightenImageRequestBuilderLoad4.intoImageView((ImageView) view);
                lightenImageRequestBuilderLoad4.display(dummyImageDisplayListener);
            }
        }
    }

    public static void LJI(String resName, final InterfaceC2311041FRj interfaceC2311041FRj, final Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(resName, "resName");
        if (z) {
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
            String strLIZIZ = LIZIZ("comment_common_resource", resName, "");
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setChannel("comment_common_resource");
            taskConfig.setBundle(resName);
            taskConfig.setLoadRetryTimes(1);
            taskConfig.setDynamic(1);
            resourceLoaderServiceWith.loadAsync(strLIZIZ, taskConfig, new ALambdaS934S0100000_50(interfaceC2311041FRj, 149), new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.gecko.CommonGeckoUtils$loadLottieFromJsonDirAsync$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ResourceLoader load lottie json file failed caused by ");
                    sb.append(it.getMessage());
                    ALog.d("CommonGeckoUtils", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        String path = LIZJ("comment_common_resource", resName, "").getPath();
        if (path == null) {
            if (function0 == null) {
                return;
            }
            function0.invoke();
        } else {
            C0HV5<LottieComposition> c0hv5LIZ = C1900210zRI.LIZ(null, new ACallableS9S2000000_37(path, null, 1));
            c0hv5LIZ.LIZIZ(new C0HV8() { // from class: X.1FRh
                @Override // X.C0HV8
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    InterfaceC2311041FRj interfaceC2311041FRj2 = interfaceC2311041FRj;
                    if (interfaceC2311041FRj2 != null) {
                        Intrinsics.checkNotNull(lottieComposition);
                        interfaceC2311041FRj2.LIZIZ(lottieComposition);
                    }
                }
            });
            c0hv5LIZ.LIZ(new C0HV8() { // from class: X.1FRd
                @Override // X.C0HV8
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    InterfaceC2311041FRj interfaceC2311041FRj2 = interfaceC2311041FRj;
                    if (interfaceC2311041FRj2 != null) {
                        Intrinsics.checkNotNull(th);
                        interfaceC2311041FRj2.onFailure(th);
                    }
                }
            });
        }
    }

    public static void LJ(C1FRZ c1frz, String channelName, String resName, View view, boolean z) {
        c1frz.getClass();
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(resName, "resName");
        if (z) {
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
            String strLIZIZ = LIZIZ(channelName, resName, "");
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setChannel(channelName);
            taskConfig.setBundle(resName);
            taskConfig.setLoadRetryTimes(1);
            taskConfig.setDynamic(1);
            resourceLoaderServiceWith.loadAsync(strLIZIZ, taskConfig, new ALambdaS94S0201000_50(view, -1, (DummyImageDisplayListener) null, 5), new ALambdaS57S0201000_2(-1, view, (DummyImageDisplayListener) null, 2));
            return;
        }
        LJFF(LIZJ(channelName, resName, "").getPath(), view, -1, null);
    }
}
