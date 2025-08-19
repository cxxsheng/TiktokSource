package X;

import bytekn.foundation.io.file.FileManager;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.CheckUpdateVersionModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.EffectCheckUpdateResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ff4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316431Ff4 extends BaseNetworkTask<Boolean, EffectCheckUpdateResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final int LJIJJ;
    public final Map<String, String> LJIJJLI;
    public final C2317631Fh0<String> LJIL;

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.effectplatform.bridge.network.NetRequest LJIIIZ() {
        /*
            r13 = this;
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            com.ss.ugc.effectplatform.util.EffectUtilsKt.LIZJ(r0)
            java.lang.String r5 = ""
            boolean r0 = X.C1020003s3.LIZIZ(r5)
            java.lang.String r4 = "version"
            if (r0 == 0) goto Lb9
            r1 = r4
        L10:
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.Object r0 = r0.LJJIJIIJI
            X.0BHx r3 = X.C289950BHy.LIZ(r0, r1)
            java.lang.String r2 = "app_version"
            java.lang.String r1 = r3.getString(r2, r5)
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r7 = 1
            r6 = r0 ^ 1
            if (r6 == 0) goto L35
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.String r0 = r0.LIZLLL
            if (r0 != 0) goto L32
            r0 = r5
        L32:
            r3.putString(r2, r0)
        L35:
            com.ss.ugc.effectplatform.util.EffectRequestUtil r3 = com.ss.ugc.effectplatform.util.EffectRequestUtil.INSTANCE
            com.ss.ugc.effectplatform.EffectConfig r2 = r13.LJIILLIIL
            r1 = 1
            r0 = 1
            r3.getClass()
            java.util.HashMap r2 = com.ss.ugc.effectplatform.util.EffectRequestUtil.LIZ(r2, r1, r0)
            java.lang.String r1 = r13.LJIJ
            if (r1 != 0) goto L47
            r1 = r5
        L47:
            java.lang.String r0 = "panel"
            r2.put(r0, r1)
            int r1 = r13.LJIJJ
            if (r1 == 0) goto Lb6
            if (r1 == r7) goto La9
            r0 = 2
            if (r1 == r0) goto Lb6
            r0 = 3
            if (r1 != r0) goto Lb6
            java.lang.String r3 = "/sticker/checkUpdate"
        L5a:
            if (r6 == 0) goto L9e
            r2.put(r4, r5)
        L5f:
            java.util.Map<java.lang.String, java.lang.String> r0 = r13.LJIJJLI
            if (r0 == 0) goto L66
            r2.putAll(r0)
        L66:
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.String r1 = r0.LJJIIJZLJL
            if (r1 == 0) goto L71
            java.lang.String r0 = "test_status"
            r2.put(r0, r1)
        L71:
            com.ss.ugc.effectplatform.bridge.network.NetRequest r4 = new com.ss.ugc.effectplatform.bridge.network.NetRequest
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.String r0 = r0.LJJIIZI
            r1.append(r0)
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            java.lang.String r5 = X.C423000GbX.LIZ(r2, r0)
            r6 = 0
            com.ss.ugc.effectplatform.bridge.network.HTTPMethod r7 = com.ss.ugc.effectplatform.bridge.network.HTTPMethod.GET
            r12 = 250(0xfa, float:3.5E-43)
            r8 = r6
            r9 = r6
            r10 = r6
            r11 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        L9e:
            X.1Fh0<java.lang.String> r0 = r13.LJIL
            V r0 = r0.LIZ
            if (r0 == 0) goto La5
            r5 = r0
        La5:
            r2.put(r4, r5)
            goto L5f
        La9:
            java.lang.String r1 = r13.LJIJI
            if (r1 != 0) goto Lae
            r1 = r5
        Lae:
            java.lang.String r0 = "category"
            r2.put(r0, r1)
            java.lang.String r3 = "/category/check"
            goto L5a
        Lb6:
            java.lang.String r3 = "/panel/check"
            goto L5a
        Lb9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.ugc.effectplatform.EffectConfig r0 = r13.LJIILLIIL
            com.ss.ugc.effectplatform.util.EffectUtilsKt.LIZJ(r0)
            r1.append(r5)
            bytekn.foundation.io.file.FileManager r0 = bytekn.foundation.io.file.FileManager.LIZ
            r0.getClass()
            java.lang.String r0 = bytekn.foundation.io.file.FileManager.LJFF
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2316431Ff4.LJIIIZ():com.ss.ugc.effectplatform.bridge.network.NetRequest");
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask, com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        String strStringPlus;
        String strQueryToValue;
        NetResponse netResponseFetchFromNetwork;
        IJsonConverter iJsonConverter;
        int i = this.LJIJJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        strStringPlus = Intrinsics.stringPlus("effect_version", this.LJIJ);
                    } else {
                        String str = this.LJIJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((Object) str);
                        FileManager.LIZ.getClass();
                        sb.append(FileManager.LJFF);
                        sb.append("info_sticker_version");
                        strStringPlus = StringBuilderCache.release(sb);
                    }
                } else {
                    strStringPlus = C2317171FgG.LJIIIZ(this.LJIJ);
                }
            } else {
                strStringPlus = C2317171FgG.LIZLLL(this.LJIJ, this.LJIJI);
            }
        } else {
            strStringPlus = Intrinsics.stringPlus("effect_version", this.LJIJ);
        }
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
        if (interfaceC2315181Fd3 == null) {
            strQueryToValue = null;
        } else {
            strQueryToValue = interfaceC2315181Fd3.queryToValue(strStringPlus);
        }
        if (strQueryToValue != null) {
            try {
                IJsonConverter iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                if (iJsonConverter2 != null) {
                    CheckUpdateVersionModel checkUpdateVersionModel = (CheckUpdateVersionModel) iJsonConverter2.LIZ.convertJsonToObj(strQueryToValue, CheckUpdateVersionModel.class);
                    if (checkUpdateVersionModel != null) {
                        C2317341FgX.LIZIZ(this.LJIL, checkUpdateVersionModel.getVersion());
                        if (this.LIZLLL) {
                            return;
                        }
                        try {
                            NetRequest netRequestLJIIIZ = LJIIIZ();
                            INetworkClient iNetworkClient = this.LJIILLIIL.LJIL.LIZ;
                            if (iNetworkClient != null && (netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequestLJIIIZ)) != null) {
                                String responseString = C2315881FeB.LIZ(netResponseFetchFromNetwork.LIZIZ);
                                if (!C1020003s3.LIZIZ(responseString) && (iJsonConverter = this.LJIILLIIL.LJIJJLI) != null) {
                                    Intrinsics.checkNotNullParameter(responseString, "responseString");
                                    EffectCheckUpdateResponse effectCheckUpdateResponse = (EffectCheckUpdateResponse) iJsonConverter.LIZ.convertJsonToObj(responseString, EffectCheckUpdateResponse.class);
                                    if (effectCheckUpdateResponse != null) {
                                        LJJI(effectCheckUpdateResponse);
                                        return;
                                    }
                                }
                            }
                            LJIILL(null, null, new ExceptionResult(BuildConfig.VERSION_CODE));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.CheckUpdateTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                            LJIILL(null, null, new ExceptionResult(e));
                            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                            String strStringPlus2 = Intrinsics.stringPlus("checkUpdate Failed: ", e);
                            c2318031Fhe.getClass();
                            C2318031Fhe.LIZIZ("CheckUpdateTask", strStringPlus2, null);
                            return;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.CheckUpdateTask", "checkedChannelCache", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String strStringPlus3 = Intrinsics.stringPlus("Json Parse Exception: ", e2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("CheckUpdateTask", strStringPlus3, null);
            }
        }
        LJJI(new EffectCheckUpdateResponse(true, null, 0));
    }

    public final void LJJ(EffectCheckUpdateResponse effectCheckUpdateResponse) {
        Boolean responseData = effectCheckUpdateResponse.getResponseData();
        if (responseData == null) {
            return;
        }
        boolean zBooleanValue = responseData.booleanValue();
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIILLIIL.LJJJ.LIZ(this.LJIIZILJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(Boolean.valueOf(zBooleanValue));
        }
        this.LJIILLIIL.LJJJ.LIZJ(this.LJIIZILJ);
    }

    public final void LJJI(EffectCheckUpdateResponse result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Boolean responseData = result.getResponseData();
        if (responseData == null) {
            return;
        }
        responseData.booleanValue();
        Map<String, String> map = this.LJIJJLI;
        if (map != null && Intrinsics.areEqual(map.get("is_on_success_current_thread"), ProfileManager.VERSION)) {
            LJJ(result);
        } else {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, result, 86));
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectCheckUpdateResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final /* bridge */ /* synthetic */ void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        LJJI((EffectCheckUpdateResponse) abstractC2317351FgY);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2316431Ff4(EffectConfig effectConfig, String taskFlag, String str, String str2, int i, Map<String, String> map) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = taskFlag;
        this.LJIJ = str;
        this.LJIJI = str2;
        this.LJIJJ = i;
        this.LJIJJLI = map;
        this.LJIL = new C2317631Fh0<>(null);
    }
}
