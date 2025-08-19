package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantAI;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397460FbR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        Integer numValueOf;
        IMKevaConfig.Companion.getClass();
        int groupAIOptimizeSwitch = C1750190vXK.LIZ().getGroupAIOptimizeSwitch();
        if (groupAIOptimizeSwitch == -1) {
            PushSettings pushSettingsLIZ = PlatformAbility.LIZIZ.getSettings().LIZ();
            if (pushSettingsLIZ != null && (numValueOf = Integer.valueOf(pushSettingsLIZ.LLJJJJLIIL())) != null) {
                groupAIOptimizeSwitch = numValueOf.intValue();
                C1750190vXK.LIZ().setGroupAIOptimizeSwitch(groupAIOptimizeSwitch);
            } else {
                return false;
            }
        }
        if (groupAIOptimizeSwitch == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (((Number) C531960Kmt.LIZ.LIZIZ(conversationId, GroupOwnerABConstantsKt.LJIILL)).intValue() > 0 && IMGroupEnableAssistantAI.LIZ() && C1833720xi3.LJFF(conversationId, "85")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String convId) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:conv_ai_switch");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static boolean LIZJ(String convId, String key) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(key, "key");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get(key);
        } else {
            str = null;
        }
        return !Intrinsics.areEqual(str, "0");
    }

    public static Object LJ(boolean z, long j, Continuation continuation) {
        String str;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C399510Fek.LIZ().LIZJ(j, Integer.parseInt("85"), str, new IRequestListener<Object>() { // from class: X.0FE1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.TRUE);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAISwitch fail:");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.FALSE);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LJFF(final String str, boolean z, long j, Continuation continuation) throws JSONException, NumberFormatException {
        String str2;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        jSONObject.put(str, str2);
        C399500Fej c399500FejLIZ = C399510Fek.LIZ();
        int i = Integer.parseInt("90");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c399500FejLIZ.LIZJ(j, i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new IRequestListener<Object>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupAIHelper$updateAssistantAISettingSet$2$1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.TRUE);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAssistantAISettingSet key=");
                sb.append(str);
                sb.append(" fail:");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                ThreadExtensionKt.LIZ(AFLambdaS317S0000000_19.get$arr$(684));
                IMGrowthAsyncExtKt.LJ(cancellableContinuationImpl, Boolean.FALSE);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
