package X;

import X.C0M7T;
import X.C0M7V;
import X.C0M7W;
import X.C566920M5f;
import X.C567150M6c;
import X.C567160M6d;
import X.InterfaceC568000M9j;
import Y.AConsumerS100S0100000_13;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.repository.api.IDataIterator;
import com.bytedance.creativex.mediaimport.repository.api.IGroupItem;
import com.bytedance.creativex.mediaimport.repository.api.PublisherResult;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultGroupItemIterator;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0M7T, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M7T {
    public static final C0M7W LIZ = new C0M7W();

    static {
        if (ImAlbumRefactorExp.LIZ()) {
            C0M1G c0m1g = new C0M1J() { // from class: X.0M1G
                static {
                    if (ImAlbumRefactorExp.LIZ()) {
                        C567130M6a c567130M6a = C567130M6a.LIZ;
                        C0M1G c0m1g2 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: SGET (r0v3 'c0m1g' X.0M1G) =  A[DECLARE_VAR] (LINE:196623) X.0M1G.a X.0M1G in method: X.0M7T.<clinit>():void, file: classes6.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:338)
                            	... 5 more
                            Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: SGET (r0v2 'c0m1g2' X.0M1G) =  A[DECLARE_VAR] (LINE:196623) X.0M1G.a X.0M1G in method: X.0M1G.<clinit>():void, file: classes6.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	... 5 more
                            Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: X.0M1G
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                            	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 23 more
                            */
                        /*
                            X.0M7T r0 = new X.0M7T
                            X.0M7W r0 = new X.0M7W
                            r0.<init>()
                            X.C0M7T.LIZ = r0
                            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp.LIZ()
                            if (r0 == 0) goto L1a
                            X.0M1G r0 = X.C0M1G.a
                            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                            X.0vPD r0 = r0.getAvTools()
                            r0.LJJJJLL()
                        L1a:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0M7T.<clinit>():void");
                    }

                    public static void LJ() {
                        if (!ImAlbumRefactorExp.LIZ()) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImMediaDataManager");
                        sb.append(" updateAllCacheWhenMediaChange");
                        C566920M5f.LIZ(StringBuilderCache.release(sb));
                        C567170M6e c567170M6e = LIZ.LIZ;
                        c567170M6e.LIZ.LIZJ = false;
                        c567170M6e.LIZIZ.LIZJ = false;
                    }

                    public static void LIZ(String from) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        if (!ImAlbumRefactorExp.LIZ()) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImMediaDataManager");
                        sb.append(" clearAllCache from -> ");
                        sb.append(from);
                        C566920M5f.LIZ(StringBuilderCache.release(sb));
                        C567170M6e c567170M6e = LIZ.LIZ;
                        c567170M6e.getClass();
                        C566920M5f.LIZ("clearAllCache start");
                        c567170M6e.LIZ.LIZJ();
                        c567170M6e.LIZIZ.LIZJ();
                        synchronized (C0M7H.LIZ) {
                            ((ArrayList) C0M7H.LIZIZ).clear();
                        }
                    }

                    public static C567150M6c LIZIZ(QueryMediaType queryType, MediaAlbum2 menuAlbum2) {
                        Intrinsics.checkNotNullParameter(queryType, "queryType");
                        Intrinsics.checkNotNullParameter(menuAlbum2, "menuAlbum2");
                        if (!ImAlbumRefactorExp.LIZ()) {
                            C559630LqQ.LJFF("error happen, can not getCacheData", false, false, false, 14);
                            return new C567150M6c();
                        }
                        C0M7W c0m7w = LIZ;
                        c0m7w.getClass();
                        return c0m7w.LIZ.LIZIZ(queryType, menuAlbum2);
                    }

                    /* JADX WARN: Type inference failed for: r7v1, types: [T, io.reactivex.disposables.Disposable] */
                    public static Disposable LIZLLL(Fragment lifecycleOwner, final Function1 queryCallback) {
                        BuiltInMaterialType sourceType;
                        final C0M7S c0m7s = new C0M7S(50, 1000, QueryMediaType.All);
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        Intrinsics.checkNotNullParameter(queryCallback, "queryCallback");
                        if (ImAlbumRefactorExp.LIZ()) {
                            final C0M7W c0m7w = LIZ;
                            c0m7w.getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ImMediaDataManager");
                            sb.append(" loadFastMedia start queryConfig ");
                            sb.append(c0m7s);
                            C566920M5f.LIZ(StringBuilderCache.release(sb));
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            final QueryMediaType queryType = c0m7s.LIZJ;
                            C567170M6e c567170M6e = c0m7w.LIZ;
                            MediaAlbum2 menuAlbum2 = c0m7w.LIZIZ;
                            c567170M6e.getClass();
                            Intrinsics.checkNotNullParameter(queryType, "queryType");
                            Intrinsics.checkNotNullParameter(menuAlbum2, "menuAlbum2");
                            C567150M6c c567150M6cLIZIZ = c567170M6e.LIZIZ(queryType, menuAlbum2);
                            c567150M6cLIZIZ.LIZJ = c567170M6e.LIZ.LJIIIIZZ();
                            List<MediaModel> listLJFF = c567150M6cLIZIZ.LJFF(queryType);
                            if (c567150M6cLIZIZ.LIZIZ()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("ImMediaDataManager");
                                sb2.append(" loadFastMedia cacheData ");
                                sb2.append(listLJFF.size());
                                sb2.append(", fast return");
                                C566920M5f.LIZ(StringBuilderCache.release(sb2));
                                c567150M6cLIZIZ.LIZLLL = new C0M7V(true, System.currentTimeMillis() - jCurrentTimeMillis, c567150M6cLIZIZ.LJIIIIZZ());
                                queryCallback.invoke(c567150M6cLIZIZ);
                                if (c567150M6cLIZIZ.LJIIIIZZ()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("ImMediaDataManager");
                                    sb3.append(" loadFastMedia isQueryFinish, no need query");
                                    C566920M5f.LIZ(StringBuilderCache.release(sb3));
                                }
                            }
                            final int iMin = Math.min(Math.max(listLJFF.size(), c0m7s.LIZ() * 2), c0m7s.LIZJ());
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ImMediaDataManager");
                            sb4.append(" loadFastMedia query start, queryType ");
                            sb4.append(queryType);
                            sb4.append(" firstQueryCnt ");
                            sb4.append(iMin);
                            C566920M5f.LIZ(StringBuilderCache.release(sb4));
                            C567890M8y c567890M8yLIZ = C0M7W.LIZ(lifecycleOwner, queryType, true, null, null).LIZ();
                            Lazy lazy = ExtentionsKt.LIZ;
                            int i = C567190M6g.LIZ[queryType.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        sourceType = BuiltInMaterialType.VIDEO;
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    sourceType = BuiltInMaterialType.IMAGE;
                                }
                            } else {
                                sourceType = BuiltInMaterialType.ALL;
                            }
                            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
                            final DefaultGroupItemIterator defaultGroupItemIteratorLIZIZ = c567890M8yLIZ.LIZ.LIZIZ(sourceType, C567790M8o.class);
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            defaultGroupItemIteratorLIZIZ.getClass();
                            ?? Subscribe = IDataIterator.DefaultImpls.LIZ(defaultGroupItemIteratorLIZIZ, iMin).toObservable().subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<? extends IGroupItem>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsMediaDataLoader$loadFastMedia$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                /* JADX WARN: Type inference failed for: r0v54, types: [T, io.reactivex.disposables.Disposable] */
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IGroupItem> list) {
                                    List<InterfaceC568000M9j> listEmptyList;
                                    boolean z;
                                    long jCurrentTimeMillis2;
                                    List<? extends IGroupItem> list2 = list;
                                    Intrinsics.checkNotNull(list2);
                                    IGroupItem iGroupItem = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                                    String name = null;
                                    if (iGroupItem != null) {
                                        name = iGroupItem.getName();
                                    }
                                    IGroupItem iGroupItem2 = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
                                    if (iGroupItem2 == null || (listEmptyList = iGroupItem2.nw()) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    for (InterfaceC568000M9j interfaceC568000M9j : listEmptyList) {
                                        if ((interfaceC568000M9j instanceof MediaItemInternal) && interfaceC568000M9j != null) {
                                            arrayList.add(interfaceC568000M9j);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        arrayList2.add(ExtentionsKt.LJII((MediaItemInternal) it.next()));
                                    }
                                    List<MediaModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    C0M7W c0m7w2 = C0M7T.LIZ;
                                    sb5.append("ImMediaDataManager");
                                    sb5.append(" loadFastMedia -> firstMaterialList ");
                                    sb5.append(list2.size());
                                    sb5.append(" name ");
                                    sb5.append(name);
                                    sb5.append(" cost ");
                                    sb5.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    sb5.append(" media size ");
                                    sb5.append(arrayList.size());
                                    C566920M5f.LIZ(StringBuilderCache.release(sb5));
                                    C567150M6c c567150M6c = new C567150M6c();
                                    C0M7W c0m7w3 = c0m7w;
                                    c567150M6c.LIZ(queryType, c0m7w3.LIZIZ, mutableList);
                                    ExtentionsKt.LIZ(c0m7w3.LIZIZ, arrayList);
                                    final C567150M6c c567150M6cLIZ = C567160M6d.LIZ(c567150M6c, queryType, c0m7w.LIZIZ);
                                    int i2 = 0;
                                    if (c0m7s.LIZJ() > iMin) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c0m7w.LIZ.LIZ(c567150M6cLIZ, queryType, !z);
                                    if (z) {
                                        jCurrentTimeMillis2 = 0;
                                    } else {
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    }
                                    C0M7V c0m7v = new C0M7V(false, jCurrentTimeMillis2, c567150M6cLIZ.LJIIIIZZ());
                                    QueryMediaType queryMediaType = queryType;
                                    long j = jCurrentTimeMillis;
                                    c0m7v.LJ = true;
                                    c0m7v.LJIIIZ = 1;
                                    c0m7v.LJI = mutableList.size();
                                    if (!(mutableList instanceof Collection) || !mutableList.isEmpty()) {
                                        i2 = 0;
                                        for (MediaModel mediaModel : mutableList) {
                                            if (mediaModel.isImage() || mediaModel.isGif()) {
                                                i2++;
                                                if (i2 < 0) {
                                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                    }
                                    c0m7v.LJII = i2;
                                    c0m7v.LJIIIIZZ = c0m7v.LJI - i2;
                                    c0m7v.LJIIJ = true;
                                    c0m7v.LJIIL = queryMediaType.ordinal();
                                    c0m7v.LJIILL = mutableList.size();
                                    c0m7v.LJFF = System.currentTimeMillis() - j;
                                    c567150M6cLIZ.LIZLLL = c0m7v;
                                    queryCallback.invoke(c567150M6cLIZ);
                                    if (z) {
                                        StringBuilder sb6 = new StringBuilder("ImMediaDataManager loadFastMedia SecondQuery start, queryType ");
                                        C0M7W c0m7w4 = C0M7T.LIZ;
                                        sb6.append(queryType);
                                        sb6.append(" secondQueryCnt ");
                                        sb6.append(c0m7s.LIZJ());
                                        C566920M5f.LIZ(sb6.toString());
                                        final long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        Ref.ObjectRef<Disposable> objectRef2 = objectRef;
                                        Observable<List<IGroupItem>> observable = defaultGroupItemIteratorLIZIZ.next(c0m7s.LIZJ()).toObservable();
                                        final QueryMediaType queryMediaType2 = queryType;
                                        final C0M7W c0m7w5 = c0m7w;
                                        final long j2 = jCurrentTimeMillis;
                                        final Function1<C567150M6c, Unit> function1 = queryCallback;
                                        objectRef2.element = observable.subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<? extends IGroupItem>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsMediaDataLoader$loadFastMedia$1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(List<? extends IGroupItem> list3) {
                                                List<InterfaceC568000M9j> listEmptyList2;
                                                List<? extends IGroupItem> list4 = list3;
                                                Intrinsics.checkNotNull(list4);
                                                IGroupItem iGroupItem3 = (IGroupItem) CollectionsKt___CollectionsKt.firstOrNull((List) list4);
                                                if (iGroupItem3 == null || (listEmptyList2 = iGroupItem3.nw()) == null) {
                                                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                                }
                                                ArrayList arrayList3 = new ArrayList();
                                                for (InterfaceC568000M9j interfaceC568000M9j2 : listEmptyList2) {
                                                    if ((interfaceC568000M9j2 instanceof MediaItemInternal) && interfaceC568000M9j2 != null) {
                                                        arrayList3.add(interfaceC568000M9j2);
                                                    }
                                                }
                                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                                                Iterator it2 = arrayList3.iterator();
                                                while (it2.hasNext()) {
                                                    arrayList4.add(ExtentionsKt.LJII((MediaItemInternal) it2.next()));
                                                }
                                                List<MediaModel> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                                                C567150M6c c567150M6c2 = new C567150M6c();
                                                C0M7W c0m7w6 = c0m7w5;
                                                c567150M6c2.LIZ(queryMediaType2, c0m7w6.LIZIZ, mutableList2);
                                                ExtentionsKt.LIZ(c0m7w6.LIZIZ, arrayList3);
                                                C567150M6c c567150M6cLIZ2 = C567160M6d.LIZ(c567150M6c2, queryMediaType2, c0m7w5.LIZIZ);
                                                c0m7w5.LIZ.LIZ(c567150M6cLIZ2, queryMediaType2, true);
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                C0M7W c0m7w7 = C0M7T.LIZ;
                                                sb7.append("ImMediaDataManager");
                                                sb7.append(" loadFastMedia -> secondMaterialList  ");
                                                sb7.append(list4.size());
                                                sb7.append(" cost ");
                                                sb7.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                                                sb7.append(" media size ");
                                                sb7.append(arrayList3.size());
                                                C566920M5f.LIZ(StringBuilderCache.release(sb7));
                                                int i3 = 0;
                                                C0M7V c0m7v2 = new C0M7V(false, System.currentTimeMillis() - j2, c567150M6cLIZ.LJIIIIZZ());
                                                QueryMediaType queryMediaType3 = queryMediaType2;
                                                c0m7v2.LJIIIZ = 1;
                                                c0m7v2.LJIIJ = true;
                                                c0m7v2.LJI = mutableList2.size();
                                                if (!(mutableList2 instanceof Collection) || !mutableList2.isEmpty()) {
                                                    i3 = 0;
                                                    for (MediaModel mediaModel2 : mutableList2) {
                                                        if (mediaModel2.isImage() || mediaModel2.isGif()) {
                                                            i3++;
                                                            if (i3 < 0) {
                                                                CollectionsKt__CollectionsKt.throwCountOverflow();
                                                            }
                                                        }
                                                    }
                                                }
                                                c0m7v2.LJII = i3;
                                                c0m7v2.LJIIIIZZ = c0m7v2.LJI - i3;
                                                c0m7v2.LJIIL = queryMediaType3.ordinal();
                                                c0m7v2.LJIILL = mutableList2.size();
                                                c0m7v2.LJIIJJI = 2;
                                                c567150M6cLIZ2.LIZLLL = c0m7v2;
                                                function1.invoke(c567150M6cLIZ2);
                                                return Unit.INSTANCE;
                                            }
                                        }, 58));
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 58));
                            objectRef.element = Subscribe;
                            return Subscribe;
                        }
                        return null;
                    }

                    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.StringBuilder] */
                    public static Disposable LIZJ(FragmentActivity lifecycleOwner, final C0M7C queryConfig, final Function1 queryCallback) {
                        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                        Intrinsics.checkNotNullParameter(queryConfig, "queryConfig");
                        Intrinsics.checkNotNullParameter(queryCallback, "queryCallback");
                        C0M7Y c0m7y = null;
                        if (!ImAlbumRefactorExp.LIZ()) {
                            return null;
                        }
                        final C0M7W c0m7w = LIZ;
                        c0m7w.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImMediaDataManager");
                        sb.append(" loadAllMedia start queryConfig ");
                        sb.append(queryConfig);
                        C566920M5f.LIZ(StringBuilderCache.release(sb));
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        final QueryMediaType queryMediaType = queryConfig.LIZIZ;
                        C567150M6c c567150M6cLIZIZ = c0m7w.LIZ.LIZIZ(queryMediaType, c0m7w.LIZIZ);
                        if (c567150M6cLIZIZ.LIZIZ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ImMediaDataManager");
                            sb2.append(" loadAllMedia return cacheData ");
                            sb2.append(c567150M6cLIZIZ.LJFF(QueryMediaType.All).size());
                            C566920M5f.LIZ(StringBuilderCache.release(sb2));
                            C0M7V c0m7v = new C0M7V(true, System.currentTimeMillis() - jCurrentTimeMillis, c567150M6cLIZIZ.LJIIIIZZ());
                            Pair<Integer, Integer> pairLJII = c567150M6cLIZIZ.LJII(queryMediaType);
                            c0m7v.LJIIIZ = c567150M6cLIZIZ.LIZ.keySet().size();
                            c0m7v.LJI = c567150M6cLIZIZ.LJFF(QueryMediaType.All).size();
                            c0m7v.LJII = pairLJII.getFirst().intValue();
                            c0m7v.LJIIIIZZ = pairLJII.getSecond().intValue();
                            c0m7v.LJIIL = queryMediaType.ordinal();
                            c567150M6cLIZIZ.LIZLLL = c0m7v;
                            queryCallback.invoke(c567150M6cLIZIZ);
                            if (c567150M6cLIZIZ.LJIIIIZZ()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("ImMediaDataManager");
                                sb3.append(" loadAllMedia isQueryFinish, no need query");
                                C566920M5f.LIZ(StringBuilderCache.release(sb3));
                                return null;
                            }
                        }
                        final List<MediaModel> listLJFF = c567150M6cLIZIZ.LJFF(queryMediaType);
                        if (ImMediaDataSetting.LIZIZ().LJIIJ()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new C567410M7c());
                            c0m7y = new C0M7Y(arrayList);
                        }
                        final C0M7X c0m7x = new C0M7X();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("ImMediaDataManager");
                        sb4.append(" loadAllMedia query start ");
                        sb4.append(queryMediaType);
                        C566920M5f.LIZ(StringBuilderCache.release(sb4));
                        C567870M8w c567870M8wLIZ = C0M7W.LIZ(lifecycleOwner, queryMediaType, queryConfig.LIZLLL, c0m7x, c0m7y);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new StringBuilder();
                        final Ref.LongRef longRef = new Ref.LongRef();
                        longRef.element = jCurrentTimeMillis;
                        final C0M7Y c0m7y2 = c0m7y;
                        return c567870M8wLIZ.LJI().LIZ().subscribe(new AConsumerS100S0100000_13((Function1) new Function1<PublisherResult<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsMediaDataLoader$loadAllMedia$subscribe$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:16:0x00da  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.creativex.mediaimport.repository.api.PublisherResult<kotlin.Pair<? extends com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2, ? extends java.util.List<com.ss.android.ugc.aweme.im.service.model.MediaModel>>> r22) {
                                /*
                                    Method dump skipped, instructions count: 1149
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ToolsMediaDataLoader$loadAllMedia$subscribe$1.invoke(java.lang.Object):java.lang.Object");
                            }
                        }, 58));
                    }
                }
