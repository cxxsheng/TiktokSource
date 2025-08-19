package X;

import Y.AActionS596S0100000_36;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.CompetitionPipeLine;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.ShareStateRecordCache;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager$createCallBack$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853680yEF {
    public static final ShareStateRecordCache LIZ = new ShareStateRecordCache();
    public static final C1853770yEO LIZIZ;

    static {
        List list = CollectionsKt__CollectionsKt.listOf((Object[]) new MonitorPipeLine[]{new MonitorPipeLine<SharePackage, SharePackage>() { // from class: X.0y3B
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "pre-share";
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[PHI: r2
              0x0090: PHI (r2v1 com.ss.android.ugc.aweme.feed.model.Aweme) = (r2v0 com.ss.android.ugc.aweme.feed.model.Aweme), (r2v7 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:16:0x0078, B:18:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final io.reactivex.Observable<com.ss.android.ugc.aweme.sharer.ui.SharePackage> LIZLLL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r7, X.C1847130y3g r8) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 443
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1846820y3B.LIZLLL(java.lang.Object, X.0y3g):io.reactivex.Observable");
            }
        }, new MonitorPipeLine<SharePackage, C579520MhP<?>>() { // from class: X.0yEK
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "parser";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<?>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<ParserSliceFactory<?>> list2 = C793802wf.LIZIZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((ParserSliceFactory) next).LIZJ(input, shareContext)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("processId ");
                    sb.append(shareContext.LIZIZ);
                    sb.append(" sharePackage not support ");
                    sb.append(shareContext.LIZJ.getItemType());
                    Observable<C579520MhP<?>> observableError = Observable.error(new RuntimeException(StringBuilderCache.release(sb)));
                    Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    return observableError;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse slice ");
                sb2.append(arrayList);
                IMLog.LIZ(StringBuilderCache.release(sb2));
                List<IMContact> list3 = shareContext.LJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (IMContact iMContact : list3) {
                    Long lValueOf = null;
                    if (iMContact instanceof IMUser) {
                        String uid = ((IMUser) iMContact).getUid();
                        if (uid != null) {
                            lValueOf = Long.valueOf(Long.parseLong(uid));
                        }
                        linkedHashMap.put(C1754620veT.LIZIZ(C0G0D.LJII(lValueOf)), Boolean.FALSE);
                    } else if (iMContact instanceof IMConversation) {
                        linkedHashMap.put(((IMConversation) iMContact).getConversationId(), Boolean.TRUE);
                    } else if (iMContact.getUserSource() == IMContact.UserSource.Flow) {
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        Object extra = iMContact.getExtra(platformAbility.getFlowBiz().LJI());
                        if (((extra instanceof String) && extra != null) || (extra = platformAbility.getFlowBiz().getDefaultConversationId()) != null) {
                            linkedHashMap.put(extra, Boolean.FALSE);
                        }
                    }
                }
                C1853710yEI c1853710yEI = (C1853710yEI) C1853680yEF.LIZ.get((Object) shareContext.LIZIZ);
                if (c1853710yEI != null) {
                    c1853710yEI.LIZJ = linkedHashMap;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC2397151Ily interfaceC2397151IlyLIZLLL = ((InterfaceC1853810yES) it2.next()).LIZLLL();
                    Intrinsics.checkNotNull(interfaceC2397151IlyLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<com.ss.android.ugc.aweme.sharer.ui.SharePackage, com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<*>>");
                    arrayList2.add(interfaceC2397151IlyLIZLLL);
                }
                Observable observableLIZ = new CompetitionPipeLine(arrayList2).LIZ(input, shareContext);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("processId ");
                sb3.append(shareContext.LIZIZ);
                sb3.append(" sharePackage competition fail ");
                sb3.append(shareContext.LIZJ.getItemType());
                Observable<C579520MhP<?>> observableOnErrorResumeNext = observableLIZ.onErrorResumeNext(Observable.error(new RuntimeException(StringBuilderCache.release(sb3))));
                Intrinsics.checkNotNull(observableOnErrorResumeNext, "null cannot be cast to non-null type io.reactivex.Observable<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<*>>");
                return observableOnErrorResumeNext;
            }
        }, new MonitorPipeLine<C579520MhP<?>, C579520MhP<?>>() { // from class: X.0yEM
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "before_send";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<?>> LIZLLL(C579520MhP<?> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<?> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<BeforeSendSliceFactory<?>> list2 = C793802wf.LJ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    BeforeSendSliceFactory beforeSendSliceFactory = (BeforeSendSliceFactory) next;
                    if ((beforeSendSliceFactory instanceof BeforeSendSliceFactory) && beforeSendSliceFactory != 0 && beforeSendSliceFactory.LIZ(input, shareContext)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    Observable<C579520MhP<?>> observableJust = Observable.just(input);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC2397151Ily interfaceC2397151IlyLIZLLL = ((InterfaceC1853810yES) it2.next()).LIZLLL();
                    Intrinsics.checkNotNull(interfaceC2397151IlyLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<out com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<out com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>, out com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<out com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>>");
                    arrayList2.add(interfaceC2397151IlyLIZLLL);
                }
                return new C1853770yEO(arrayList2).LIZ(input, shareContext);
            }
        }, new MonitorPipeLine<C579520MhP<?>, C579520MhP<?>>() { // from class: X.0yEL
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "send_message";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<?>> LIZLLL(C579520MhP<?> c579520MhP, C1847130y3g shareContext) {
                Object next;
                InterfaceC1853810yES interfaceC1853810yES;
                C579520MhP<?> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                Iterator it = ((ArrayList) C793802wf.LIZJ).iterator();
                while (true) {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    SendSliceFactory sendSliceFactory = (SendSliceFactory) next;
                    if ((sendSliceFactory instanceof SendSliceFactory) && sendSliceFactory != 0 && sendSliceFactory.LIZ(input, shareContext)) {
                        break;
                    }
                }
                if ((next instanceof SendSliceFactory) && (interfaceC1853810yES = (InterfaceC1853810yES) next) != null) {
                    Observable<C579520MhP<?>> observableLIZ = interfaceC1853810yES.LIZLLL().LIZ(input, shareContext);
                    Intrinsics.checkNotNull(observableLIZ, "null cannot be cast to non-null type io.reactivex.Observable<com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<*>>");
                    return observableLIZ;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processId ");
                sb.append(shareContext.LIZIZ);
                sb.append(" content not support for send ");
                sb.append(input.LIZ.getType());
                Observable<C579520MhP<?>> observableError = Observable.error(new RuntimeException(StringBuilderCache.release(sb)));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                return observableError;
            }
        }, new MonitorPipeLine<C579520MhP<?>, C579520MhP<?>>() { // from class: X.0yEJ
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "after_send_message";
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<?>> LIZLLL(C579520MhP<?> c579520MhP, C1847130y3g shareContext) {
                C579520MhP<?> input = c579520MhP;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<AfterSendSliceFactory<?>> list2 = C793802wf.LIZLLL;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    AfterSendSliceFactory afterSendSliceFactory = (AfterSendSliceFactory) next;
                    if ((afterSendSliceFactory instanceof AfterSendSliceFactory) && afterSendSliceFactory != 0 && afterSendSliceFactory.LIZ(input, shareContext)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    Observable<C579520MhP<?>> observableJust = Observable.just(input);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC2397151Ily interfaceC2397151IlyLIZLLL = ((InterfaceC1853810yES) it2.next()).LIZLLL();
                    Intrinsics.checkNotNull(interfaceC2397151IlyLIZLLL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.PipeLine<out com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<out com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>, out com.ss.android.ugc.aweme.im.sdk.share.pipeline.ShareContent<out com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent>>");
                    arrayList2.add(interfaceC2397151IlyLIZLLL);
                }
                return new C1853770yEO(arrayList2).LIZ(input, shareContext);
            }
        }, C1853690yEG.LIZ, new MonitorPipeLine<C1847620y4T, C1847620y4T>() { // from class: X.0yEN
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "send_msg_resp";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C1847620y4T> LIZLLL(C1847620y4T c1847620y4T, C1847130y3g shareContext) {
                C1847620y4T input = c1847620y4T;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<SendRespSliceFactory> list2 = C793802wf.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    SendRespSliceFactory sendRespSliceFactory = (SendRespSliceFactory) next;
                    Intrinsics.checkNotNull(sendRespSliceFactory, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory");
                    if (sendRespSliceFactory.LIZIZ(input, shareContext)) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    Observable<C1847620y4T> observableJust = Observable.just(input);
                    Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    return observableJust;
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC1853810yES interfaceC1853810yES = (InterfaceC1853810yES) it2.next();
                    Intrinsics.checkNotNull(interfaceC1853810yES, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory");
                    arrayList2.add(interfaceC1853810yES.LIZLLL());
                }
                Observable<C1847620y4T> observableJust2 = Observable.just(input);
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    observableJust2 = observableJust2.flatMap(new AFunctionS468S0100000_36(new ALambdaS509S0200000_36((InterfaceC2397151Ily) it3.next(), (InterfaceC2397151Ily<C1847620y4T, C1847620y4T>) shareContext, (C1847130y3g) 75), 9));
                }
                Intrinsics.checkNotNullExpressionValue(observableJust2, "fold(...)");
                return observableJust2;
            }
        }});
        Intrinsics.checkNotNullParameter(list, "list");
        LIZIZ = new C1853770yEO(list);
    }

    public static void LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (IMShareVideoSuccessMobFixExp.LIZ() && message.getMsgStatus() == 1) {
            return;
        }
        synchronized (C1853690yEG.LIZ) {
            Pair pairLJ = C1853690yEG.LJ(message);
            if (pairLJ == null) {
                return;
            }
            C1847620y4T c1847620y4T = (C1847620y4T) pairLJ.getFirst();
            final C1853710yEI c1853710yEI = (C1853710yEI) pairLJ.getSecond();
            ObservableEmitter<C1847620y4T> observableEmitter = c1853710yEI.LIZIZ;
            if (observableEmitter != null) {
                observableEmitter.onNext(c1847620y4T);
            }
            Map<String, Boolean> map = c1853710yEI.LIZJ;
            if (map == null || map.isEmpty()) {
                ObservableEmitter<C1847620y4T> observableEmitter2 = c1853710yEI.LIZIZ;
                if (observableEmitter2 != null) {
                    observableEmitter2.onComplete();
                }
                C580930Mjg.LIZJ(new Runnable() { // from class: X.0yEQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Disposable disposable = c1853710yEI.LIZLLL;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                }, 200L);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(SharePackage sharePackage, List<? extends IMContact> contract, List<IImShareCallback> callbacks, HashMap<String, String> map, InterfaceC1847200y3n interfaceC1847200y3n) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            C470940ISb.LIZIZ(new Runnable() { // from class: X.02jE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(platformAbility.getApplication().getApplicationContext(), platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113bed), 0));
                }
            });
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LJIILL = string;
        c1724620us5.LJJIFFI = map;
        c1724620us5.LJJII = map;
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI = IMInternalProxy.get().getShareService().LJLJJI();
        if (shareVideoTaskManagerLJLJJI != null && shareVideoTaskManagerLJLJJI.LJ(sharePackage)) {
            shareVideoTaskManagerLJLJJI.getClass();
            ((ArrayList) callbacks).add(new ShareVideoTaskManager$createCallBack$1());
        }
        C1847130y3g c1847130y3g = new C1847130y3g(c1724620us5, string, sharePackage, new WeakReference(ActivityStack.getTopActivity()), CollectionsKt___CollectionsKt.toMutableList((Collection) contract), callbacks, interfaceC1847200y3n);
        C1853710yEI c1853710yEI = new C1853710yEI(c1847130y3g);
        LIZ.put((Object) c1847130y3g.LIZIZ, (Object) c1853710yEI);
        c1853710yEI.LIZLLL = LIZIZ.LIZ(c1847130y3g.LIZJ, c1847130y3g).observeOn(Schedulers.computation()).doOnError(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(c1847130y3g, 428), 73)).doFinally(new AActionS596S0100000_36(c1847130y3g, 9)).onErrorResumeNext(Observable.empty()).subscribe();
    }
}
