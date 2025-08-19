package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.download.DownloadType;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1FcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314761FcN implements InterfaceC2314811FcS {
    public final EffectConfig LIZ;

    public C2314761FcN(EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZ = effectConfig;
    }

    @Override // X.InterfaceC2314811FcS
    public final C2314901Fcb<C2316131Fea> fetchEffect(final C2301681EwN arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        C2314511Fby c2314511Fby = new C2314511Fby();
        INetworkClient iNetworkClient = this.LIZ.LJIL.LIZ;
        Intrinsics.checkNotNull(iNetworkClient);
        INetworkClient networkClient = iNetworkClient;
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        c2314511Fby.LIZIZ = networkClient;
        final EffectConfig effectConfig = this.LIZ;
        c2314511Fby.LIZLLL = new InterfaceC2316341Fev(arguments, effectConfig) { // from class: X.1FcI
            public final C2301681EwN LIZ;
            public final EffectConfig LIZIZ;
            public final Effect LIZJ;

            /* JADX WARN: Removed duplicated region for block: B:116:0x02dc  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x0391  */
            /* JADX WARN: Removed duplicated region for block: B:170:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:182:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00e6 A[Catch: Exception -> 0x029a, TryCatch #12 {Exception -> 0x029a, blocks: (B:24:0x00ca, B:26:0x00dc, B:31:0x00e6, B:33:0x00f0), top: B:186:0x00ca }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x012d A[Catch: Exception -> 0x0294, TRY_LEAVE, TryCatch #7 {Exception -> 0x0294, blocks: (B:46:0x0121, B:47:0x0129, B:49:0x012d), top: B:178:0x0112 }] */
            /* JADX WARN: Removed duplicated region for block: B:77:0x020d A[Catch: Exception -> 0x028e, TryCatch #1 {Exception -> 0x028e, blocks: (B:75:0x0207, B:77:0x020d, B:79:0x0217, B:80:0x0222, B:82:0x0226, B:84:0x0231, B:86:0x0237, B:87:0x0240, B:89:0x0255, B:90:0x0260, B:92:0x0266, B:94:0x026e), top: B:169:0x0207 }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0226 A[Catch: Exception -> 0x028e, TryCatch #1 {Exception -> 0x028e, blocks: (B:75:0x0207, B:77:0x020d, B:79:0x0217, B:80:0x0222, B:82:0x0226, B:84:0x0231, B:86:0x0237, B:87:0x0240, B:89:0x0255, B:90:0x0260, B:92:0x0266, B:94:0x026e), top: B:169:0x0207 }] */
            @Override // X.InterfaceC2316341Fev
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(java.lang.String r32) throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 1071
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2314711FcI.LIZ(java.lang.String):boolean");
            }

            {
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                this.LIZ = arguments;
                this.LIZIZ = effectConfig;
                this.LIZJ = arguments.LIZ;
            }
        };
        final Effect effect = arguments.LIZ;
        c2314511Fby.LIZ = new InterfaceC2316061FeT(effect) { // from class: X.1FcM
            public final Effect LIZ;

            {
                Intrinsics.checkNotNullParameter(effect, "effect");
                this.LIZ = effect;
            }

            @Override // X.InterfaceC2316061FeT
            public final String LIZ(C2315921FeF inputStream, long j, InterfaceC2316021FeP interfaceC2316021FeP) throws Exception {
                String uri;
                InterfaceC2314781FcP interfaceC2314781FcP;
                Intrinsics.checkNotNullParameter(inputStream, "inputStream");
                String strLJIIIIZZ = C2315281FdD.LJIIIIZZ(this.LIZ.getZipPath());
                if (strLJIIIIZZ == null) {
                    return null;
                }
                InterfaceC2315181Fd3 interfaceC2315181Fd3LIZ = C2315471FdW.LIZ(strLJIIIIZZ);
                if (interfaceC2315181Fd3LIZ instanceof C2314941Fcf) {
                    Integer url_type = this.LIZ.getFile_url().getUrl_type();
                    if (url_type != null && url_type.intValue() == 1) {
                        uri = this.LIZ.getFile_url().getMd5();
                    } else {
                        uri = this.LIZ.getFile_url().getUri();
                    }
                    System.currentTimeMillis();
                    C2315241Fd9 c2315241Fd9 = (C2315241Fd9) interfaceC2315181Fd3LIZ;
                    Effect effect2 = this.LIZ;
                    ALambdaS976S0100000_39 aLambdaS976S0100000_39 = new ALambdaS976S0100000_39(interfaceC2316021FeP, 50);
                    c2315241Fd9.getClass();
                    Intrinsics.checkNotNullParameter(effect2, "effect");
                    Regex regex = C2315251FdA.LJIJJLI;
                    String strLIZJ = C2315291FdE.LIZJ(Intrinsics.stringPlus(effect2.getId(), ".zip"));
                    try {
                        Pair pairLJIIIZ = c2315241Fd9.LJIIIZ(strLIZJ, inputStream, uri, j, aLambdaS976S0100000_39);
                        if (((Boolean) pairLJIIIZ.getSecond()).booleanValue() && (interfaceC2314781FcP = C2314941Fcf.LJIIL.LIZ) != null) {
                            interfaceC2314781FcP.putString(effect2.getId(), effect2.getEffect_id());
                        }
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("effect ");
                        sb.append(effect2.getEffect_id());
                        sb.append(", name: ");
                        sb.append(effect2.getName());
                        sb.append(", key: ");
                        sb.append(strLIZJ);
                        sb.append(" end in disklrucache, result: ");
                        sb.append(((Boolean) pairLJIIIZ.getSecond()).booleanValue());
                        String strRelease = StringBuilderCache.release(sb);
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZ("EffectDiskLruCache", strRelease);
                        return (String) pairLJIIIZ.getFirst();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.EffectDiskLruCache", "writeEffectZip", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetch effect: ");
                        sb2.append(effect2.getEffect_id());
                        sb2.append(", name: ");
                        sb2.append(effect2.getName());
                        sb2.append(" key: ");
                        sb2.append(strLIZJ);
                        sb2.append(" write to disk failed!");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("EffectDiskLruCache", strRelease2, e);
                        if (!(e instanceof CurrentEditingException)) {
                            c2315241Fd9.remove(strLIZJ);
                        }
                        throw e;
                    }
                }
                Regex regex2 = C2315251FdA.LJIJJLI;
                String strLIZJ2 = C2315291FdE.LIZJ(Intrinsics.stringPlus(this.LIZ.getId(), ".zip"));
                if (interfaceC2315181Fd3LIZ != null) {
                    interfaceC2315181Fd3LIZ.LIZIZ(strLIZJ2, inputStream);
                }
                return this.LIZ.getZipPath();
            }
        };
        String zipPath = arguments.LIZ.getZipPath();
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        c2314511Fby.LJ = zipPath;
        c2314511Fby.LIZJ = DownloadType.EFFECT;
        return new C2314841FcV(arguments, c2314511Fby.LIZ(), this.LIZ);
    }
}
