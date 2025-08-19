package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.xiaomi.mipush.sdk.Constants;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1GAW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAW {
    public static Keva LIZIZ;
    public static C1GAZ LIZJ;
    public static String LIZLLL;
    public static Uri LJ;
    public static long LJFF;
    public static String LJIIJ;
    public static final C1GAW LIZ = new C1GAW();
    public static final AtomicBoolean LJI = new AtomicBoolean(false);
    public static final AtomicBoolean LJII = new AtomicBoolean(false);
    public static final boolean LJIIIIZZ = true;
    public static final Set<String> LJIIIZ = new LinkedHashSet();
    public static final ArrayList<String> LJIIJJI = new ArrayList<>();

    public static void LIZLLL() {
        C1G1A defaultResourceLoader;
        if (LIZJ != null && LJI.compareAndSet(false, true)) {
            C1GAZ c1gaz = LIZJ;
            if (c1gaz == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                c1gaz = null;
            }
            c1gaz.getClass();
            if (LJII.get()) {
                C1GAZ c1gaz2 = LIZJ;
                if (c1gaz2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz2 = null;
                }
                long j = c1gaz2.LIZIZ;
                if (j <= 0 || System.currentTimeMillis() - LJFF < j * 60 * 1000) {
                    return;
                }
            }
            C1GAZ c1gaz3 = LIZJ;
            if (c1gaz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                c1gaz3 = null;
            }
            c1gaz3.getClass();
            final Uri it = LJ;
            if (it == null) {
                if (LIZJ == null || LIZLLL == null) {
                    return;
                }
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("https");
                String str = LIZLLL;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apiHost");
                    str = null;
                }
                builder.authority(str);
                builder.appendPath("common");
                builder.appendQueryParameter(Constants.APP_ID, "349653");
                C1GAZ c1gaz4 = LIZJ;
                if (c1gaz4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz4 = null;
                }
                builder.appendQueryParameter("device_id", c1gaz4.LIZJ);
                C1GAZ c1gaz5 = LIZJ;
                if (c1gaz5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz5 = null;
                }
                c1gaz5.getClass();
                builder.appendQueryParameter("user_id", "");
                C1GAZ c1gaz6 = LIZJ;
                if (c1gaz6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz6 = null;
                }
                builder.appendQueryParameter("channel", c1gaz6.LJ);
                C1GAZ c1gaz7 = LIZJ;
                if (c1gaz7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz7 = null;
                }
                builder.appendQueryParameter("device_type", c1gaz7.LJFF);
                builder.appendQueryParameter("device_platform", "Android");
                C1GAZ c1gaz8 = LIZJ;
                if (c1gaz8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz8 = null;
                }
                builder.appendQueryParameter("os_version", c1gaz8.LJI);
                C1GAZ c1gaz9 = LIZJ;
                if (c1gaz9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz9 = null;
                }
                builder.appendQueryParameter("host_app_id", String.valueOf(c1gaz9.LIZ));
                C1GAZ c1gaz10 = LIZJ;
                if (c1gaz10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz10 = null;
                }
                builder.appendQueryParameter("host_app_name", c1gaz10.LIZLLL);
                C1GAZ c1gaz11 = LIZJ;
                if (c1gaz11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("appInfo");
                    c1gaz11 = null;
                }
                builder.appendQueryParameter("host_version", c1gaz11.LJII);
                builder.appendQueryParameter("sdk_version", "2.0.0");
                it = builder.build();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PIA Settings Url: ");
                sb.append(it);
                C1GBK.LJI(6, StringBuilderCache.release(sb), null);
                Intrinsics.checkNotNullExpressionValue(it, "it");
                LJ = it;
            }
            C1G1G<C1G1A> c1g1g = C1GBB.LIZLLL;
            if (c1g1g == null || (defaultResourceLoader = c1g1g.create()) == null) {
                defaultResourceLoader = new DefaultResourceLoader(null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[PIASettings] start fetching settings, URL: ");
            sb2.append(it);
            C1GBK.LJI(6, StringBuilderCache.release(sb2), null);
            defaultResourceLoader.LIZIZ(new InterfaceC1508420pFN() { // from class: X.1GAX
                public final /* synthetic */ InterfaceC1508420pFN<PiaMethod.Error> LIZ = null;
                public final /* synthetic */ InterfaceC1508420pFN<Unit> LIZIZ = null;

                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    InputStream data;
                    Object objCreateFailure;
                    C0WAR c0war = (C0WAR) obj;
                    C1GAW.LJI.set(false);
                    C1GAW.LJII.set(true);
                    C1GAW.LJFF = System.currentTimeMillis();
                    if (c0war != null && (data = c0war.getData()) != null) {
                        InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN = this.LIZ;
                        InterfaceC1508420pFN<Unit> interfaceC1508420pFN2 = this.LIZIZ;
                        try {
                            C1GAW.LIZ.getClass();
                            C1GAW.LIZJ(data);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pi.co.set.SettingService$updateAsync$3", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            if (interfaceC1508420pFN != null) {
                                interfaceC1508420pFN.accept(new PiaMethod.Error(-10002, thM1869exceptionOrNullimpl.getMessage()));
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[PIASettings] Exception happened when handling settings stream. Error: ");
                            sb3.append(thM1869exceptionOrNullimpl);
                            C1GBK.LIZLLL(6, StringBuilderCache.release(sb3), null);
                        }
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            if (interfaceC1508420pFN2 != null) {
                                interfaceC1508420pFN2.accept(null);
                            }
                            C1GBK.LJI(6, "[PIASettings] Update Async settings success.", null);
                        }
                    }
                }
            }, new InterfaceC1508420pFN() { // from class: X.1GAY
                public final /* synthetic */ InterfaceC1508420pFN<PiaMethod.Error> LIZ = null;

                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj) {
                    Throwable th = (Throwable) obj;
                    C1GAW c1gaw = C1GAW.LIZ;
                    InterfaceC1508420pFN<PiaMethod.Error> interfaceC1508420pFN = this.LIZ;
                    if (interfaceC1508420pFN != null) {
                        interfaceC1508420pFN.accept(new PiaMethod.Error(-10001, th.getMessage()));
                    }
                    c1gaw.getClass();
                    C1GAW.LJI.set(false);
                    C1GBK.LIZLLL(4, "Update settings error:", th);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[PIASettings] Update Async settings failed. Error: ");
                    sb3.append(th.getMessage());
                    C1GBK.LJI(6, StringBuilderCache.release(sb3), null);
                }
            }, new InterfaceC1526160phz() { // from class: X.1GAb
                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ Map getOptions() {
                    return null;
                }

                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ Map getRequestHeaders() {
                    return null;
                }

                @Override // X.InterfaceC1526160phz
                public final /* synthetic */ boolean isForMainFrame() {
                    return false;
                }

                @Override // X.InterfaceC1526160phz
                public final Uri getUrl() {
                    return it;
                }
            }, LoadFrom.Online);
        }
    }

    public static void LIZ(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
            jsonReader.beginObject();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (jsonReader.hasNext()) {
                String name = jsonReader.nextName();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                if (StringsKt__StringsJVMKt.startsWith$default(name, "page/", false, 2, null)) {
                    try {
                        LIZ.getClass();
                        LIZIZ(name, jsonReader, linkedHashSet);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.set.SettingService", "handleDataReader", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            Set<String> set = LJIIIZ;
            set.clear();
            set.addAll(linkedHashSet);
            return;
        }
        jsonReader.skipValue();
    }

    public static void LIZJ(InputStream inputStream) throws Throwable {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        Throwable th = null;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (Intrinsics.areEqual(jsonReader.nextName(), "data")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(jsonReader.hashCode());
                    sb.append(LIZ.hashCode());
                    LJIIJ = StringBuilderCache.release(sb);
                    LIZ(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            CloseableKt.closeFinally(jsonReader, null);
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.pi.co.set.SettingService", "handleStream", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(jsonReader, th);
                throw th;
            }
        }
    }

    public static void LIZIZ(String str, JsonReader jsonReader, Set set) {
        Object objCreateFailure;
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            jsonReader.skipValue();
            return;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (Intrinsics.areEqual(jsonReader.nextName(), "val")) {
                Keva keva = null;
                if (StringsKt__StringsJVMKt.startsWith$default(str, "page/", false, 2, null)) {
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        JsonArray jsonArray = new JsonArray();
                        String strNextString = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName = jsonReader.nextName();
                            if (strNextName != null) {
                                int iHashCode = strNextName.hashCode();
                                if (iHashCode != -290659267) {
                                    if (iHashCode != 116079) {
                                        if (iHashCode == 351608024 && strNextName.equals("version")) {
                                            if (jsonReader.peek() == JsonToken.STRING) {
                                                strNextString2 = jsonReader.nextString();
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                    } else if (strNextName.equals("url")) {
                                        if (jsonReader.peek() == JsonToken.STRING) {
                                            strNextString = jsonReader.nextString();
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                    }
                                } else if (strNextName.equals("features")) {
                                    if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                                        jsonReader.beginArray();
                                        while (jsonReader.hasNext()) {
                                            if (jsonReader.peek() == JsonToken.STRING) {
                                                jsonArray.add(jsonReader.nextString());
                                            } else {
                                                jsonReader.skipValue();
                                            }
                                        }
                                        jsonReader.endArray();
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                            }
                            jsonReader.skipValue();
                        }
                        jsonReader.endObject();
                        if (strNextString != null && strNextString.length() != 0) {
                            try {
                                objCreateFailure = C029N.LJ(Uri.parse(strNextString), null);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.pi.co.set.SettingService", "updateSettings2Page", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            String str2 = (String) objCreateFailure;
                            if (str2 != null && str2.length() != 0) {
                                JsonObject jsonObject = new JsonObject();
                                String str3 = LJIIJ;
                                if (str3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("version");
                                    str3 = null;
                                }
                                jsonObject.addProperty("version", str3);
                                jsonObject.addProperty("url", strNextString);
                                jsonObject.addProperty("manifestVersion", strNextString2);
                                jsonObject.add("features", jsonArray);
                                Keva keva2 = LIZIZ;
                                if (keva2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("settings");
                                } else {
                                    keva = keva2;
                                }
                                keva.storeString(str2, jsonObject.toString());
                                set.add(str2);
                            }
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                } else {
                    jsonReader.skipValue();
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }
}
