package X;

import X.C1395410mJ6;
import X.C1395420mJ7;
import X.InterfaceC1395430mJ8;
import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextApi;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.text.NativeTextResponse;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mJ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395420mJ7 extends LogicComponent<InterfaceC740100Stp> implements InterfaceC740100Stp, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void s0(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C740110Stq.LIZIZ, "NativeTextMode", msg);
    }

    public C1395420mJ7(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        TemplateDavinciHelper.LIZ();
        new MutableLiveData();
    }

    @Override // X.InterfaceC740100Stp
    public final void Sb0(boolean z, final InterfaceC1395400mJ5 interfaceC1395400mJ5) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchTemplateListFromLoki useCache: ");
        sb.append(z);
        s0(StringBuilderCache.release(sb));
        if (z && C1395410mJ6.LIZ != null) {
            s0("fetchTemplateListFromLoki return cache");
            List<GenericTemplate> list = C1395410mJ6.LIZ;
            Intrinsics.checkNotNull(list);
            interfaceC1395400mJ5.onSuccess(list);
            return;
        }
        s0("fetchTemplateListFromLoki no cache ,go request");
        C0U9I.LIZ();
        String strNLETemplateModel_getSupportFeatureList = NLETemplateJNI.NLETemplateModel_getSupportFeatureList();
        String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
        String str2 = Build.VERSION.RELEASE;
        String strLIZJ = C765500Tth.LIZJ();
        String str3 = Build.MODEL;
        C2268221DjV.LIZ().getApplicationService().getClass();
        String serverDeviceId = TeaAgent.getServerDeviceId();
        int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
        boolean zLJIJI = C0TRM.LJIJI();
        String str4 = ProfileManager.VERSION;
        if (!zLJIJI) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C0TRM.LJIJI()) {
            str4 = "0";
        }
        TemplateRequestModel templateRequestModel = new TemplateRequestModel("79.0.0", "loki", "textmode_template", "142710f02c3a11e8b42429f14557854a", BuildConfig.VERSION_NAME, 0, 0, strNLETemplateModel_getSupportFeatureList, null, null, strLIZIZ, "cn", str2, strLIZJ, str3, "android", serverDeviceId, Integer.valueOf(iLIZ), "", str, false, false, false, null, "cn", null, null, null, str4, jCurrentTimeMillis, false);
        String strLIZIZ2 = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getAPI_URL_PREFIX_SI(...)");
        ((NativeTextApi) CreativeNetworkFactory.LIZ(strLIZIZ2, NativeTextApi.class, 1410, null)).requestPanel(templateRequestModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<GenericTemplatePanelResp>() { // from class: X.0mJ4
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1395400mJ5 interfaceC1395400mJ52 = interfaceC1395400mJ5;
                if (interfaceC1395400mJ52 != null) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    interfaceC1395400mJ52.onError(message);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(GenericTemplatePanelResp genericTemplatePanelResp) {
                DataInfos default_data;
                List<CKGenericTemplateModel> template_list;
                GenericTemplatePanelResp res = genericTemplatePanelResp;
                Intrinsics.checkNotNullParameter(res, "res");
                GenericTemplatePanelData data = res.getData();
                if (data != null && (default_data = data.getDefault_data()) != null && (template_list = default_data.getTemplate_list()) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(template_list, 10));
                    Iterator<T> it = template_list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new GenericTemplate((CKGenericTemplateModel) it.next()));
                    }
                    List<GenericTemplate> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
                    if (list2 != null) {
                        C1395410mJ6.LIZ = list2;
                        InterfaceC1395400mJ5 interfaceC1395400mJ52 = interfaceC1395400mJ5;
                        if (interfaceC1395400mJ52 != null) {
                            interfaceC1395400mJ52.onSuccess(list2);
                            return;
                        }
                        return;
                    }
                }
                InterfaceC1395400mJ5 interfaceC1395400mJ53 = interfaceC1395400mJ5;
                if (interfaceC1395400mJ53 != null) {
                    interfaceC1395400mJ53.onError("server return null");
                }
            }
        });
    }

    public final void t0(String str, final List list, String str2, final long j, final int i, final InterfaceC1395430mJ8 interfaceC1395430mJ8, final String str3, final String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        linkedHashMap.put("template_id_list", FormatExtensionKtKt.toJSONString(CollectionsKt___CollectionsKt.toList(arrayList)));
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((NativeTextApi) CreativeNetworkFactory.LIZ(strLIZIZ, NativeTextApi.class, 1409, null)).fetch(str, linkedHashMap, str2, 1080, 1440).timeout(15L, TimeUnit.SECONDS, Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01SA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new RuntimeException("load text template time out");
            }
        })).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<NativeTextResponse>() { // from class: X.0mJA
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                NativeTextMobHelper.LJIIIIZZ(System.currentTimeMillis() - j, System.currentTimeMillis() - j, 0L, "", e.getMessage(), i, false);
                InterfaceC1395430mJ8 interfaceC1395430mJ82 = interfaceC1395430mJ8;
                if (interfaceC1395430mJ82 != null) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    interfaceC1395430mJ82.onError(message, str3);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(NativeTextResponse nativeTextResponse) {
                String string;
                NativeTextResponse res = nativeTextResponse;
                Intrinsics.checkNotNullParameter(res, "res");
                List<NativeTextTemplateModel> listLJJLIIIJLJLI = res.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI != null && !listLJJLIIIJLJLI.isEmpty()) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final long j2 = jCurrentTimeMillis - j;
                    C1395420mJ7 c1395420mJ7 = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("server complete cost time: ");
                    sb.append(j2);
                    c1395420mJ7.s0(StringBuilderCache.release(sb));
                    List<NativeTextTemplateModel> listLJJLIIIJLJLI2 = res.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI2 != null) {
                        final InterfaceC1395430mJ8 interfaceC1395430mJ82 = interfaceC1395430mJ8;
                        final String str5 = str3;
                        long j3 = j;
                        final int i2 = i;
                        C1395420mJ7 c1395420mJ72 = this;
                        String str6 = str4;
                        final List<Pair<String, String>> list2 = list;
                        final int i3 = 0;
                        for (Object obj : listLJJLIIIJLJLI2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            final NativeTextTemplateModel nativeTextTemplateModel = (NativeTextTemplateModel) obj;
                            String imageUri = nativeTextTemplateModel.getImageUri();
                            if (imageUri != null && imageUri.length() != 0) {
                                final String url = nativeTextTemplateModel.getImageUri();
                                Intrinsics.checkNotNull(url);
                                final C1395420mJ7 c1395420mJ73 = c1395420mJ72;
                                final long j4 = j3;
                                final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.text.TextInputLogicComponent$realFetchNet$2$onNext$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(String str7) {
                                        String str8;
                                        String it2 = str7;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        nativeTextTemplateModel.setLocalPath(it2);
                                        NativeTextTemplateModel nativeTextTemplateModel2 = nativeTextTemplateModel;
                                        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list2, i3);
                                        if (pair != null) {
                                            str8 = (String) pair.getSecond();
                                        } else {
                                            str8 = null;
                                        }
                                        nativeTextTemplateModel2.setName(str8);
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        C1395420mJ7 c1395420mJ74 = c1395420mJ73;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download complete cost time: ");
                                        sb2.append(jCurrentTimeMillis2);
                                        c1395420mJ74.s0(StringBuilderCache.release(sb2));
                                        C1395410mJ6.LIZIZ.put(String.valueOf(nativeTextTemplateModel.getTemplateId()), nativeTextTemplateModel);
                                        NativeTextMobHelper.LJIIIIZZ(System.currentTimeMillis() - j4, j2, jCurrentTimeMillis2, String.valueOf(nativeTextTemplateModel.getTemplateId()), null, i2, true);
                                        InterfaceC1395430mJ8 interfaceC1395430mJ83 = interfaceC1395430mJ82;
                                        if (interfaceC1395430mJ83 != null) {
                                            interfaceC1395430mJ83.LIZ(nativeTextTemplateModel, str5);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                final C1395420mJ7 c1395420mJ74 = c1395420mJ72;
                                long j5 = j3;
                                final long j6 = j3;
                                final Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.text.TextInputLogicComponent$realFetchNet$2$onNext$1$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(String str7) {
                                        String it2 = str7;
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        NativeTextMobHelper.LJIIIIZZ(System.currentTimeMillis() - j6, j2, 0L, String.valueOf(nativeTextTemplateModel.getTemplateId()), "download_failed", i2, false);
                                        InterfaceC1395430mJ8 interfaceC1395430mJ83 = interfaceC1395430mJ82;
                                        if (interfaceC1395430mJ83 != null) {
                                            interfaceC1395430mJ83.onError(it2, str5);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                c1395420mJ72.getClass();
                                Intrinsics.checkNotNullParameter(url, "url");
                                InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                                if (str6 == null) {
                                    string = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                } else {
                                    string = str6;
                                }
                                final String strLJIILLIIL = interfaceC753170TZoLJJIIJ.LJIILLIIL(string);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(DigestUtils.md5Hex(url));
                                sb2.append(".jpg");
                                final String strRelease = StringBuilderCache.release(sb2);
                                if (!C1898770zOy.LIZ(strLJIILLIIL, false).exists()) {
                                    C1898770zOy.LIZ(strLJIILLIIL, false).mkdirs();
                                }
                                if (url.length() != 0 && strLJIILLIIL.length() != 0) {
                                    AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(url);
                                    absDownloadTaskWith.name(strRelease);
                                    absDownloadTaskWith.retryCount(3);
                                    absDownloadTaskWith.savePath(strLJIILLIIL);
                                    absDownloadTaskWith.monitorScene("native_text_template");
                                    absDownloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0Giv
                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onProgress(DownloadInfo downloadInfo) {
                                            super.onProgress(downloadInfo);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onStart(DownloadInfo downloadInfo) {
                                            super.onStart(downloadInfo);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onSuccessed(DownloadInfo downloadInfo) {
                                            super.onSuccessed(downloadInfo);
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(strLJIILLIIL);
                                            sb3.append(strRelease);
                                            String strRelease2 = StringBuilderCache.release(sb3);
                                            if (C1898770zOy.LIZ(strRelease2, false).length() == 0 && downloadInfo != null) {
                                                String str7 = url;
                                                String str8 = strLJIILLIIL;
                                                String str9 = strRelease;
                                                C1395420mJ7 c1395420mJ75 = c1395420mJ74;
                                                if (Intrinsics.areEqual(downloadInfo.getUrl(), str7) && StringExtKt.isNotNullOrEmpty(downloadInfo.getName())) {
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append(str8);
                                                    sb4.append(downloadInfo.getName());
                                                    if (C1898770zOy.LIZ(StringBuilderCache.release(sb4), false).length() > 0) {
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append(str8);
                                                        sb5.append(downloadInfo.getName());
                                                        FileUtils.copyFile(StringBuilderCache.release(sb5), str8, str9);
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("native text copy file when size is 0: ");
                                                        sb6.append(strRelease2);
                                                        sb6.append(" url: ");
                                                        sb6.append(str7);
                                                        c1395420mJ75.s0(StringBuilderCache.release(sb6));
                                                    }
                                                }
                                            }
                                            if (C1898770zOy.LIZ(strRelease2, false).length() == 0) {
                                                C1395420mJ7 c1395420mJ76 = c1395420mJ74;
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("downloadUrl success but file size is 0: ");
                                                sb7.append(strRelease2);
                                                sb7.append(" url: ");
                                                sb7.append(url);
                                                c1395420mJ76.s0(StringBuilderCache.release(sb7));
                                                function12.invoke("error download success but file size is 0");
                                                return;
                                            }
                                            C1395420mJ7 c1395420mJ77 = c1395420mJ74;
                                            StringBuilder sb8 = StringBuilderCache.get();
                                            sb8.append("downloadUrl success: ");
                                            sb8.append(strRelease);
                                            c1395420mJ77.s0(StringBuilderCache.release(sb8));
                                            function1.invoke(strRelease2);
                                        }

                                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                            String message;
                                            super.onFailed(downloadInfo, baseException);
                                            C1395420mJ7 c1395420mJ75 = c1395420mJ74;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("downloadUrl fail ");
                                            String errorMessage = null;
                                            if (baseException != null) {
                                                message = baseException.getMessage();
                                            } else {
                                                message = null;
                                            }
                                            sb3.append(message);
                                            c1395420mJ75.s0(StringBuilderCache.release(sb3));
                                            Function1<String, Unit> function13 = function12;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("error ");
                                            if (baseException != null) {
                                                errorMessage = baseException.getErrorMessage();
                                            }
                                            sb4.append(errorMessage);
                                            function13.invoke(StringBuilderCache.release(sb4));
                                        }
                                    });
                                    absDownloadTaskWith.autoRemoveListener(true);
                                    absDownloadTaskWith.download();
                                } else {
                                    function12.invoke("download params error");
                                }
                                c1395420mJ72 = c1395420mJ74;
                                j3 = j5;
                                i3 = i4;
                            } else {
                                if (interfaceC1395430mJ82 != null) {
                                    interfaceC1395430mJ82.onError("uri is empty", str5);
                                }
                                NativeTextMobHelper.LJIIIIZZ(System.currentTimeMillis() - j3, j2, 0L, String.valueOf(nativeTextTemplateModel.getTemplateId()), "url_empty", i2, false);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                InterfaceC1395430mJ8 interfaceC1395430mJ83 = interfaceC1395430mJ8;
                if (interfaceC1395430mJ83 != null) {
                    interfaceC1395430mJ83.onError("server return item list is empty", str3);
                }
                NativeTextMobHelper.LJIIIIZZ(System.currentTimeMillis() - j, System.currentTimeMillis() - j, 0L, "", "image_empty", i, false);
            }
        });
    }

    @Override // X.InterfaceC740100Stp
    public final void bJ0(String sign, String text, Pair pair, List list, String timeZone, String str, boolean z, InterfaceC1395430mJ8 interfaceC1395430mJ8) {
        String str2;
        ArrayList arrayList;
        String strSubstring;
        String str3;
        NativeTextTemplateModel nativeTextTemplateModel;
        Intrinsics.checkNotNullParameter(sign, "sign");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        StringBuilder sb = new StringBuilder("fetchTemplate text: ");
        sb.append(text);
        sb.append("  target: ");
        String str4 = null;
        if (pair != null) {
            str2 = (String) pair.getSecond();
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" preFetch: ");
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).getSecond());
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        sb.append(" timeZone: ");
        sb.append(timeZone);
        sb.append(" width: 1080  height: 1440");
        s0(sb.toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (pair != null) {
            str4 = (String) pair.getFirst();
        }
        if (text.length() > 143) {
            strSubstring = text.substring(0, 143);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = text;
        }
        if (z && pair != null && str4 != null && C1395410mJ6.LIZ(strSubstring, str4) && (nativeTextTemplateModel = C1395410mJ6.LIZIZ.get(str4)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use cache id: ");
            sb2.append(str4);
            s0(StringBuilderCache.release(sb2));
            interfaceC1395430mJ8.LIZ(nativeTextTemplateModel, sign);
            return;
        }
        int length = text.length();
        if (pair != null) {
            str3 = strSubstring;
            t0(strSubstring, CollectionsKt__CollectionsKt.mutableListOf(pair), timeZone, jCurrentTimeMillis, length, interfaceC1395430mJ8, sign, str);
        } else {
            str3 = strSubstring;
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!C1395410mJ6.LIZ(str3, (String) ((Pair) obj).getFirst())) {
                    arrayList2.add(obj);
                }
            }
            t0(str3, arrayList2, timeZone, jCurrentTimeMillis, length, null, sign, str);
        }
    }
}
