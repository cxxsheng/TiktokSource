package X;

import android.content.res.Resources;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.impl.XrSdkInitImpl;
import com.bytedance.android.xr.init.IXRtcInitApi;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.env.XrAppInfoImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820270xMM implements IXRtcInitApi {
    public static final C1820270xMM LIZ = new C1820270xMM();
    public static boolean LIZIZ;

    @Override // com.bytedance.android.xr.init.IXRtcInitApi
    public final boolean isInit() {
        return LIZIZ;
    }

    @Override // com.bytedance.android.xr.init.IXRtcInitApi
    public final void inject(InterfaceC1813140xAr mainProxy) {
        Intrinsics.checkNotNullParameter(mainProxy, "mainProxy");
        XrAppInfoImpl.LJ().LIZJ(mainProxy);
    }

    public static void LIZ(int i, String str) throws Resources.NotFoundException, IOException {
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            try {
                File fileLIZJ = FileHelper.LIZJ(str, true);
                InputStream inputStreamOpenRawResource = XQContext.INSTANCE.getContextSecurity().getResources().openRawResource(i);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                FileOutputStream fileOutputStream = new FileOutputStream(fileLIZJ);
                try {
                    byte[] bArr = new byte[1024];
                    for (int i2 = inputStreamOpenRawResource.read(bArr); i2 != -1; i2 = inputStreamOpenRawResource.read(bArr)) {
                        fileOutputStream.write(bArr, 0, i2);
                    }
                    inputStreamOpenRawResource.close();
                    fileOutputStream.close();
                    C1814570xDA.LIZJ("XRtcInitHelper", "copyFile tempFile=" + fileLIZJ + ", tempFile.path=" + fileLIZJ.getPath() + ", tempFile.absolutePath=" + fileLIZJ.getAbsolutePath());
                } catch (Throwable th) {
                    inputStreamOpenRawResource.close();
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.im.xrt5", "inpstr1tfi", "java/lang/Exception", ProfileManager.VERSION);
                C1814570xDA.LIZJ("XRtcInitHelper", "copyFile failed filePath =" + str);
            }
        }
    }

    @Override // com.bytedance.android.xr.init.IXRtcInitApi
    public final void initXRtcIfNeed(InitScene scene, InterfaceC1820290xMO interfaceC1820290xMO) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        synchronized (this) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init. hasInit: ");
            sb.append(LIZIZ);
            sb.append(", scene=");
            sb.append(scene);
            sb.append(", this:");
            sb.append(hashCode());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XRtcInitHelper", StringBuilderCache.release(sb), 1);
            if (!LIZIZ) {
                new XrSdkInitImpl().initSdk(AppContextManager.INSTANCE.getApplicationContext());
                IXrtcHostService iXrtcHostServiceLJIJJLI = XrtcHostServiceImpl.LJIJJLI();
                if (iXrtcHostServiceLJIJJLI != null) {
                    iXrtcHostServiceLJIJJLI.LJIJ();
                }
                C1818860xK5.LIZJ.init(scene);
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                XrRtcMonitorHelper.LJJJJI(Integer.valueOf(scene.getVALUE()));
                LIZIZ = true;
                C1822620xQ9.LIZJ(AFLambdaS334S0000000_36.get$arr$(156));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init, complete, scene=");
                sb2.append(scene);
                xrRtcLogger.LJI("XRtcInitHelper", StringBuilderCache.release(sb2));
            }
        }
        if (interfaceC1820290xMO != null) {
            interfaceC1820290xMO.onSuccess();
        }
    }
}
