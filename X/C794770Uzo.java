package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794770Uzo implements MaybeOnSubscribe<C0V19<C794860Uzx>> {
    public final BaseAccountFlowFragment LIZ;
    public final Map<String, String> LIZIZ;

    public final HashMap<String, String> LIZ() {
        boolean z;
        String string;
        String string2;
        HashMap<String, String> map = new HashMap<>();
        map.put("bind_type", "oneclick_bind");
        map.put("mobile_type", LiveAudienceAvatarConfig.DEFAULT);
        map.put("bind_channel", "bind_oneclickbind");
        map.put("uid_type", AccountMobHelper.LIZLLL());
        Bundle arguments = this.LIZ.getArguments();
        if (arguments != null && arguments.containsKey("creds_guide_type")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            Bundle arguments2 = this.LIZ.getArguments();
            if (arguments2 == null || (string2 = arguments2.getString("creds_guide_type")) == null) {
                string2 = "";
            }
            map.put("creds_guide_type", string2);
        }
        Bundle arguments3 = this.LIZ.getArguments();
        if (arguments3 != null && arguments3.containsKey("creds_guide_task_id")) {
            Bundle arguments4 = this.LIZ.getArguments();
            if (arguments4 != null && (string = arguments4.getString("creds_guide_task_id")) != null) {
                str = string;
            }
            map.put("creds_guide_task_id", str);
        }
        return map;
    }

    public final void LIZIZ(HashMap<String, String> map) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        this.LIZ.appendCommonParams(c793650Uy0, LIZ());
        C0V5I.LIZIZ(this.LIZ, c793650Uy0);
        c793650Uy0.LIZLLL("button", "next");
        c793650Uy0.LJ(map);
        Map<String, String> map2 = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
        C0V4L.LIZJ(AccountMobHelper.LIZLLL(), map2);
    }

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(final MaybeEmitter<C0V19<C794860Uzx>> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC799770VIu interfaceC799770VIuLJIIJJI = C800460VLl.LJIIJJI();
        final Context context = this.LIZ.getContext();
        AbstractC794780Uzp abstractC794780Uzp = new AbstractC794780Uzp(context) { // from class: X.0Uzn
            @Override // X.InterfaceC794820Uzt
            public final void LIZLLL(C0V19<C794860Uzx> c0v19) {
                if (c0v19 != null) {
                    C21060086t.LIZIZ(0, 0, "oneKeyBind", "");
                    emitter.onSuccess(c0v19);
                    C794770Uzo c794770Uzo = this;
                    HashMap<String, String> map = new HashMap<>();
                    map.put("status", "success");
                    c794770Uzo.LIZIZ(map);
                } else {
                    emitter.onError(new NetworkException(-1, "no data", Scene.BIND_PHONE, Step.PHONE_BIND, null, c0v19));
                }
                emitter.onComplete();
            }

            /* JADX WARN: Can't wrap try/catch for region: R(15:3|(13:14|(1:16)|13|38|17|(1:19)|20|24|(1:26)(1:37)|(1:28)|29|(1:33)|34)(1:9)|10|(1:12)|13|38|17|(0)|20|24|(0)(0)|(0)|29|(2:31|33)|34) */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
            
                r4 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.ac.bu.n.tra19.OneKeyBindTransformer$subscribe$1$oneKeyBindAdapter$1", "onBindError", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, "aweme-account-throwable");
                r7 = -1;
             */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
            @Override // X.InterfaceC794820Uzt
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0V1C r14) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 226
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C794760Uzn.LIZJ(X.0V1C):void");
            }
        };
        Map<String, String> map = this.LIZIZ;
        if (map != null) {
            abstractC794780Uzp.LJ = "";
            abstractC794780Uzp.LJFF = 0;
            abstractC794780Uzp.LIZ = map;
        }
        interfaceC799770VIuLJIIJJI.LJ(abstractC794780Uzp);
    }

    public C794770Uzo(BaseAccountFlowFragment fragment, String platform, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.LIZ = fragment;
        this.LIZIZ = map;
    }
}
