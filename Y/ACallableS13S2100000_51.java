package Y;

import X.C0HPO;
import X.C1904620zYP;
import com.GlobalProxyLancet;
import com.bytedance.android.live.lynx.ui.LiveLynxAlphaPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public class ACallableS13S2100000_51 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    public static final Object call$0(ACallableS13S2100000_51 aCallableS13S2100000_51) {
        return LynxAlphaVideo.m475resolveResAndTryPlay$lambda8(aCallableS13S2100000_51.s0, aCallableS13S2100000_51.s1, (LynxAlphaVideo) aCallableS13S2100000_51.l2);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS13S2100000_51 aCallableS13S2100000_51) {
        String strLIZ;
        StringBuilder sb;
        try {
            File file = new File(aCallableS13S2100000_51.s0);
            if (file.isDirectory()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("try to load resource which is already unzip, directUrl is ");
                sb2.append(aCallableS13S2100000_51.s1);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb2));
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = (LiveLynxAlphaPlayer) aCallableS13S2100000_51.l2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(file.getAbsolutePath());
                sb3.append(File.separator);
                liveLynxAlphaPlayer.mDataSource = liveLynxAlphaPlayer.applyConfig(StringBuilderCache.release(sb3));
                return new C1904620zYP("success");
            }
            if (StringsKt__StringsJVMKt.endsWith$default(aCallableS13S2100000_51.s0, ".zip", false, 2, null)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("try to load .zip resource, directUrl is ");
                sb4.append(aCallableS13S2100000_51.s1);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((LiveLynxAlphaPlayer) aCallableS13S2100000_51.l2).getLynxContext()).getAbsolutePath());
                sb5.append(File.separator);
                sb5.append(UUID.randomUUID());
                String strRelease = StringBuilderCache.release(sb5);
                try {
                    strLIZ = C0HPO.LIZ(file, strRelease);
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "unzip(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$resolveResAndTryPlay$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = (LiveLynxAlphaPlayer) aCallableS13S2100000_51.l2;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("unzip resource failed, error msg is ");
                    sb6.append(e.getMessage());
                    liveLynxAlphaPlayer2.handleErrorMsg(StringBuilderCache.release(sb6), ((LiveLynxAlphaPlayer) aCallableS13S2100000_51.l2).mResourceURL, -2);
                    strLIZ = "";
                }
                if (Intrinsics.areEqual(strLIZ, "")) {
                    sb = new StringBuilder();
                    sb.append(strRelease);
                    strLIZ = File.separator;
                } else {
                    sb = new StringBuilder();
                    sb.append(strRelease);
                    sb.append(File.separator);
                }
                sb.append(strLIZ);
                String string = sb.toString();
                LiveLynxAlphaPlayer liveLynxAlphaPlayer3 = (LiveLynxAlphaPlayer) aCallableS13S2100000_51.l2;
                liveLynxAlphaPlayer3.mDataSource = liveLynxAlphaPlayer3.applyConfig(string);
                return new C1904620zYP("success");
            }
            return new C1904620zYP("fail, resource type is not support");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$resolveResAndTryPlay$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("fail, error msg is ");
            sb7.append(e2);
            return new C1904620zYP(StringBuilderCache.release(sb7));
        }
    }

    public ACallableS13S2100000_51(String str, String str2, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = obj;
    }
}
