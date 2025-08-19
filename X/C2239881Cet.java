package X;

import com.bytedance.ies.cutsame.resourcefetcher.EffectResourceFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239881Cet implements IFetchEffectListByIdsListener {
    public final /* synthetic */ List<EffectResourceFetcher.EffectItem> LIZ;
    public final /* synthetic */ Function2<Integer, String, Unit> LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ C2239871Ces LIZLLL;
    public final /* synthetic */ Function1<String, Unit> LJ;
    public final /* synthetic */ List<EffectResourceFetcher.EffectItem> LJFF;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
    public final void onFail(ExceptionResult exceptionResult) {
        Exception exception;
        int errorCode;
        String msg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPanel, onFail ");
        sb.append(this.LIZ);
        sb.append(" exception ");
        if (exceptionResult == null) {
            exception = null;
        } else {
            exception = exceptionResult.getException();
        }
        sb.append(exception);
        C1113830eyw.LIZIZ("cut.EffectFetcher", StringBuilderCache.release(sb));
        Function2<Integer, String, Unit> function2 = this.LIZIZ;
        if (exceptionResult == null) {
            errorCode = -801;
        } else {
            errorCode = exceptionResult.getErrorCode();
        }
        Integer numValueOf = Integer.valueOf(errorCode);
        String str = "";
        if (exceptionResult != null && (msg = exceptionResult.getMsg()) != null) {
            str = msg;
        }
        function2.invoke(numValueOf, str);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectListResponse effectListResponse) {
        boolean zIsEffectDownloaded;
        EffectListResponse effectListResponse2 = effectListResponse;
        if (effectListResponse2 == null) {
            C1113830eyw.LIZIZ("cut.EffectFetcher", "fetchPanel, onSuccess response null");
            this.LIZIZ.invoke(-802, "fetchPanel, onSuccess response null");
            return;
        }
        List<Effect> data = effectListResponse2.getData();
        if (data.isEmpty()) {
            C1113830eyw.LIZIZ("cut.EffectFetcher", "fetchPanel, onSuccess resData null");
            this.LIZIZ.invoke(-803, "fetchPanel, onSuccess resData null");
            return;
        }
        if (this.LIZ.size() != data.size()) {
            C1113830eyw.LIZIZ("cut.EffectFetcher", "fetchPanel, onSuccess size !=");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPanel, onSuccess panel ");
        sb.append(this.LIZJ);
        sb.append(" size ");
        sb.append(data.size());
        C1113830eyw.LIZLLL("cut.EffectFetcher", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(((Effect) it.next()).getResourceId());
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        C2239871Ces c2239871Ces = this.LIZLLL;
        Function1<String, Unit> function1 = this.LJ;
        String str = this.LIZJ;
        List<EffectResourceFetcher.EffectItem> list = this.LJFF;
        final Function2<Integer, String, Unit> function2 = this.LIZIZ;
        for (final Effect effect : data) {
            c2239871Ces.getClass();
            if (effect != null) {
                if (DownloadableModelSupport.isInitialized()) {
                    zIsEffectDownloaded = DownloadableModelSupport.getInstance().isEffectReady(c2239871Ces.a, effect);
                } else {
                    zIsEffectDownloaded = c2239871Ces.a.isEffectDownloaded(effect);
                }
                if (zIsEffectDownloaded) {
                    LIZ(mutableList, function1, str, list, effect);
                }
            }
            final ALambdaS73S1300000_48 aLambdaS73S1300000_48 = new ALambdaS73S1300000_48(mutableList, (List<String>) function1, (Function1<? super String, Unit>) str, (String) list, (List<EffectResourceFetcher.EffectItem>) 0);
            final Function2<Integer, String, Unit> function22 = new Function2<Integer, String, Unit>() { // from class: com.bytedance.ies.cutsame.effectfetcher.CutSameEffectFetcher$fetchPanel$2$onSuccess$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2) {
                    int iIntValue = num.intValue();
                    String eMsg = str2;
                    Intrinsics.checkNotNullParameter(eMsg, "eMsg");
                    function2.invoke(Integer.valueOf(iIntValue), eMsg);
                    return Unit.INSTANCE;
                }
            };
            C1113830eyw.LIZLLL("cut.EffectFetcher", Intrinsics.stringPlus("fetchEffect, single ", effect.getResourceId()));
            c2239871Ces.a.fetchEffect(effect, new IFetchEffectListener() { // from class: X.0JhO
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    aLambdaS73S1300000_48.invoke(effect);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchEffect, single onFail. ");
                    sb2.append(effect2);
                    sb2.append(", ");
                    sb2.append(e);
                    C1113830eyw.LIZIZ("cut.EffectFetcher", StringBuilderCache.release(sb2));
                    Function2<Integer, String, Unit> function23 = function22;
                    Integer numValueOf = Integer.valueOf(e.getErrorCode());
                    String msg = e.getMsg();
                    Intrinsics.checkNotNullExpressionValue(msg, "e.msg");
                    function23.invoke(numValueOf, msg);
                }
            });
        }
    }

    public static final void LIZ(List<String> list, Function1<? super String, Unit> function1, String str, List<EffectResourceFetcher.EffectItem> list2, Effect effect) {
        Object next;
        if (effect != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((EffectResourceFetcher.EffectItem) next).id, effect.getResourceId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EffectResourceFetcher.EffectItem effectItem = (EffectResourceFetcher.EffectItem) next;
            if (effectItem != null) {
                effectItem.path = effect.getUnzipPath();
            }
            list.remove(effect.getResourceId());
        }
        if (list.isEmpty()) {
            function1.invoke(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2239881Cet(List<? extends EffectResourceFetcher.EffectItem> list, Function2<? super Integer, ? super String, Unit> function2, String str, C2239871Ces c2239871Ces, Function1<? super String, Unit> function1, List<EffectResourceFetcher.EffectItem> list2) {
        this.LIZ = list;
        this.LIZIZ = function2;
        this.LIZJ = str;
        this.LIZLLL = c2239871Ces;
        this.LJ = function1;
        this.LJFF = list2;
    }
}
