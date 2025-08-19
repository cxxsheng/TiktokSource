package com.bytedance.android.live.liveinteract.videotalk.perf;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CL3;
import X.C286760B5r;
import X.C640880OyB;
import X.C641020OyP;
import X.InterfaceC639450Ovs;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VideoEffectPerfHelper {
    public final boolean LIZ;
    public final C0C8C LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    public final void LIZLLL() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        String str = this.LIZLLL;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_video_effect", str);
        }
        this.LIZLLL = null;
        if (this.LIZJ) {
            this.LIZJ = false;
            LIZIZ(LIZ("", ""));
        }
    }

    public final void LIZJ() {
        C286760B5r multiLinkPerfAbilityManager;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Client client;
        C641020OyP config;
        C640880OyB c640880OyB;
        String strLIZJ = this.LIZLLL;
        if (strLIZJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                C0C8C c0c8c = this.LIZIZ;
                if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null && (config = client.getConfig()) != null && (c640880OyB = config.LJIILIIL) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleVideoEffectPerfInit width=");
                    sb.append(c640880OyB.LIZ);
                    sb.append(" height=");
                    sb.append(c640880OyB.LIZIZ);
                    ALogger.i("MultiLinkAtomicAbility-VideoEffect", StringBuilderCache.release(sb));
                    LJ(c640880OyB.LIZ, c640880OyB.LIZIZ);
                }
                strLIZJ = multiLinkPerfAbilityManager.LIZJ("multilink_video_effect", new ALambdaS890S0100000_6(this, 394));
            } else {
                strLIZJ = null;
            }
        }
        this.LIZLLL = strLIZJ;
    }

    public final void LIZIZ(String str) {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        C0CL3 c0cl3LJJJJIZL;
        InterfaceC639450Ovs interfaceC639450Ovs;
        C0C8C c0c8c = this.LIZIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (c0cl3LJJJJIZL = c0cbiLJLJLJ.LJJJJIZL()) != null && (interfaceC639450Ovs = c0cl3LJJJJIZL.LIZ) != null) {
            interfaceC639450Ovs.setRenderCacheString("GradedOptConfig", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleConfigChange configStr=");
            sb.append(str);
            sb.append(' ');
            ALogger.i("MultiLinkAtomicAbility-VideoEffect", StringBuilderCache.release(sb));
        }
    }

    public VideoEffectPerfHelper(boolean z, C0C8C c0c8c) {
        this.LIZ = z;
        this.LIZIZ = c0c8c;
    }

    public static String LIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("face_extra_model_name", str);
        jSONObject.put("matting_model_name", str2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r5, int r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notifyCaptureVideoWHChanged width="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " height="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MultiLinkAtomicAbility-VideoEffect"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            r0 = 360(0x168, float:5.04E-43)
            r1 = 0
            if (r5 >= r0) goto La8
            r0 = 640(0x280, float:8.97E-43)
            if (r6 >= r0) goto La8
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r2 = 1
            if (r0 == 0) goto La5
            X.0B5r r1 = r0.getMultiLinkPerfAbilityManager(r2)
            if (r1 == 0) goto La5
            java.lang.String r0 = "multilink_video_effect"
            boolean r0 = r1.LIZ(r0)
            if (r0 != 0) goto La5
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto La5
            boolean r0 = r4.LIZ
            if (r0 == 0) goto L69
            X.0Bzo r0 = X.C311320C2d.q
            r0.getClass()
            X.0C2d r0 = X.C310650Bzo.LIZ()
            r3 = 0
            if (r0 == 0) goto La6
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r1 = r0.bl1()
        L57:
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.VIDEO
            if (r1 == r0) goto L7e
            X.0C2d r0 = X.C310650Bzo.LIZ()
            if (r0 == 0) goto L65
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r3 = r0.bl1()
        L65:
            com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode r0 = com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode.DIGIT_AVATAR
            if (r3 == r0) goto L7e
        L69:
            boolean r0 = r4.LIZ
            if (r0 != 0) goto La5
            X.0C7H r0 = X.C0C7H.LJIIJ()
            int r1 = r0.LJI
            r0 = 3
            if (r1 == r0) goto L7e
            X.0C7H r0 = X.C0C7H.LJIIJ()
            int r0 = r0.LJI
            if (r0 != r2) goto La5
        L7e:
            X.0C8C r1 = r4.LIZIZ
            if (r1 == 0) goto La5
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r1.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto La5
            X.0CBI r0 = r0.LJLJLJ()
            if (r0 == 0) goto La5
            boolean r0 = r0.isEngineOn()
            if (r0 != r2) goto La5
            r4.LIZJ = r2
            java.lang.String r1 = "tt_face_extra_multiguest"
            java.lang.String r0 = "tt_matting_multiguest"
            java.lang.String r0 = LIZ(r1, r0)
            r4.LIZIZ(r0)
        La5:
            return
        La6:
            r1 = r3
            goto L57
        La8:
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto La5
            r4.LIZJ = r1
            java.lang.String r0 = ""
            java.lang.String r0 = LIZ(r0, r0)
            r4.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.perf.VideoEffectPerfHelper.LJ(int, int):void");
    }
}
