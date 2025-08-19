package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.helper.DiamondDebugToast;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.BaseGlobalConfig;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0boq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC992250boq<MODEL> implements InterfaceC999700c0r<MODEL> {
    public MODEL LIZ;
    public View LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC999700c0r
    public final boolean hasInit() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC999700c0r
    public final void destroy() {
        NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) this;
        CrashlyticsWrapper.log(4, "NearbySkylightDiamondV2", "onDestroy");
        EventBusWrapper.unregister(nearbySkylightDiamondPresenterV2);
        nearbySkylightDiamondPresenterV2.LJIILLIIL = false;
        C999310c0E c999310c0E = nearbySkylightDiamondPresenterV2.LJIIL;
        if (c999310c0E != null) {
            c999310c0E.u1.removeObserver(nearbySkylightDiamondPresenterV2.LJJIIJZLJL);
            c999310c0E.k.removeObserver(nearbySkylightDiamondPresenterV2.LJJIL);
            c999310c0E.u.removeObserver(nearbySkylightDiamondPresenterV2.LJJIJ);
            c999310c0E.v.removeObserver(nearbySkylightDiamondPresenterV2.LJJIJIIJI);
            c999310c0E.o.removeObserver(nearbySkylightDiamondPresenterV2.LJJIIZI);
            c999310c0E.A.removeObserver(nearbySkylightDiamondPresenterV2.LJJIJIIJIL);
            c999310c0E.n.removeObserver(nearbySkylightDiamondPresenterV2.LJJIJIL);
            c999310c0E.w.removeObserver(nearbySkylightDiamondPresenterV2.LJJIJL);
        }
        for (Map.Entry<String, JsEventSubscriber> entry : nearbySkylightDiamondPresenterV2.LJIIIZ.entrySet()) {
            String eventName = entry.getKey();
            JsEventSubscriber subscriber = entry.getValue();
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            EventCenter.unregisterJsEventSubscriber(eventName, new C993960brb(subscriber));
        }
        SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (size == sparseArray.size()) {
                sparseArray.keyAt(i);
                sparseArray.valueAt(i).release();
            } else {
                throw new ConcurrentModificationException();
            }
        }
        nearbySkylightDiamondPresenterV2.LJJ = null;
        nearbySkylightDiamondPresenterV2.LJIIJ.clear();
        ((LinkedHashMap) C992270bos.LIZ).clear();
        nearbySkylightDiamondPresenterV2.LJJIII.LIZIZ();
        nearbySkylightDiamondPresenterV2.LJJIIJ.LIZIZ();
        C989600bkZ c989600bkZ = nearbySkylightDiamondPresenterV2.LJI;
        if (c989600bkZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nearbyRefreshManager");
            c989600bkZ = null;
        }
        c989600bkZ.LJI(nearbySkylightDiamondPresenterV2.LJIL);
        C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
        CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(nearbySkylightDiamondPresenterV2.LJJIJLIJ);
        if (cardContainerManagerLIZ != null) {
            cardContainerManagerLIZ.LIZ.remove(1);
        }
        C980840bWR c980840bWR = nearbySkylightDiamondPresenterV2.LJIL;
        c980840bWR.getClass();
        C1002590c5W.LIZ(c980840bWR.LJ).unregister(c980840bWR);
        nearbySkylightDiamondPresenterV2.LJJIFFI = null;
        this.LIZJ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC999700c0r
    public final void LIZIZ(C992410bp6 c992410bp6) {
        if (!this.LIZJ) {
            return;
        }
        this.LIZ = c992410bp6;
        ((NearbySkylightDiamondPresenterV2) this).LJIILL(c992410bp6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC999700c0r
    public final void LIZ(View view) {
        Set setKeySet;
        MutableContextWrapper mutableContextWrapper;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!this.LIZJ) {
            this.LIZIZ = view;
            final NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = (NearbySkylightDiamondPresenterV2) this;
            nearbySkylightDiamondPresenterV2.LJII = (FrameLayout) view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r06);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            nearbySkylightDiamondPresenterV2.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            C992610bpQ c992610bpQ = nearbySkylightDiamondPresenterV2.LJJIII.LJII;
            SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
            c992610bpQ.getClass();
            Intrinsics.checkNotNullParameter(sparseArray, "<set-?>");
            c992610bpQ.LIZIZ = sparseArray;
            CacheScene scene = CacheScene.FULL;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Lazy lazy = DiamondDebugToast.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("使用Lynx缓存：");
            LinkedHashMap linkedHashMap = (LinkedHashMap) C992270bos.LIZ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) linkedHashMap.get(scene);
            C989600bkZ c989600bkZ = null;
            if (concurrentHashMap != null) {
                setKeySet = concurrentHashMap.keySet();
            } else {
                setKeySet = null;
            }
            sb.append(setKeySet);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            Map map = (Map) linkedHashMap.get(scene);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Context context = ((View) entry.getValue()).getContext();
                    if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
                        FrameLayout frameLayout = nearbySkylightDiamondPresenterV2.LJII;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                            frameLayout = null;
                        }
                        mutableContextWrapper.setBaseContext(frameLayout.getContext());
                    }
                    nearbySkylightDiamondPresenterV2.LJJIII.LJII.LIZIZ.put(((Number) entry.getKey()).intValue(), entry.getValue());
                }
            }
            c992610bpQ.LIZLLL = new C992260bor(nearbySkylightDiamondPresenterV2);
            nearbySkylightDiamondPresenterV2.LJJIII.LJII.LJ = new InterfaceC830800Wbj() { // from class: X.0bpC
                @Override // X.InterfaceC830800Wbj
                public final C830810Wbk LIZ(AbsElement<?> card) throws JSONException {
                    Intrinsics.checkNotNullParameter(card, "card");
                    int iLJI = card.LJI();
                    JSONObject jSONObjectLJI = nearbySkylightDiamondPresenterV2.LJI(iLJI);
                    nearbySkylightDiamondPresenterV2.LIZJ(jSONObjectLJI);
                    return new C830810Wbk(jSONObjectLJI, nearbySkylightDiamondPresenterV2.LJIIJ(iLJI));
                }
            };
            C989600bkZ c989600bkZ2 = nearbySkylightDiamondPresenterV2.LJI;
            if (c989600bkZ2 != null) {
                c989600bkZ = c989600bkZ2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("nearbyRefreshManager");
            }
            c989600bkZ.LIZ(nearbySkylightDiamondPresenterV2.LJIL);
            C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
            CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(nearbySkylightDiamondPresenterV2.LJJIJLIJ);
            if (cardContainerManagerLIZ != null) {
                cardContainerManagerLIZ.LIZ(new InterfaceC989700bkj(nearbySkylightDiamondPresenterV2) { // from class: X.0bjF
                    public final NearbySkylightDiamondPresenterV2 LIZ;

                    @Override // X.InterfaceC989700bkj
                    public final int getSceneId() {
                        return 1;
                    }

                    {
                        Intrinsics.checkNotNullParameter(nearbySkylightDiamondPresenterV2, "presenter");
                        this.LIZ = nearbySkylightDiamondPresenterV2;
                    }

                    @Override // X.InterfaceC989700bkj
                    public final InterfaceC995530bu8<?> LIZJ(int i) {
                        ViewParent viewParent = this.LIZ.LJIIJ.get(i);
                        if (viewParent instanceof InterfaceC995530bu8) {
                            return (InterfaceC995530bu8) viewParent;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC989700bkj
                    public final void LIZ(String dsl) {
                        C993090bqC c993090bqC;
                        BulletContainerView bulletContainerView;
                        Intrinsics.checkNotNullParameter(dsl, "dsl");
                        try {
                            JSONObject jSONObjectLJI = C993410bqi.LJI(dsl);
                            if (jSONObjectLJI != null) {
                                DslParser dslParser = DslParser.LIZ;
                                BaseGlobalConfig baseGlobalConfig = this.LIZ.LJJIIJ;
                                dslParser.getClass();
                                AbsElement absElementLJ = DslParser.LJ(jSONObjectLJI, baseGlobalConfig, null);
                                if (absElementLJ != null && (absElementLJ instanceof C993090bqC) && (c993090bqC = (C993090bqC) absElementLJ) != null && (bulletContainerView = this.LIZ.LJIIJ.get(c993090bqC.LJI())) != null) {
                                    bulletContainerView.onEvent(new UpdateDataEvent(C989570bkW.LIZ(c993090bqC, Long.valueOf(System.currentTimeMillis()), this.LIZ)));
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.ful6", "ulyvbds", "java/lang/Exception", ProfileManager.VERSION);
                            SharkMobHelper.LIZJ("unknown", "", "parse card dsl response failed", MapsKt__MapsKt.mapOf(TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("dsl", dsl), TuplesKt.to("error", String.valueOf(e.getMessage()))));
                        }
                    }

                    @Override // X.InterfaceC989700bkj
                    public final void LIZIZ(int i, String initData, String logId) throws JSONException {
                        Object objCreateFailure;
                        String imprId;
                        MutableLiveData<NearbySettingResponse> mutableLiveData;
                        NearbySettingResponse value;
                        LogPbBean logPbBean;
                        Intrinsics.checkNotNullParameter(initData, "initData");
                        Intrinsics.checkNotNullParameter(logId, "logId");
                        try {
                            objCreateFailure = new JSONObject(initData);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.sky.dia.ful6", "ulyvbid", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = jSONObject;
                        }
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                        jSONObject2.put("update_time", System.currentTimeMillis());
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        InterfaceC995530bu8<?> interfaceC995530bu8LIZJ = LIZJ(i);
                        if (interfaceC995530bu8LIZJ != null) {
                            C999310c0E c999310c0E = this.LIZ.LJIIL;
                            if (c999310c0E != null && (mutableLiveData = c999310c0E.f) != null && (value = mutableLiveData.getValue()) != null && (logPbBean = value.logPb) != null) {
                                imprId = logPbBean.getImprId();
                            } else {
                                imprId = null;
                            }
                            if (IMExtensionsKt.isNonNullOrEmpty(logId) && TextUtils.equals(logId, imprId)) {
                                C988770bjE.LIZIZ(logId);
                            }
                            interfaceC995530bu8LIZJ.LJIIZILJ(new UpdateDataEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        }
                    }
                });
            }
            this.LIZJ = true;
        }
    }
}
