package X;

import android.database.DataSetObserver;
import android.text.TextUtils;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.Operation;
import com.ss.android.ugc.aweme.feed.panel.OperationError;
import com.ss.android.ugc.aweme.feed.panel.OperationName;
import com.ss.android.ugc.aweme.feed.panel.SyncStatus;
import com.ss.android.ugc.aweme.feed.panel.VideoInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13TO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TO extends DataSetObserver implements InterfaceC1690520tz5 {
    public final String LIZ;
    public final String LIZIZ;
    public final TransmitHandler LIZJ;
    public AbstractFeedAdapter LIZLLL;
    public final AsyncListDiffer<Aweme> LJ;
    public final List<Operation> LJFF;
    public final List<OperationError> LJI;
    public List<? extends Aweme> LJII;

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.LIZJ.post(new Runnable() { // from class: X.13TN
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                List<? extends Aweme> listEmptyList;
                List<Aweme> items;
                C13TO c13to = this.a;
                AbstractFeedAdapter abstractFeedAdapter = c13to.LIZLLL;
                if (abstractFeedAdapter == null || (items = abstractFeedAdapter.getItems()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(items)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                c13to.getClass();
                Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                c13to.LJII = listEmptyList;
                final C13TO c13to2 = this.a;
                c13to2.LJ.submitList(c13to2.LJII, new Runnable() { // from class: X.13TK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C13J7.LIZ().LJJIJ(c13to2.LIZIZ);
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC1690520tz5
    public final void LIZJ(AbstractFeedAdapter abstractFeedAdapter) {
        if (Intrinsics.areEqual(this.LIZLLL, abstractFeedAdapter)) {
            return;
        }
        AbstractFeedAdapter abstractFeedAdapter2 = this.LIZLLL;
        if (abstractFeedAdapter2 != null) {
            abstractFeedAdapter2.w.unregisterObserver(this);
        }
        this.LIZLLL = abstractFeedAdapter;
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.w.registerObserver(this);
        }
    }

    public C13TO(String sceneId) {
        TransmitHandler transmitHandler;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = "ListDataChange";
        this.LIZIZ = sceneId;
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ListDataChangeDispatcherHandlerThread");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler2, "ListDataChangeDispatcher_<init>");
            transmitHandler = transmitHandler2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pa.lis13", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler3, "ListDataChangeDispatcher_<init>_handlerThread");
            transmitHandler = transmitHandler3;
        }
        this.LIZJ = transmitHandler;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        DiffUtil.ItemCallback<Aweme> itemCallback = new DiffUtil.ItemCallback<Aweme>() { // from class: X.0Gnz
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(Aweme aweme, Aweme aweme2) {
                Aweme oldItem = aweme;
                Aweme newItem = aweme2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return StringsKt__StringsJVMKt.equals$default(oldItem.getAid(), newItem.getAid(), false, 2, null);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(Aweme aweme, Aweme aweme2) {
                Aweme oldItem = aweme;
                Aweme newItem = aweme2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return StringsKt__StringsJVMKt.equals$default(oldItem.getAid(), newItem.getAid(), false, 2, null);
            }
        };
        C09JX c09jx = new C09JX() { // from class: X.13TH
            @Override // X.C09JX
            public final void LIZ(List<Aweme> previousList, List<Aweme> currentList) throws InterruptedException {
                C13TA c13ta;
                ArrayList arrayList;
                SyncStatus syncStatus;
                SyncStatus syncStatus2;
                C13TE c13te;
                String sourceId;
                CharSequence charSequenceSubSequence;
                String sourceId2;
                String des;
                int length;
                CharSequence charSequenceSubSequence2;
                int length2;
                int length3;
                Intrinsics.checkNotNullParameter(previousList, "previousList");
                Intrinsics.checkNotNullParameter(currentList, "currentList");
                C13TI c13ti = new C13TI(this.LIZ.LIZIZ);
                C13TO c13to = this.LIZ;
                Iterator<T> it = previousList.iterator();
                while (true) {
                    CharSequence charSequenceSubSequence3 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Aweme aweme = (Aweme) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sceneId = ");
                    sb.append(c13to.LIZIZ);
                    sb.append(" , previousList : sourceId = ");
                    sb.append(aweme.getAid());
                    sb.append(" , des = ");
                    String desc = aweme.getDesc();
                    if (desc != null) {
                        String desc2 = aweme.getDesc();
                        if (desc2 != null) {
                            length3 = desc2.length();
                        } else {
                            length3 = 0;
                        }
                        charSequenceSubSequence3 = desc.subSequence(0, Math.min(5, length3));
                    }
                    sb.append((Object) charSequenceSubSequence3);
                    StringBuilderCache.release(sb);
                }
                c13ti.LIZLLL = currentList.size();
                List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(currentList);
                C13TO c13to2 = this.LIZ;
                Iterator<T> it2 = listFilterNotNull.iterator();
                while (true) {
                    String str = "";
                    if (!it2.hasNext()) {
                        break;
                    }
                    Aweme aweme2 = (Aweme) it2.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sceneId = ");
                    sb2.append(c13to2.LIZIZ);
                    sb2.append(" , display currentList : sourceId = ");
                    sb2.append(aweme2.getAid());
                    sb2.append(" , des = ");
                    String desc3 = aweme2.getDesc();
                    if (desc3 != null) {
                        String desc4 = aweme2.getDesc();
                        if (desc4 != null) {
                            length2 = desc4.length();
                        } else {
                            length2 = 0;
                        }
                        charSequenceSubSequence2 = desc3.subSequence(0, Math.min(5, length2));
                    } else {
                        charSequenceSubSequence2 = null;
                    }
                    sb2.append((Object) charSequenceSubSequence2);
                    StringBuilderCache.release(sb2);
                    List<String> list = c13ti.LJ;
                    String aid = aweme2.getAid();
                    if (aid != null) {
                        str = aid;
                    }
                    ((ArrayList) list).add(str);
                }
                C13TB c13tb = C1232350i46.LIZ;
                String str2 = this.LIZ.LIZIZ;
                c13tb.getClass();
                if (TextUtils.isEmpty(str2) || (c13ta = (C13TA) ((ConcurrentHashMap) c13tb.LIZ).get(str2)) == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(c13ta.LIZIZ);
                }
                C13TO c13to3 = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sceneId = ");
                sb3.append(c13to3.LIZIZ);
                sb3.append(" ,java currentList size = ");
                sb3.append(Integer.valueOf(arrayList.size()));
                sb3.append(' ');
                StringBuilderCache.release(sb3);
                c13ti.LJFF = arrayList.size();
                List<SimVideoUrlModel> listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                if (listFilterNotNull2 != null) {
                    C13TO c13to4 = this.LIZ;
                    for (SimVideoUrlModel simVideoUrlModel : listFilterNotNull2) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("sceneId = ");
                        sb4.append(c13to4.LIZIZ);
                        sb4.append(" , java currentList : sourceId = ");
                        if (simVideoUrlModel != null) {
                            sourceId = simVideoUrlModel.getSourceId();
                        } else {
                            sourceId = null;
                        }
                        sb4.append(sourceId);
                        sb4.append(" , des = ");
                        if (simVideoUrlModel != null && (des = simVideoUrlModel.getDes()) != null) {
                            String des2 = simVideoUrlModel.getDes();
                            if (des2 != null) {
                                length = des2.length();
                            } else {
                                length = 0;
                            }
                            charSequenceSubSequence = des.subSequence(0, Math.min(5, length));
                        } else {
                            charSequenceSubSequence = null;
                        }
                        sb4.append((Object) charSequenceSubSequence);
                        StringBuilderCache.release(sb4);
                        List<String> list2 = c13ti.LJI;
                        if (simVideoUrlModel == null || (sourceId2 = simVideoUrlModel.getSourceId()) == null) {
                            sourceId2 = "";
                        }
                        ((ArrayList) list2).add(sourceId2);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = (T) new CountDownLatch(1);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                C13TB c13tb2 = C1232350i46.LIZ;
                String str3 = this.LIZ.LIZIZ;
                InterfaceC791210Uu4<String> interfaceC791210Uu4 = new InterfaceC791210Uu4() { // from class: X.0iHa
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC791210Uu4
                    public final void accept(Object obj) {
                        Ref.ObjectRef<String> objectRef3 = objectRef2;
                        Intrinsics.checkNotNull(obj);
                        objectRef3.element = obj;
                        objectRef.element.countDown();
                    }
                };
                c13tb2.getClass();
                if (!TextUtils.isEmpty(str3) && (c13te = c13tb2.LJFF) != null) {
                    c13te.LJJIJIL(str3, interfaceC791210Uu4);
                }
                ((CountDownLatch) objectRef.element).await(PlayerSettingCenter.INSTANCE.getNativeListInfoTimeOut(), TimeUnit.MILLISECONDS);
                c13ti.LJIILIIL = System.currentTimeMillis() - jCurrentTimeMillis;
                if (!TextUtils.isEmpty((CharSequence) objectRef2.element)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) objectRef2.element, new String[]{";"}, false, 0, 6, (Object) null);
                    c13ti.LJII = listSplit$default.size();
                    Iterator<T> it3 = listSplit$default.iterator();
                    while (it3.hasNext()) {
                        ((ArrayList) c13ti.LJIIIIZZ).add(it3.next());
                    }
                }
                C13TO c13to5 = this.LIZ;
                int i = c13ti.LIZLLL;
                int i2 = c13ti.LJFF;
                if (i == i2) {
                    if (Intrinsics.areEqual(c13ti.LJ, c13ti.LJI)) {
                        syncStatus = SyncStatus.SAME;
                    } else {
                        syncStatus = SyncStatus.SIZE_SAME;
                    }
                } else if (i > i2) {
                    if (i2 > 0 && c13ti.LJ.containsAll(c13ti.LJI)) {
                        syncStatus = SyncStatus.ORDER_SAME;
                    } else {
                        syncStatus = SyncStatus.NONE;
                    }
                } else if (i < i2 && i > 0 && c13ti.LJI.containsAll(c13ti.LJ)) {
                    syncStatus = SyncStatus.ORDER_SAME;
                } else {
                    syncStatus = SyncStatus.NONE;
                }
                Intrinsics.checkNotNullParameter(syncStatus, "<set-?>");
                c13ti.LIZIZ = syncStatus;
                int i3 = c13ti.LIZLLL;
                int i4 = c13ti.LJII;
                if (i3 == i4) {
                    if (Intrinsics.areEqual(c13ti.LJ, c13ti.LJIIIIZZ)) {
                        syncStatus2 = SyncStatus.SAME;
                    } else {
                        syncStatus2 = SyncStatus.SIZE_SAME;
                    }
                } else if (i3 > i4) {
                    if (i4 > 0 && c13ti.LJ.containsAll(c13ti.LJIIIIZZ)) {
                        syncStatus2 = SyncStatus.ORDER_SAME;
                    } else {
                        syncStatus2 = SyncStatus.NONE;
                    }
                } else if (i3 < i4 && i3 > 0 && c13ti.LJIIIIZZ.containsAll(c13ti.LJ)) {
                    syncStatus2 = SyncStatus.ORDER_SAME;
                } else {
                    syncStatus2 = SyncStatus.NONE;
                }
                Intrinsics.checkNotNullParameter(syncStatus2, "<set-?>");
                c13ti.LIZJ = syncStatus2;
                ((ArrayList) c13ti.LJIIJ).addAll(c13to5.LJFF);
                ((ArrayList) c13ti.LJIIJJI).addAll(c13to5.LJI);
                List<Operation> list3 = this.LIZ.LJFF;
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = ((ArrayList) list3).iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    if (((Operation) next).getName() == OperationName.REMOVE) {
                        arrayList2.add(next);
                    }
                }
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Operation operation = (Operation) it5.next();
                    if (operation.getStartPosition() > -1 && operation.getCount() > 0 && operation.getStartPosition() < previousList.size() && operation.getStartPosition() + operation.getCount() <= previousList.size()) {
                        List<Aweme> listSubList = previousList.subList(operation.getStartPosition(), operation.getStartPosition() + operation.getCount());
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                        Iterator<T> it6 = listSubList.iterator();
                        while (it6.hasNext()) {
                            arrayList3.add(C13S7.LIZIZ((Aweme) it6.next()));
                        }
                        for (SimVideoUrlModel simVideoUrlModel2 : CollectionsKt___CollectionsKt.filterNotNull(arrayList3)) {
                            int iLJJJJZI = C13J7.LIZ().LJJJJZI(simVideoUrlModel2);
                            List<VideoInfo> list4 = c13ti.LJIIIZ;
                            String sourceId3 = simVideoUrlModel2.getSourceId();
                            Intrinsics.checkNotNullExpressionValue(sourceId3, "getSourceId(...)");
                            String des3 = simVideoUrlModel2.getDes();
                            Intrinsics.checkNotNullExpressionValue(des3, "getDes(...)");
                            ((ArrayList) list4).add(new VideoInfo(sourceId3, iLJJJJZI, des3));
                        }
                    }
                }
                ((ArrayList) this.LIZ.LJFF).clear();
                ((ArrayList) this.LIZ.LJI).clear();
                int iOrdinal = c13ti.LIZIZ.ordinal();
                PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
                if (iOrdinal <= playerSettingCenter.getSyncJavaThreshold() || c13ti.LIZJ.ordinal() <= playerSettingCenter.getSyncNativeThreshold()) {
                    c13ti.LJIIL = 1;
                    C1232350i46.LIZ.LJII(this.LIZ.LIZIZ, 0, c13ti.LJFF);
                    C13J7.LIZ().LJJJZ(this.LIZ.LIZIZ);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentList, 10));
                    Iterator<T> it7 = currentList.iterator();
                    while (it7.hasNext()) {
                        arrayList4.add(C13S7.LIZIZ((Aweme) it7.next()));
                    }
                    C1232350i46.LIZ.LJFF(0, arrayList4.size(), this.LIZ.LIZIZ, arrayList4);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("sceneId", c13ti.LIZ);
                eventMapBuilderNewBuilder.appendParam("displaySyncJavaStatus", c13ti.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("displaySyncNativeStatus", c13ti.LIZJ);
                eventMapBuilderNewBuilder.appendParam("listSizeInDisplay", c13ti.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("listOrderInDisplay", c13ti.LJ);
                eventMapBuilderNewBuilder.appendParam("listSizeInJava", c13ti.LJFF);
                eventMapBuilderNewBuilder.appendParam("listOrderInJava", c13ti.LJI);
                eventMapBuilderNewBuilder.appendParam("listSizeInNative", c13ti.LJII);
                eventMapBuilderNewBuilder.appendParam("listOrderInNative", c13ti.LJIIIIZZ);
                eventMapBuilderNewBuilder.appendParam("obtainNativeListTime", c13ti.LJIILIIL);
                eventMapBuilderNewBuilder.appendParam("removeVideoInfo", c13ti.LJIIIZ);
                eventMapBuilderNewBuilder.appendParam("operations", c13ti.LJIIJ);
                eventMapBuilderNewBuilder.appendParam("operationErrors", c13ti.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("resetList", c13ti.LJIIL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("media_list_sync_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.panel.MediaListUpdateReporter", "com.ss.android.ugc.aweme.feed.panel.MediaListUpdateReporter", "postEvent", "()V", "0");
            }
        };
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder(itemCallback);
        builder.setBackgroundThreadExecutor(new Executor() { // from class: X.13TP
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.LIZJ.post(runnable);
            }
        });
        builder.LIZ = new Executor() { // from class: X.13TQ
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.LIZJ.post(runnable);
            }
        };
        AsyncDifferConfig asyncDifferConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        AsyncListDiffer<Aweme> asyncListDiffer = new AsyncListDiffer<>(new ListUpdateCallback() { // from class: X.13TG
            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                List<Operation> list = this.a.LJFF;
                OperationName operationName = OperationName.REMOVE;
                ((ArrayList) list).add(new Operation(operationName, i, i2, -1));
                if (i >= 0 && i2 >= 1) {
                    C1232350i46.LIZ.LJII(this.a.LIZIZ, i, i2);
                    return;
                }
                List<OperationError> list2 = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove action, index is out of bounds. position = ");
                sb.append(i);
                sb.append(" , count = ");
                sb.append(i2);
                sb.append(" , new item size = ");
                sb.append(this.a.LJII.size());
                ((ArrayList) list2).add(new OperationError(operationName, StringBuilderCache.release(sb)));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                int i3;
                List<Operation> list = this.a.LJFF;
                OperationName operationName = OperationName.INSERT;
                ((ArrayList) list).add(new Operation(operationName, i, i2, -1));
                if (i >= 0 && i2 >= 1 && i < this.a.LJII.size() && (i3 = i + i2) <= this.a.LJII.size()) {
                    List<? extends Aweme> listSubList = this.a.LJII.subList(i, i3);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                    Iterator<T> it = listSubList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(C13S7.LIZIZ((Aweme) it.next()));
                    }
                    C1232350i46.LIZ.LJFF(i, i2, this.a.LIZIZ, arrayList);
                    return;
                }
                List<OperationError> list2 = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert action, index is out of bounds. position = ");
                sb.append(i);
                sb.append(" , count = ");
                sb.append(i2);
                sb.append(" , new item size = ");
                sb.append(this.a.LJII.size());
                ((ArrayList) list2).add(new OperationError(operationName, StringBuilderCache.release(sb)));
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                Object objRemove;
                List<Operation> list = this.a.LJFF;
                OperationName operationName = OperationName.MOVE;
                ((ArrayList) list).add(new Operation(operationName, i, 0, i2));
                if (i >= 0 && i2 >= 0 && i < this.a.LJII.size() && i2 < this.a.LJII.size()) {
                    C13TB c13tb = C1232350i46.LIZ;
                    String str = this.a.LIZIZ;
                    c13tb.getClass();
                    if (!TextUtils.isEmpty(str) && i != i2 && ((ConcurrentHashMap) c13tb.LIZ).containsKey(str)) {
                        C13TA c13ta = (C13TA) ((ConcurrentHashMap) c13tb.LIZ).get(str);
                        c13ta.getClass();
                        if (i != i2 && i < ((CopyOnWriteArrayList) c13ta.LIZIZ).size() && i2 < ((CopyOnWriteArrayList) c13ta.LIZIZ).size() && ((objRemove = ((CopyOnWriteArrayList) c13ta.LIZIZ).remove(i)) != null || i2 <= ((CopyOnWriteArrayList) c13ta.LIZIZ).size())) {
                            ((CopyOnWriteArrayList) c13ta.LIZIZ).add(i2, objRemove);
                        }
                        C13TE c13te = c13tb.LJFF;
                        if (c13te != null) {
                            c13te.LJIL(str, i, i2);
                        }
                        Iterator it = ((CopyOnWriteArrayList) c13tb.LJII).iterator();
                        while (it.hasNext()) {
                            ((C13TF) it.next()).onMoveMedia(str, i, i2);
                        }
                        return;
                    }
                    return;
                }
                List<OperationError> list2 = this.a.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("move action, index is out of bounds. fromPosition = ");
                sb.append(i);
                sb.append(" , toPosition = ");
                sb.append(i2);
                sb.append(", new item size = ");
                sb.append(this.a.LJII.size());
                ((ArrayList) list2).add(new OperationError(operationName, StringBuilderCache.release(sb)));
            }
        }, (AsyncDifferConfig<Aweme>) asyncDifferConfigBuild);
        this.LJ = asyncListDiffer;
        ((CopyOnWriteArrayList) asyncListDiffer.LIZLLL).add(c09jx);
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
    }
}
