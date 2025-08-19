package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0KW9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KW9 implements InterfaceC523110KWs {
    public static final int LJIIIZ;
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502180Jfx LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final String LJI;
    public int LJII;
    public final ExecutorService LJIIIIZZ;

    static {
        int i;
        if (ABManager.getInstance().getBooleanValue(true, "xbridge_xchoose_media_request_code_switch", 31744, true)) {
            i = 100003;
        } else {
            i = 10003;
        }
        LJIIIZ = i;
    }

    public final void LIZ(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseActivity.class);
        intent.putExtra("maxSelectNum", this.LIZJ);
        intent.putExtra("enter_from", this.LJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, LJIIIZ);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.LJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.xbridge.utils.features.XPickPhotosFeature", "com.ss.android.ugc.aweme.xbridge.utils.features.XPickPhotosFeature", "openImageChooseUpload", "(Landroid/app/Activity;)V", "0");
    }

    public C0KW9(WeakReference activity, C0KWS onFileSelected) {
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
        this.LJIIIIZZ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    @Override // X.InterfaceC523110KWs
    public final void onActivityResult(int i, int i2, Intent intent) {
        final Collection<Uri> uris;
        long jLongValue;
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
                            jLongValue = lLIZIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        arrayList.add(new C0KSM(string, jLongValue, "image", null));
                    }
                    InterfaceC502180Jfx interfaceC502180Jfx = this.LIZIZ;
                    C502210Jg0 c502210Jg0 = new C502210Jg0();
                    c502210Jg0.LIZ = arrayList;
                    interfaceC502180Jfx.LIZ(c502210Jg0);
                    return;
                }
                ExecutorService executorService = this.LJIIIIZZ;
                final InterfaceC502180Jfx interfaceC502180Jfx2 = this.LIZIZ;
                final int i3 = this.LJII;
                final ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(activity, this, 397);
                executorService.execute(new Runnable(activity, uris, interfaceC502180Jfx2, i3, aLambdaS485S0200000_12) { // from class: X.0JfZ
                    public CallbackRunnable _d_p;
                    public final Activity a;
                    public final List<Uri> b;
                    public final int c;
                    public final Function1<List<String>, Unit> d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList arrayList2;
                        Collection arrayList3;
                        long jLongValue2;
                        boolean z;
                        if (this.c != -1) {
                            List<Uri> list = this.b;
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (Uri uri2 : list) {
                                C531750KmY c531750KmY2 = C531750KmY.LIZ;
                                Activity activity2 = this.a;
                                c531750KmY2.getClass();
                                Long lLIZIZ2 = C531750KmY.LIZIZ(activity2, uri2);
                                if (lLIZIZ2 != null) {
                                    jLongValue2 = lLIZIZ2.longValue();
                                } else {
                                    jLongValue2 = 0;
                                }
                                if (jLongValue2 / 1024 > this.c) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                String string2 = uri2.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                arrayList2.add(new C501970Jfc(z, string2));
                            }
                        } else {
                            List<Uri> list2 = this.b;
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                String string3 = ((Uri) it2.next()).toString();
                                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                arrayList2.add(new C501970Jfc(true, string3));
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (((C501970Jfc) next).LIZ) {
                                arrayList4.add(next);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(((C501970Jfc) it4.next()).LIZIZ);
                        }
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            if (!((C501970Jfc) next2).LIZ) {
                                arrayList6.add(next2);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            arrayList7.add(((C501970Jfc) it6.next()).LIZIZ);
                        }
                        if (arrayList5.isEmpty()) {
                            arrayList3 = new ArrayList();
                        } else {
                            Activity activity3 = this.a;
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            try {
                                AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
                                asyncService.withDialog(activity3);
                                asyncService.execute(AFLambdaS365S0000000_12.get$arr$(912)).onComplete(new ALambdaS485S0200000_12(taskCompletionSource, (TaskCompletionSource<List<String>>) arrayList5, (List<String>) 396));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.xpi1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                taskCompletionSource.trySetResult(null);
                            }
                            Task task = taskCompletionSource.getTask();
                            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                            try {
                                task.waitForCompletion();
                            } catch (InterruptedException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.ut.fea2.xpi1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pick photo compress error:");
                                sb.append(e2.getMessage());
                                C1499270p0c.LIZ(StringBuilderCache.release(sb));
                            }
                            arrayList3 = (List) task.getResult();
                        }
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.addAll(arrayList7);
                        arrayList8.addAll(arrayList3);
                        this.d.invoke(arrayList8);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(activity, "context");
                        Intrinsics.checkNotNullParameter(uris, "uriList");
                        Intrinsics.checkNotNullParameter(interfaceC502180Jfx2, "callback");
                        Intrinsics.checkNotNullParameter(aLambdaS485S0200000_12, "cb");
                        this.a = activity;
                        this.b = uris;
                        this.c = i3;
                        this.d = aLambdaS485S0200000_12;
                        new WeakReference(interfaceC502180Jfx2);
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
