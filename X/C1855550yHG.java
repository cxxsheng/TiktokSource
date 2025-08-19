package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataUpdateSource;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yHG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855550yHG<T> implements SingleOnSubscribe {
    public static final C1855550yHG<T> LIZ = new C1855550yHG<>();

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<C1855530yHE> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1855500yHB c1855500yHB = C1855500yHB.LIZ;
        C1855500yHB.LIZJ = true;
        C1855560yHH.LIZ("LocalCircleGroupDataDataSource begin fetch data");
        C1855500yHB.LIZIZ(C1855560yHH.LIZIZ(C1723450uqC.LIZ().LJFF()), DataUpdateSource.MEMORY);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        try {
            LIZ(C1855610yHM.LJIIIZ, System.currentTimeMillis(), Long.MAX_VALUE, emitter, arrayList, booleanRef, intRef, intRef2, intRef3);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.gr.dat3.LocalCircleGroupDataDataSource$fetchData$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0yHJ] */
    public static final void LIZ(final int i, final long j, final long j2, final SingleEmitter singleEmitter, final List list, final Ref.BooleanRef booleanRef, final Ref.IntRef intRef, final Ref.IntRef intRef2, final Ref.IntRef intRef3) {
        if (booleanRef.element && intRef.element < C1855610yHM.LJIIJ) {
            intRef2.element++;
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            int i2 = C1855610yHM.LJIIIZ;
            ?? r2 = new IRequestListener<QueryConversationResultBean>() { // from class: X.0yHJ
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    intRef.element++;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LocalCircleGroupDataDataSource query db fail: ");
                    sb.append(iMError);
                    sb.append(", retryCount: ");
                    sb.append(intRef.element);
                    sb.append(", nextIndex: ");
                    sb.append(j2);
                    C1855560yHH.LIZ(StringBuilderCache.release(sb));
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    Ref.IntRef intRef4 = intRef;
                    SingleEmitter<C1855530yHE> singleEmitter2 = singleEmitter;
                    List<Conversation> list2 = list;
                    C1855550yHG.LIZ(i, j, j2, singleEmitter2, list2, booleanRef2, intRef4, intRef2, intRef3);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(QueryConversationResultBean queryConversationResultBean) {
                    QueryConversationResultBean queryConversationResultBean2 = queryConversationResultBean;
                    if (queryConversationResultBean2 != null) {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        int i3 = i;
                        List<Conversation> list2 = list;
                        Ref.IntRef intRef4 = intRef3;
                        Ref.IntRef intRef5 = intRef;
                        SingleEmitter<C1855530yHE> singleEmitter2 = singleEmitter;
                        long j3 = j;
                        Ref.IntRef intRef6 = intRef2;
                        booleanRef2.element = queryConversationResultBean2.LIZIZ;
                        List<Conversation> list3 = queryConversationResultBean2.LIZ;
                        if (list3 != null) {
                            List<Conversation> listLIZIZ = C1855560yHH.LIZIZ(list3);
                            list2.addAll(listLIZIZ);
                            intRef4.element += ((ArrayList) listLIZIZ).size();
                        }
                        C1855550yHG.LIZ(i3, j3, queryConversationResultBean2.LIZJ, singleEmitter2, list2, booleanRef2, intRef5, intRef6, intRef4);
                        return;
                    }
                    Ref.IntRef intRef7 = intRef;
                    long j4 = j2;
                    int i4 = i;
                    Ref.BooleanRef booleanRef3 = booleanRef;
                    SingleEmitter<C1855530yHE> singleEmitter3 = singleEmitter;
                    List<Conversation> list4 = list;
                    long j5 = j;
                    Ref.IntRef intRef8 = intRef2;
                    Ref.IntRef intRef9 = intRef3;
                    intRef7.element++;
                    C1855550yHG.LIZ(i4, j5, j4, singleEmitter3, list4, booleanRef3, intRef7, intRef8, intRef9);
                }
            };
            c20433414qfLIZ.getClass();
            C20433614qh.LJ().LLJL(i2, j2, r2);
            return;
        }
        singleEmitter.onSuccess(new C1855530yHE(intRef2.element, C1855610yHM.LJIIIZ, intRef3.element, System.currentTimeMillis() - j, list));
    }
}
