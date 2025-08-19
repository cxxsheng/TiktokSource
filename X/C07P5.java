package X;

import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07P5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07P5 implements C07V3, C07VH {
    public final IPaidScope a;
    public final String b;
    public final Map<PaidSceneEnum, Boolean> c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            Window window = this.a.getPaidScopeDataProvider().getActivityContext().getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
            }
            LIZ("InPreview onStop reset state to [false]");
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i(this.b, msg);
    }

    public C07P5(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidForbidRecordAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new LinkedHashMap();
    }

    @Override // X.C07V3
    public final void T3(PaidSceneEnum paidSceneEnum, boolean z) {
        Intrinsics.checkNotNullParameter(paidSceneEnum, "paidSceneEnum");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidSceneEnum[");
        sb.append(paidSceneEnum.name());
        sb.append(" set record state:");
        sb.append(z);
        sb.append(']');
        LIZ(StringBuilderCache.release(sb));
        this.c.put(paidSceneEnum, Boolean.valueOf(z));
        IPaidScope iPaidScope = this.a;
        ScopeManager.LIZ.getClass();
        C07PA c07pa = (C07PA) ScopeManager.LJFF(iPaidScope, C07PA.class);
        boolean zBooleanValue = false;
        if (c07pa != null && c07pa.isPaidReplay()) {
            SettingKey<Boolean> settingKey = ReplayConfigSettingKeys.LIVE_PAID_REPLAY_BAN_SCREEN_RECORD;
            Boolean value = settingKey.getValue();
            if (value == null || !value.booleanValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip refresh state cuz replay setting:");
                Boolean value2 = settingKey.getValue();
                if (value2 != null) {
                    zBooleanValue = value2.booleanValue();
                }
                sb2.append(zBooleanValue);
                LIZ(StringBuilderCache.release(sb2));
                return;
            }
        } else {
            C07P6 c07p6 = C07P6.LIZ;
            if (!c07p6.getValue().booleanValue()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("skip refresh state cuz live setting:");
                sb3.append(c07p6.getValue());
                LIZ(StringBuilderCache.release(sb3));
                return;
            }
        }
        Map<PaidSceneEnum, Boolean> map = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            IPaidScope iPaidScope2 = this.a;
            ScopeManager.LIZ.getClass();
            C07PA c07pa2 = (C07PA) ScopeManager.LJFF(iPaidScope2, C07PA.class);
            if (c07pa2 != null && c07pa2.Gg((PaidSceneEnum) entry.getKey()) && ((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            Window window = this.a.getPaidScopeDataProvider().getActivityContext().getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8192, 8192);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("refreshFinalState to [true], avaliableScene:");
            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap.keySet(), null, null, null, 0, null, AFLambdaS355S0000000_3.get$arr$(534), 31, null));
            LIZ(StringBuilderCache.release(sb4));
            return;
        }
        Window window2 = this.a.getPaidScopeDataProvider().getActivityContext().getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8192);
        }
        LIZ("refreshFinalState to [false]");
    }
}
