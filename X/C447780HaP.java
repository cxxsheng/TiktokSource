package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.push.third.PushManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.push.Triple;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;

/* renamed from: X.0HaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447780HaP {
    public final InterfaceC447370HZk LIZ;
    public final InterfaceC440940HAr LIZIZ;
    public final C447790HaQ LIZJ;

    public final Triple<String, String, String> LIZJ() {
        final C448520Hbb c448520Hbb = (C448520Hbb) this.LIZJ.LJIILL;
        c448520Hbb.getClass();
        return new Triple<String, String, String>() { // from class: com.bytedance.push.DefaultKeyConfiguration$1
            @Override // com.ss.android.push.Triple
            public String getLeft() {
                return "57bfa27c67e58e7d920028d3";
            }

            @Override // com.ss.android.push.Triple
            public String getMiddle() {
                return "7dcb6dabbaadc519b588cf7c63727247";
            }

            @Override // com.ss.android.push.Triple
            public String getRight() {
                return c448520Hbb.LIZ;
            }
        };
    }

    public final Pair<String, String> LIZIZ(int i) {
        PushChannelHelper pushChannelHelperLJIIJJI = PushChannelHelper.LJIIJJI(C0HAY.LIZ);
        C447790HaQ c447790HaQ = this.LIZJ;
        pushChannelHelperLJIIJJI.getClass();
        if (i == 1) {
            c447790HaQ.LJIILL.getClass();
            return new Pair<>("2882303761517509924", "5571750917924");
        }
        if (i == 8) {
            c447790HaQ.LJIILL.getClass();
            return new Pair<>("110437", "c5c279eeedb44a3dad07655240d72ded");
        }
        if (i == 10) {
            c447790HaQ.LJIILL.getClass();
            return new Pair<>("Cufg9mt6OIKNDk5DqYVEk7XX", "uJPS25PQ1uMkIe1b6aCVStzm");
        }
        return null;
    }

    public C447780HaP(C0HZ2 c0hz2, InterfaceC440940HAr interfaceC440940HAr, C447790HaQ c447790HaQ) {
        this.LIZ = c0hz2;
        this.LIZIZ = interfaceC440940HAr;
        this.LIZJ = c447790HaQ;
    }

    public final void LIZLLL(int i, String str, String str2) {
        InterfaceC448920HcF interfaceC448920HcF = this.LIZJ.LJJIJ;
        if (interfaceC448920HcF != null) {
            interfaceC448920HcF.getClass();
        }
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerSenderFailed: pushType=");
        sb.append(i);
        sb.append(" ,errorId=");
        sb.append(str);
        sb.append(" ,msg=");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LIZLLL(strRelease);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(int r11, byte[] r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C447780HaP.LIZ(int, byte[], boolean):java.lang.String");
    }

    public final void LJ(int i, Context context, String str) {
        if (ToolUtils.LJJIFFI(context) || ToolUtils.LJJIIZ(context)) {
            C447910Hac c447910Hac = new C447910Hac(str, i);
            C0HZ3.LJIJJ().getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendTokenStack:");
            sb.append(Log.getStackTraceString(new Throwable()));
            C0HZA.LIZIZ("SendTokenTask", StringBuilderCache.release(sb));
            ThreadPlus.submitRunnable(new RunnableC447770HaO(context, c447910Hac));
        }
        if (this.LIZJ.LJJIJ != null && i == 10) {
            try {
                C447300HZd.LIZ.LJIIIIZZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus10", "lam3puscon70", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LLFF() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("forbid set alias. pushType = ");
            sb2.append(i);
            sb2.append(", token = ");
            sb2.append(str);
            C0HZA.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        Application application = C0HAY.LIZ;
        C0HZB.LIZIZ().getClass();
        C441120HBj c441120HBjLIZIZ = C441120HBj.LIZIZ();
        c441120HBjLIZIZ.getClass();
        HashMap map = new HashMap();
        c441120HBjLIZIZ.LIZJ(map);
        String strLIZ = (String) map.get(MiPushMessage.KEY_ALIAS);
        if (TextUtils.isEmpty(strLIZ)) {
            C0HZB.LIZIZ().getClass();
            strLIZ = C441120HBj.LIZIZ().LIZ();
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            InterfaceC447370HZk interfaceC447370HZk = this.LIZ;
            Context applicationContext = application.getApplicationContext();
            interfaceC447370HZk.getClass();
            PushManager.inst().setAlias(applicationContext, strLIZ, i);
        }
    }
}
