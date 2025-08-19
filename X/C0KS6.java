package X;

import X.C0KS6;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KS6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KS6 extends AbstractC1506330pC0 implements ActivityResultListener {
    public InterfaceC537170KvI a;
    public Context b;
    public int c;
    public String d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public String i;
    public boolean j;
    public final String k;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0KS6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.c = 1;
        this.d = "";
        this.g = 60;
        this.h = 15;
        this.i = "";
        this.k = "ecChooseMedia";
    }

    public static boolean LIZIZ(Context context) {
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") == 0) {
                return true;
            }
            if (TargetSdkAdaptKt.needAdaptToTarget34() && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                return true;
            }
            return false;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("msg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "senfares", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        InterfaceC537170KvI interfaceC537170KvI = this.a;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    public static List LIZJ(JSONObject jSONObject) {
        String strOptString;
        boolean z;
        String strRelease;
        String strLIZLLL;
        String strOptString2 = jSONObject.optString("media_type");
        String str = "";
        if (Intrinsics.areEqual(strOptString2, "image")) {
            strOptString = jSONObject.optString("media_path");
        } else if (!Intrinsics.areEqual(strOptString2, UGCMonitor.TYPE_VIDEO)) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("cover_path");
        }
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            strRelease = "";
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS137S1100000_12(strOptString, (String) taskCompletionSource, (TaskCompletionSource<String>) 12));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errorMsg: compressUploadImageTaskFail, ");
                sb.append(e.getMessage());
                taskCompletionSource.trySetResult(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Task task = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
            try {
                task.waitForCompletion();
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "gbas2", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                if (e2.getMessage() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorMsg: compressUploadImageTaskFail, ");
                    sb2.append(e2.getMessage());
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            strRelease = "";
            String str2 = (String) task.getResult();
            if (str2 != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "errorMsg: ", false, 2, null)) {
                    strLIZLLL = "";
                } else {
                    try {
                        strLIZLLL = FileUtils.LIZLLL((String) task.getResult());
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "encodeFileToBase64Binary(...)");
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "gbas2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        if (e3.getMessage() != null) {
                            strRelease = "errorMsg: encodeFileToBase64BinaryFail, " + e3.getMessage();
                        }
                        strLIZLLL = "";
                    }
                    str2 = strRelease;
                }
                strRelease = str2;
                str = strLIZLLL;
            }
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, strRelease});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        final Activity activity;
        final Activity activity2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.b = context;
        this.a = iReturn;
        this.c = params.optInt("maxCount", 1);
        String strOptString = params.optString("sourceType", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.d = strOptString;
        this.e = params.optBoolean("saveToPhotoAlbum", false);
        this.f = params.optBoolean("needBase64Data", false);
        this.g = params.optInt("albumDuration", 60);
        this.h = params.optInt("cameraDuration", 15);
        String strOptString2 = params.optString("nextButtonTitle", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.i = strOptString2;
        this.j = params.optBoolean("getExif", false);
        Object obj = this.b;
        if (obj instanceof IActivityResult) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
            ((IActivityResult) obj).setActivityResultListener(this);
        } else {
            if (!(obj instanceof C14RO)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.appcompat.widget.TintContextWrapper");
            Context baseContext = ((ContextWrapper) obj).getBaseContext();
            if (!(baseContext instanceof IActivityResult)) {
                return;
            }
            ((IActivityResult) baseContext).setActivityResultListener(this);
            this.b = baseContext;
        }
        String str = this.d;
        if (Intrinsics.areEqual(str, "album")) {
            Context context2 = this.b;
            if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                ArrayList arrayList = new ArrayList();
                if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                    }
                    arrayList.add("android.permission.READ_MEDIA_IMAGES");
                    arrayList.add("android.permission.READ_MEDIA_VIDEO");
                } else if (C232800oN.LIZ()) {
                    arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
                } else {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
                if (!LIZIZ(activity2)) {
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    if (!EzPermission.isAllGranted(activity2, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-ecom_bullet_choose_media_store_share"));
                        ezPermissionRequestBuilderWith.permissions(arrayList);
                        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.ECChooseMediaMethod$startMediaChooseActivity$2
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                                Intrinsics.checkNotNullParameter(list, "<unused var>");
                                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                                if (!z) {
                                    C0KS6 c0ks6 = this;
                                    Activity activity3 = activity2;
                                    c0ks6.getClass();
                                    if (!C0KS6.LIZIZ(activity3)) {
                                        this.LIZLLL("cancel for permission");
                                        return;
                                    }
                                }
                                AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS485S0200000_12(activity2, this, 68));
                            }
                        });
                        return;
                    }
                }
                AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS485S0200000_12(activity2, this, 67));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "camera")) {
            return;
        }
        Context context3 = this.b;
        if (!(context3 instanceof Activity) || (activity = (Activity) context3) == null) {
            return;
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith2 = EzPermission.with(activity, TokenCert.Companion.with("bpea-bullet_choose_media_permission"));
        ezPermissionRequestBuilderWith2.permissions(CollectionsKt__CollectionsKt.arrayListOf("android.permission.CAMERA"));
        ezPermissionRequestBuilderWith2.request(new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.ECChooseMediaMethod$startRecordActivity$1
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z) {
                    AsyncService.Companion.from(IExternalService.class).execute(new ALambdaS485S0200000_12(activity, this, 69));
                } else {
                    this.LIZLLL("cancel for permission");
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) throws Throwable {
        String stringExtra;
        String string;
        Object obj;
        LinkedHashMap linkedHashMap;
        JSONObject jSONObject;
        HashMap[] mapArr;
        int iIntValue;
        if (i2 != -1) {
            if (i2 == 0) {
                LIZLLL("cancel for activity_result");
                return true;
            }
            return true;
        }
        if (i != 2200) {
            return true;
        }
        if (intent != null) {
            stringExtra = intent.getStringExtra("key.media.choose.result");
        } else {
            stringExtra = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (stringExtra != null) {
            try {
                JSONArray jSONArray = new JSONArray(stringExtra);
                JSONObject jSONObject3 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i3);
                    JSONObject jSONObject5 = new JSONObject();
                    String strOptString = jSONObject4.optString("media_path");
                    jSONObject5.put("mediaType", jSONObject4.optString("media_type"));
                    jSONObject5.put("tempFilePath", strOptString);
                    jSONObject5.put("size", jSONObject4.optLong("size"));
                    if (this.f) {
                        Intrinsics.checkNotNull(jSONObject4);
                        List listLIZJ = LIZJ(jSONObject4);
                        String str = (String) listLIZJ.get(0);
                        String str2 = (String) listLIZJ.get(1);
                        if (str2.length() > 0) {
                            jSONObject5.put("base64DataErrorMsg", str2);
                        }
                        jSONObject5.put("base64Data", str);
                    }
                    boolean zIsExifPermissionSwitchOn = SettingServiceImpl.LIZ().isExifPermissionSwitchOn();
                    if (this.j && zIsExifPermissionSwitchOn) {
                        try {
                            Intrinsics.checkNotNull(strOptString);
                            try {
                                if (StringsKt__StringsJVMKt.startsWith$default(strOptString, MiPushMessage.KEY_CONTENT, false, 2, null)) {
                                    Context context = this.b;
                                    if (context != null) {
                                        Uri uri = Uri.parse(strOptString);
                                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                        try {
                                            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, new String[]{"_data"}, null, null, null);
                                            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                                                try {
                                                    Integer numValueOf = Integer.valueOf(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst();
                                                    if (numValueOf == null) {
                                                        iIntValue = 0;
                                                    } else {
                                                        iIntValue = numValueOf.intValue();
                                                    }
                                                    string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iIntValue);
                                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                                    throw th;
                                                }
                                            } else {
                                                string = null;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } else {
                                        string = null;
                                    }
                                } else {
                                    string = strOptString;
                                }
                                if (string != null) {
                                    strOptString = string;
                                }
                                ExifInterface exifInterface = new ExifInterface(strOptString);
                                Field[] declaredFields = ExifInterface.class.getDeclaredFields();
                                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                                int length2 = declaredFields.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length2) {
                                        obj = null;
                                        break;
                                    }
                                    Field field = declaredFields[i4];
                                    if (Intrinsics.areEqual(field.getName(), "mAttributes")) {
                                        field.setAccessible(true);
                                        obj = field.get(exifInterface);
                                        break;
                                    }
                                    i4++;
                                }
                                if ((obj instanceof HashMap[]) && (mapArr = (HashMap[]) obj) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (HashMap map : mapArr) {
                                        Set setEntrySet = map.entrySet();
                                        try {
                                            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                                            CollectionsKt__MutableCollectionsKt.addAll(arrayList, setEntrySet);
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                                            C344170DUm.LIZJ("error getting exif_info in ecChooseMedia");
                                            jSONArray2.put(jSONObject5);
                                        }
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        Intrinsics.checkNotNull(entry);
                                        Pair pair = new Pair(entry.getKey(), entry.getValue());
                                        linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                                    }
                                    linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                                    for (Object obj2 : linkedHashMap2.entrySet()) {
                                        linkedHashMap.put(((Map.Entry) obj2).getKey(), exifInterface.getAttribute((String) ((Map.Entry) obj2).getKey()));
                                    }
                                } else {
                                    linkedHashMap = null;
                                }
                                if (linkedHashMap == null || (jSONObject = ECHybridGsonUtilKt.toJSONObject(linkedHashMap)) == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject5.put("exif_info", jSONObject);
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                    jSONArray2.put(jSONObject5);
                }
                jSONObject3.put("tempFiles", jSONArray2);
                jSONObject2 = jSONObject3;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject2 = new JSONObject();
            }
        }
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.put("code", 1);
            jSONObject6.put("data", jSONObject2);
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.hy.js.ecc1", "sensures", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        InterfaceC537170KvI interfaceC537170KvI = this.a;
        if (interfaceC537170KvI == null) {
            return true;
        }
        interfaceC537170KvI.onRawSuccess(jSONObject6);
        return true;
    }
}
