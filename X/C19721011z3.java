package X;

import android.app.Activity;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19721011z3 {
    public final long LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public Integer LIZLLL = new SettingKey<Integer>() { // from class: X.0Fq2
    }.getValue();

    public C19721011z3(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }

    public final void LIZ(String clientKey, String agreementText, String agreementUrl, String promoteGameId, String gameName, String str, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(agreementText, "agreementText");
        Intrinsics.checkNotNullParameter(agreementUrl, "agreementUrl");
        Intrinsics.checkNotNullParameter(promoteGameId, "promoteGameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        if (this.LIZJ && !new SettingKey<Boolean>() { // from class: X.0FqZ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            C1EWE.LIZIZ(4, "TeamPlayContext", "openAuthExchange authIng!");
            return;
        }
        if (this.LIZLLL.intValue() <= 0) {
            return;
        }
        this.LIZLLL = Integer.valueOf(this.LIZLLL.intValue() - 1);
        Activity activityLIZLLL = C19596811f1.LIZLLL();
        if (activityLIZLLL == null) {
            C1EWE.LIZIZ(4, "TeamPlayContext", "openAuthExchange ActivityUtil.getValidTopActivity() == null");
            return;
        }
        IXPlayApiForLive.RealNameConfig realNameConfig = new IXPlayApiForLive.RealNameConfig(clientKey, agreementText, agreementUrl);
        ConcurrentHashMap<String, String> concurrentHashMap = C19721211z5.LIZ;
        concurrentHashMap.clear();
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
        linkedHashMap.put("game_name", gameName);
        linkedHashMap.put("promote_game_id", promoteGameId);
        linkedHashMap.put("user_id", curUserId);
        linkedHashMap.put("room_id", String.valueOf(this.LIZ));
        linkedHashMap.put("anchor_id", this.LIZIZ);
        linkedHashMap.put("play_type", str);
        if (!linkedHashMap.isEmpty()) {
            concurrentHashMap.putAll(linkedHashMap);
        }
        IXPlayApiForLive.DependCallBack dependCallBack = new IXPlayApiForLive.DependCallBack() { // from class: X.11z4
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.DependCallBack
            public final void onResult(int i, String str2, Map<String, String> map) {
                boolean z = false;
                this.LIZ.LIZJ = false;
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    if (i == 0) {
                        z = true;
                    }
                    function12.invoke(Boolean.valueOf(z));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openAuthExchange onResult code ");
                sb.append(i);
                sb.append(" msg ");
                sb.append(str2);
                C1EWE.LIZIZ(4, "TeamPlayContext", StringBuilderCache.release(sb));
            }
        };
        IXPlayApiForLive.BusinessListener businessListener = new IXPlayApiForLive.BusinessListener() { // from class: X.125o
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onReceiveAuthRequest() {
                IXPlayApiForLive.BusinessListener.DefaultImpls.onReceiveAuthRequest(this);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onReceiveExitGameRequest() {
                IXPlayApiForLive.BusinessListener.DefaultImpls.onReceiveExitGameRequest(this);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onReceiveRealNameAuthRequest() {
                IXPlayApiForLive.BusinessListener.DefaultImpls.onReceiveRealNameAuthRequest(this);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onCommonNotify(Map<String, ? extends Object> map) {
                IXPlayApiForLive.BusinessListener.DefaultImpls.onCommonNotify(this, map);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onReceiveCustomMsg(String str2) {
                IXPlayApiForLive.BusinessListener.DefaultImpls.onReceiveCustomMsg(this, str2);
            }

            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            public final void onReceiveMiddlewareCustomMsg(JSONObject msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            /* JADX WARN: Removed duplicated region for block: B:73:0x0188 A[PHI: r3
              0x0188: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:72:0x0186, B:70:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.BusinessListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onCommonBizEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.CloudGameBizEvent r15) {
                /*
                    Method dump skipped, instructions count: 496
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C197413125o.onCommonBizEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$CloudGameBizEvent):void");
            }
        };
        IXPlayApiForLive iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII();
        if (iXPlayApiForLiveLJJIII != null) {
            iXPlayApiForLiveLJJIII.cloudGameRealName(activityLIZLLL, realNameConfig, dependCallBack, businessListener);
        }
        this.LIZJ = true;
    }
}
