package Y;

import X.C14B1;
import X.C20168213oz;
import X.C20264814Ax;
import X.C2184181ATl;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195981AqH;
import X.InterfaceC20638115ia;
import X.InterfaceC2194751AoI;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.preload.PreloadService;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.musicdsp.MDAweme;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.MediaType;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ACallableS432S0100000_46 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        InterfaceC20638115ia interfaceC20638115ia = ((MessageEntranceManager) aCallableS432S0100000_46.l0).LIZ;
        if (interfaceC20638115ia != null) {
            interfaceC20638115ia.LJI();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        ((PreloadService) aCallableS432S0100000_46.l0).LJJJLL().getClass();
        TTVideoEngine.cancelAllPreloadTasks();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        if (((MessageEntranceManager) aCallableS432S0100000_46.l0).LJIJJ(MessageEntranceManager.LJIILIIL)) {
            Task.call(new ACallableS432S0100000_46((MessageEntranceManager) aCallableS432S0100000_46.l0, 6), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        final boolean zLJIJJLI = ((MessageEntranceManager) aCallableS432S0100000_46.l0).LJIJJLI();
        final MessageEntranceManager messageEntranceManager = (MessageEntranceManager) aCallableS432S0100000_46.l0;
        return Task.call(new Callable() { // from class: X.1ATd
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC20638115ia interfaceC20638115ia = messageEntranceManager.LIZ;
                if (interfaceC20638115ia != null) {
                    interfaceC20638115ia.setPullExtendEnabled(zLJIJJLI);
                }
                InterfaceC2184161ATj interfaceC2184161ATj = messageEntranceManager.LJIIIIZZ;
                if (interfaceC2184161ATj != null) {
                    interfaceC2184161ATj.LIZIZ(zLJIJJLI);
                }
                if (zLJIJJLI) {
                    messageEntranceManager.LJJI();
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final Object call$4(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        if (((MessageEntranceManager) aCallableS432S0100000_46.l0).LJIJJLI()) {
            Task.call(new ACallableS432S0100000_46((MessageEntranceManager) aCallableS432S0100000_46.l0, 5), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        String strLIZ;
        InterfaceC20638115ia interfaceC20638115ia = ((MessageEntranceManager) aCallableS432S0100000_46.l0).LIZ;
        if (interfaceC20638115ia != null) {
            interfaceC20638115ia.LJFF();
        }
        MessageEntranceManager messageEntranceManager = (MessageEntranceManager) aCallableS432S0100000_46.l0;
        C2184181ATl c2184181ATl = MessageEntranceManager.LJIILIIL;
        if (c2184181ATl != null) {
            strLIZ = c2184181ATl.LIZ();
        } else {
            strLIZ = null;
        }
        messageEntranceManager.LJIJI(strLIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$7(Y.ACallableS432S0100000_46 r7) {
        /*
            X.0jdl r6 = new X.0jdl
            r6.<init>()
            X.0nU4 r3 = new X.0nU4
            java.lang.String r0 = X.C410990FxG.g
            r3.<init>(r0)
            java.lang.Object r0 = r7.l0
            X.0FxG r0 = (X.C410990FxG) r0
            java.lang.String r1 = r0.a
            java.lang.String r0 = "user_id"
            r3.LIZLLL(r0, r1)
            java.lang.Object r0 = r7.l0
            X.0FxG r0 = (X.C410990FxG) r0
            java.lang.String r1 = r0.b
            java.lang.String r0 = "sec_user_id"
            r3.LIZLLL(r0, r1)
            java.lang.Object r1 = r7.l0
            X.0FxG r1 = (X.C410990FxG) r1
            int r0 = r1.mListQueryType
            r5 = 1
            if (r0 == r5) goto Lad
            T r0 = r1.mData
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            long r1 = r0.getMaxCursor()
        L35:
            java.lang.String r0 = "max_cursor"
            r3.LIZJ(r0, r1)
            java.lang.Object r0 = r7.l0
            X.0FxG r0 = (X.C410990FxG) r0
            int r1 = r0.f
            java.lang.String r0 = "count"
            r3.LIZIZ(r0, r1)
            java.lang.Object r0 = r7.l0
            X.0FxG r0 = (X.C410990FxG) r0
            int r1 = r0.e
            java.lang.String r0 = "page_from"
            r3.LIZIZ(r0, r1)
            java.lang.String r2 = r3.LJ()
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.FeedItemList> r1 = com.ss.android.ugc.aweme.feed.model.FeedItemList.class
            r0 = 0
            java.lang.Object r4 = com.ss.android.ugc.aweme.app.api.Api.LIZLLL(r2, r1, r0, r6, r0)
            com.ss.android.ugc.aweme.feed.model.FeedItemList r4 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r4
            java.lang.Object r0 = r7.l0
            X.0FxG r0 = (X.C410990FxG) r0
            java.lang.String r0 = r0.a
            X.C566680M4h.LIZ(r4, r0)
            if (r4 == 0) goto L97
            java.lang.String r3 = "X-TT-LOGID"
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L98
            X.1A6Y[] r0 = r6.LIZIZ()
            if (r0 == 0) goto L98
            java.util.Iterator r2 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r0)
        L7a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r1 = r2.next()
            X.1A6Y r1 = (X.C1A6Y) r1
            java.lang.String r0 = r1.getName()
            boolean r0 = kotlin.text.StringsKt.equals(r3, r0, r5)
            if (r0 == 0) goto L7a
            java.lang.String r0 = r1.getValue()
            r4.setRequestId(r0)
        L97:
            return r4
        L98:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r4.getLogPb()
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r4.getLogPb()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getImprId()
            r4.setRequestId(r0)
            return r4
        Lad:
            r1 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS432S0100000_46.call$7(Y.ACallableS432S0100000_46):java.lang.Object");
    }

    public static final Object call$1(ACallableS432S0100000_46 aCallableS432S0100000_46) {
        List<C2194581Ao1> listEmptyList;
        long j;
        MDMediaStruct mDMediaStruct;
        MDAweme aweme;
        Video video;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        PreloadService preloadService = (PreloadService) aCallableS432S0100000_46.l0;
        preloadService.getClass();
        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) preloadService.getService(InterfaceC2194801AoN.class);
        if (interfaceC2194751AoI != null && (interfaceC2195061AonLJIILIIL = interfaceC2194751AoI.LJIILIIL()) != null) {
            List<C2194581Ao1> listLIZIZ = interfaceC2195061AonLJIILIIL.LIZIZ();
            int currentIndex = interfaceC2195061AonLJIILIIL.getCurrentIndex() + 1;
            if (currentIndex >= listLIZIZ.size()) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                int size = currentIndex + 3;
                if (size > listLIZIZ.size()) {
                    size = listLIZIZ.size();
                }
                listEmptyList = listLIZIZ.subList(currentIndex, size);
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2194581Ao1) it.next()).getSongName());
            }
            PreloadService preloadService2 = (PreloadService) aCallableS432S0100000_46.l0;
            for (C2194581Ao1 c2194581Ao1 : listEmptyList) {
                if (c2194581Ao1.getMediaType() == MediaType.VIDEO) {
                    if ((c2194581Ao1 instanceof C2194521Anv) && (mDMediaStruct = ((C2194521Anv) c2194581Ao1).LIZ) != null && (aweme = mDMediaStruct.getAweme()) != null && (video = aweme.getVideo()) != null) {
                        j = video.cdnUrlExpired;
                    } else {
                        j = 0;
                    }
                    C2195981AqH c2195981AqH = (C2195981AqH) preloadService2.b.getValue();
                    if (c2195981AqH.LIZ == null) {
                        c2195981AqH.LIZ = new C20168213oz();
                    }
                    C20168213oz c20168213oz = c2195981AqH.LIZ;
                    if (c20168213oz != null) {
                        c20168213oz.LIZ(c2194581Ao1.getCreateTime(), j, c2194581Ao1.getPlayUrl());
                    }
                }
                C20264814Ax c20264814AxLJJJLL = preloadService2.LJJJLL();
                List<String> playUrl = c2194581Ao1.getPlayUrl();
                MediaQuality selectQuality = MediaQuality.AUDIO_DEFAULT;
                c20264814AxLJJJLL.getClass();
                Intrinsics.checkNotNullParameter(selectQuality, "selectQuality");
                ALambdaS314S0300000_40 aLambdaS314S0300000_40 = new ALambdaS314S0300000_40(c20264814AxLJJJLL, c2194581Ao1, selectQuality, 1);
                ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(c2194581Ao1, 101);
                ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(playUrl, (List<String>) 1070);
                C14B1 c14b1 = (C14B1) aLambdaS314S0300000_40.invoke();
                if (c14b1 == null || c14b1.LIZLLL <= 0) {
                    final PreloaderURLItem preloaderURLItem = new PreloaderURLItem((String) aLambdaS871S0100000_40.invoke(), (String) null, 819200L, (String[]) ((List) aLambdaS838S0100000_7.invoke()).toArray(new String[0]));
                    preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.13rG
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            Long lValueOf;
                            Long lValueOf2;
                            if (preLoaderItemCallBackInfo.getKey() == 2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preload -> success, key(");
                                sb.append(preloaderURLItem.getKey());
                                sb.append("), preloadSize(");
                                DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                                String str = null;
                                if (dataLoaderTaskProgressInfo != null) {
                                    lValueOf = Long.valueOf(dataLoaderTaskProgressInfo.mCacheSizeFromZero);
                                } else {
                                    lValueOf = null;
                                }
                                sb.append(C14B2.LIZJ(lValueOf));
                                sb.append("), mediaSize(");
                                DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo2 = preLoaderItemCallBackInfo.preloadDataInfo;
                                if (dataLoaderTaskProgressInfo2 != null) {
                                    lValueOf2 = Long.valueOf(dataLoaderTaskProgressInfo2.mMediaSize);
                                } else {
                                    lValueOf2 = null;
                                }
                                sb.append(C14B2.LIZJ(lValueOf2));
                                sb.append("), path(");
                                DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo3 = preLoaderItemCallBackInfo.preloadDataInfo;
                                if (dataLoaderTaskProgressInfo3 != null) {
                                    str = dataLoaderTaskProgressInfo3.mLocalFilePath;
                                }
                                sb.append(str);
                                sb.append(')');
                                Logger.i("Dsp.PreloadManager", StringBuilderCache.release(sb));
                            }
                        }
                    });
                    TTVideoEngine.addTask(preloaderURLItem);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS432S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
