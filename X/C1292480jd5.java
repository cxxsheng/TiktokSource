package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.adapter.api.net.IECNetMonitorService;
import com.bytedance.android.ec.host.api.net.IECHostNetService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECThreadPriorityExperiment;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.net.ECMallNetInterceptor;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.net.ECThreadPriorityHandler;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jd5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292480jd5 implements IECHostNetService {
    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public final String getNetworkAccessType(Context context) {
        return NetworkUtils.LIZIZ(context, TokenCert.with("bpea-eccom_get_network_status")).name();
    }

    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public final <T> T create(String str, Class<T> cls) {
        return (T) create(str, cls, null);
    }

    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public final <T> T create(String str, Class<T> cls, Converter.Factory factory) {
        boolean z;
        IEShoppingService iEShoppingService;
        IECBuyNowService buyNowService;
        ArrayList arrayList = new ArrayList();
        IECNetMonitorService iECNetMonitorService = (IECNetMonitorService) ECSdk.INSTANCE.getService(IECNetMonitorService.class);
        if (iECNetMonitorService != null && iECNetMonitorService.interceptors() != null && iECNetMonitorService.interceptors().size() > 0 && (iECNetMonitorService.interceptors().get(0) instanceof Interceptor)) {
            int size = iECNetMonitorService.interceptors().size();
            for (int i = 0; i < size; i++) {
                Object obj = iECNetMonitorService.interceptors().get(i);
                if (obj instanceof Interceptor) {
                    arrayList.add(obj);
                }
            }
        }
        if (ABManager.getInstance().getIntValue(true, "buy_now_slice_template_config_opt", 31744, 0) == 1 && cls != null && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (buyNowService = iEShoppingService.getBuyNowService()) != null && buyNowService.isBuyNowApi(cls)) {
            z = true;
        } else {
            z = false;
            arrayList.add(new ECMallNetInterceptor());
        }
        IBuilder iBuilderAddInterceptors = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).addInterceptors(arrayList);
        if (z) {
            final Gson gson = new Gson();
            iBuilderAddInterceptors.addConverterFactory(new Converter.Factory(gson) { // from class: X.0jZW
                public final Gson LIZ;

                {
                    this.LIZ = gson;
                }

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                    return new Converter<TypedInput, T>(this.LIZ, this.LIZ.getAdapter(TypeToken.get(type))) { // from class: X.0jZD
                        public final Gson LIZ;
                        public final TypeAdapter<T> LIZIZ;

                        @Override // com.bytedance.retrofit2.Converter
                        public final Object convert(TypedInput typedInput) throws IOException {
                            TypedInput typedInput2 = typedInput;
                            String charset = "UTF-8";
                            if (typedInput2.mimeType() != null) {
                                charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                            }
                            InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
                            try {
                                T tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ = this.LIZIZ.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                                if ((tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___ instanceof InterfaceC1290090jZE) && (typedInput2 instanceof TypedByteArray)) {
                                    ((InterfaceC1290090jZE) tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___).setJsonData(new String(((TypedByteArray) typedInput2).getBytes(), charset));
                                }
                                try {
                                    inputStreamReader.close();
                                    return tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.con23.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                                    return tCom_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___;
                                }
                            } catch (Throwable th) {
                                try {
                                    inputStreamReader.close();
                                    throw th;
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.con23.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                                    throw th;
                                }
                            }
                        }

                        {
                            this.LIZ = gson;
                            this.LIZIZ = typeAdapter;
                        }
                    };
                }

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                    final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
                    final Gson gson2 = this.LIZ;
                    return new Converter<T, TypedOutput>(gson2, adapter) { // from class: X.0jZe
                        public static final Charset LIZJ = Charset.forName("UTF-8");
                        public final Gson LIZ;
                        public final TypeAdapter<T> LIZIZ;

                        @Override // com.bytedance.retrofit2.Converter
                        public final TypedOutput convert(Object obj2) throws IOException {
                            StringWriter stringWriter = new StringWriter();
                            BufferedWriter bufferedWriter = new BufferedWriter(stringWriter);
                            JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(bufferedWriter);
                            this.LIZIZ.write(jsonWriterNewJsonWriter, obj2);
                            bufferedWriter.flush();
                            jsonWriterNewJsonWriter.close();
                            return new TypedByteArray("application/json; charset=UTF-8", stringWriter.toString().getBytes(LIZJ), new String[0]);
                        }

                        {
                            this.LIZ = gson2;
                            this.LIZIZ = adapter;
                        }
                    };
                }
            });
        }
        ECThreadPriorityExperiment.LIZ.getClass();
        if (ECThreadPriorityExperiment.LIZ().getEnable() != null) {
            iBuilderAddInterceptors.getPartnerGroup().LIZ(new ECThreadPriorityHandler());
        }
        EcomBcmTracker.LIZJ.getClass();
        final InterfaceC1292380jcv bcmChainInvalidChecker = EcomBcmTracker.LIZ().getBcmChainInvalidChecker();
        if (bcmChainInvalidChecker != null) {
            iBuilderAddInterceptors.getPartnerGroup().LIZ(new InterfaceC1291470jbS(bcmChainInvalidChecker) { // from class: X.0jcu
                public static final /* synthetic */ int LIZIZ = 0;
                public final InterfaceC1292380jcv LIZ;

                @Override // X.InterfaceC1292220jcf
                public final String LJIIIIZZ() {
                    return C894903Uy.LIZ(this);
                }

                {
                    Intrinsics.checkNotNullParameter(bcmChainInvalidChecker, "checker");
                    this.LIZ = bcmChainInvalidChecker;
                }

                @Override // X.InterfaceC1291470jbS
                public final void LJI(MutableRequest request, NetworkChain chain) throws JSONException {
                    JSONObject json;
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    try {
                        InterfaceC1292380jcv interfaceC1292380jcv = this.LIZ;
                        String strLIZ = C03S9.LIZ(request);
                        String str2 = request.LIZIZ.LJIIIIZZ;
                        Intrinsics.checkNotNullExpressionValue(str2, "mutableUrl.originUrl");
                        C1292410jcy c1292410jcy = request.LIZLLL;
                        if (!interfaceC1292380jcv.LIZ(strLIZ, str2, c1292410jcy.LIZ, c1292410jcy.LIZ(), request.LIZJ.LIZIZ())) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("generated_by_backup", 1);
                        BcmRawChain bcmChainByToken = BtmSDK.INSTANCE.getBcmChainByToken((String) null, 20, true);
                        if (bcmChainByToken != null && (json = bcmChainByToken.toJSON()) != null) {
                            json.put("debug_params", jSONObject);
                            C1288920jXL c1288920jXL = request.LIZJ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            c1288920jXL.LIZ("Bcmchain-Backup", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.ne.bcm", "hre", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (factory != null) {
            iBuilderAddInterceptors.addConverterFactory(factory);
        }
        return (T) iBuilderAddInterceptors.build().create(cls);
    }
}
