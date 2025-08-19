package com.bytedance.android.gamecp.business.instantplay;

import X.AnonymousClass1208;
import X.C1627510sLS;
import X.C19596811f1;
import X.C19613611hj;
import X.C19693611ud;
import X.C19721011z3;
import X.C646030PFm;
import X.C826900WPd;
import Y.AActionS599S0100000_39;
import android.app.Activity;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.business.instantplay.utils.GameInstantLynxPageHelper;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.im.IMMessageListener;
import com.bytedance.android.gamecp.host_api.im.InteractionPlayBanMessage;
import com.bytedance.android.gamecp.host_api.im.LiveImType;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class InstantPlayContext extends C1627510sLS implements IMMessageListener {
    public final long b;
    public final CompositeDisposable c;
    public final C19721011z3 d;
    public final HashMap<String, Long> e;
    public Triple<Boolean, InteractionPlayBanMessage, ? extends WeakReference<? extends Activity>> f;
    public final Lazy g;

    public final void Zk1() {
        Activity activity;
        WeakReference<? extends Activity> third = this.f.getThird();
        if (third == null || (activity = third.get()) == null || !(activity instanceof ComponentActivity)) {
            return;
        }
        C19613611hj.LIZIZ("TeamPlayContext", "clearLifecycleObserver");
        ((androidx.core.app.ComponentActivity) activity).getLifecycle().removeObserver((C19693611ud) this.g.getValue());
    }

    public final void bl1(InteractionPlayBanMessage interactionPlayBanMessage) {
        boolean z;
        if (TextUtils.isEmpty(interactionPlayBanMessage.title) && TextUtils.isEmpty(interactionPlayBanMessage.text)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showForbiddenDialog ->>> invalid, title = ");
            sb.append(interactionPlayBanMessage.title);
            sb.append(", text = ");
            sb.append(interactionPlayBanMessage.text);
            C19613611hj.LIZIZ("TeamPlayContext", StringBuilderCache.release(sb));
            return;
        }
        Activity activityLIZLLL = C19596811f1.LIZLLL();
        if (activityLIZLLL == null) {
            C19613611hj.LIZIZ("TeamPlayContext", "activity = null");
            return;
        }
        if (activityLIZLLL instanceof ComponentActivity) {
            androidx.core.app.ComponentActivity componentActivity = (androidx.core.app.ComponentActivity) activityLIZLLL;
            if (componentActivity.getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activity is on background. ");
                sb2.append(activityLIZLLL);
                C19613611hj.LIZIZ("TeamPlayContext", StringBuilderCache.release(sb2));
                this.f = new Triple<>(Boolean.TRUE, interactionPlayBanMessage, new WeakReference(activityLIZLLL));
                componentActivity.getLifecycle().removeObserver((C19693611ud) this.g.getValue());
                componentActivity.getLifecycle().addObserver((C19693611ud) this.g.getValue());
                return;
            }
        }
        C19613611hj.LIZIZ("TeamPlayContext", "showForbiddenDialog ->>>");
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null) {
            iGameCpCloudGameService.showForbiddenDialog(activityLIZLLL, interactionPlayBanMessage.title, interactionPlayBanMessage.text, C826900WPd.LJIIJ(R.string.__res_0x7f113468), interactionPlayBanMessage.detailUrl);
        }
    }

    public final void al1(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", str);
        jSONObject.put("data", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send js event ");
        sb.append(str);
        C19613611hj.LIZIZ("TeamPlayContext", StringBuilderCache.release(sb));
        HostProxy.getHostService().getBrowserService().sendEventToAllJsBridges("instantPlaytogetherNotify", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02a1  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, android.app.Dialog, com.bytedance.android.gamecp.common.ui.LiveDialog] */
    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.bytedance.android.gamecp.host_api.im.LiveImType r19, com.bytedance.android.gamecp.host_api.im.IMMessage r20) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.instantplay.InstantPlayContext.onMessage(com.bytedance.android.gamecp.host_api.im.LiveImType, com.bytedance.android.gamecp.host_api.im.IMMessage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a A[PHI: r11
      0x015a: PHI (r11v6 java.lang.String) = (r11v0 java.lang.String), (r11v7 java.lang.String) binds: [B:58:0x0158, B:56:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0164 A[PHI: r11
      0x0164: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String), (r11v6 java.lang.String) binds: [B:58:0x0158, B:60:0x015c, B:62:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167 A[PHI: r9 r11
      0x0167: PHI (r9v8 java.lang.String) = (r9v2 java.lang.String), (r9v9 java.lang.String) binds: [B:64:0x0165, B:62:0x0162] A[DONT_GENERATE, DONT_INLINE]
      0x0167: PHI (r11v5 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String) binds: [B:64:0x0165, B:62:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.host_api.im.IMMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(java.lang.String r31, java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.instantplay.InstantPlayContext.onMessage(java.lang.String, java.lang.String):void");
    }

    public InstantPlayContext(long j, boolean z, String str) {
        this.b = j;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.d = new C19721011z3(j, str);
        this.e = new HashMap<>();
        this.f = new Triple<>(Boolean.FALSE, null, null);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 135));
        C19613611hj.LIZIZ("TeamPlayContext", "init");
        ILiveImService imService = HostProxy.getHostService().getLiveService().getImService();
        if (imService != null) {
            imService.addMessageListener(j, LiveImType.TEAM_PLAY_INFO_MESSAGE.getWsMethod(), this);
        }
        ILiveImService imService2 = HostProxy.getHostService().getLiveService().getImService();
        if (imService2 != null) {
            imService2.addMessageListener(j, LiveImType.TEAM_PLAY_APPLY_LIST_CHANGE_MESSAGE.getWsMethod(), this);
        }
        ILiveImService imService3 = HostProxy.getHostService().getLiveService().getImService();
        if (imService3 != null) {
            imService3.addMessageListener(j, LiveImType.TEAM_PLAY_APPLY_PERMIT_MESSAGE.getWsMethod(), this);
        }
        ILiveImService imService4 = HostProxy.getHostService().getLiveService().getImService();
        if (imService4 != null) {
            imService4.addMessageListener(j, LiveImType.TEAM_PLAY_NEW_APPLY_MESSAGE.getWsMethod(), this);
        }
        if (z) {
            ILiveImService imService5 = HostProxy.getHostService().getLiveService().getImService();
            if (imService5 != null) {
                imService5.addMessageListener(j, LiveImType.TEAM_PLAY_DEBUG_ENTRANCE_MESSAGE.getWsMethod(), this);
            }
            ILiveImService imService6 = HostProxy.getHostService().getLiveService().getImService();
            if (imService6 != null) {
                imService6.addMessageListener(j, LiveImType.INTERACTION_PLAY_BAN_MESSAGE.getWsMethod(), this);
            }
        } else {
            ILiveImService imService7 = HostProxy.getHostService().getLiveService().getImService();
            if (imService7 != null) {
                imService7.addMessageListener(j, LiveImType.INTERACTION_PLAY_OPEN_CLOUD_GAME_MESSAGE.getWsMethod(), this);
            }
            ILiveImService imService8 = HostProxy.getHostService().getLiveService().getImService();
            if (imService8 != null) {
                imService8.addMessageListener(j, LiveImType.INTERACTION_PLAY_AUTH_MESSAGE.getWsMethod(), this);
            }
        }
        ILiveImService imService9 = HostProxy.getHostService().getLiveService().getImService();
        if (imService9 != null) {
            imService9.addMessageListener(j, LiveImType.INTERACTION_PLAY_TOAST_MESSAGE.getWsMethod(), this);
        }
        AnonymousClass1208.LIZ(Yk1().subscribe(new AActionS599S0100000_39(this, 7)), compositeDisposable);
        compositeDisposable.add(GameInstantLynxPageHelper.LIZJ());
    }
}
