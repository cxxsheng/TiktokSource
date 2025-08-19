package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.0KW8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KW8 implements InterfaceC523100KWr {
    public static final int LJIIJJI;
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502160Jfv LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final ExecutorService LJIIJ;

    static {
        int i;
        if (ABManager.getInstance().getBooleanValue(true, "xbridge_xchoose_media_request_code_switch", 31744, true)) {
            i = 100003;
        } else {
            i = 10003;
        }
        LJIIJJI = i;
    }

    public final void LIZLLL(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseActivity.class);
        intent.putExtra("maxSelectNum", this.LIZJ);
        intent.putExtra("enter_from", this.LJI);
        intent.putExtra("opt_refresh", this.LJIIIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, LJIIJJI);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.LJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.xbridge.utils.features.BDXPickPhotosFeature", "com.ss.android.ugc.aweme.xbridge.utils.features.BDXPickPhotosFeature", "openImageChooseUpload", "(Landroid/app/Activity;)V", "0");
    }

    public final void LIZJ(XChooseMediaParams params) {
        boolean z;
        boolean z2;
        boolean needBase64Data;
        int iIntValue;
        boolean z3;
        ArrayList arrayListArrayListOf;
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = params.getMaxCount();
        Boolean compressImage = params.getCompressImage();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(compressImage, bool) && !params.getNeedBase64Data()) {
            z = false;
        } else {
            z = true;
        }
        this.LIZLLL = z;
        if (this.LIZJ > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJ = z2;
        if (z2) {
            needBase64Data = false;
        } else {
            needBase64Data = params.getNeedBase64Data();
        }
        this.LJFF = needBase64Data;
        Intrinsics.areEqual(params.getSaveToPhotoAlbum(), bool);
        C0KT6 c0kt6 = params.LIZ;
        if (c0kt6 != null && (num = c0kt6.LIZ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        this.LJII = iIntValue;
        this.LJIIIZ = params.LIZLLL;
        if (params.LIZJ && !this.LJ) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJIIIIZZ = z3;
        LiveOuterService.LLLLLLIL().LLLLIILL();
        if (!this.LJ && !this.LJIIIZ) {
            Activity activity = this.LIZ.get();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            Activity activity2 = activity;
            if (Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                Intent intent = new Intent();
                intent.setType("image/*");
                intent.setAction("android.intent.action.GET_CONTENT");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, LJIIJJI);
                return;
            }
            return;
        }
        Activity activity3 = this.LIZ.get();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type android.app.Activity");
        final Activity activity4 = activity3;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && EzPermission.isGranted(activity4, "android.permission.READ_MEDIA_IMAGES")) {
            LIZLLL(activity4);
            return;
        }
        if (i >= 34 && EzPermission.isGranted(activity4, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            LIZLLL(activity4);
            return;
        }
        if (i < 33 && EzPermission.isGranted(activity4, "android.permission.READ_EXTERNAL_STORAGE")) {
            LIZLLL(activity4);
            return;
        }
        PermissionResultListener permissionResultListener = new PermissionResultListener() { // from class: X.0KW6
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z4, List<String> list, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (EzPermission.isGranted(activity4, "android.permission.READ_EXTERNAL_STORAGE") || EzPermission.isGranted(activity4, "android.permission.READ_MEDIA_IMAGES") || (Build.VERSION.SDK_INT >= 34 && EzPermission.isGranted(activity4, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
                    this.LIZLLL(activity4);
                    return;
                }
                Activity activity5 = activity4;
                DmtToast.makeNeutralToast(activity5, activity5.getString(R.string.__res_0x7f1166c4)).show();
                this.LIZIZ.onFailed(-6, "no permission");
            }
        };
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity4, TokenCert.Companion.with("bpea-bdxbridge_upload_image_request_storage"));
        List<String>[] listArr = new List[1];
        if (i >= 34) {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (i >= 33) {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("android.permission.READ_MEDIA_IMAGES");
        } else {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("android.permission.READ_EXTERNAL_STORAGE");
        }
        listArr[0] = arrayListArrayListOf;
        ezPermissionRequestBuilderWith.permissions(listArr);
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    public C0KW8(WeakReference activity, BDXFileSelectionMethodHelper onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = activity;
        this.LIZIZ = onFileSelected;
        this.LIZJ = 1;
        this.LJ = true;
        this.LJI = "";
        this.LJII = -1;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "compressPhoto";
        this.LJIIJ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[Catch: IOException -> 0x00aa, TRY_ENTER, TryCatch #2 {IOException -> 0x00aa, blocks: (B:22:0x0066, B:23:0x0069, B:25:0x006e, B:27:0x0073, B:43:0x0097, B:45:0x009c, B:47:0x00a1, B:49:0x00a6), top: B:72:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[Catch: IOException -> 0x00aa, TryCatch #2 {IOException -> 0x00aa, blocks: (B:22:0x0066, B:23:0x0069, B:25:0x006e, B:27:0x0073, B:43:0x0097, B:45:0x009c, B:47:0x00a1, B:49:0x00a6), top: B:72:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1 A[Catch: IOException -> 0x00aa, TryCatch #2 {IOException -> 0x00aa, blocks: (B:22:0x0066, B:23:0x0069, B:25:0x006e, B:27:0x0073, B:43:0x0097, B:45:0x009c, B:47:0x00a1, B:49:0x00a6), top: B:72:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6 A[Catch: IOException -> 0x00aa, TRY_LEAVE, TryCatch #2 {IOException -> 0x00aa, blocks: (B:22:0x0066, B:23:0x0069, B:25:0x006e, B:27:0x0073, B:43:0x0097, B:45:0x009c, B:47:0x00a1, B:49:0x00a6), top: B:72:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd A[Catch: IOException -> 0x00cb, TryCatch #8 {IOException -> 0x00cb, blocks: (B:59:0x00b8, B:61:0x00bd, B:63:0x00c2, B:65:0x00c7), top: B:73:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2 A[Catch: IOException -> 0x00cb, TryCatch #8 {IOException -> 0x00cb, blocks: (B:59:0x00b8, B:61:0x00bd, B:63:0x00c2, B:65:0x00c7), top: B:73:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7 A[Catch: IOException -> 0x00cb, TRY_LEAVE, TryCatch #8 {IOException -> 0x00cb, blocks: (B:59:0x00b8, B:61:0x00bd, B:63:0x00c2, B:65:0x00c7), top: B:73:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.app.Activity r14, android.net.Uri r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KW8.LIZ(android.app.Activity, android.net.Uri):java.lang.String");
    }

    public static String LIZIZ(Context context, Uri uri) throws FileNotFoundException {
        boolean z;
        String path;
        InputStream fileInputStream;
        try {
            Throwable th = null;
            if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
                fileInputStream = context.getContentResolver().openInputStream(uri);
            } else {
                String scheme = uri.getScheme();
                if (scheme != null && scheme.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if ((z || Intrinsics.areEqual("file", uri.getScheme())) && (path = uri.getPath()) != null) {
                    fileInputStream = new FileInputStream(new File(path));
                } else {
                    fileInputStream = null;
                }
            }
            if (fileInputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                    String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    CloseableKt.closeFinally(fileInputStream, null);
                    if (strEncodeToString != null) {
                        return strEncodeToString;
                    }
                } finally {
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.bdx", "gfibas2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.ArrayList] */
    @Override // X.InterfaceC523100KWr
    public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        Collection<Uri> uris;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        String string;
        if (i2 != 0 && intent != null) {
            final Activity activity = this.LIZ.get();
            if (activity == null) {
                this.LIZIZ.onFailed(0, "Activity not found");
                return;
            }
            if (i2 == 41312) {
                String[] stringArrayExtra = intent.getStringArrayExtra("images");
                if (stringArrayExtra != null) {
                    uris = new ArrayList(stringArrayExtra.length);
                    for (String str : stringArrayExtra) {
                        uris.add(Uri.parse(str));
                    }
                } else {
                    uris = new ArrayList();
                }
            } else {
                Uri data = intent.getData();
                if (data != null) {
                    uris = CollectionsKt__CollectionsJVMKt.listOf(data);
                } else {
                    this.LIZIZ.onFailed(0, "Path empty");
                    uris = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            Intrinsics.checkNotNullParameter(uris, "uris");
            if (!uris.isEmpty()) {
                if (!(uris instanceof Collection) || !uris.isEmpty()) {
                    Iterator it = uris.iterator();
                    while (it.hasNext()) {
                        if (StringUtils.isEmpty(((Uri) it.next()).toString())) {
                        }
                    }
                }
                if (!this.LIZLLL && this.LJII == -1) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(uris, 10));
                    for (Uri uri : uris) {
                        C531750KmY c531750KmY = C531750KmY.LIZ;
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        c531750KmY.getClass();
                        Long lLIZIZ = C531750KmY.LIZIZ(applicationContext, uri);
                        if (lLIZIZ != null) {
                            jLongValue3 = lLIZIZ.longValue();
                        } else {
                            jLongValue3 = 0;
                        }
                        if (this.LJIIIIZZ) {
                            string = LIZ(activity, uri);
                        } else {
                            string = uri.toString();
                            Intrinsics.checkNotNull(string);
                        }
                        if (string.length() == 0) {
                            string = uri.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        }
                        arrayList.add(new XChooseMediaResults.FileInfo(string, jLongValue3, "image", null));
                    }
                    InterfaceC502160Jfv interfaceC502160Jfv = this.LIZIZ;
                    XChooseMediaResults xChooseMediaResults = new XChooseMediaResults();
                    xChooseMediaResults.setTempFiles(arrayList);
                    interfaceC502160Jfv.LIZ(xChooseMediaResults);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (this.LJIIIIZZ && this.LJII != -1) {
                    for (Uri uri2 : uris) {
                        C531750KmY.LIZ.getClass();
                        Long lLIZIZ2 = C531750KmY.LIZIZ(activity, uri2);
                        if (lLIZIZ2 != null) {
                            jLongValue2 = lLIZIZ2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        if (jLongValue2 / 1024 > this.LJII) {
                            arrayList3.add(uri2);
                        } else {
                            arrayList2.add(LIZ(activity, uri2));
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        final ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            C531750KmY c531750KmY2 = C531750KmY.LIZ;
                            Uri uri3 = Uri.parse(str2);
                            Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                            c531750KmY2.getClass();
                            Long lLIZIZ3 = C531750KmY.LIZIZ(activity, uri3);
                            if (lLIZIZ3 != null) {
                                jLongValue = lLIZIZ3.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            XChooseMediaResults.FileInfo fileInfo = new XChooseMediaResults.FileInfo(str2, jLongValue, "image", null);
                            if (this.LJFF) {
                                Uri uri4 = Uri.parse(str2);
                                Intrinsics.checkNotNullExpressionValue(uri4, "parse(...)");
                                fileInfo.setBase64Data(LIZIZ(activity, uri4));
                            }
                            arrayList4.add(fileInfo);
                        }
                        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0Jfz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC502160Jfv interfaceC502160Jfv2 = this.a.LIZIZ;
                                XChooseMediaResults xChooseMediaResults2 = new XChooseMediaResults();
                                xChooseMediaResults2.setTempFiles(arrayList4);
                                interfaceC502160Jfv2.LIZ(xChooseMediaResults2);
                            }
                        });
                        return;
                    }
                }
                ExecutorService executorService = this.LJIIJ;
                final ArrayList arrayList5 = uris;
                if (!arrayList3.isEmpty()) {
                    arrayList5 = arrayList3;
                }
                final InterfaceC502160Jfv interfaceC502160Jfv2 = this.LIZIZ;
                final int i3 = this.LJII;
                final ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(activity, this, 395);
                executorService.execute(new Runnable(activity, arrayList5, interfaceC502160Jfv2, i3, aLambdaS485S0200000_12) { // from class: X.0JfY
                    public CallbackRunnable _d_p;
                    public final Activity a;
                    public final List<Uri> b;
                    public final int c;
                    public final Function1<List<String>, Unit> d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList6;
                        Collection arrayList7;
                        long jLongValue4;
                        boolean z;
                        if (this.c != -1) {
                            List<Uri> list = this.b;
                            arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (Uri uri5 : list) {
                                C531750KmY c531750KmY3 = C531750KmY.LIZ;
                                Activity activity2 = this.a;
                                c531750KmY3.getClass();
                                Long lLIZIZ4 = C531750KmY.LIZIZ(activity2, uri5);
                                if (lLIZIZ4 != null) {
                                    jLongValue4 = lLIZIZ4.longValue();
                                } else {
                                    jLongValue4 = 0;
                                }
                                if (jLongValue4 / 1024 > this.c) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String string2 = uri5.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                arrayList6.add(new C501960Jfb(z, string2));
                            }
                        } else {
                            List<Uri> list2 = this.b;
                            arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it3 = list2.iterator();
                            while (it3.hasNext()) {
                                String string3 = ((Uri) it3.next()).toString();
                                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                arrayList6.add(new C501960Jfb(true, string3));
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        Iterator it4 = arrayList6.iterator();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            if (((C501960Jfb) next).LIZ) {
                                arrayList8.add(next);
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                        Iterator it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            arrayList9.add(((C501960Jfb) it5.next()).LIZIZ);
                        }
                        ArrayList arrayList10 = new ArrayList();
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            Object next2 = it6.next();
                            if (!((C501960Jfb) next2).LIZ) {
                                arrayList10.add(next2);
                            }
                        }
                        ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList10, 10));
                        Iterator it7 = arrayList10.iterator();
                        while (it7.hasNext()) {
                            arrayList11.add(((C501960Jfb) it7.next()).LIZIZ);
                        }
                        if (arrayList9.isEmpty()) {
                            arrayList7 = new ArrayList();
                        } else {
                            Activity activity3 = this.a;
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            try {
                                AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
                                asyncService.withDialog(activity3);
                                asyncService.execute(AFLambdaS365S0000000_12.get$arr$(910)).onComplete(new ALambdaS485S0200000_12(taskCompletionSource, (TaskCompletionSource<List<String>>) arrayList9, (List<String>) 394));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.bdx3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("func:PickPhotoFeature#compressUploadImageTask,msg:");
                                sb.append(e.getMessage());
                                C1499270p0c.LIZ(StringBuilderCache.release(sb));
                                taskCompletionSource.trySetResult(null);
                            }
                            Task task = taskCompletionSource.getTask();
                            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                            try {
                                task.waitForCompletion();
                            } catch (InterruptedException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.ut.fea2.bdx3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("pick photo compress error:");
                                sb2.append(e2.getMessage());
                                C1499270p0c.LIZ(StringBuilderCache.release(sb2));
                            }
                            arrayList7 = (List) task.getResult();
                        }
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.addAll(arrayList11);
                        arrayList12.addAll(arrayList7);
                        this.d.invoke(arrayList12);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(activity, "context");
                        Intrinsics.checkNotNullParameter(arrayList5, "uriList");
                        Intrinsics.checkNotNullParameter(interfaceC502160Jfv2, "callback");
                        Intrinsics.checkNotNullParameter(aLambdaS485S0200000_12, "cb");
                        this.a = activity;
                        this.b = arrayList5;
                        this.c = i3;
                        this.d = aLambdaS485S0200000_12;
                        new WeakReference(interfaceC502160Jfv2);
                    }
                });
                return;
            }
            this.LIZIZ.onFailed(0, "Path empty");
            return;
        }
        this.LIZIZ.onFailed(-7, "User cancelled");
    }
}
