package X;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.AddressInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class AsyncTaskC1803800wvn extends PthreadAsyncTask<String, Void, List<AddressInfo>> {

    /* renamed from: m, reason: collision with root package name */
    public static final Map<String, List<AddressInfo>> f3756m = new ConcurrentHashMap();
    public static final Map<String, Integer> n = new ConcurrentHashMap();
    public static final AtomicBoolean o = new AtomicBoolean(false);
    public final String h;
    public final WeakReference<Context> i;
    public final String j = "province";
    public int k = 2;
    public final InterfaceC1803810wvo l;

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        String[] strArr = (String[]) objArr;
        AppBrandLogger.d("LoadAddressTask", "start load :", strArr[0]);
        try {
            return loadDivisionFromJson(strArr[0]);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.add.loa3", "doinba", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("LoadAddressTask", e);
            return null;
        }
    }

    public final List<AddressInfo> loadDivisionFromCache(String str) {
        AppBrandLogger.e("LoadAddressTask", "queryKey ", str);
        Map<String, List<AddressInfo>> map = f3756m;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            this.k = ((Integer) ((ConcurrentHashMap) n).get(str)).intValue();
            return (List) ((ConcurrentHashMap) map).get(str);
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        List<AddressInfo> list = (List) obj;
        if (list != null) {
            AppBrandLogger.d("LoadAddressTask", "load finished:", Integer.valueOf(list.size()), ",depth:", Integer.valueOf(this.k));
            InterfaceC1803810wvo interfaceC1803810wvo = this.l;
            if (interfaceC1803810wvo != null) {
                interfaceC1803810wvo.onLoaded(this.j, list, this.k);
            }
        }
    }

    public static InputStream initializeDivisionFile(Context context) {
        File file = new File(OfflineZipFileHelper.INSTANCE.getModuleDir(context, "address"), "address.json");
        if (file.exists() && file.length() > 1) {
            return new FileInputStream(file);
        }
        StringBuffer stringBuffer = new StringBuffer(MglStorageUtils.getExtFilesDir(context).getPath());
        stringBuffer.append("/address.json");
        File file2 = new File(stringBuffer.toString());
        if (file2.exists() && file2.length() > 1) {
            return new FileInputStream(file2);
        }
        return null;
    }

    public final List<AddressInfo> loadDivisionFromJson(String str) {
        JSONArray jSONArray;
        List<AddressInfo> listLoadDivisionFromCache = loadDivisionFromCache(str);
        if (listLoadDivisionFromCache != null) {
            return listLoadDivisionFromCache;
        }
        int i = 0;
        try {
            try {
                InputStream inputStreamInitializeDivisionFile = initializeDivisionFile(this.i.get());
                if (inputStreamInitializeDivisionFile != null) {
                    byte[] bArr = new byte[inputStreamInitializeDivisionFile.available()];
                    inputStreamInitializeDivisionFile.read(bArr);
                    inputStreamInitializeDivisionFile.close();
                    jSONArray = new JSONArray(new String(bArr, "UTF-8"));
                    try {
                        o.set(true);
                        AppBrandLogger.d("LoadAddressTask", "load asset file finished:", Integer.valueOf(jSONArray.length()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "LoadAddressTask", e.getStackTrace());
                    }
                    if (jSONArray != null && jSONArray.length() > 0) {
                        if (((ConcurrentHashMap) f3756m).size() <= 1) {
                            AppBrandLogger.e("LoadAddressTask", "Json parse exception ", str);
                            ArrayList arrayList = new ArrayList();
                            int i2 = 0;
                            while (i2 < jSONArray.length()) {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                                String string = JSONObjectProtectorUtils.getString(jSONObject, "region");
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "code");
                                if (jSONObject != null) {
                                    JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "regionEntitys");
                                    while (i < jSONArray2.length()) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                            arrayList2.add(new AddressInfo(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray2, i3), "region"), JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray2, i3), "code"), "city"));
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(JSONObjectProtectorUtils.getString(jSONObject, "region"));
                                        sb.append(JSONObjectProtectorUtils.getString(jSONObject, "code"));
                                        sb.append("province");
                                        String strRelease = StringBuilderCache.release(sb);
                                        AppBrandLogger.d("LoadAddressTask", "city name ", strRelease);
                                        ((ConcurrentHashMap) f3756m).put(strRelease, arrayList2);
                                        ((ConcurrentHashMap) n).put(strRelease, 1);
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                        if (jSONObject2 != null) {
                                            ArrayList arrayList3 = new ArrayList();
                                            JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "regionEntitys");
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(JSONObjectProtectorUtils.getString(jSONObject2, "region"));
                                            sb2.append(JSONObjectProtectorUtils.getString(jSONObject2, "code"));
                                            sb2.append("city");
                                            String strRelease2 = StringBuilderCache.release(sb2);
                                            for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                                                arrayList3.add(new AddressInfo(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray3, i4), "region"), JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray3, i4), "code"), "district"));
                                            }
                                            if (arrayList3.size() < 1) {
                                                arrayList3.add(new AddressInfo(this.h, "", "district"));
                                                ((ConcurrentHashMap) f3756m).put(strRelease2, arrayList3);
                                                ((ConcurrentHashMap) n).put(strRelease2, 2);
                                            } else {
                                                ((ConcurrentHashMap) f3756m).put(strRelease2, arrayList3);
                                                ((ConcurrentHashMap) n).put(strRelease2, 2);
                                            }
                                        }
                                        i++;
                                    }
                                }
                                if (!arrayList.contains(string)) {
                                    arrayList.add(new AddressInfo(string, string2, "province"));
                                }
                                i2++;
                                i = 0;
                            }
                            ((ConcurrentHashMap) f3756m).put("province", arrayList);
                            ((ConcurrentHashMap) n).put("province", Integer.valueOf(i));
                        }
                        this.k = ((Integer) ((ConcurrentHashMap) n).get(str)).intValue();
                        return (List) ((ConcurrentHashMap) f3756m).get(str);
                    }
                    AppBrandLogger.e("LoadAddressTask", "empty list found!");
                    return null;
                }
                AppBrandLogger.e("LoadAddressTask", "address.json does not exist!");
                try {
                    o.set(true);
                    throw null;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "LoadAddressTask", e2.getStackTrace());
                    return null;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.mi.me.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("LoadAddressTask", "load error:", e3);
                try {
                    o.set(true);
                    throw null;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.mi.me.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.stacktrace(6, "LoadAddressTask", e4.getStackTrace());
                    jSONArray = null;
                }
            }
        } catch (Throwable th) {
            try {
                o.set(true);
                throw null;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.mi.me.m.add.loa3", "lodiv2fj", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "LoadAddressTask", e5.getStackTrace());
                throw th;
            }
        }
    }

    public AsyncTaskC1803800wvn(Context context, InterfaceC1803810wvo interfaceC1803810wvo) {
        this.l = interfaceC1803810wvo;
        this.i = new WeakReference<>(context);
        this.h = context.getString(R.string.__res_0x7f115979);
    }
}
