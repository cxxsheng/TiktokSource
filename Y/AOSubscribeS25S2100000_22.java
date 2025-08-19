package Y;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.ss.android.common.util.ToolUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AOSubscribeS25S2100000_22 implements ObservableOnSubscribe {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Triple<Boolean, Boolean, List<PlatformSupportPkg>>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS25S2100000_22 aOSubscribeS25S2100000_22, ObservableEmitter emitter) {
        List<PlatformSupportPkg> listJ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean zIsInstalledApp = ToolUtils.isInstalledApp((Context) aOSubscribeS25S2100000_22.l2, aOSubscribeS25S2100000_22.s0);
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        List<PlatformSupportPkg> listF = null;
        if (gameCPService != null) {
            listJ = gameCPService.J(aOSubscribeS25S2100000_22.s1);
        } else {
            listJ = null;
        }
        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
        if (gameCPService2 != null) {
            listF = gameCPService2.F((Context) aOSubscribeS25S2100000_22.l2, listJ);
        }
        boolean z = true;
        if (!zIsInstalledApp && (listF == null || listF.isEmpty())) {
            z = false;
        }
        emitter.onNext(new Triple(Boolean.valueOf(zIsInstalledApp), Boolean.valueOf(z), listF));
    }

    public static final void subscribe$1(AOSubscribeS25S2100000_22 aOSubscribeS25S2100000_22, ObservableEmitter emitter) {
        List<PlatformSupportPkg> listJ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean zIsInstalledApp = ToolUtils.isInstalledApp((Context) aOSubscribeS25S2100000_22.l2, aOSubscribeS25S2100000_22.s0);
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        List<PlatformSupportPkg> listF = null;
        if (gameCPService != null) {
            listJ = gameCPService.J(aOSubscribeS25S2100000_22.s1);
        } else {
            listJ = null;
        }
        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
        if (gameCPService2 != null) {
            listF = gameCPService2.F((Context) aOSubscribeS25S2100000_22.l2, listJ);
        }
        boolean z = true;
        if (!zIsInstalledApp && (listF == null || listF.isEmpty())) {
            z = false;
        }
        emitter.onNext(new Triple(Boolean.valueOf(zIsInstalledApp), Boolean.valueOf(z), listF));
    }

    public static final void subscribe$2(AOSubscribeS25S2100000_22 aOSubscribeS25S2100000_22, ObservableEmitter emitter) {
        List<PlatformSupportPkg> listJ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        List<PlatformSupportPkg> listF = null;
        if (gameCPService != null) {
            listJ = gameCPService.J(aOSubscribeS25S2100000_22.s0);
        } else {
            listJ = null;
        }
        boolean zIsInstalledApp = ToolUtils.isInstalledApp((Context) aOSubscribeS25S2100000_22.l2, aOSubscribeS25S2100000_22.s1);
        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
        if (gameCPService2 != null) {
            listF = gameCPService2.F((Context) aOSubscribeS25S2100000_22.l2, listJ);
        }
        boolean z = true;
        if (!zIsInstalledApp && (listF == null || listF.isEmpty())) {
            z = false;
        }
        emitter.onNext(new Triple(Boolean.valueOf(zIsInstalledApp), Boolean.valueOf(z), listF));
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AOSubscribeS25S2100000_22(android.content.Context r2, java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 0: goto L10;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.s0 = r3
            r0.l2 = r2
            r0.s1 = r4
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l2 = r2
            r0.s0 = r3
            r0.s1 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS25S2100000_22.<init>(android.content.Context, java.lang.String, java.lang.String, int):void");
    }
}
