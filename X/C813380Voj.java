package X;

import X.C812910Vny;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS2S1020000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.bytedance.zdplib.Delta;
import net.bytedance.zdplib.DeltaSignerVerifier;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Voj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813380Voj extends AbstractC813310Voc<C813400Vol, String> {
    public static final /* synthetic */ KProperty[] LJIIJ;
    public Delta LJI;
    public C813370Voi LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C813380Voj.class), "encryptionSp", "getEncryptionSp()Landroid/content/SharedPreferences;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C813380Voj.class), "gson", "getGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl2);
        LJIIJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.AbstractC813310Voc
    public final boolean LIZ() {
        return true;
    }

    @Override // X.AbstractC813310Voc
    public final String LIZLLL() {
        return "ree_create_key_log";
    }

    @Override // X.AbstractC813310Voc
    public final String LJFF() {
        return "sp_key_private_key_ree";
    }

    @Override // X.AbstractC813310Voc
    public final String LJII() {
        return "sp_key_public_key_ree";
    }

    public final SharedPreferences LJIIJJI() {
        Lazy lazy = this.LJIIIIZZ;
        KProperty[] kPropertyArr = LJIIJ;
        return (SharedPreferences) lazy.getValue();
    }

    @Override // X.AbstractC813310Voc
    public final boolean LIZIZ() {
        String string = this.LIZIZ.getString(LJI(), null);
        String string2 = this.LIZIZ.getString(LJ(), null);
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIILL() throws JSONException {
        if (this.LJI != null) {
            return true;
        }
        TicketGuardEventHelper ticketGuardEventHelper = TicketGuardEventHelper.LJ;
        ticketGuardEventHelper.getClass();
        TicketGuardEventHelper.LJ("load_remote_cert_start", "all", null, null, 0, null);
        String string = LJIIJJI().getString("sp_key_server_cert", null);
        if (string != null && string.length() != 0) {
            try {
                Lazy lazy = this.LJIIIZ;
                KProperty[] kPropertyArr = LJIIJ;
                C813370Voi c813370Voi = (C813370Voi) ((Gson) lazy.getValue()).fromJson(string, C813370Voi.class);
                this.LJII = c813370Voi;
                if (c813370Voi != null) {
                    TicketGuardEventHelper.LJIIL(c813370Voi.LIZLLL());
                } else {
                    ticketGuardEventHelper.getClass();
                    TicketGuardEventHelper.LJ("load_remote_cert_finish", "all", "not empty in sp, gson parsing success, but empty result", null, -1, null);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "tryInitEncryption", "java/lang/Throwable", ProfileManager.VERSION);
                LJIIJJI().edit().remove("sp_key_server_cert").apply();
                String stackTraceString = Log.getStackTraceString(th);
                Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(ignore)");
                TicketGuardEventHelper.LJIILIIL("load_server_cert", string, stackTraceString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gson parsing error, e=");
                sb.append(th.getMessage());
                sb.append(", originText=");
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                TicketGuardEventHelper.LJ.getClass();
                TicketGuardEventHelper.LJ("load_remote_cert_finish", "all", strRelease, null, -1, null);
            }
        } else {
            ticketGuardEventHelper.getClass();
            TicketGuardEventHelper.LJ("load_remote_cert_finish", "all", "empty in sp", null, -1, null);
        }
        return LJIILLIIL(this.LJII, false);
    }

    public C813380Voj(Context context) {
        super(context);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 54));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(103));
    }

    @Override // X.AbstractC813310Voc
    public final AbstractC813540Voz LIZJ(String str) throws JSONException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String pri = DeltaSignerVerifier.LIZ();
            DeltaSignerVerifier deltaSignerVerifier = new DeltaSignerVerifier(pri);
            String pub2 = deltaSignerVerifier.LIZJ();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                SharedPreferences.Editor editorEdit = this.LIZIZ.edit();
                editorEdit.putString(LJI(), pub2);
                editorEdit.putString(LJ(), pri);
                editorEdit.apply();
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                C812910Vny.LIZ("ReeKeyHelper", "ree 生成 Key pair 成功");
                TicketGuardEventHelper.LJIIIIZZ(System.currentTimeMillis() - jCurrentTimeMillis, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis3 - jCurrentTimeMillis2, null, str, 0, true);
                Intrinsics.checkExpressionValueIsNotNull(pub2, "pub");
                Intrinsics.checkExpressionValueIsNotNull(pri, "pri");
                return new C813400Vol(true, pub2, deltaSignerVerifier);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "generateKeyPair", "java/lang/Throwable", ProfileManager.VERSION);
                String stackTraceString = Log.getStackTraceString(th);
                Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(e)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ree 生成 Key pair 失败, exception=");
                sb.append(stackTraceString);
                C812910Vny.LIZ("ReeKeyHelper", StringBuilderCache.release(sb));
                TicketGuardEventHelper.LJIIIIZZ(0L, 0L, 0L, stackTraceString, str, -1, true);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.bytedance.android.sdk.bdticketguard.key.ReeKeyHelper$loadKeyPair$1] */
    @Override // X.AbstractC813310Voc
    public final AbstractC813540Voz LJIIIIZZ(final String str) throws JSONException {
        ?? r9 = new Function3<Long, Long, Long, Unit>() { // from class: com.bytedance.android.sdk.bdticketguard.key.ReeKeyHelper$loadKeyPair$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public final void invoke(long j, long j2, long j3) throws JSONException {
                C812910Vny.LIZ("ReeKeyHelper", "ree 加载 Key pair 成功");
                TicketGuardEventHelper.LJIIIIZZ(System.currentTimeMillis() - j, j3, j2, null, str, 0, false);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, Long l3) throws JSONException {
                invoke(l.longValue(), l2.longValue(), l3.longValue());
                return Unit.INSTANCE;
            }
        };
        ALambdaS70S1000000_19 aLambdaS70S1000000_19 = new ALambdaS70S1000000_19(str, 23);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String string = this.LIZIZ.getString(LJI(), null);
            String string2 = this.LIZIZ.getString(LJ(), null);
            if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                DeltaSignerVerifier deltaSignerVerifier = new DeltaSignerVerifier(string2);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (Intrinsics.areEqual(string, deltaSignerVerifier.LIZJ())) {
                    r9.invoke(jCurrentTimeMillis, jCurrentTimeMillis2 - jCurrentTimeMillis, jCurrentTimeMillis3 - jCurrentTimeMillis2);
                    return new C813400Vol(false, string, deltaSignerVerifier);
                }
                aLambdaS70S1000000_19.invoke$0("sp内容与deltaSignerVerifier恢复的不一致");
                return null;
            }
            aLambdaS70S1000000_19.invoke$0("sp内容为空");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "loadKeyPair", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception=");
            sb.append(Log.getStackTraceString(th));
            aLambdaS70S1000000_19.invoke$0(StringBuilderCache.release(sb));
            return null;
        }
    }

    public final byte[] LJIIL(String str, byte[] bArr) {
        C809820Viz.LJJIJIIJI.getClass();
        C0VZ5 c0vz5 = C809820Viz.LJ;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        boolean zBooleanValue = ((Boolean) c0vz5.LIZ().LIZ()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) C809820Viz.LJIIJ.LIZ().LIZ()).booleanValue();
        ALambdaS2S1020000_19 aLambdaS2S1020000_19 = new ALambdaS2S1020000_19(str, zBooleanValue, zBooleanValue2, 0);
        ALambdaS2S1020000_19 aLambdaS2S1020000_192 = new ALambdaS2S1020000_19(zBooleanValue, str, zBooleanValue2, 1);
        Delta delta = this.LJI;
        if (delta == null) {
            aLambdaS2S1020000_192.invoke$1("delta 为空");
            return null;
        }
        try {
            long jNanoTime = System.nanoTime();
            byte[] bArrLJIILIIL = LJIILIIL(delta, bArr, zBooleanValue, zBooleanValue2);
            aLambdaS2S1020000_19.invoke$0(System.nanoTime() - jNanoTime);
            return bArrLJIILIIL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "hmac", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(e)");
            aLambdaS2S1020000_192.invoke$1(stackTraceString);
            return null;
        }
    }

    public final byte[] LJIILJJIL(String str, byte[] bArr) throws JSONException {
        ALambdaS70S1000000_19 aLambdaS70S1000000_19 = new ALambdaS70S1000000_19(str, 24);
        ALambdaS70S1000000_19 aLambdaS70S1000000_192 = new ALambdaS70S1000000_19(str, 25);
        C813400Vol c813400Vol = (C813400Vol) this.LIZ;
        if (c813400Vol == null) {
            aLambdaS70S1000000_192.invoke$2("获取私钥失败");
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrLIZIZ = c813400Vol.LIZJ.LIZIZ(bArr);
            aLambdaS70S1000000_19.invoke$1(System.currentTimeMillis() - jCurrentTimeMillis);
            return bArrLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "sign", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(e)");
            aLambdaS70S1000000_192.invoke$2(stackTraceString);
            return null;
        }
    }

    public final boolean LJIILLIIL(C813370Voi c813370Voi, boolean z) throws JSONException {
        Delta delta;
        if (c813370Voi == null) {
            TicketGuardEventHelper.LJ.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_desc", "server cert empty");
            TicketGuardEventHelper.onEvent("bd_ticket_guard_delta_instance_fail", jSONObject);
            return false;
        }
        try {
            K k = this.LIZ;
            if (k == 0) {
                TicketGuardEventHelper.LJ.getClass();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_desc", "keyobject empty");
                TicketGuardEventHelper.onEvent("bd_ticket_guard_delta_instance_fail", jSONObject2);
            } else if (((C813400Vol) k).LIZJ == null) {
                TicketGuardEventHelper.LJ.getClass();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("error_desc", "deltaSigner empty");
                TicketGuardEventHelper.onEvent("bd_ticket_guard_delta_instance_fail", jSONObject3);
            } else {
                DeltaSignerVerifier deltaSignerVerifier = ((C813400Vol) k).LIZJ;
                if (deltaSignerVerifier != null) {
                    delta = new Delta(deltaSignerVerifier.LIZIZ, c813370Voi.LIZJ());
                } else {
                    delta = null;
                }
                this.LJI = delta;
            }
            if (z) {
                SharedPreferences.Editor editorEdit = LJIIJJI().edit();
                Lazy lazy = this.LJIIIZ;
                KProperty[] kPropertyArr = LJIIJ;
                editorEdit.putString("sp_key_server_cert", ((Gson) lazy.getValue()).toJson(c813370Voi)).apply();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.ReeKeyHelper", "updateEncryption", "java/lang/Throwable", ProfileManager.VERSION);
            KProperty[] kPropertyArr2 = TicketGuardEventHelper.LIZ;
            JSONObject jSONObject4 = new JSONObject();
            TicketGuardEventHelper.LJ.getClass();
            jSONObject4.put("error_desc", TicketGuardEventHelper.LIZIZ(th));
            TicketGuardEventHelper.onEvent("bd_ticket_guard_delta_instance_fail", jSONObject4);
        }
        if (this.LJI == null) {
            return false;
        }
        return true;
    }

    public static byte[] LJIILIIL(Delta delta, byte[] bArr, boolean z, boolean z2) throws IllegalStateException, InvalidKeyException {
        if (z) {
            byte[] key = delta.LIZ;
            if (z2) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                if (key.length == 0) {
                    "HMAC key cannot be empty".toString();
                    throw new IllegalStateException("HMAC key cannot be empty");
                }
                C813450Voq c813450Voq = C813470Vos.LIZIZ.get();
                if (c813450Voq != null) {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(key, "HmacSHA256");
                    SecretKeySpec secretKeySpec2 = c813450Voq.LIZIZ;
                    if (secretKeySpec2 == null || !secretKeySpec2.equals(secretKeySpec)) {
                        c813450Voq.LIZ.init(secretKeySpec);
                        c813450Voq.LIZIZ = secretKeySpec;
                    }
                    byte[] bArrDoFinal = c813450Voq.LIZ.doFinal(bArr);
                    Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "context.mac.doFinal(data)");
                    return bArrDoFinal;
                }
                throw new RuntimeException("hmacContext is null, Mac probably failed to init");
            }
            Intrinsics.checkExpressionValueIsNotNull(key, "key");
            Mac mac = C813470Vos.LIZ.get();
            if (mac != null) {
                mac.init(new SecretKeySpec(key, "HmacSHA256"));
                byte[] hmacBytes = mac.doFinal(bArr);
                Intrinsics.checkExpressionValueIsNotNull(hmacBytes, "hmacBytes");
                return hmacBytes;
            }
            throw new RuntimeException("mac is null");
        }
        MessageDigest messageDigest = delta.LIZJ.get();
        messageDigest.update(delta.LIZ);
        byte[] bArrDigest = messageDigest.digest(bArr);
        Intrinsics.checkExpressionValueIsNotNull(bArrDigest, "delta.hmac(data)");
        return bArrDigest;
    }
}
