package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.02K8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02K8 extends C02KG {
    public final C02KA LIZJ;

    @Override // X.C02KG
    public final String LIZ() {
        return (String) this.LIZJ.execute();
    }

    public static ArrayList<String> LIZLLL(Context context, String str) {
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "keva/repo").getAbsolutePath();
        List<File> listLIZIZ = C627302Qa.LIZIZ(absolutePath, false);
        ArrayList<String> arrayList = new ArrayList<>();
        if (listLIZIZ != null) {
            try {
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (it.hasNext()) {
                    File file = (File) it.next();
                    if (file != null && file.exists() && file.isDirectory()) {
                        String strSubstring = file.getAbsolutePath().substring(file.getAbsolutePath().indexOf(absolutePath) + absolutePath.length() + 1);
                        if (strSubstring.matches(C02KG.LIZIZ(str))) {
                            arrayList.add(strSubstring);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.cm.kev14", "gmat4kev2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public static C02KG LIZJ(final Context context, final JsonObject jsonObject) {
        String asString = jsonObject.get("cmd").getAsString();
        final Object hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        hashSet = 0;
        if (asString.startsWith("delete keva")) {
            if (!jsonObject.has("key") && jsonObject.has("repo")) {
                final ArrayList<String> arrayListLIZLLL = LIZLLL(context, jsonObject.get("repo").getAsString());
                return new C02K8(context, jsonObject, new C02KG(context, jsonObject, arrayListLIZLLL, hashSet) { // from class: X.02EC
                    public final String LIZJ;
                    public final List<String> LIZLLL;

                    @Override // X.C02KG
                    public final String LIZ() {
                        List<String> list = this.LIZLLL;
                        if (list != null && list.size() != 0) {
                            for (String str : this.LIZLLL) {
                                if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(this.LIZJ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).clear();
                                    return String.format("del keva repo %s", str);
                                }
                                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LIZJ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).erase(this.LIZJ);
                                    return String.format("del keva key repo %s key %s", str, this.LIZJ);
                                }
                            }
                            return "invalid keva del op";
                        }
                        return "invalid keva del op";
                    }

                    {
                        this.LIZJ = hashSet;
                        this.LIZLLL = arrayListLIZLLL;
                    }
                });
            }
            if (jsonObject.has("key") && jsonObject.has("repo") && (!jsonObject.has("valueType") || !jsonObject.has("value"))) {
                String asString2 = jsonObject.get("repo").getAsString();
                final String asString3 = jsonObject.get("key").getAsString();
                final ArrayList<String> arrayListLIZLLL2 = LIZLLL(context, asString2);
                return new C02K8(context, jsonObject, new C02KG(context, jsonObject, arrayListLIZLLL2, asString3) { // from class: X.02EC
                    public final String LIZJ;
                    public final List<String> LIZLLL;

                    @Override // X.C02KG
                    public final String LIZ() {
                        List<String> list = this.LIZLLL;
                        if (list != null && list.size() != 0) {
                            for (String str : this.LIZLLL) {
                                if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(this.LIZJ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).clear();
                                    return String.format("del keva repo %s", str);
                                }
                                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LIZJ)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).erase(this.LIZJ);
                                    return String.format("del keva key repo %s key %s", str, this.LIZJ);
                                }
                            }
                            return "invalid keva del op";
                        }
                        return "invalid keva del op";
                    }

                    {
                        this.LIZJ = asString3;
                        this.LIZLLL = arrayListLIZLLL2;
                    }
                });
            }
        } else if (asString.startsWith("set keva")) {
            String asString4 = jsonObject.get("repo").getAsString();
            final String asString5 = jsonObject.get("key").getAsString();
            JsonElement jsonElement = jsonObject.get("value");
            if (jsonElement != null) {
                if (jsonElement.isJsonPrimitive()) {
                    String asString6 = jsonObject.get("valueType").getAsString();
                    asString6.getClass();
                    switch (asString6.hashCode()) {
                        case -891985903:
                            if (asString6.equals("string")) {
                                hashSet = jsonElement.getAsString();
                                break;
                            }
                            break;
                        case 104431:
                            if (asString6.equals("int")) {
                                hashSet = Integer.valueOf(jsonElement.getAsInt());
                                break;
                            }
                            break;
                        case 3327612:
                            if (asString6.equals("long")) {
                                hashSet = Long.valueOf(jsonElement.getAsLong());
                                break;
                            }
                            break;
                        case 64711720:
                            if (asString6.equals("boolean")) {
                                hashSet = Boolean.valueOf(jsonElement.getAsBoolean());
                                break;
                            }
                            break;
                        case 97526364:
                            if (asString6.equals("float")) {
                                hashSet = Float.valueOf(jsonElement.getAsFloat());
                                break;
                            }
                            break;
                    }
                } else if (jsonElement.isJsonArray()) {
                    hashSet = new HashSet();
                    Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().getAsString());
                    }
                }
            }
            final ArrayList<String> arrayListLIZLLL3 = LIZLLL(context, asString4);
            return new C02K8(context, jsonObject, new C02KG(context, jsonObject, arrayListLIZLLL3, asString5, hashSet) { // from class: X.02EB
                public final String LIZJ;
                public final List<String> LIZLLL;
                public final Object LJ;

                @Override // X.C02KG
                public final String LIZ() {
                    List<String> list = this.LIZLLL;
                    if (list != null && list.size() != 0) {
                        Iterator<String> it2 = this.LIZLLL.iterator();
                        while (it2.hasNext()) {
                            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(it2.next(), 1);
                            Object obj = this.LJ;
                            if (obj != null) {
                                if (obj instanceof Integer) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(this.LIZJ, ((Integer) obj).intValue());
                                } else if (obj instanceof Float) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeFloat(this.LIZJ, ((Float) obj).floatValue());
                                } else if (obj instanceof String) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString(this.LIZJ, (String) obj);
                                } else if (obj instanceof Long) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(this.LIZJ, ((Long) obj).longValue());
                                } else if (obj instanceof Boolean) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(this.LIZJ, ((Boolean) obj).booleanValue());
                                } else if (obj instanceof Set) {
                                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringSet(this.LIZJ, (Set) obj);
                                }
                            }
                        }
                    }
                    return String.format("put key %s successfully", this.LIZJ);
                }

                {
                    this.LIZJ = asString5;
                    this.LIZLLL = arrayListLIZLLL3;
                    this.LJ = hashSet;
                }
            });
        }
        return new C02K9(context, String.format("SpOpExecutor unsupport cmd %s", asString));
    }

    public C02K8(Context context, JsonElement jsonElement, C02KG c02kg) {
        super(context, jsonElement);
        this.LIZJ = c02kg;
    }
}
