package com.bytedance.alligator.tools.now.camera.utils;

import X.C1540640q5L;
import X.C1771850w6G;
import X.C1771950w6Q;
import X.C1795780wir;
import X.InterfaceC1385270m2k;
import Y.ACallableS3S1010000_25;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS6S1410000_25;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS99S0210000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CloseSaveLocalUtils {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd-HHmmssSSS", Locale.ROOT);
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy/MM/dd", Locale.CHINA);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(28));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(1));

    public static String LIZJ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ.format(Long.valueOf(jCurrentTimeMillis)));
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(String str, Function1 function1) {
        boolean z;
        File file;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String absolutePath = "";
        if (z) {
            function1.invoke("");
        }
        BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(Uri.parse(str)), null));
        if (resource != null && (file = ((FileBinaryResource) resource).getFile()) != null) {
            absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getImageFilePath ret: ");
        sb.append(absolutePath);
        C1771850w6G.LJI("Polaroid", StringBuilderCache.release(sb));
        function1.invoke(absolutePath);
    }

    public static void LIZ(Context context, final String str, final boolean z) {
        String strLIZIZ;
        boolean z2;
        boolean z3;
        if (str == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1540640q5L c1540640q5L = new C1540640q5L(context, DuxComponentServiceImpl.LIZ().getHostGeckoAccessKey());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dux_typeface");
        sb.append(File.separator);
        sb.append(str);
        try {
            strLIZIZ = c1540640q5L.LIZIZ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ut.clo10", "ggecfonfiexi1", "java/lang/Exception", ProfileManager.VERSION);
            C1771850w6G.LJFF(e);
            strLIZIZ = null;
        }
        if (strLIZIZ != null && FileUtils.LIZJ(strLIZIZ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            C1771850w6G.LJI("Polaroid", "downloadPolaroidFont cache onSuccess");
            return;
        }
        if (z) {
            DuxFontHelper.INSTANCE.getFont(context, str, new DuxFontHelper.Callback() { // from class: X.0w6Y
                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onSuccess(Typeface result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    C1771850w6G.LJI("Polaroid", "downloadPolaroidFont onSuccess");
                    String str2 = C1771950w6Q.LIZ;
                    boolean z4 = z;
                    C1771950w6Q.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, str, null, z4, true);
                }

                @Override // com.bytedance.dux.font.DuxFontHelper.Callback
                public final void onFailed(Throwable e2) {
                    Intrinsics.checkNotNullParameter(e2, "e");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloadPolaroidFont onFailed: ");
                    sb2.append(e2.getMessage());
                    C1771850w6G.LIZJ("Polaroid", StringBuilderCache.release(sb2));
                    String str2 = C1771950w6Q.LIZ;
                    boolean z4 = z;
                    C1771950w6Q.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, str, e2.getMessage(), z4, false);
                }
            }, "dux_typeface", 6000L);
            return;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, str, "dux_typeface");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("downloadPolaroidFont download : ");
        sb2.append(fontSync);
        C1771850w6G.LJI("Polaroid", StringBuilderCache.release(sb2));
        String str2 = C1771950w6Q.LIZ;
        if (fontSync != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1771950w6Q.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, str, null, false, z3);
    }

    public static void LIZIZ(final String str, final String str2, final boolean z, final Function1 function1) {
        if (str == null) {
            if (function1 != null) {
                function1.invoke(null);
            }
            C1771850w6G.LJI("Polaroid", "downloadPolaroidPic origin onSuccess");
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            LIZLLL(str, new Function1<String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$downloadPolaroidPic$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                    String str4 = str3;
                    if (FileUtils.LIZJ(str4)) {
                        Function1<String, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(str4);
                        }
                        C1771850w6G.LJI("Polaroid", "downloadPolaroidPic cache onSuccess");
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        final Ref.BooleanRef booleanRef2 = booleanRef;
                        final Function1<String, Unit> function13 = function1;
                        final boolean z2 = z;
                        final String str5 = str2;
                        final long j = jCurrentTimeMillis;
                        final String str6 = str;
                        lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0LLY
                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onProgress(float f) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onCanceled() {
                                C1771850w6G.LIZJ("Polaroid", "downloadPolaroidPic onCanceled");
                                Ref.BooleanRef booleanRef3 = booleanRef2;
                                if (!booleanRef3.element) {
                                    booleanRef3.element = true;
                                    Function1<String, Unit> function14 = function13;
                                    if (function14 != null) {
                                        function14.invoke(null);
                                    }
                                    String str7 = C1771950w6Q.LIZ;
                                    boolean z3 = z2;
                                    C1771950w6Q.LIZ(System.currentTimeMillis() - j, str5, z3, str6, "onCanceled", false);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onCompleted(File file) {
                                String path;
                                C1771850w6G.LJI("Polaroid", "downloadPolaroidPic onSuccess");
                                Ref.BooleanRef booleanRef3 = booleanRef2;
                                if (!booleanRef3.element) {
                                    booleanRef3.element = true;
                                    Function1<String, Unit> function14 = function13;
                                    if (function14 != null) {
                                        if (file != null) {
                                            path = file.getPath();
                                        } else {
                                            path = null;
                                        }
                                        function14.invoke(path);
                                    }
                                    String str7 = C1771950w6Q.LIZ;
                                    boolean z3 = z2;
                                    C1771950w6Q.LIZ(System.currentTimeMillis() - j, str5, z3, str6, null, true);
                                }
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                            public final void onFailed(Throwable th) {
                                String message;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("downloadPolaroidPic onFailed: ");
                                String message2 = null;
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                C1771850w6G.LIZJ("Polaroid", StringBuilderCache.release(sb));
                                Ref.BooleanRef booleanRef3 = booleanRef2;
                                if (!booleanRef3.element) {
                                    booleanRef3.element = true;
                                    Function1<String, Unit> function14 = function13;
                                    if (function14 != null) {
                                        function14.invoke(null);
                                    }
                                    String str7 = C1771950w6Q.LIZ;
                                    boolean z3 = z2;
                                    String str8 = str5;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                                    String str9 = str6;
                                    if (th != null) {
                                        message2 = th.getMessage();
                                    }
                                    C1771950w6Q.LIZ(jCurrentTimeMillis2, str8, z3, str9, message2, false);
                                }
                            }
                        });
                        InterfaceC1385270m2k commonService = C1795780wir.LIZ().getCommonService();
                        final Ref.BooleanRef booleanRef3 = booleanRef;
                        final Function1<String, Unit> function14 = function1;
                        final boolean z3 = z;
                        final String str7 = str2;
                        final long j2 = jCurrentTimeMillis;
                        final String str8 = str;
                        commonService.LIZJ(new Function0<Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$downloadPolaroidPic$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C1771850w6G.LJI("Polaroid", "downloadPolaroidPic postDelay");
                                Ref.BooleanRef booleanRef4 = booleanRef3;
                                if (!booleanRef4.element) {
                                    booleanRef4.element = true;
                                    Function1<String, Unit> function15 = function14;
                                    if (function15 != null) {
                                        function15.invoke(null);
                                    }
                                    String str9 = C1771950w6Q.LIZ;
                                    boolean z4 = z3;
                                    C1771950w6Q.LIZ(System.currentTimeMillis() - j2, str7, z4, str8, "time_out", false);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJFF(Context context, final String str, final boolean z, final String str2, final Function2 function2) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            SystemPermissionUtils.LJIIIIZZ(fragmentActivity, null, new Function0<Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveLocalMomentToAlbumAsyncFunc$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
                    String str3 = str;
                    boolean z2 = z;
                    String str4 = str2;
                    final Function2<Boolean, String, Unit> function22 = function2;
                    if (str3 != null) {
                        try {
                            File file = new File(str3);
                            if (file.exists() && !z2) {
                                JSONObject jSONObjectPut = new JSONObject().put("product", "aweme");
                                JSONObject jSONObject = new JSONObject();
                                if (str4 != null) {
                                    jSONObject.put("filter_info", str4);
                                }
                                jSONObjectPut.put("moment_info", jSONObject);
                                String absolutePath = file.getAbsolutePath();
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("data", jSONObjectPut))));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                FileMetaInfoQueryManager.LJIJ(absolutePath, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.ut.clo10", "saas", "java/lang/Exception", ProfileManager.VERSION);
                            C1771850w6G.LJFF(e);
                        }
                    }
                    Observable.fromCallable(new ACallableS3S1010000_25(z2, str3, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer(new Function1<String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveAsync$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str5) {
                            boolean z3;
                            String str6 = str5;
                            Function2<Boolean, String, Unit> function23 = function22;
                            if (str6 != null && str6.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            function23.invoke(Boolean.valueOf(!z3), null);
                            return Unit.INSTANCE;
                        }
                    }) { // from class: X.026I
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function, "function");
                            this.a = function;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            this.a.invoke(obj);
                        }
                    }, new Consumer(new Function1<Throwable, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveAsync$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            function22.invoke(Boolean.FALSE, th.getMessage());
                            return Unit.INSTANCE;
                        }
                    }) { // from class: X.026I
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function, "function");
                            this.a = function;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            this.a.invoke(obj);
                        }
                    });
                    return Unit.INSTANCE;
                }
            }, new ALambdaS835S0100000_4(function2, (Function2<? super Boolean, ? super String, Unit>) 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJII(android.content.Context r15, android.graphics.Bitmap r16, java.lang.String r17, com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfigModel r18, java.lang.Long r19) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils.LJII(android.content.Context, android.graphics.Bitmap, java.lang.String, com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfigModel, java.lang.Long):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(Context context, String str, boolean z, String str2, boolean z2, Long l, Function2 onSave) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            if (z2) {
                SystemPermissionUtils.LJIIIIZZ(fragmentActivity, null, new ALambdaS6S1410000_25(context, (Context) str2, (String) objectRef, (Ref.ObjectRef<String>) l, (Long) z, (boolean) onSave, (Function2<? super Boolean, ? super String, Unit>) 0), new ALambdaS835S0100000_4(onSave, (Function2<? super Boolean, ? super String, Unit>) 2));
            } else {
                LJFF(context, str, z, null, onSave);
            }
        }
    }

    public static void LJI(Context context, String str, boolean z, String str2, boolean z2, Long l, Function2 function2, int i) {
        Activity activity;
        Long l2 = l;
        boolean z3 = z2;
        String str3 = str2;
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            z3 = false;
        }
        if ((i & 64) != 0) {
            l2 = null;
        }
        if ((i & 128) != 0) {
            function2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && !activity.isFinishing() && !activity.isDestroyed()) {
            if (z && !SystemPermissionUtils.LJ(activity) && Build.VERSION.SDK_INT < 30) {
                return;
            }
            LJ(context, str, false, str3, z3, l2, new ALambdaS99S0210000_2(z, (boolean) context, (Context) function2, (Function2<? super Boolean, ? super String, Unit>) 0));
        }
    }
}
