package X;

import android.text.TextUtils;
import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.closefriends.feed.entity.CloseGroupStruct;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.BaseMomentFeedDataNode;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentDraftDataNode;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentGroupDataNode$scheduleEngine$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.ss.ugc.aweme.CFStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405580mZV extends BaseDataNodeGroup<C1402430mUQ> implements InterfaceC1405540mZR, InterfaceC1352490lBs {
    public final C1405370mZA LJIJJ;
    public final AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> LJIJJLI;
    public final BaseMomentFeedDataNode LJIL;
    public final BaseMomentFeedDataNode LJJ;
    public boolean LJJI;
    public Aweme LJJIFFI;
    public int LJJII;
    public final List<InterfaceC1405560mZT<C1405530mZQ>> LJJIII;
    public final List<InterfaceC1405900ma1<C1402430mUQ>> LJJIIJ;
    public final C1405610mZY LJJIIJZLJL;
    public final C1405570mZU LJJIIZ;
    public final C1405600mZX LJJIIZI;
    public final C1405760mZn LJJIJ;
    public final MomentGroupDataNode$scheduleEngine$1 LJJIJIIJI;

    @Override // com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup
    public final C1405750mZm<C1402430mUQ> LJJIJL() {
        return this.LJJIJ;
    }

    @Override // com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup
    public final InterfaceC1405720mZj<C1402430mUQ> LJJIJLIJ() {
        return this.LJJIJIIJI;
    }

    @Override // com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup, com.bytedance.ies.ezdatanode.node.BaseDataNode, X.InterfaceC1405990maA
    public final void reset() {
        super.reset();
        this.LJIJJ.LJFF = 1;
        this.LJJI = true;
        this.LJJIFFI = null;
        this.LJJII = 0;
    }

    @Override // X.InterfaceC1405540mZR
    public final void LJ() {
        ConcurrentHashSet<String> concurrentHashSet;
        ConcurrentHashSet<String> concurrentHashSet2;
        Object obj = this.LJIIIIZZ;
        Object obj2 = null;
        if (!(obj instanceof C1405330mZ6)) {
            obj = null;
        }
        C1405330mZ6 c1405330mZ6 = (C1405330mZ6) obj;
        if (c1405330mZ6 != null && (concurrentHashSet2 = c1405330mZ6.LIZJ) != null) {
            concurrentHashSet2.clear();
        }
        Object obj3 = this.LJIIIIZZ;
        if (obj3 instanceof C1405330mZ6) {
            obj2 = obj3;
        }
        C1405330mZ6 c1405330mZ62 = (C1405330mZ6) obj2;
        if (c1405330mZ62 != null && (concurrentHashSet = c1405330mZ62.LIZIZ) != null) {
            concurrentHashSet.clear();
        }
    }

    @Override // com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup, com.bytedance.ies.ezdatanode.node.BaseDataNode
    public final void LJJIFFI() {
        super.LJJIFFI();
        BaseMomentFeedDataNode baseMomentFeedDataNode = this.LJIL;
        if (baseMomentFeedDataNode != null) {
            C1405600mZX listener = this.LJJIIZI;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) baseMomentFeedDataNode.LJIJJ).add(listener);
            C1405570mZU listener2 = this.LJJIIZ;
            Intrinsics.checkNotNullParameter(listener2, "listener");
            ((ArrayList) baseMomentFeedDataNode.LJIJI).add(listener2);
            C1405590mZW<T> c1405590mZW = baseMomentFeedDataNode.LJIILIIL.LJIIL;
            if (c1405590mZW != 0) {
                c1405590mZW.LIZIZ(this);
            }
        }
        BaseMomentFeedDataNode baseMomentFeedDataNode2 = this.LJJ;
        if (baseMomentFeedDataNode2 != null) {
            C1405600mZX listener3 = this.LJJIIZI;
            Intrinsics.checkNotNullParameter(listener3, "listener");
            ((ArrayList) baseMomentFeedDataNode2.LJIJJ).add(listener3);
            C1405570mZU listener4 = this.LJJIIZ;
            Intrinsics.checkNotNullParameter(listener4, "listener");
            ((ArrayList) baseMomentFeedDataNode2.LJIJI).add(listener4);
            C1405590mZW<T> c1405590mZW2 = baseMomentFeedDataNode2.LJIILIIL.LJIIL;
            if (c1405590mZW2 != 0) {
                c1405590mZW2.LIZIZ(this);
            }
        }
        LJIJJ(this.LJJIIJZLJL);
    }

    @Override // X.InterfaceC1405540mZR
    public final void LJII(InterfaceC1405560mZT<C1405530mZQ> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJJIII).add(listener);
    }

    @Override // X.InterfaceC1405540mZR
    public final void LIZ(String uid) {
        ConcurrentHashSet<String> concurrentHashSet;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Object obj = this.LJIIIIZZ;
        if (!(obj instanceof C1405330mZ6)) {
            obj = null;
        }
        C1405330mZ6 c1405330mZ6 = (C1405330mZ6) obj;
        if (c1405330mZ6 != null && (concurrentHashSet = c1405330mZ6.LIZJ) != null) {
            concurrentHashSet.remove(uid);
        }
    }

    @Override // X.InterfaceC1405540mZR
    public final void LIZIZ(String aid) {
        ConcurrentHashSet<String> concurrentHashSet;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Object obj = this.LJIIIIZZ;
        if (!(obj instanceof C1405330mZ6)) {
            obj = null;
        }
        C1405330mZ6 c1405330mZ6 = (C1405330mZ6) obj;
        if (c1405330mZ6 != null && (concurrentHashSet = c1405330mZ6.LIZIZ) != null) {
            concurrentHashSet.add(aid);
        }
    }

    @Override // X.InterfaceC1405540mZR
    public final void LIZLLL(String uid) {
        ConcurrentHashSet<String> concurrentHashSet;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Object obj = this.LJIIIIZZ;
        if (!(obj instanceof C1405330mZ6)) {
            obj = null;
        }
        C1405330mZ6 c1405330mZ6 = (C1405330mZ6) obj;
        if (c1405330mZ6 != null && (concurrentHashSet = c1405330mZ6.LIZJ) != null) {
            concurrentHashSet.add(uid);
        }
    }

    @Override // X.InterfaceC1405540mZR
    public final int LJIIJJI(String str) {
        AbstractC1405510mZO abstractC1405510mZO;
        if (str == null) {
            return -1;
        }
        BaseDataNode<C1402430mUQ> baseDataNodeLJIIL = LJIIL(str);
        if (!(baseDataNodeLJIIL instanceof AbstractC1405510mZO) || (abstractC1405510mZO = (AbstractC1405510mZO) baseDataNodeLJIIL) == null) {
            return -1;
        }
        return abstractC1405510mZO.LJJIJLIJ();
    }

    @Override // X.InterfaceC1352490lBs
    public void onMonitorEvent(String event, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("using_cache", String.valueOf(this.LJJII));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0mZY] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0mZU] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0mZX] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0mZn] */
    public C1405580mZV(C1405490mZM nodeConfig, C1405370mZA requestParams, MomentDraftDataNode momentDraftDataNode, C1405350mZ8 c1405350mZ8, C1405410mZE c1405410mZE) {
        super(nodeConfig);
        Intrinsics.checkNotNullParameter(nodeConfig, "nodeConfig");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.LJIJJ = requestParams;
        this.LJIJJLI = momentDraftDataNode;
        this.LJIL = c1405350mZ8;
        this.LJJ = c1405410mZE;
        this.LJJI = true;
        this.LJJIII = new ArrayList();
        this.LJJIIJ = new ArrayList();
        this.LJJIIJZLJL = new InterfaceC1405900ma1<C1402430mUQ>() { // from class: X.0mZY
            @Override // X.InterfaceC1405900ma1
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJI(String tag, C1405640mZb dataChangeResult) {
                Aweme aweme;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
                if (dataChangeResult.getReason() == DataNodeMutationType.CACHE) {
                    C1405580mZV c1405580mZV = this.LIZ;
                    C1402430mUQ c1402430mUQ = (C1402430mUQ) CollectionsKt___CollectionsKt.firstOrNull((List) dataChangeResult.LIZIZ);
                    if (c1402430mUQ != null) {
                        aweme = c1402430mUQ.LIZ;
                    } else {
                        aweme = null;
                    }
                    c1405580mZV.LJJIFFI = aweme;
                }
            }
        };
        this.LJJIIZ = new InterfaceC1405560mZT<C1405530mZQ>() { // from class: X.0mZU
            @Override // X.InterfaceC1405560mZT
            public final void LIZ(Object obj, String tag) {
                int i;
                String aid;
                String aid2;
                Aweme aweme;
                C1405530mZQ resp = (C1405530mZQ) obj;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(resp, "resp");
                C1405580mZV c1405580mZV = this.LIZ;
                if (c1405580mZV.LJJI) {
                    Aweme aweme2 = c1405580mZV.LJJIFFI;
                    if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                        List<Aweme> listLIZ = resp.LIZ();
                        if (listLIZ != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (aid.equals(aid2)) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 0;
                    }
                    c1405580mZV.LJJII = i;
                }
                Iterator it = ((ArrayList) this.LIZ.LJJIII).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1405560mZT) it.next()).LIZ(resp, tag);
                }
            }
        };
        this.LJJIIZI = new InterfaceC1405900ma1<C1402430mUQ>() { // from class: X.0mZX
            @Override // X.InterfaceC1405900ma1
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJI(String tag, C1405640mZb dataChangeResult) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeResult, "dataChangeResult");
                Iterator<InterfaceC1405900ma1<C1402430mUQ>> it = this.LIZ.LJJIIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJI(tag, dataChangeResult);
                }
            }

            @Override // X.InterfaceC1405900ma1
            public final void LJIIJ(String tag, C1405940ma5 dataChangeException) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(dataChangeException, "dataChangeException");
                Iterator it = ((ArrayList) this.LIZ.LJJIIJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1405900ma1) it.next()).LJIIJ(tag, dataChangeException);
                }
            }
        };
        final List<T> list = this.LJ;
        final List<BaseDataNode<T>> list2 = this.LJIILIIL;
        final Map<String, List<T>> map = this.LJIILJJIL;
        final InterfaceC1406000maB<T> interfaceC1406000maB = this.LJIIIIZZ;
        this.LJJIJ = new C1405750mZm<C1402430mUQ>(list, list2, map, interfaceC1406000maB) { // from class: X.0mZn
            public final String LJFF;

            @Override // X.C1405750mZm
            public final void LJFF() {
                List<C1402430mUQ> items;
                List listEmptyList;
                Object orNull;
                Aweme aweme;
                List<C1402430mUQ> listEmptyList2;
                List<C1402430mUQ> items2;
                Integer numValueOf;
                ArrayList arrayList;
                CFGroupStruct cFGroupStruct;
                this.LIZ.clear();
                BaseMomentFeedDataNode baseMomentFeedDataNode = this.LJI.LJIL;
                String aid = null;
                if (baseMomentFeedDataNode != null && (items2 = baseMomentFeedDataNode.getItems()) != null) {
                    C1405580mZV c1405580mZV = this.LJI;
                    for (C1402430mUQ c1402430mUQ : items2) {
                        if (C1404260mXN.LJ(c1405580mZV.LJJIFFI, c1402430mUQ.LIZ)) {
                            Aweme aweme2 = c1405580mZV.LJJIFFI;
                            Aweme aweme3 = c1402430mUQ.LIZ;
                            if (!Intrinsics.areEqual(aweme2, aweme3) && C1404260mXN.LJ(aweme2, aweme3)) {
                                if (aweme2 != null) {
                                    if (aweme3 != null) {
                                        cFGroupStruct = aweme3.cfGroup;
                                    } else {
                                        cFGroupStruct = null;
                                    }
                                    aweme2.cfGroup = cFGroupStruct;
                                }
                                if (aweme2 != null) {
                                    if (aweme2.cfGroup != null) {
                                        Aweme awemeM838clone = aweme2.m838clone();
                                        AwemeService.LJIJI().LJIILJJIL(awemeM838clone, awemeM838clone.getAid());
                                        AwemeService.LJIJI().LLIIIZ(awemeM838clone);
                                        if (aweme2.cfGroup == null) {
                                            CFGroupStruct cFGroupStruct2 = new CFGroupStruct();
                                            cFGroupStruct2.cfList = CollectionsKt__CollectionsKt.mutableListOf(new CFStruct(awemeM838clone));
                                            cFGroupStruct2.offset = 0;
                                            cFGroupStruct2.total = 1;
                                            cFGroupStruct2.cfIdList = CollectionsKt__CollectionsKt.mutableListOf(new CFIdStruct(aweme2.getAid(), 0, 1));
                                            aweme2.cfGroup = cFGroupStruct2;
                                        }
                                        CFGroupStruct cFGroupStruct3 = aweme2.cfGroup;
                                        if (cFGroupStruct3 != null) {
                                            List<CFStruct> list3 = cFGroupStruct3.cfList;
                                            if (list3 != null) {
                                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                                Iterator<T> it = list3.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(new StoryStruct(((CFStruct) it.next()).cf, false));
                                                }
                                            } else {
                                                arrayList = new ArrayList();
                                            }
                                            StoryGroupStruct closeGroupStruct = new CloseGroupStruct(arrayList, cFGroupStruct3.offset, cFGroupStruct3.total);
                                            closeGroupStruct.setMinCursor(cFGroupStruct3.minCursor);
                                            closeGroupStruct.setMaxCursor(cFGroupStruct3.maxCursor);
                                            closeGroupStruct.setHeadCursor(cFGroupStruct3.headCursor);
                                            closeGroupStruct.setTailCursor(cFGroupStruct3.tailCursor);
                                            closeGroupStruct.setFolderId(cFGroupStruct3.folderId);
                                            ArrayList arrayList2 = new ArrayList();
                                            List<CFIdStruct> list4 = cFGroupStruct3.cfIdList;
                                            if (list4 != null) {
                                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                                for (CFIdStruct cFIdStruct : list4) {
                                                    StoryIdStruct storyIdStruct = new StoryIdStruct();
                                                    storyIdStruct.setOffset(cFIdStruct.offset);
                                                    storyIdStruct.setStoryId(cFIdStruct.id);
                                                    storyIdStruct.picCount = Integer.valueOf(cFIdStruct.picCount);
                                                    arrayList3.add(storyIdStruct);
                                                }
                                                arrayList2.addAll(arrayList3);
                                            }
                                            closeGroupStruct.setStoryIdList(arrayList2);
                                            aweme2.setStoryGroup(closeGroupStruct);
                                        }
                                    }
                                    aweme2.putOtherParams("MOMENT_LOAD_FROM_CACHE", Boolean.FALSE);
                                }
                            }
                            c1402430mUQ.LIZ = c1405580mZV.LJJIFFI;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("updateDataByAggregation: ");
                            Aweme aweme4 = c1402430mUQ.LIZ;
                            if (aweme4 != null) {
                                numValueOf = Integer.valueOf(aweme4.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            StringBuilderCache.release(sb);
                        }
                    }
                    List<T> list5 = this.LIZ;
                    list5.addAll(C1405830mZu.LIZ(this.LIZLLL, list5, items2));
                }
                BaseMomentFeedDataNode baseMomentFeedDataNode2 = this.LJI.LJJ;
                if (baseMomentFeedDataNode2 != null && (items = baseMomentFeedDataNode2.getItems()) != null) {
                    C1405580mZV c1405580mZV2 = this.LJI;
                    if (TextUtils.isEmpty(this.LJFF)) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        String[] strArr = {this.LJFF};
                        C1402430mUQ c1402430mUQ2 = (C1402430mUQ) CollectionsKt___CollectionsKt.getOrNull(items, 0);
                        if (c1402430mUQ2 != null && (aweme = c1402430mUQ2.LIZ) != null) {
                            aid = aweme.getAid();
                        }
                        if (!ArraysKt___ArraysKt.contains(strArr, aid) || (orNull = CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(orNull)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    List<C1402430mUQ> listSubList = items.subList(listEmptyList.size(), items.size());
                    AbstractC1405510mZO<C1405530mZQ, C1402430mUQ> abstractC1405510mZO = c1405580mZV2.LJIJJLI;
                    if (abstractC1405510mZO == null || (listEmptyList2 = abstractC1405510mZO.getItems()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<T> list6 = this.LIZ;
                    list6.addAll(C1405830mZu.LIZ(this.LIZLLL, list6, listEmptyList));
                    List<T> list7 = this.LIZ;
                    list7.addAll(C1405830mZu.LIZ(this.LIZLLL, list7, listEmptyList2));
                    List<T> list8 = this.LIZ;
                    list8.addAll(C1405830mZu.LIZ(this.LIZLLL, list8, listSubList));
                }
            }

            @Override // X.C1405750mZm, X.InterfaceC1405840mZv
            public final boolean LJIIIZ(List<? extends C1402430mUQ> dataList, DataNodeMutationType type, boolean z) {
                boolean z2;
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                Intrinsics.checkNotNullParameter(type, "type");
                loop0: while (true) {
                    z2 = false;
                    for (BaseDataNode baseDataNode : this.LIZIZ) {
                        if (z2 || baseDataNode.LJIIIZ(dataList, type, false)) {
                            z2 = true;
                        }
                    }
                }
                LJFF();
                if (z2 && z) {
                    C1405580mZV c1405580mZV = this.LJI;
                    c1405580mZV.LJJIJIIJI(c1405580mZV.LJJIIJZLJL(), new C1405640mZb(type, getItems(), dataList));
                }
                return super.LJIIIZ(dataList, type, z);
            }

            {
                this.LJFF = this.LJI.LJIJJ.LJI;
            }
        };
        this.LJJIJIIJI = new MomentGroupDataNode$scheduleEngine$1(this);
        LJJIIZ();
    }
}
