package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.experiment.DitoPerformanceExperiment;
import com.bytedance.locallife.dito.common.experiment.DitoSettingsCache;
import com.bytedance.locallife.dito.common.log.DitoCommonLog;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.reporter.DitoCommonReporter;
import com.bytedance.locallife.dito.common.request.ChunkHandler;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.exception.DitoNetworkException;
import com.bytedance.locallife.dito.exception.DitoWarnThrowable;
import com.bytedance.locallife.dito.exception.NetworkClientErrorThrowable;
import com.bytedance.locallife.dito.exception.NetworkErrorException;
import com.bytedance.locallife.dito.exception.NetworkNotAvailableException;
import com.bytedance.locallife.dito.exception.NetworkServerErrorThrowable;
import com.bytedance.locallife.dito.exception.NetworkUndefineErrorException;
import com.bytedance.locallife.dito.log.error.API_REQUEST_CLIENT_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_OTHER_ERROR;
import com.bytedance.locallife.dito.log.error.API_REQUEST_SERVER_ERROR;
import com.bytedance.locallife.dito.log.error.NoResponseDitoPageException;
import com.bytedance.locallife.dito.performance.PerformanceGatherStage;
import com.bytedance.locallife.model.response.exceptions.ApiException;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.exceptions.UndeliverableException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1911710zjq extends C1910570zi0 {
    @Override // X.C1910570zi0
    public <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, InterfaceC1916400zrP.class)) {
            t2 = (T) DitoCommonLog.LIZ;
        } else if (Intrinsics.areEqual(clazz, AbstractC1913470zmg.class)) {
            t2 = (T) DitoCommonReporter.LIZ;
        } else {
            if (Intrinsics.areEqual(clazz, InterfaceC1908640zet.class)) {
                return (T) new C1913350zmU();
            }
            if (Intrinsics.areEqual(clazz, InterfaceC1916280zrD.class)) {
                t2 = (T) new InterfaceC1916280zrD() { // from class: X.0zc2
                    @Override // X.InterfaceC1916280zrD
                    public final void LIZ(String name, JSONObject jSONObject) throws JSONException {
                        Intrinsics.checkNotNullParameter(name, "name");
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("uploadStatics ");
                        sb.append(name);
                        sb.append(",params:");
                        sb.append(jSONObject);
                        c1916390zrO.d("DitoDataTrace", StringBuilderCache.release(sb));
                        Dito dito = Dito.LIZ;
                        InterfaceC1293750jf8 interfaceC1293750jf8LJII = C1912680zlP.LJII();
                        if (interfaceC1293750jf8LJII != null) {
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            ((C1906390zbG) interfaceC1293750jf8LJII).LIZJ(name, jSONObject);
                        }
                    }
                };
            } else if (Intrinsics.areEqual(clazz, InterfaceC1911250zj6.class)) {
                t2 = (T) new InterfaceC1911250zj6() { // from class: X.0zmO
                    public static final Map<String, Map<String, Boolean>> LIZIZ;

                    static {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Boolean bool = Boolean.TRUE;
                        linkedHashMap2.put("default", bool);
                        linkedHashMap2.put("deliver", bool);
                        linkedHashMap2.put("food", bool);
                        linkedHashMap2.put("trip", bool);
                        linkedHashMap2.put("general", bool);
                        linkedHashMap2.put(MiPushMessage.KEY_CONTENT, Boolean.FALSE);
                        linkedHashMap.put("poi_detail", linkedHashMap2);
                        LIZIZ = linkedHashMap;
                    }

                    @Override // X.InterfaceC1911250zj6
                    public final boolean LIZ(DitoFragment ditoFragment) {
                        Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
                        Dito dito = Dito.LIZ;
                        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
                        if (interfaceC1906730zboLJFF != null) {
                            ((C1913300zmP) interfaceC1906730zboLJFF).LJ();
                        }
                        if (C1912680zlP.LJIIJ().getUseDitoRecyclerViewV2() && C1913330zmS.LIZ((C1913330zmS) DitoCommonSettings.LJ.getValue(), ditoFragment.eW(), null, 6)) {
                            return true;
                        }
                        return false;
                    }
                };
            } else if (Intrinsics.areEqual(clazz, InterfaceC1911870zk6.class)) {
                t2 = (T) new InterfaceC1911870zk6() { // from class: X.0zjp
                    @Override // X.InterfaceC1911870zk6
                    public final View LIZ(View view, String id) {
                        View childAt;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(id, "id");
                        if (view instanceof AbsDitoBaseLynxView) {
                            childAt = view;
                        } else if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                childAt = viewGroup.getChildAt(i);
                                if (childAt instanceof AbsDitoBaseLynxView) {
                                    break;
                                }
                            }
                            childAt = null;
                        } else {
                            childAt = null;
                        }
                        AbsDitoBaseLynxView absDitoBaseLynxView = (AbsDitoBaseLynxView) childAt;
                        if (absDitoBaseLynxView != null) {
                            return absDitoBaseLynxView.LJJJJL(id);
                        }
                        boolean z = view instanceof InterfaceC1911690zjo;
                        Object obj = view;
                        if (!z) {
                            if (view instanceof ViewGroup) {
                                ViewGroup viewGroup2 = (ViewGroup) view;
                                int childCount2 = viewGroup2.getChildCount();
                                for (int i2 = 0; i2 < childCount2; i2++) {
                                    View childAt2 = viewGroup2.getChildAt(i2);
                                    if (childAt2 instanceof InterfaceC1911690zjo) {
                                        obj = childAt2;
                                        break;
                                    }
                                }
                                obj = null;
                            } else {
                                obj = null;
                            }
                        }
                        InterfaceC1911690zjo interfaceC1911690zjo = (InterfaceC1911690zjo) obj;
                        if (interfaceC1911690zjo == null) {
                            return null;
                        }
                        return interfaceC1911690zjo.LJ(id);
                    }
                };
            } else if (Intrinsics.areEqual(clazz, InterfaceC1915860zqX.class)) {
                t2 = (T) new InterfaceC1915860zqX() { // from class: X.0zm2
                    @Override // X.InterfaceC1915860zqX
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final PerformanceGatherStage LIZLLL() {
                        return PerformanceGatherStage.FMP;
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final PerformanceGatherStage LJFF() {
                        return PerformanceGatherStage.FMP;
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final boolean LJ() {
                        Dito dito = Dito.LIZ;
                        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
                        if (interfaceC1906730zboLJFF != null) {
                            ((C1913300zmP) interfaceC1906730zboLJFF).LIZ();
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final boolean enable() {
                        double ditoPerformanceChainTeaRate = DitoCommonSettings.LIZ().getDitoPerformanceChainTeaRate();
                        if (ditoPerformanceChainTeaRate > 0.0d && Math.random() <= ditoPerformanceChainTeaRate && ((Boolean) DitoPerformanceExperiment.LIZ.getValue()).booleanValue()) {
                            return true;
                        }
                        Dito dito = Dito.LIZ;
                        InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
                        if (interfaceC1906730zboLJFF != null) {
                            ((C1913300zmP) interfaceC1906730zboLJFF).LIZLLL();
                        }
                        return false;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1915860zqX
                    public final void LJI(BaseDitoView<?> baseDitoView, C1916020zqn ditoComponentTimingInfo) {
                        InterfaceC1913190zmE interfaceC1913190zmE;
                        Intrinsics.checkNotNullParameter(ditoComponentTimingInfo, "ditoComponentTimingInfo");
                        if ((baseDitoView instanceof InterfaceC1913190zmE) && (interfaceC1913190zmE = (InterfaceC1913190zmE) baseDitoView) != null) {
                            interfaceC1913190zmE.LIZ(ditoComponentTimingInfo);
                        }
                    }

                    @Override // X.InterfaceC1915860zqX
                    public final void M2(Map traceDataMap, DitoViewModel ditoViewModel) {
                        InterfaceC1913150zmA interfaceC1913150zmA;
                        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                        Intrinsics.checkNotNullParameter(traceDataMap, "traceDataMap");
                        ActivityResultCaller activityResultCaller = ditoViewModel.a;
                        if ((activityResultCaller instanceof InterfaceC1913150zmA) && (interfaceC1913150zmA = (InterfaceC1913150zmA) activityResultCaller) != null) {
                            interfaceC1913150zmA.M2(traceDataMap, ditoViewModel);
                        }
                    }
                };
            } else if (Intrinsics.areEqual(clazz, ChunkHandler.class)) {
                t2 = (T) C1293600jet.LIZIZ;
            } else {
                if (Intrinsics.areEqual(clazz, InterfaceC1912240zkh.class)) {
                    return (T) new InterfaceC1912240zkh() { // from class: X.0zmi
                        @Override // X.InterfaceC1912240zkh
                        public final boolean LIZIZ(DitoViewModel ditoViewModel, Throwable th, C1913500zmj c1913500zmj) {
                            Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
                            if (th instanceof UndeliverableException) {
                                th = th.getCause();
                            }
                            if (th != null && !(th instanceof NoResponseDitoPageException) && !c1913500zmj.LIZ() && !(th instanceof DitoNetworkException) && !(th instanceof DitoWarnThrowable)) {
                                Dito dito = Dito.LIZ;
                                InterfaceC1906730zbo interfaceC1906730zboLJFF = C1912680zlP.LJFF();
                                if (interfaceC1906730zboLJFF != null) {
                                    ((C1913300zmP) interfaceC1906730zboLJFF).LIZJ();
                                }
                            }
                            return false;
                        }

                        @Override // X.InterfaceC1912240zkh
                        public final Throwable LIZ(DitoViewModel ditoViewModel, InterfaceC1913580zmr type, Map params, Throwable th) {
                            boolean z;
                            ConcurrentHashMap<String, String> concurrentHashMap;
                            String str;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(params, "params");
                            if (th != null && (type instanceof API_REQUEST_ERROR)) {
                                ConcurrentHashMap<String, String> concurrentHashMap2 = null;
                                if (ditoViewModel != null) {
                                    concurrentHashMap2 = ditoViewModel.F;
                                }
                                if (concurrentHashMap2 != null && (concurrentHashMap2.containsKey("bdturing-verify") || concurrentHashMap2.containsKey("x-vc-bdturing-parameters"))) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                params.put("risk_control", C1504030p8I.LIZLLL(Boolean.valueOf(z)));
                                if (ditoViewModel != null && (concurrentHashMap = ditoViewModel.F) != null && (str = concurrentHashMap.get("x-tt-logid")) != null) {
                                    params.put("x-tt-logid", str);
                                }
                                if (th instanceof CronetIOException) {
                                    CronetIOException cronetIOException = (CronetIOException) th;
                                    int statusCode = cronetIOException.getStatusCode();
                                    if (400 <= statusCode) {
                                        if (statusCode < 500) {
                                            return new NetworkClientErrorThrowable(cronetIOException.getStatusCode(), th.getMessage(), API_REQUEST_CLIENT_ERROR.LIZ);
                                        }
                                        if (statusCode < 600) {
                                            return new NetworkServerErrorThrowable(cronetIOException.getStatusCode(), th.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                                        }
                                    }
                                    return new NetworkErrorException(cronetIOException.getStatusCode(), th.getMessage(), API_REQUEST_NETWORK_ERROR.LIZ);
                                }
                                if (th instanceof HttpResponseException) {
                                    HttpResponseException httpResponseException = (HttpResponseException) th;
                                    int statusCode2 = httpResponseException.getStatusCode();
                                    if (400 <= statusCode2) {
                                        if (statusCode2 < 500) {
                                            return new NetworkClientErrorThrowable(httpResponseException.getStatusCode(), th.getMessage(), API_REQUEST_CLIENT_ERROR.LIZ);
                                        }
                                        if (statusCode2 < 600) {
                                            return new NetworkServerErrorThrowable(httpResponseException.getStatusCode(), th.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                                        }
                                    }
                                    return new NetworkErrorException(httpResponseException.getStatusCode(), th.getMessage(), API_REQUEST_NETWORK_ERROR.LIZ);
                                }
                                if (th instanceof ApiServerException) {
                                    return new NetworkServerErrorThrowable(((ApiException) th).getErrorCode(), th.getMessage(), API_REQUEST_SERVER_ERROR.LIZ);
                                }
                                if (th instanceof NetworkNotAvailabeException) {
                                    return new NetworkNotAvailableException(th.getMessage(), API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ);
                                }
                                return new NetworkUndefineErrorException(th.getMessage(), API_REQUEST_OTHER_ERROR.LIZ);
                            }
                            return th;
                        }
                    };
                }
                if (Intrinsics.areEqual(clazz, InterfaceC1911290zjA.class)) {
                    t2 = (T) new InterfaceC1911290zjA() { // from class: X.0zZV
                        @Override // X.InterfaceC1911290zjA
                        public final boolean LIZ() {
                            Dito dito = Dito.LIZ;
                            InterfaceC1007190cCw interfaceC1007190cCwLIZ = C1912680zlP.LIZ();
                            if (interfaceC1007190cCwLIZ == null) {
                                return false;
                            }
                            Integer num = (Integer) ((C1905200zZL) interfaceC1007190cCwLIZ).LIZ(Integer.TYPE, 0, "dito_top_model_optimization_exp");
                            if (num == null || num.intValue() != 1) {
                                return false;
                            }
                            return true;
                        }
                    };
                } else if (Intrinsics.areEqual(clazz, InterfaceC1905240zZP.class)) {
                    t2 = (T) new InterfaceC1905240zZP() { // from class: X.0zZN
                        @Override // X.InterfaceC1905240zZP
                        public final C1905250zZQ LIZ(DitoViewModel viewModel) {
                            Integer numLIZIZ;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            Object value = null;
                            try {
                                DitoDataCenter ditoDataCenter = viewModel.g;
                                if (ditoDataCenter != null) {
                                    value = ditoDataCenter.LJJLJ(1, "dito_smart_prefetch_symbol_prop").getValue();
                                }
                                if (value instanceof C1905250zZQ) {
                                    C1905250zZQ c1905250zZQ = (C1905250zZQ) value;
                                    if (c1905250zZQ != null && (numLIZIZ = c1905250zZQ.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
                                        return c1905250zZQ;
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.dis6.dit21", "gchudis2con", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C1905250zZQ c1905250zZQ2 = C1905210zZM.LIZ;
                            return C1905210zZM.LIZ;
                        }
                    };
                } else {
                    if (Intrinsics.areEqual(clazz, InterfaceC1911860zk5.class)) {
                        return (T) new InterfaceC1911860zk5() { // from class: X.0jgk
                            @Override // X.InterfaceC1911860zk5
                            public final boolean LIZ() {
                                Lazy lazy = DitoSettingsCache.LIZ;
                                return ((Boolean) DitoSettingsCache.LIZ.getValue()).booleanValue();
                            }
                        };
                    }
                    t2 = (T) super.LIZ(clazz);
                }
            }
        }
        if (t2 == null) {
            return null;
        }
        return t2;
    }
}
