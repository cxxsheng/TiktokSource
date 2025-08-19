package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0RRX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRX implements C0RHQ {
    public final Function0<C700010RRc> LIZ;
    public final AppCompatActivity LIZIZ;
    public final Intent LIZJ;
    public final C0RHL LIZLLL;
    public final ShortVideoContext LJ;
    public final C0RIC LJFF;
    public final HandlerC285110Azi LJI;
    public Function0<Unit> LJII;
    public boolean LJIIIIZZ;
    public final C700040RRf LJIIIZ;

    public final Map<String, String> LIZJ() {
        HashMap map = new HashMap();
        String str = this.LIZ.invoke().LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put(Scene.SCENE_SERVICE, str);
        String str3 = this.LIZ.invoke().LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("grade_key", str2);
        }
        return map;
    }

    @Override // X.C0RHQ
    public final void H7() {
        final List<String> list = this.LIZ.invoke().LIZLLL;
        if (list != null && !list.isEmpty()) {
            this.LJIIIIZZ = true;
            Function0<Unit> function0 = this.LJII;
            if (function0 != null) {
                function0.invoke();
            }
            final StringBuilder sb = new StringBuilder();
            sb.append(list.get(0));
            int size = list.size();
            for (int i = 1; i < size; i++) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(list.get(i));
            }
            final Map<String, String> mapLIZJ = LIZJ();
            C700060RRh.LIZJ(this.LIZLLL, list, mapLIZJ, new IFetchEffectListByIdsListener() { // from class: X.0RRZ
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Exception exception = e.getException();
                    if (exception != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    EffectListResponse response = effectListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    final C699990RRa c699990RRa = new C699990RRa(this.LIZ, response, sb);
                    final List<Effect> data = response.getData();
                    if (!data.isEmpty()) {
                        if (this.LIZ.LIZLLL.B().LJJIJIIJIL().LJIIJ().LIZ(data.get(0))) {
                            c699990RRa.LIZ(data);
                            return;
                        } else {
                            this.LIZ.LIZLLL.B().fetchEffect(data.get(0), new IFetchEffectListener() { // from class: X.0RRb
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onStart(Effect effect) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(Effect effect) {
                                    c699990RRa.LIZ(data);
                                }

                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onFail(Effect effect, ExceptionResult e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    c699990RRa.getClass();
                                }
                            });
                            return;
                        }
                    }
                    C700060RRh.LIZIZ(this.LIZ.LIZLLL, list.get(0), mapLIZJ, true, c699990RRa);
                }
            });
        }
    }

    @Override // X.C0RHQ
    public final String LIZ() {
        List<String> list = this.LIZ.invoke().LIZLLL;
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            StringBuilder sb = new StringBuilder();
            while (it.hasNext()) {
                sb.append(it.next());
                if (it.hasNext()) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    @Override // X.C0RHQ
    public final void LIZIZ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII = listener;
        if (this.LJIIIIZZ) {
            listener.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0RRY] */
    @Override // X.C0RHQ
    public final void I7(String str) {
        if (str != null && str.length() != 0) {
            this.LJIIIIZZ = true;
            Function0<Unit> function0 = this.LJII;
            if (function0 != null) {
                function0.invoke();
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(str);
            final Map<String, String> mapLIZJ = LIZJ();
            final Ref.LongRef longRef = new Ref.LongRef();
            final boolean zLIZ = C343401Ev.LIZ(this.LJ.X4);
            if (zLIZ) {
                longRef.element = System.currentTimeMillis();
            }
            C0RHL c0rhl = this.LIZLLL;
            final C0RIC c0ric = this.LJFF;
            final ?? r1 = new IFetchEffectListByIdsListener() { // from class: X.0RRY
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult e) {
                    int i;
                    Intrinsics.checkNotNullParameter(e, "e");
                    switch (e.getErrorCode()) {
                        case 2002:
                        case 2004:
                            i = R.string.__res_0x7f112a8a;
                            break;
                        case 2003:
                            i = R.string.__res_0x7f112472;
                            break;
                        case 2005:
                        default:
                            i = R.string.__res_0x7f112c8f;
                            break;
                        case 2006:
                            i = R.string.__res_0x7f11b52a;
                            break;
                    }
                    CreativeStyleToastFactory.LIZIZ(i, this.LIZ.LIZIZ);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    InterfaceC431510GpG interfaceC431510GpG;
                    EffectListResponse response = effectListResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.LIZLLL.Xb().LIZ(response.getUrlPrefix());
                    List<Effect> data = response.getData();
                    if (!Lists.isEmpty(data)) {
                        Effect effect = data.get(0);
                        if (zLIZ) {
                            C03DF.LIZIZ(effect);
                        }
                        C0RRX c0rrx = this.LIZ;
                        C0RHL c0rhl2 = c0rrx.LIZLLL;
                        boolean z = c0rrx.LJ.H1;
                        if (C0RQX.LJJIIJZLJL(effect)) {
                            interfaceC431510GpG = null;
                        } else {
                            final boolean z2 = zLIZ;
                            final Ref.LongRef longRef2 = longRef;
                            final C0RRX c0rrx2 = this.LIZ;
                            interfaceC431510GpG = new InterfaceC431510GpG() { // from class: X.0GtC
                                @Override // X.C0RVP
                                public final void onDownloading(Effect effect2, Bundle bundle) {
                                }

                                @Override // X.C0RVP
                                public final void onProgress(Effect effect2, int i, Bundle bundle) {
                                }

                                @Override // X.InterfaceC431510GpG
                                public final void LJIIIZ(Effect effect2) {
                                    if (z2) {
                                        C03DF.LIZJ(System.currentTimeMillis() - longRef2.element, effect2, true);
                                    }
                                }

                                @Override // X.C0RVP
                                public final void onSuccess(Effect effect2, Bundle bundle) {
                                    if (z2) {
                                        C03DF.LIZJ(System.currentTimeMillis() - longRef2.element, effect2, false);
                                    }
                                }

                                @Override // X.C0RVP
                                public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle) {
                                    Exception exception;
                                    if (exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                                    }
                                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1185fc, c0rrx2.LIZIZ);
                                    c0rrx2.LIZLLL.Jc("", true);
                                    if (z2) {
                                        C03DF.LIZ(effect2, System.currentTimeMillis() - longRef2.element);
                                    }
                                }
                            };
                        }
                        C700060RRh.LJFF(c0rhl2, data, z, true, interfaceC431510GpG, 0, this.LIZ.LJIIIZ, null, false, null, null, 16288);
                    }
                }
            };
            c0ric.getClass();
            C700060RRh.LIZJ(c0rhl, listMutableListOf, mapLIZJ, new IFetchEffectListByIdsListener() { // from class: X.0RRe
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                    IFetchEffectListByIdsListener iFetchEffectListByIdsListener = c0ric.LIZ;
                    if (iFetchEffectListByIdsListener != null) {
                        iFetchEffectListByIdsListener.onFail(exceptionResult);
                    }
                    r1.onFail(exceptionResult);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    IFetchEffectListByIdsListener iFetchEffectListByIdsListener = c0ric.LIZ;
                    if (iFetchEffectListByIdsListener != null) {
                        iFetchEffectListByIdsListener.onSuccess(effectListResponse);
                    }
                    r1.onSuccess(effectListResponse);
                }
            });
        }
    }

    public final void LIZLLL(EffectListResponse effectListResponse, StringBuilder sb) {
        String unzipPath;
        this.LIZLLL.Xb().LIZ(effectListResponse.getUrlPrefix());
        Effect effect = this.LIZ.invoke().LIZJ;
        List<Effect> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) effectListResponse.getData());
        if (mutableList != null) {
            if (!mutableList.isEmpty()) {
                if (C0RQX.LJJIJIL((Effect) CollectionsKt___CollectionsKt.first((List) mutableList), "GreenScreen")) {
                    mutableList.remove(0);
                } else if (mutableList == null) {
                    return;
                }
            }
            if (!mutableList.isEmpty()) {
                if (Lists.notEmpty(effectListResponse.getCollection())) {
                    C0RHL c0rhl = this.LIZLLL;
                    List<Effect> collection = effectListResponse.getCollection();
                    Intrinsics.checkNotNullParameter(c0rhl, "<this>");
                    if (collection != null) {
                        c0rhl.B().LJJIJIIJIL().LJIIIZ().LJIIIIZZ(collection);
                    }
                }
                if (Lists.notEmpty(effectListResponse.getBindEffects())) {
                    C0RHL c0rhl2 = this.LIZLLL;
                    List<Effect> bindEffects = effectListResponse.getBindEffects();
                    Intrinsics.checkNotNullParameter(c0rhl2, "<this>");
                    if (bindEffects != null) {
                        c0rhl2.B().LJJIJIIJIL().LJIIIZ().LJIIZILJ(bindEffects);
                    }
                }
                Iterator<Effect> it = mutableList.iterator();
                HashSet hashSet = new HashSet();
                while (it.hasNext()) {
                    String parentId = it.next().getParentId();
                    if (!TextUtils.isEmpty(parentId) && !hashSet.add(parentId)) {
                        it.remove();
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!TextUtils.isEmpty(this.LIZJ.getStringExtra("event_shoot_event_track"))) {
                    CreativeMonitorExperiment.LJII("auto_prop_show", new ALambdaS141S1100000_16(string, this, 45));
                } else {
                    CreativeMonitorExperiment.LJII("reuse_prop_release", new ALambdaS67S1000000_16(string, 30));
                }
                Effect effect2 = (Effect) CollectionsKt___CollectionsKt.first((List) mutableList);
                this.LJ.V5 = mutableList;
                if (effect != null) {
                    C700060RRh.LJFF(this.LIZLLL, mutableList, true, true, null, 0, this.LJIIIZ, effect, false, null, null, 16184);
                } else {
                    C700060RRh.LJFF(this.LIZLLL, mutableList, true, false, null, 0, this.LJIIIZ, null, false, null, null, 16312);
                }
                effectListResponse.setData(mutableList);
                String unzipPath2 = effect2.getUnzipPath();
                if (unzipPath2 == null || unzipPath2.length() == 0) {
                    if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
                        unzipPath = "";
                    }
                    effect2.setUnzipPath(unzipPath);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0RRf] */
    public C0RRX(Function0 stateSupplier, AppCompatActivity activity, ObjectContainer diContainer, Intent intent, RecordStickerLogicComponent stickerApiComponent, ShortVideoContext shortVideoContext, C0RIC challengeStickerListener) {
        Intrinsics.checkNotNullParameter(stateSupplier, "stateSupplier");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(challengeStickerListener, "challengeStickerListener");
        this.LIZ = stateSupplier;
        this.LIZIZ = activity;
        this.LIZJ = intent;
        this.LIZLLL = stickerApiComponent;
        this.LJ = shortVideoContext;
        this.LJFF = challengeStickerListener;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(C0R66.LJIIIIZZ(diContainer, activity));
        QmiHandler.setName2(handlerC285110Azi, "RecordStickerChallengeAndReuseResolver_<init>_safeHandler");
        this.LJI = handlerC285110Azi;
        this.LJIIIZ = new InterfaceC700100RRl() { // from class: X.0RRf
            @Override // X.InterfaceC700100RRl
            public final void LIZ() {
            }

            @Override // X.InterfaceC700100RRl
            public final void LIZIZ() {
            }
        };
    }
}
