package X;

import Y.AActionS594S0100000_34;
import Y.ACallableS406S0100000_19;
import Y.ACallableS421S0100000_34;
import Y.AFunctionS452S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAiSugLoadingSetting;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMsgSpeedSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog.PlogThunkFetcherBackend;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogNoStreamContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746720vRj implements InterfaceC1746780vRp {
    public final Message LIZ;
    public final BehaviorSubject<Integer> LIZIZ;
    public final BehaviorSubject<C780340UcX> LIZJ;
    public final String LIZLLL;
    public final AIPlogMsgContent LJ;
    public final List<PlogElement> LJFF;
    public String LJI;
    public final List<String> LJII;
    public boolean LJIIIIZZ;
    public final BehaviorSubject<Integer> LJIIIZ;
    public PlogElement LJIIJ;
    public List<PlogElement> LJIIJJI;
    public final long LJIIL;
    public final C1746700vRh LJIILIIL;
    public final C785060Uk9 LJIILJJIL;
    public final C1746740vRl LJIILL;
    public final boolean LJIILLIIL;
    public final PlogThunkFetcherBackend LJIIZILJ;

    @Override // X.InterfaceC1746780vRp
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1746780vRp
    public final void LIZ() {
        C1746740vRl c1746740vRl = this.LJIILL;
        Message msg = this.LIZ;
        c1746740vRl.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c1746740vRl.LIZIZ != 3) {
            c1746740vRl.LIZIZ = 3;
            c1746740vRl.LIZ.LJ(msg);
        }
    }

    public final boolean LJIIIIZZ() {
        Integer value = this.LIZIZ.getValue();
        if (value == null || value.intValue() != 3) {
            Integer value2 = this.LIZIZ.getValue();
            if (value2 != null && value2.intValue() == 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1746780vRp
    public final Observable<C1725770utw> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Observable observableFromCallable = Observable.fromCallable(new ACallableS406S0100000_19(this, 39));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        arrayList.add(observableFromCallable);
        Observable observableTakeUntil = Observable.defer(new ACallableS421S0100000_34(this, 29)).takeUntil(this.LJIIIZ);
        final AFLambdaS377S0000000_19 aFLambdaS377S0000000_19 = AFLambdaS377S0000000_19.get$arr$(371);
        Observable observableSkipWhile = observableTakeUntil.skipWhile(new Predicate(aFLambdaS377S0000000_19) { // from class: X.0UgR
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS377S0000000_19, "function");
                this.a = aFLambdaS377S0000000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final ALambdaS956S0100000_19 aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(this, 31);
        Observable observableDistinctUntilChanged = observableSkipWhile.distinctUntilChanged(new BiPredicate(aLambdaS956S0100000_19) { // from class: X.0vRu
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS956S0100000_19, "function");
                this.LIZ = aLambdaS956S0100000_19;
            }

            @Override // io.reactivex.functions.BiPredicate
            public final /* synthetic */ boolean test(Object obj, Object obj2) {
                return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
            }
        });
        final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 491);
        Observable observableObserveOn = observableDistinctUntilChanged.takeUntil(new Predicate(aLambdaS903S0100000_19) { // from class: X.0UgR
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS903S0100000_19, "function");
                this.a = aLambdaS903S0100000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS452S0100000_19((Function1) new ALambdaS903S0100000_19(this, 492), 19)).concatWith(Observable.fromCallable(new ACallableS406S0100000_19(this, 40))).doOnComplete(new AActionS594S0100000_34(this, 4)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        arrayList.add(observableObserveOn);
        Observable<C1725770utw> observableConcat = Observable.concat(arrayList);
        Intrinsics.checkNotNullExpressionValue(observableConcat, "concat(...)");
        return observableConcat;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    @Override // X.InterfaceC1746780vRp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r10 = this;
            io.reactivex.subjects.BehaviorSubject<java.lang.Integer> r0 = r10.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L11
            int r1 = r0.intValue()
            r0 = 2
            if (r1 == r0) goto La7
        L11:
            io.reactivex.subjects.BehaviorSubject<java.lang.Integer> r0 = r10.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r6 = 1
            if (r0 == 0) goto L22
            int r0 = r0.intValue()
            if (r0 == r6) goto La7
        L22:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r10.LJIIL
            long r0 = r0 - r2
            com.bytedance.im.core.model.Message r2 = r10.LIZ
            long r2 = r2.getMsgId()
            java.lang.String r3 = java.lang.String.valueOf(r2)
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r5 = "duration"
            r2.LJIJJLI(r0, r5)
            java.lang.String r0 = "msgId"
            r2.LJJIFFI(r0, r3)
            java.lang.String r1 = "isSuccess"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r2.LJI(r0, r1)
            java.lang.String r1 = "plog_msg_finish"
            java.util.Map r0 = r2.builder()
            X.C1866710yZG.LJFF(r1, r0)
            java.util.Set<java.lang.String> r0 = X.C1706630uP4.LIZ
            com.bytedance.im.core.model.Message r9 = r10.LIZ
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = r10.LJIIL
            long r7 = r7 - r0
            if (r9 == 0) goto La3
            boolean r0 = X.C1706630uP4.LIZIZ(r9)
            if (r0 == 0) goto La3
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r3 = r9.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            boolean r2 = r9.isSelf()
            long r0 = r9.getMsgId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = 0
            X.C1706630uP4.LIZ(r3, r4, r2, r1, r0)
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r4.put(r5, r0)
            if (r6 == 0) goto La4
            java.lang.String r1 = "success"
        L93:
            java.lang.String r0 = "result"
            r4.put(r0, r1)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yZH r1 = r0.getMobEvent()
            java.lang.String r0 = "mp_im_ai_stream_message_loading_end"
            r1.onEventV3(r0, r4)
        La3:
            return
        La4:
            java.lang.String r1 = "fail"
            goto L93
        La7:
            r6 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1746720vRj.onDestroy():void");
    }

    public final boolean LJII(C780340UcX c780340UcX) {
        if (!c780340UcX.LIZJ) {
            return false;
        }
        if (c780340UcX.LIZLLL) {
            return true;
        }
        ArrayList arrayList = (ArrayList) this.LJFF;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            if (((PlogElement) listIterator.previous()).isStreamElement()) {
                int iNextIndex = listIterator.nextIndex();
                if (iNextIndex != -1) {
                    if (c780340UcX.LIZIZ != iNextIndex) {
                        return false;
                    }
                    return true;
                }
            }
        }
        IMLog2.LIZJ(IMModuleTag.FORMAT_PLOG, "lastIndex is -1");
        return true;
    }

    public final void LJIIJ(boolean z) {
        String str;
        if (this.LJIILLIIL && this.LJIIIIZZ != z) {
            this.LJIIIIZZ = z;
            C1746700vRh c1746700vRh = this.LJIILIIL;
            Map<String, String> localExt = c1746700vRh.LIZ.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            localExt.put("follow_sug_loading", str);
            C1736770vBg.LJJII(c1746700vRh.LIZ);
        }
    }

    public final void LJIIJJI(C1746690vRg c1746690vRg) {
        Integer value;
        LJFF(c1746690vRg);
        if (c1746690vRg.LIZ() && (value = this.LIZIZ.getValue()) != null && value.intValue() == 1) {
            synchronized (this) {
                this.LIZIZ.onNext(4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9 A[Catch: all -> 0x00da, TryCatch #0 {, blocks: (B:15:0x0027, B:17:0x0035, B:19:0x0045, B:22:0x004e, B:24:0x005c, B:26:0x006a, B:28:0x0078, B:30:0x007c, B:31:0x0080, B:33:0x0090, B:35:0x0094, B:39:0x009f, B:42:0x00be, B:44:0x00d0, B:45:0x00d5, B:41:0x00a9), top: B:51:0x0027 }] */
    @Override // X.InterfaceC1746780vRp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.im.core.model.Message r7) {
        /*
            r6 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Object r3 = r7.getContentObj()
            r1 = 1
            if (r3 != 0) goto L14
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = r0.LJLIL(r7, r1)
        L14:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent
            r5 = 0
            if (r0 != 0) goto L1a
            r3 = r5
        L1a:
            com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent) r3
            if (r3 != 0) goto L1f
            return
        L1f:
            java.util.List r4 = r3.getPlogElements()
            if (r4 != 0) goto L26
            return
        L26:
            monitor-enter(r6)
            int r1 = r4.size()     // Catch: java.lang.Throwable -> Lda
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lda
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lda
            if (r1 != r0) goto L4e
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r4)     // Catch: java.lang.Throwable -> Lda
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)     // Catch: java.lang.Throwable -> Lda
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT_PLOG     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "plog content is equal"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r5)     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r6)
            return
        L4e:
            int r1 = r4.size()     // Catch: java.lang.Throwable -> Lda
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lda
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lda
            if (r1 > r0) goto La9
            int r1 = r4.size()     // Catch: java.lang.Throwable -> Lda
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lda
            int r0 = r0.size()     // Catch: java.lang.Throwable -> Lda
            if (r1 != r0) goto Lbe
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r4)     // Catch: java.lang.Throwable -> Lda
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r0     // Catch: java.lang.Throwable -> Lda
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent r1 = r0.getRealContent()     // Catch: java.lang.Throwable -> Lda
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent) r1     // Catch: java.lang.Throwable -> Lda
            if (r1 == 0) goto L99
            java.lang.String r2 = r1.getStreamString()     // Catch: java.lang.Throwable -> Lda
        L80:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)     // Catch: java.lang.Throwable -> Lda
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r0     // Catch: java.lang.Throwable -> Lda
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent r1 = r0.getRealContent()     // Catch: java.lang.Throwable -> Lda
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent) r1     // Catch: java.lang.Throwable -> Lda
            if (r1 == 0) goto L9b
            java.lang.String r5 = r1.getStreamString()     // Catch: java.lang.Throwable -> Lda
            goto L9b
        L99:
            r2 = r5
            goto L80
        L9b:
            if (r2 == 0) goto Lbe
            if (r5 == 0) goto Lbe
            int r1 = r2.length()     // Catch: java.lang.Throwable -> Lda
            int r0 = r5.length()     // Catch: java.lang.Throwable -> Lda
            if (r1 <= r0) goto Lbe
        La9:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lda
            r0.clear()     // Catch: java.lang.Throwable -> Lda
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> Lda
            r0.addAll(r4)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = r3.getSubElementsSign()     // Catch: java.lang.Throwable -> Lda
            r6.LJI = r0     // Catch: java.lang.Throwable -> Lda
            goto Ld8
        Lbe:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r6.LJFF     // Catch: java.lang.Throwable -> Lda
            r3.setPlogElements(r0)     // Catch: java.lang.Throwable -> Lda
            java.util.List<java.lang.String> r0 = r6.LJII     // Catch: java.lang.Throwable -> Lda
            r3.setAiGuidanceWords(r0)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = r6.LJI     // Catch: java.lang.Throwable -> Lda
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto Ld5
            java.lang.String r0 = r6.LJI     // Catch: java.lang.Throwable -> Lda
            r3.setSubElementsSign(r0)     // Catch: java.lang.Throwable -> Lda
        Ld5:
            r7.updateContent(r3)     // Catch: java.lang.Throwable -> Lda
        Ld8:
            monitor-exit(r6)
            return
        Lda:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1746720vRj.LIZJ(com.bytedance.im.core.model.Message):void");
    }

    public final Pair<Integer, Integer> LJI(List<Integer> list) {
        if (list == null) {
            return null;
        }
        if (list.size() != 2) {
            IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("range size != 2 ");
            sb.append(this.LIZLLL);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (iIntValue > iIntValue2) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.FORMAT_PLOG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("range start > rangeEnds ");
                    sb2.append(this.LIZLLL);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    synchronized (this) {
                        this.LIZIZ.onNext(2);
                    }
                    return null;
                }
                return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            }
            IMModuleTag iMModuleTag3 = IMModuleTag.FORMAT_PLOG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("range end null or empty ");
            sb3.append(this.LIZLLL);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            synchronized (this) {
                this.LIZIZ.onNext(2);
            }
            return null;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.FORMAT_PLOG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("range start null or empty ");
        sb4.append(this.LIZLLL);
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
        synchronized (this) {
            this.LIZIZ.onNext(2);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        if (r1 == (-1)) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> LJIIIZ(X.C780340UcX r9) {
        /*
            r8 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r4 = r9.LIZIZ
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r7 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r7
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r6 = 0
            if (r4 > r0) goto Ldb
            if (r4 < 0) goto Ldb
            if (r7 == 0) goto Ldb
            boolean r0 = r9.LIZJ
            r3 = 0
            if (r0 == 0) goto L68
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.lang.Iterable r0 = kotlin.collections.CollectionsKt.withIndex(r0)
            java.util.Iterator r7 = r0.iterator()
        L2d:
            boolean r0 = r7.hasNext()
            r2 = -1
            if (r0 == 0) goto Lc9
            java.lang.Object r1 = r7.next()
            kotlin.collections.IndexedValue r1 = (kotlin.collections.IndexedValue) r1
            int r0 = r1.getIndex()
            if (r0 <= r4) goto L2d
            java.lang.Object r0 = r1.getValue()
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement) r0
            boolean r0 = r0.isStreamElement()
            if (r0 == 0) goto L2d
            int r1 = r1.getIndex()
            if (r1 <= r2) goto Lc7
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r1 >= r0) goto Lcf
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.List r0 = r0.subList(r3, r1)
            r5.addAll(r0)
        L67:
            return r5
        L68:
            boolean r0 = r7.isStreamElement()
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT_PLOG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "文本未输出完毕: index = "
            r1.append(r0)
            int r0 = r9.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", text = "
            r1.append(r0)
            java.lang.String r0 = r9.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZ(r2, r0, r6)
            com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement r2 = new com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement
            r2.<init>()
            java.lang.String r0 = r7.getType()
            r2.setType(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent r1 = r7.getRealContent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent) r1
            if (r1 == 0) goto Lad
            java.lang.String r0 = r9.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent r6 = r1.cloneByText(r0)
        Lad:
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r6)
            r2.setContent(r0)
            r2.setRealContent(r6)
        Lb7:
            if (r3 >= r4) goto Ld7
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r3)
            r5.add(r0)
            int r3 = r3 + 1
            goto Lb7
        Lc7:
            if (r1 != r2) goto Lcf
        Lc9:
            java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r0 = r8.LJFF
            r5.addAll(r0)
            return r5
        Lcf:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT_PLOG
            java.lang.String r0 = "currentPlogIndex2 is invalid"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r6)
            return r5
        Ld7:
            r5.add(r2)
            return r5
        Ldb:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.FORMAT_PLOG
            java.lang.String r0 = "currentPlogIndex1 is invalid"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1746720vRj.LJIIIZ(X.0UcX):java.util.List");
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0vRi] */
    public C1746720vRj(Message msg) {
        String streamId;
        long jLongValue;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
        BehaviorSubject<C780340UcX> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C780340UcX("", 0, false, false));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LIZJ = behaviorSubjectCreateDefault2;
        Object contentObj = msg.getContentObj();
        contentObj = contentObj == null ? C1754270vdu.LIZIZ().LJLIL(msg, true) : contentObj;
        AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) (contentObj instanceof AIPlogMsgContent ? contentObj : null);
        if (aIPlogMsgContent != null && (streamId = aIPlogMsgContent.getStreamId()) != null) {
            this.LIZLLL = streamId;
            Object contentObj2 = msg.getContentObj();
            contentObj2 = contentObj2 == null ? C1754270vdu.LIZIZ().LJLIL(msg, true) : contentObj2;
            AIPlogMsgContent aIPlogMsgContent2 = (AIPlogMsgContent) (contentObj2 instanceof AIPlogMsgContent ? contentObj2 : null);
            if (aIPlogMsgContent2 != null) {
                this.LJ = aIPlogMsgContent2;
                this.LJFF = new ArrayList();
                List<C1707490uQS> listLIZLLL = C1708980uSr.LIZLLL(msg);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1707490uQS) it.next()).LIZ);
                }
                this.LJII = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                BehaviorSubject<Integer> behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                this.LJIIIZ = behaviorSubjectCreate;
                this.LJIIJJI = new ArrayList();
                this.LJIIL = System.currentTimeMillis();
                this.LJIILIIL = new C1746700vRh(this.LIZ, this.LJ);
                Long lLIZLLL = ((C1746760vRn) ImStreamMsgSpeedSettings.LIZIZ.getValue()).LIZLLL();
                if (lLIZLLL != null) {
                    jLongValue = lLIZLLL.longValue();
                } else {
                    jLongValue = 500;
                }
                this.LJIILJJIL = new C785060Uk9(this.LIZ, jLongValue);
                this.LJIILL = new C1746740vRl(this);
                this.LJIILLIIL = ImAiSugLoadingSetting.LIZ();
                this.LJIIZILJ = new PlogThunkFetcherBackend(this.LIZLLL, new InterfaceC1746810vRs() { // from class: X.0vRi
                    @Override // X.InterfaceC1746810vRs
                    public final void onComplete() {
                        IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Stream finish ");
                        sb.append(this.LIZ.LIZLLL);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        C1746720vRj c1746720vRj = this.LIZ;
                        c1746720vRj.LJIILIIL.LIZIZ(c1746720vRj.LJI, c1746720vRj.LJFF, true);
                        C1746720vRj c1746720vRj2 = this.LIZ;
                        C1746700vRh c1746700vRh = c1746720vRj2.LJIILIIL;
                        List<String> suggest = c1746720vRj2.LJII;
                        c1746700vRh.getClass();
                        Intrinsics.checkNotNullParameter(suggest, "suggest");
                        c1746700vRh.LIZIZ.setAiGuidanceWords(suggest);
                        if (C470940ISb.LIZ()) {
                            ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(c1746700vRh, 30));
                        } else {
                            c1746700vRh.LIZ();
                        }
                        this.LIZ.LJIILL.LIZJ();
                        C1746720vRj c1746720vRj3 = this.LIZ;
                        synchronized (this) {
                            c1746720vRj3.LIZIZ.onNext(3);
                        }
                        C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                        EventBusWrapper.post(new C1707590uQc(this.LIZ.LIZ));
                    }

                    @Override // X.InterfaceC1746810vRs
                    public final void onFailed(Throwable th) {
                        IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Stream error ");
                        sb.append(this.LIZ.LIZLLL);
                        sb.append(", ex: ");
                        sb.append(th);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        this.LIZ.LJIILL.LIZJ();
                        C1746720vRj c1746720vRj = this.LIZ;
                        synchronized (this) {
                            c1746720vRj.LIZIZ.onNext(2);
                        }
                    }

                    @Override // X.InterfaceC1746810vRs
                    public final void LIZ(C1746690vRg c1746690vRg, int i) {
                        boolean z;
                        String string;
                        boolean z2;
                        EventBusWrapper.post(new C1707620uQf(this.LIZ.LIZ, i, System.currentTimeMillis()));
                        boolean zBooleanValue = false;
                        if (c1746690vRg != null) {
                            if (c1746690vRg.LJ() == 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Stream fail ");
                                sb.append(this.LIZ.LIZLLL);
                                sb.append(", status ");
                                sb.append(c1746690vRg.LJ());
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                C1746720vRj c1746720vRj = this.LIZ;
                                synchronized (this) {
                                    c1746720vRj.LIZIZ.onNext(3);
                                }
                                C1746720vRj c1746720vRj2 = this.LIZ;
                                c1746720vRj2.LJIILIIL.LIZIZ(c1746720vRj2.LJI, c1746720vRj2.LJFF, false);
                                C1746720vRj c1746720vRj3 = this.LIZ;
                                C1746700vRh c1746700vRh = c1746720vRj3.LJIILIIL;
                                List<String> suggest = c1746720vRj3.LJII;
                                c1746700vRh.getClass();
                                Intrinsics.checkNotNullParameter(suggest, "suggest");
                                c1746700vRh.LIZIZ.setAiGuidanceWords(suggest);
                                if (C470940ISb.LIZ()) {
                                    ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(c1746700vRh, 30));
                                } else {
                                    c1746700vRh.LIZ();
                                }
                                this.LIZ.LJIIJ(false);
                                this.LIZ.LJIILL.LIZJ();
                                C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                                EventBusWrapper.post(new C1707590uQc(this.LIZ.LIZ));
                                return;
                            }
                            if (c1746690vRg != null && c1746690vRg.LIZLLL() == 0) {
                                IMModuleTag iMModuleTag2 = IMModuleTag.FORMAT_PLOG;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Stream append ");
                                sb2.append(this.LIZ.LIZLLL);
                                sb2.append(", status ");
                                sb2.append(c1746690vRg.LJ());
                                sb2.append(" plog: ");
                                List<C1746610vRY> listLJFF = c1746690vRg.LJFF();
                                if (listLJFF != null) {
                                    string = listLJFF.toString();
                                } else {
                                    string = null;
                                }
                                sb2.append(string);
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                this.LIZ.LJIIJJI(c1746690vRg);
                                C1746700vRh c1746700vRh2 = this.LIZ.LJIILIIL;
                                c1746700vRh2.getClass();
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1746700vRh2.LIZ.getConversationId());
                                if (conversationLJII != null && conversationLJII.isStranger()) {
                                    if (!Intrinsics.areEqual(Boolean.valueOf(c1746690vRg.LIZ()), c1746700vRh2.LIZIZ.getAnswerFinished()) && c1746690vRg.LIZ()) {
                                        c1746700vRh2.LIZIZ.setAnswerFinished(Boolean.valueOf(c1746690vRg.LIZ()));
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (c1746690vRg.LJ() > c1746700vRh2.LIZIZ.getStreamStatus()) {
                                        c1746700vRh2.LIZIZ.setStreamStatus(c1746690vRg.LJ());
                                    } else if (z2) {
                                    }
                                    c1746700vRh2.LIZ.updateContent(c1746700vRh2.LIZIZ);
                                }
                                C1746720vRj c1746720vRj4 = this.LIZ;
                                List<C0G2E> listLJII = c1746690vRg.LJII();
                                c1746720vRj4.getClass();
                                if (listLJII != null) {
                                    for (C0G2E c0g2e : listLJII) {
                                        if (c0g2e.LIZIZ() != null) {
                                            if (c0g2e.LIZ() < c1746720vRj4.LJII.size()) {
                                                c1746720vRj4.LJII.set(c0g2e.LIZ(), c0g2e.LIZIZ());
                                            } else if (c0g2e.LIZ() == c1746720vRj4.LJII.size()) {
                                                c1746720vRj4.LJII.add(c0g2e.LIZIZ());
                                            } else {
                                                IMModuleTag iMModuleTag3 = IMModuleTag.FORMAT_PLOG;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("date error expect, suggestionIndex ");
                                                sb3.append(c0g2e.LIZ());
                                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                                            }
                                        }
                                        C1746700vRh c1746700vRh3 = c1746720vRj4.LJIILIIL;
                                        List<String> suggest2 = c1746720vRj4.LJII;
                                        c1746700vRh3.getClass();
                                        Intrinsics.checkNotNullParameter(suggest2, "suggest");
                                        c1746700vRh3.LIZIZ.setAiGuidanceWords(suggest2);
                                    }
                                }
                                C1746720vRj c1746720vRj5 = this.LIZ;
                                Boolean boolLIZIZ = c1746690vRg.LIZIZ();
                                if (boolLIZIZ != null) {
                                    zBooleanValue = boolLIZIZ.booleanValue();
                                }
                                c1746720vRj5.LJIIJ(zBooleanValue);
                                this.LIZ.LJIILL.LIZJ();
                                if (c1746690vRg.LIZ()) {
                                    C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                                }
                            }
                        }
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content not match ");
            sb.append(msg);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("taskId is null ");
        sb2.append(msg);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public final void LJFF(C1746690vRg c1746690vRg) {
        List<C1746610vRY> listLJFF;
        PlogItemBaseContent realContent;
        String type;
        String type2;
        Integer value = this.LIZIZ.getValue();
        if ((value == null || value.intValue() != 4) && (listLJFF = c1746690vRg.LJFF()) != null && !listLJFF.isEmpty()) {
            List<C1746610vRY> listLJFF2 = c1746690vRg.LJFF();
            if (listLJFF2 != null) {
                for (C1746610vRY c1746610vRY : listLJFF2) {
                    PlogItemBaseContent plogItemBaseContentLIZIZ = c1746610vRY.LIZIZ();
                    if (plogItemBaseContentLIZIZ != null) {
                        if (plogItemBaseContentLIZIZ instanceof PlogNoStreamContent) {
                            PlogElement plogElement = new PlogElement();
                            plogElement.setType(c1746610vRY.LIZJ());
                            plogElement.setContent(GsonUtil.LJIIJJI(plogItemBaseContentLIZIZ));
                            plogElement.setRealContent(plogItemBaseContentLIZIZ);
                            this.LJIIJ = plogElement;
                            ((ArrayList) this.LJFF).add(plogElement);
                        } else if (plogItemBaseContentLIZIZ instanceof PlogStreamContent) {
                            PlogStreamContent plogStreamContent = (PlogStreamContent) plogItemBaseContentLIZIZ;
                            PlogElement plogElement2 = this.LJIIJ;
                            if (plogElement2 != null) {
                                realContent = plogElement2.getRealContent();
                            } else {
                                realContent = null;
                            }
                            if (c1746610vRY.LIZJ() != null) {
                                String strLIZJ = c1746610vRY.LIZJ();
                                PlogElement plogElement3 = this.LJIIJ;
                                if (plogElement3 != null) {
                                    type = plogElement3.getType();
                                } else {
                                    type = null;
                                }
                                if (Intrinsics.areEqual(strLIZJ, type) && (realContent instanceof PlogStreamContent)) {
                                    Pair<Integer, Integer> pairLJI = LJI(c1746610vRY.LIZ());
                                    if (pairLJI != null) {
                                        int iIntValue = pairLJI.getFirst().intValue();
                                        int iIntValue2 = pairLJI.getSecond().intValue();
                                        PlogStreamContent plogStreamContent2 = (PlogStreamContent) realContent;
                                        String streamString = plogStreamContent2.getStreamString();
                                        if (streamString == null) {
                                            streamString = "";
                                        }
                                        StringBuilder sb = new StringBuilder(streamString);
                                        String string = sb.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        int iCodePointCount = Character.codePointCount(string, 0, string.length());
                                        synchronized (this) {
                                            if (iIntValue == iCodePointCount) {
                                                sb.append(plogStreamContent.getStreamString());
                                            } else if (iIntValue < iCodePointCount) {
                                                IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("range not fit, start < codeCount: ");
                                                sb2.append(iIntValue);
                                                sb2.append(" len: ");
                                                sb2.append(iCodePointCount);
                                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                                int iMin = Math.min(iIntValue2, iCodePointCount);
                                                String streamString2 = plogStreamContent.getStreamString();
                                                if (streamString2 == null) {
                                                    streamString2 = "";
                                                }
                                                sb.replace(iIntValue, iMin, streamString2);
                                            } else {
                                                IMModuleTag iMModuleTag2 = IMModuleTag.FORMAT_PLOG;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("range not fit, input: ");
                                                sb3.append(iIntValue);
                                                sb3.append(" len: ");
                                                sb3.append(iCodePointCount);
                                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                                            }
                                            String string2 = sb.toString();
                                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                            plogStreamContent2.setStreamString(string2);
                                            PlogElement plogElement4 = this.LJIIJ;
                                            if (plogElement4 != null) {
                                                plogElement4.setContent(GsonUtil.LJIIJJI(realContent));
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            PlogElement plogElement5 = new PlogElement();
                            plogElement5.setType(c1746610vRY.LIZJ());
                            plogElement5.setContent(GsonUtil.LJIIJJI(plogStreamContent));
                            plogElement5.setRealContent(plogStreamContent);
                            this.LJIIJ = plogElement5;
                            ((ArrayList) this.LJFF).add(plogElement5);
                        } else {
                            if (Intrinsics.areEqual(c1746610vRY.LJ(), Boolean.TRUE)) {
                                String strLIZJ2 = c1746610vRY.LIZJ();
                                PlogElement plogElement6 = this.LJIIJ;
                                if (plogElement6 != null) {
                                    type2 = plogElement6.getType();
                                } else {
                                    type2 = null;
                                }
                                if (Intrinsics.areEqual(strLIZJ2, type2) && c1746610vRY.LIZJ() != null) {
                                    IMLog2.LJIIJ(IMModuleTag.FORMAT_PLOG, "连续的不支持的流式文本，且非首位，抛弃", null);
                                }
                            }
                            IMModuleTag iMModuleTag3 = IMModuleTag.FORMAT_PLOG;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("plog type not support ");
                            sb4.append(this.LIZLLL);
                            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                            PlogElement plogElement7 = new PlogElement();
                            plogElement7.setType(c1746610vRY.LIZJ());
                            plogElement7.setContent(GsonUtil.LJIIJJI(plogItemBaseContentLIZIZ));
                            plogElement7.setRealContent(plogItemBaseContentLIZIZ);
                            this.LJIIJ = plogElement7;
                            ((ArrayList) this.LJFF).add(plogElement7);
                        }
                    }
                }
            }
            if (StringExtKt.isNotNullOrEmpty(c1746690vRg.LJI())) {
                this.LJI = c1746690vRg.LJI();
            }
            this.LJIILIIL.LIZIZ(c1746690vRg.LJI(), this.LJFF, false);
        }
    }

    @Override // X.InterfaceC1746780vRp
    public final void LJ(int i, List<PlogElement> list) {
        int iIntValue;
        PlogStreamContent plogStreamContent;
        String streamString;
        PlogThunkFetcherBackend plogThunkFetcherBackend = this.LJIIZILJ;
        C1G2P c1g2p = plogThunkFetcherBackend.LIZLLL;
        if (c1g2p != null) {
            c1g2p.close();
        }
        PlogItemBaseContent realContent = null;
        plogThunkFetcherBackend.LIZLLL = null;
        int length = 0;
        plogThunkFetcherBackend.LJ = 0;
        Disposable disposable = plogThunkFetcherBackend.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        plogThunkFetcherBackend.LIZJ = null;
        plogThunkFetcherBackend.LIZIZ.onComplete();
        C1746740vRl c1746740vRl = this.LJIILL;
        Message msg = this.LIZ;
        c1746740vRl.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c1746740vRl.LIZIZ != 3) {
            c1746740vRl.LIZIZ = 3;
            c1746740vRl.LIZ.LJ(msg);
        }
        Integer numLJFF = C1708980uSr.LJFF(this.LIZ);
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            this.LJIIIZ.onNext(1);
            LIZ();
            return;
        }
        if (list != null && C1708980uSr.LJFF(this.LIZ) == null) {
            C1708980uSr.LJIIL(list.size(), i, this.LIZ);
        } else {
            PlogElement plogElement = (PlogElement) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIJJI);
            if (plogElement != null) {
                realContent = plogElement.getRealContent();
            }
            if ((realContent instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent) != null && (streamString = plogStreamContent.getStreamString()) != null) {
                length = streamString.length();
            }
            C1708980uSr.LJIIL(((ArrayList) this.LJIIJJI).size(), length, this.LIZ);
        }
        StreamRepository.LJIIIIZZ.add(this.LIZ);
        this.LJIIIZ.onNext(1);
        LIZ();
    }
}
