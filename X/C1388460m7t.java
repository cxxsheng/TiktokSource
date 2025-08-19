package X;

import android.os.CancellationSignal;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.dynamic.bridge.SynthesizeTemplateVideoBridge$handle$1;
import com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0m7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388460m7t extends AbstractC1388490m7w implements StatefulMethod {
    public static final /* synthetic */ int d = 0;

    public static final void LIZJ(Continuation continuation, AtomicBoolean atomicBoolean, AbstractC1388270m7a abstractC1388270m7a) {
        if (atomicBoolean.compareAndSet(false, true)) {
            Result.m1866constructorimpl(abstractC1388270m7a);
            continuation.resumeWith(abstractC1388270m7a);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1388480m7v params = (InterfaceC1388480m7v) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
        if (contextProviderFactory == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) contextProviderFactory.provideInstance(FragmentActivity.class);
        if (fragmentActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Activity not found", null, 4, null);
            return;
        }
        C706280RgN c706280RgN = (C706280RgN) contextProviderFactory.provideInstance(C706280RgN.class);
        if (c706280RgN == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "BulletViewProvider not found", null, 4, null);
            return;
        }
        DynamicRecordContext dynamicRecordContext = (DynamicRecordContext) contextProviderFactory.provideInstance(DynamicRecordContext.class);
        if (dynamicRecordContext == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "DynamicRecordContext not found", null, 4, null);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List<InterfaceC1388470m7u> infoStickerList = params.getInfoStickerList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infoStickerList, 10));
        for (InterfaceC1388470m7u interfaceC1388470m7u : infoStickerList) {
            arrayList.add(new C1388420m7p(interfaceC1388470m7u.getEffectID(), interfaceC1388470m7u.getX().floatValue(), interfaceC1388470m7u.getY().floatValue(), interfaceC1388470m7u.getStart().intValue(), interfaceC1388470m7u.getEnd().intValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> textReplaceMap = params.getTextReplaceMap();
        ArrayList arrayList2 = new ArrayList(textReplaceMap.size());
        for (Map.Entry<String, Object> entry : textReplaceMap.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!(value instanceof String) || value == null) {
                value = "";
            }
            arrayList2.add(linkedHashMap.put(key, value));
        }
        ArrayList arrayList3 = new ArrayList();
        List<String> videoList = params.getVideoList();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoList, 10));
        Iterator<T> it = videoList.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt__StringsKt.removePrefix((String) it.next(), (CharSequence) "file:///"));
        }
        arrayList3.addAll(arrayList4);
        C1388430m7q c1388430m7q = new C1388430m7q(params.getTemplateID(), fragmentActivity, arrayList3, arrayList, linkedHashMap);
        CancellationSignal cancellationSignal = new CancellationSignal();
        TemplateVideoSynthesizer.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('-');
        int i = TemplateVideoSynthesizer.LIZJ;
        TemplateVideoSynthesizer.LIZJ = i + 1;
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        TemplateVideoSynthesizer.LIZIZ.put(strRelease, cancellationSignal);
        C1388880m8Z.LJFF(c706280RgN, params.getCallID(), 1, 0, "start", 0.0f, null, strRelease);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SynthesizeTemplateVideoBridge$handle$1(params, this, arrayList3, fragmentActivity, c1388430m7q, cancellationSignal, dynamicRecordContext, c706280RgN, jElapsedRealtime, null), 2, null);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1388500m7x.class), null, 2, null);
    }

    public static final void LIZLLL(C706280RgN c706280RgN, InterfaceC1388480m7v interfaceC1388480m7v, long j, int i, String str) {
        C1388880m8Z.LJFF(c706280RgN, interfaceC1388480m7v.getCallID(), 3, i, str, 0.0f, null, null);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        String templateID = interfaceC1388480m7v.getTemplateID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append(",message:");
        sb.append(str);
        C505260Jkv.LJ(1, jElapsedRealtime, templateID, StringBuilderCache.release(sb));
    }
}
