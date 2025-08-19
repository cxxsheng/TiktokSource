package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.livesdk.gecko.offline.OfflineFactory;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Q4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668690Q4q {
    public static C670840QCx LIZ;

    static {
        final C668700Q4r c668700Q4r = new C668700Q4r();
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        C0Q57 c0q57 = new C0Q57(contextLJI);
        c0q57.LIZJ = "/dynamicconfigv2/multilink/";
        c0q57.LIZIZ = "dynamicconfigv2/multilink/";
        c0q57.LIZLLL = new C0QDA(C0Q6W.LLII().localCacheEnable(), C0Q6W.LLII().isEnableGeckoPreload(), C0Q6W.LLII().LIZ(), C0Q6W.LLII().LIZIZ(), C0Q6W.LLII().localAssetsEnable());
        c0q57.LJ = new C0QD0() { // from class: X.0QDl
            @Override // X.C0QD0
            public final C668700Q4r LIZJ() {
                return c668700Q4r;
            }

            @Override // X.C0QD0
            public final boolean LIZ(String keyName) {
                Intrinsics.checkNotNullParameter(keyName, "keyName");
                if (OfflineFactory.INSTANCE.getLottieFile(keyName) != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C0QD0
            public final void LIZIZ(String keyName, final InterfaceC670960QDj callback) {
                Intrinsics.checkNotNullParameter(keyName, "keyName");
                Intrinsics.checkNotNullParameter(callback, "callback");
                OfflineResourceClient.LiveOfflineResourceCallback liveOfflineResourceCallback = new OfflineResourceClient.LiveOfflineResourceCallback() { // from class: X.0QDk
                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onError(Throwable th) {
                        callback.onError(th);
                    }

                    @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveOfflineResourceCallback
                    public final void onSuccess(String str) {
                        callback.onSuccess(str);
                    }
                };
                String str = C670770QCq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C670770QCq.LIZ);
                sb.append(keyName);
                OfflineResourceClient.INSTANCE.loadAsyncGeckoAndCDN(StringBuilderCache.release(sb), liveOfflineResourceCallback);
            }
        };
        c0q57.LJFF = new C0Q5K() { // from class: X.0Q5A
            @Override // X.C0Q5K
            public final void LIZ(String subTag, String content, boolean z) {
                Intrinsics.checkNotNullParameter(subTag, "subTag");
                Intrinsics.checkNotNullParameter(content, "content");
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("8-14[");
                    sb.append(subTag);
                    sb.append("]: ");
                    sb.append(content);
                    ALogger.e("LayoutConfigV2", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("8-14[");
                sb2.append(subTag);
                sb2.append("]: ");
                sb2.append(content);
                ALogger.i("LayoutConfigV2", StringBuilderCache.release(sb2));
            }
        };
        LIZ = new C670840QCx(new C0Q58(c0q57));
    }

    public static boolean LJIIIIZZ(int i) {
        if (!((List) C0Q6W.LLLIIL.getValue(null, C0Q6W.LIZ[167])).contains(String.valueOf(i))) {
            return false;
        }
        return true;
    }

    public static Pair LIZJ(C0CCV c0ccv) {
        int iLJIIIIZZ;
        int iLJIIL;
        C0CCG c0ccg;
        C0CCP c0ccp;
        C0CCB c0ccb;
        C0CCF c0ccf;
        C0CCI c0cci;
        C0CCJ c0ccj;
        if ((c0ccv instanceof C0CCJ) && (c0ccj = (C0CCJ) c0ccv) != null) {
            iLJIIIIZZ = c0ccj.LIZIZ;
            iLJIIL = c0ccj.LIZJ;
        } else {
            iLJIIIIZZ = 0;
            iLJIIL = 0;
        }
        if ((c0ccv instanceof C0CCI) && (c0cci = (C0CCI) c0ccv) != null) {
            iLJIIIIZZ = c0cci.LIZIZ;
            iLJIIL = c0cci.LIZJ;
        }
        if ((c0ccv instanceof C0CCF) && (c0ccf = (C0CCF) c0ccv) != null) {
            iLJIIIIZZ = c0ccf.LIZIZ;
            iLJIIL = c0ccf.LIZJ;
        }
        if ((c0ccv instanceof C0CCB) && (c0ccb = (C0CCB) c0ccv) != null) {
            iLJIIIIZZ = c0ccb.LIZIZ.LJIIIIZZ();
            iLJIIL = c0ccb.LIZIZ.LJIIL();
            if (iLJIIL <= 0) {
                iLJIIL = LJ(c0ccb.LIZIZ.LJIILIIL());
            }
        }
        if ((c0ccv instanceof C0CCP) && (c0ccp = (C0CCP) c0ccv) != null) {
            iLJIIIIZZ = c0ccp.LIZIZ;
            iLJIIL = c0ccp.LIZJ;
        }
        if ((c0ccv instanceof C0CCG) && (c0ccg = (C0CCG) c0ccv) != null) {
            iLJIIIIZZ = c0ccg.LIZIZ;
            iLJIIL = c0ccg.LIZJ;
        }
        return new Pair(Integer.valueOf(iLJIIIIZZ), Integer.valueOf(iLJIIL));
    }

    public static int LJ(int i) {
        if (i != 15) {
            if (i != 16) {
                if (i != 20) {
                    if (i != 21) {
                        if (i != 23) {
                            if (i != 24) {
                                if (i == 30) {
                                    return 15;
                                }
                                if (i != 35) {
                                    switch (i) {
                                        case 8:
                                            return 8;
                                        case 9:
                                            return 5;
                                        case 10:
                                            return 1;
                                        case 11:
                                            return 2;
                                        case 12:
                                            return 6;
                                        case 13:
                                            return 3;
                                        default:
                                            if (C311630C3i.LIZLLL(Integer.valueOf(i))) {
                                                return 51;
                                            }
                                            return 0;
                                    }
                                }
                                return 16;
                            }
                            return 14;
                        }
                        return 13;
                    }
                    return 12;
                }
                return 11;
            }
            return 4;
        }
        return 7;
    }

    public static int LIZLLL(int i) {
        if (i != 21 && i != 22) {
            if (i != 51) {
                if (i != 61) {
                    if (i != 113) {
                        if (i != 1000) {
                            if (i != 102 && i != 103) {
                                switch (i) {
                                    case 1:
                                        return 10;
                                    case 2:
                                        return 11;
                                    case 3:
                                        return 13;
                                    case 4:
                                        return 16;
                                    case 5:
                                        return 9;
                                    case 6:
                                        return 12;
                                    case 7:
                                        return 15;
                                    case 8:
                                        return 8;
                                    default:
                                        switch (i) {
                                            case 11:
                                                return 20;
                                            case 12:
                                                return 21;
                                            case 13:
                                                return 23;
                                            case 14:
                                                return 24;
                                            case 15:
                                                return 30;
                                            case 16:
                                                return 35;
                                            default:
                                                switch (i) {
                                                    case 26:
                                                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                    case 28:
                                                    case 29:
                                                        return 3;
                                                    default:
                                                        switch (i) {
                                                            case 56:
                                                                return 31;
                                                            case 57:
                                                                return 32;
                                                            case 58:
                                                                return 33;
                                                        }
                                                }
                                        }
                                }
                            }
                            return 11;
                        }
                        return 3;
                    }
                    return 30;
                }
                if (KtvSettingHelper.LJIJ()) {
                    return 3;
                }
                return 0;
            }
            return 17;
        }
        return 3;
    }

    public static boolean LJIIIZ(int i, int i2) {
        if (i2 <= 0) {
            i2 = LJ(i);
        }
        return LJIIIIZZ(i2);
    }

    public static void LJIIJ(final C668770Q4y request, final InterfaceC668580Q4f listener) {
        C668750Q4w c668750Q4w;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (request.LJII.getFirst().intValue() == 0 || request.LJII.getSecond().intValue() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadLayoutConfigV2: absContainerWH invalid, absContainerWH = [");
            sb.append(request.LJII.getFirst().intValue());
            sb.append(", ");
            sb.append(request.LJII.getSecond().intValue());
            sb.append("], reason = ");
            sb.append(request.LJII.getThird());
            ALogger.e("LayoutConfigGeckoRes", StringBuilderCache.release(sb));
        }
        List<Integer> listLIZ = request.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        Boolean value = C0C5I.LIZ.getValue();
        int i = request.LIZ;
        if (i == 2) {
            int i2 = request.LJ;
            int i3 = request.LIZIZ;
            boolean z = request.LIZLLL;
            boolean z2 = request.LJFF;
            C0CD0 c0cd0 = request.LJI;
            Intrinsics.checkNotNull(value);
            c668750Q4w = new C668760Q4x(i, i2, i3, z, z2, c0cd0, value.booleanValue(), listLIZ, request.LJIIIZ, 128);
        } else if (request instanceof C0Q54) {
            int i4 = request.LIZIZ;
            boolean z3 = request.LIZLLL;
            List<Integer> list = ((C0Q54) request).LJIIJ;
            boolean z4 = request.LJFF;
            Intrinsics.checkNotNull(value);
            c668750Q4w = new C668750Q4w(i, i4, z3, list, z4, null, value.booleanValue(), listLIZ, request.LJIIIZ, 64);
        } else {
            int i5 = request.LIZIZ;
            boolean z5 = request.LIZLLL;
            boolean z6 = request.LJFF;
            Intrinsics.checkNotNull(value);
            c668750Q4w = new C668750Q4w(i, i5, z5, null, z6, null, value.booleanValue(), listLIZ, request.LJIIIZ, 64);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C670840QCx c670840QCx = LIZ;
        if (c670840QCx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newLayoutConfigManager");
            c670840QCx = null;
        }
        final List<Integer> list2 = listLIZ;
        c670840QCx.LIZ(c668750Q4w, new InterfaceC670790QCs() { // from class: X.0Q4t
            @Override // X.InterfaceC670790QCs
            public final void LIZIZ(C668750Q4w localRequest) throws JSONException {
                Intrinsics.checkNotNullParameter(localRequest, "localRequest");
                listener.LIZ(request);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C670840QCx c670840QCx2 = C668690Q4q.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C668770Q4y c668770Q4y = request;
                String string = localRequest.LJ().LIZ.toString();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJIIJ(101, jCurrentTimeMillis2, c668770Q4y, string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load failed, traceInfo = ");
                sb2.append((Object) localRequest.LJ().LIZ);
                ALogger.i("LayoutConfigGeckoRes", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC670790QCs
            public final void LIZ(C668750Q4w localRequest, C0Q5C localResponse) throws JSONException {
                Intrinsics.checkNotNullParameter(localRequest, "localRequest");
                Intrinsics.checkNotNullParameter(localResponse, "localResponse");
                LinkWindowLayoutConfig linkWindowLayoutConfigLIZ = C668660Q4n.LIZ(localResponse.LIZ);
                linkWindowLayoutConfigLIZ.LJIIL = localRequest.LJIIIIZZ();
                linkWindowLayoutConfigLIZ.LJIILLIIL = list2;
                if (request.LJII.getFirst().intValue() > 0 && request.LJII.getSecond().intValue() > 0) {
                    C670840QCx c670840QCx2 = C668690Q4q.LIZ;
                    linkWindowLayoutConfigLIZ.LJIILL = C668690Q4q.LIZIZ(localResponse.LIZ, request.LJII, new Pair(0, 0));
                }
                listener.LIZIZ(request, new C304500Bpt(linkWindowLayoutConfigLIZ, localResponse.LIZIZ.name()));
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C670840QCx c670840QCx3 = C668690Q4q.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C668770Q4y c668770Q4y = request;
                String string = localRequest.LJ().LIZ.toString();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJIIJ(100, jCurrentTimeMillis2, c668770Q4y, string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load success, traceInfo = ");
                sb2.append((Object) localRequest.LJ().LIZ);
                ALogger.i("LayoutConfigGeckoRes", StringBuilderCache.release(sb2));
            }
        });
    }

    public static int LJII(int i, int i2, boolean z) {
        if (C0BP5.LIZ(Integer.valueOf(i), Integer.valueOf(i2))) {
            if (!z && OrientationUtils.LJIIL()) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static C667060PzJ LIZ(LinkWindowLayoutConfig layoutConfig, Triple absContainerWHAndReason, Pair livePlayerVideoSize) {
        int iLJ;
        int iLIZIZ;
        ArrayList arrayList;
        double dLIZLLL;
        int iLIZJ;
        int iLJFF;
        int iLIZLLL;
        String strLIZJ;
        int iLIZJ2;
        int iLJ2;
        int iLIZLLL2;
        int iLIZIZ2;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(absContainerWHAndReason, "absContainerWHAndReason");
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        LayoutConfigModel layoutConfigModel = new LayoutConfigModel();
        layoutConfigModel.LJJIFFI(layoutConfig.LJIIJ());
        layoutConfigModel.LJJIIZI(layoutConfig.LJIJJ());
        layoutConfigModel.LJIJJLI(layoutConfig.LJI());
        layoutConfigModel.LJIL(layoutConfig.LJII());
        layoutConfigModel.LJJIIJZLJL(layoutConfig.LJIILJJIL());
        layoutConfigModel.LJJIIJ(layoutConfig.LJIILIIL());
        layoutConfigModel.LJJIII(layoutConfig.LJIIL());
        layoutConfigModel.LJIIZILJ();
        C668670Q4o c668670Q4oLIZLLL = layoutConfig.LIZLLL();
        if (c668670Q4oLIZLLL != null) {
            iLJ = c668670Q4oLIZLLL.LJ();
        } else {
            iLJ = 1;
        }
        layoutConfigModel.LJJI(iLJ);
        C668670Q4o c668670Q4oLIZLLL2 = layoutConfig.LIZLLL();
        if (c668670Q4oLIZLLL2 != null) {
            iLIZIZ = c668670Q4oLIZLLL2.LIZIZ();
        } else {
            iLIZIZ = 8;
        }
        layoutConfigModel.LJIJ(iLIZIZ);
        layoutConfigModel.LJJIIZ(new C668780Q4z());
        C668780Q4z c668780Q4zLJIILL = layoutConfigModel.LJIILL();
        int iLIZIZ3 = 0;
        if (c668780Q4zLJIILL != null) {
            C668630Q4k c668630Q4kLJIJI = layoutConfig.LJIJI();
            if (c668630Q4kLJIJI != null) {
                iLIZJ2 = c668630Q4kLJIJI.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            c668780Q4zLJIILL.LJI(iLIZJ2);
            C668630Q4k c668630Q4kLJIJI2 = layoutConfig.LJIJI();
            if (c668630Q4kLJIJI2 != null) {
                iLJ2 = c668630Q4kLJIJI2.LJ();
            } else {
                iLJ2 = 0;
            }
            c668780Q4zLJIILL.LJIIIIZZ(iLJ2);
            C668630Q4k c668630Q4kLJIJI3 = layoutConfig.LJIJI();
            if (c668630Q4kLJIJI3 != null) {
                iLIZLLL2 = c668630Q4kLJIJI3.LIZLLL();
            } else {
                iLIZLLL2 = 0;
            }
            c668780Q4zLJIILL.LJII(iLIZLLL2);
            C668630Q4k c668630Q4kLJIJI4 = layoutConfig.LJIJI();
            if (c668630Q4kLJIJI4 != null) {
                iLIZIZ2 = c668630Q4kLJIJI4.LIZIZ();
            } else {
                iLIZIZ2 = 0;
            }
            c668780Q4zLJIILL.LJFF(iLIZIZ2);
        }
        layoutConfigModel.LJIJI(new C0Q51());
        C0Q51 c0q51LJ = layoutConfigModel.LJ();
        if (c0q51LJ != null) {
            C668670Q4o c668670Q4oLIZLLL3 = layoutConfig.LIZLLL();
            if (c668670Q4oLIZLLL3 != null) {
                iLJFF = c668670Q4oLIZLLL3.LJFF();
            } else {
                iLJFF = 0;
            }
            c0q51LJ.LJI(iLJFF);
            C668670Q4o c668670Q4oLIZLLL4 = layoutConfig.LIZLLL();
            if (c668670Q4oLIZLLL4 != null) {
                iLIZLLL = c668670Q4oLIZLLL4.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            c0q51LJ.LJFF(iLIZLLL);
            C668670Q4o c668670Q4oLIZLLL5 = layoutConfig.LIZLLL();
            if (c668670Q4oLIZLLL5 == null || (strLIZJ = c668670Q4oLIZLLL5.LIZJ()) == null) {
                strLIZJ = "#322542";
            }
            c0q51LJ.LJ(strLIZJ);
        }
        layoutConfigModel.LJIJJ(new C0Q50());
        C0Q50 c0q50LJFF = layoutConfigModel.LJFF();
        if (c0q50LJFF != null) {
            C668650Q4m c668650Q4mLJ = layoutConfig.LJ();
            double dLJ = 0.0d;
            if (c668650Q4mLJ != null) {
                dLIZLLL = c668650Q4mLJ.LIZLLL();
            } else {
                dLIZLLL = 0.0d;
            }
            c0q50LJFF.LJII(dLIZLLL);
            C668650Q4m c668650Q4mLJ2 = layoutConfig.LJ();
            if (c668650Q4mLJ2 != null) {
                dLJ = c668650Q4mLJ2.LJ();
            }
            c0q50LJFF.LJIIIIZZ(dLJ);
            C668650Q4m c668650Q4mLJ3 = layoutConfig.LJ();
            if (c668650Q4mLJ3 != null) {
                iLIZJ = c668650Q4mLJ3.LIZJ();
            } else {
                iLIZJ = 0;
            }
            c0q50LJFF.LJI(iLIZJ);
            C668650Q4m c668650Q4mLJ4 = layoutConfig.LJ();
            if (c668650Q4mLJ4 != null) {
                iLIZIZ3 = c668650Q4mLJ4.LIZIZ();
            }
            c0q50LJFF.LJFF(iLIZIZ3);
        }
        List<C666830Pyw> listLJIIIIZZ = layoutConfig.LJIIIIZZ();
        ArrayList arrayList2 = null;
        if (listLJIIIIZZ != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            for (C666830Pyw c666830Pyw : listLJIIIIZZ) {
                C668730Q4u c668730Q4u = new C668730Q4u();
                c668730Q4u.LJIIL(c666830Pyw.LJFF());
                c668730Q4u.LJIIIIZZ(c666830Pyw.getPosition());
                c668730Q4u.LJIIJ(c666830Pyw.LIZLLL());
                c668730Q4u.LJIIJJI(c666830Pyw.LJ());
                c668730Q4u.LJIIIZ(c666830Pyw.LIZJ());
                c668730Q4u.LJII(c666830Pyw.LIZIZ());
                arrayList.add(c668730Q4u);
            }
        } else {
            arrayList = null;
        }
        layoutConfigModel.LJJ(arrayList);
        List<C668640Q4l> listLJIIJJI = layoutConfig.LJIIJJI();
        if (listLJIIJJI != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
            for (C668640Q4l c668640Q4l : listLJIIJJI) {
                C668680Q4p c668680Q4p = new C668680Q4p();
                c668680Q4p.LJIIL(c668640Q4l.LJI());
                c668680Q4p.LJIIIIZZ(c668640Q4l.LIZJ());
                c668680Q4p.LJIIJ(c668640Q4l.LJ());
                c668680Q4p.LJIIJJI(c668640Q4l.LJFF());
                c668680Q4p.LJIIIZ(c668640Q4l.LIZLLL());
                c668680Q4p.LJII(c668640Q4l.LIZIZ());
                arrayList2.add(c668680Q4p);
            }
        }
        layoutConfigModel.LJJII(arrayList2);
        return LIZIZ(layoutConfigModel, absContainerWHAndReason, livePlayerVideoSize);
    }

    public static C667060PzJ LIZIZ(LayoutConfigModel layoutConfigModel, Triple triple, Pair pair) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        C0Q56 c0q56;
        C0Q53 c0q53;
        C0Q53 c0q532;
        int i;
        int i2;
        C0Q56 c0q562;
        C0Q51 c0q51LJ;
        if (((Number) triple.getFirst()).intValue() != 0) {
            ((Number) triple.getSecond()).intValue();
        }
        C0Q51 c0q51LJ2 = layoutConfigModel.LJ();
        if (c0q51LJ2 != null && c0q51LJ2.LIZLLL() == 360 && (c0q51LJ = layoutConfigModel.LJ()) != null && c0q51LJ.LIZJ() == 640) {
            z = true;
        } else {
            z = false;
        }
        C670840QCx c670840QCx = null;
        boolean zAreEqual = Intrinsics.areEqual(((HashMap) C0Q6W.t0.getValue(null, C0Q6W.LIZ[303])).get(String.valueOf(((Number) pair.getSecond()).intValue())), String.valueOf(((Number) pair.getFirst()).intValue()));
        if (z && zAreEqual && C0Q6W.LLIIIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C670840QCx c670840QCx2 = LIZ;
        if (c670840QCx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newLayoutConfigManager");
        } else {
            c670840QCx = c670840QCx2;
        }
        Triple triple2 = new Triple(Boolean.valueOf(z2), pair.getFirst(), pair.getSecond());
        if (layoutConfigModel.LJIILLIIL() == 30) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0Q52 c0q52 = new C0Q52(triple2, z3);
        c670840QCx.getClass();
        int iLIZIZ = layoutConfigModel.LIZIZ();
        int iLJIIIZ = layoutConfigModel.LJIIIZ();
        int iLIZLLL = layoutConfigModel.LIZLLL();
        C668780Q4z c668780Q4zLJIILL = layoutConfigModel.LJIILL();
        c668780Q4zLJIILL.getClass();
        C0Q51 c0q51LJ3 = layoutConfigModel.LJ();
        c0q51LJ3.getClass();
        C0Q50 c0q50LJFF = layoutConfigModel.LJFF();
        c0q50LJFF.getClass();
        List<C668730Q4u> listLJIIIIZZ = layoutConfigModel.LJIIIIZZ();
        listLJIIIIZZ.getClass();
        C668710Q4s c668710Q4s = new C668710Q4s(triple, iLIZIZ, iLJIIIZ, iLIZLLL, c668780Q4zLJIILL, c0q51LJ3, c0q50LJFF, listLJIIIIZZ, c670840QCx.LIZ.LJ, c0q52);
        Pair pair2 = new Pair(c668710Q4s.LIZ.getFirst(), c668710Q4s.LIZ.getSecond());
        C0Q5K c0q5k = c668710Q4s.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call calculate, adjustBase = ");
        sb.append(c668710Q4s.LIZIZ);
        sb.append(", scale = ");
        sb.append(c668710Q4s.LIZJ);
        sb.append(", align = ");
        sb.append(c668710Q4s.LIZLLL);
        sb.append(", absContainerWHAndReason[");
        sb.append(c668710Q4s.LIZ);
        sb.append(']');
        c0q5k.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb), false);
        if (c668710Q4s.LIZIZ == 0) {
            C0Q53 c0q53LJ = c668710Q4s.LJ(c668710Q4s.LIZJ(pair2), c668710Q4s.LJ);
            float fLIZJ = c668710Q4s.LJI.LIZJ() / c668710Q4s.LJI.LIZIZ();
            int i3 = c668710Q4s.LIZJ;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        c0q562 = C668710Q4s.LIZ(c0q53LJ, fLIZJ);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("invalid scale = ");
                        sb2.append(c668710Q4s.LIZJ);
                        throw new Exception(StringBuilderCache.release(sb2));
                    }
                } else {
                    c0q562 = C668710Q4s.LIZIZ(c0q53LJ, fLIZJ);
                }
            } else {
                C0Q56 c0q563 = c0q53LJ.LIZIZ;
                c0q562 = new C0Q56(c0q563.LIZ, c0q563.LIZIZ);
            }
            C0Q55 c0q55LIZLLL = c668710Q4s.LIZLLL(c0q562, c0q53LJ);
            c668710Q4s.LJIIIIZZ.LIZ("DefaultLayoutConfigCalculatorV2", "call calculateContent, \n传入参数：absContainerWHAndReason[" + ((Number) pair2.getFirst()).intValue() + ", " + ((Number) pair2.getSecond()).intValue() + ", " + c668710Q4s.LIZ.getThird() + "], configParams=" + c668710Q4s.LJIIIZ + ", uiMarginParams[" + c668710Q4s.LJ.LIZJ() + ", " + c668710Q4s.LJ.LJ() + ", " + c668710Q4s.LJ.LIZLLL() + ", " + c668710Q4s.LJ.LIZIZ() + "], \n过程参数：virUIContainer = " + c0q53LJ + ", contentRadioWH = " + fLIZJ + ", contentVirSize[" + c0q562.LIZ + ", " + c0q562.LIZIZ + "], \n结果参数：contentVirPosition = " + c0q55LIZLLL + ", contentVirSize = " + c0q562, false);
            c0q532 = new C0Q53(c0q55LIZLLL, c0q562);
            C0Q56 c0q564 = c0q532.LIZIZ;
            int i4 = c0q564.LIZ;
            int i5 = c0q564.LIZIZ;
            C0Q55 c0q55 = c0q532.LIZ;
            int i6 = c0q55.LIZ;
            int i7 = c0q55.LIZIZ;
            float fLIZJ2 = ((float) c668710Q4s.LJI.LIZJ()) / ((float) c668710Q4s.LJFF.LIZLLL());
            if (fLIZJ2 > 0.0f) {
                i4 = (int) (c0q532.LIZIZ.LIZ / fLIZJ2);
            }
            float fLIZIZ = c668710Q4s.LJI.LIZIZ() / c668710Q4s.LJFF.LIZJ();
            if (fLIZIZ > 0.0f) {
                i5 = (int) (c0q532.LIZIZ.LIZIZ / fLIZIZ);
            }
            float fLIZLLL = ((float) c668710Q4s.LJI.LIZLLL()) / c668710Q4s.LJFF.LIZLLL();
            if (fLIZLLL > 0.0f) {
                i6 = c0q532.LIZ.LIZ - ((int) (i4 * fLIZLLL));
            }
            float fLJ = ((float) c668710Q4s.LJI.LJ()) / c668710Q4s.LJFF.LIZJ();
            if (fLJ > 0.0f) {
                i7 = c0q532.LIZ.LIZIZ - ((int) (i5 * fLJ));
            }
            C0Q5K c0q5k2 = c668710Q4s.LJIIIIZZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mapCanvasWithContent canvasResult[");
            sb3.append(i6);
            sb3.append(", ");
            sb3.append(i7);
            sb3.append(", ");
            sb3.append(i4);
            sb3.append(", ");
            sb3.append(i5);
            sb3.append("], ratio[");
            sb3.append(fLIZLLL);
            sb3.append(", ");
            sb3.append(fLJ);
            sb3.append(", ");
            sb3.append(fLIZJ2);
            sb3.append(", ");
            sb3.append(fLIZIZ);
            sb3.append(']');
            c0q5k2.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb3), false);
            c0q53 = new C0Q53(new C0Q55(i6, i7), new C0Q56(i4, i5));
        } else {
            C0Q53 c0q53LJ2 = c668710Q4s.LJ(c668710Q4s.LIZJ(pair2), c668710Q4s.LJ);
            float fLIZLLL2 = c668710Q4s.LJFF.LIZLLL() / c668710Q4s.LJFF.LIZJ();
            int i8 = c668710Q4s.LIZJ;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        c0q56 = C668710Q4s.LIZ(c0q53LJ2, fLIZLLL2);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("invalid scale = ");
                        sb4.append(c668710Q4s.LIZJ);
                        throw new Exception(StringBuilderCache.release(sb4));
                    }
                } else {
                    c0q56 = C668710Q4s.LIZIZ(c0q53LJ2, fLIZLLL2);
                }
            } else {
                C0Q56 c0q565 = c0q53LJ2.LIZIZ;
                c0q56 = new C0Q56(c0q565.LIZ, c0q565.LIZIZ);
            }
            c0q53 = new C0Q53(c668710Q4s.LIZLLL(c0q56, c0q53LJ2), c0q56);
            C0Q56 c0q566 = c0q53.LIZIZ;
            int i9 = c0q566.LIZ;
            int i10 = c0q566.LIZIZ;
            C0Q55 c0q552 = c0q53.LIZ;
            int i11 = c0q552.LIZ;
            int i12 = c0q552.LIZIZ;
            float fLIZJ3 = c668710Q4s.LJI.LIZJ() / c668710Q4s.LJFF.LIZLLL();
            if (fLIZJ3 > 0.0f) {
                i9 = (int) (c0q53.LIZIZ.LIZ * fLIZJ3);
            }
            float fLIZIZ2 = c668710Q4s.LJI.LIZIZ() / c668710Q4s.LJFF.LIZJ();
            if (fLIZIZ2 > 0.0f) {
                i10 = (int) (c0q53.LIZIZ.LIZIZ * fLIZIZ2);
            }
            float fLIZLLL3 = ((float) c668710Q4s.LJI.LIZLLL()) / c668710Q4s.LJFF.LIZLLL();
            if (fLIZLLL3 > 0.0f) {
                i11 = (int) (c0q53.LIZIZ.LIZ * fLIZLLL3);
            }
            float fLJ2 = ((float) c668710Q4s.LJI.LJ()) / c668710Q4s.LJFF.LIZJ();
            if (fLJ2 > 0.0f) {
                i12 = (int) (c0q53.LIZIZ.LIZIZ * fLJ2);
            }
            c0q532 = new C0Q53(new C0Q55(i11, i12), new C0Q56(i9, i10));
        }
        C0Q55 c0q553 = c0q53.LIZ;
        int i13 = c0q553.LIZ;
        int i14 = c0q553.LIZIZ;
        C0Q56 c0q567 = c0q53.LIZIZ;
        C0Q59 c0q59 = new C0Q59(i13, i14, c0q567.LIZ, c0q567.LIZIZ);
        C0Q55 c0q554 = c0q532.LIZ;
        int i15 = c0q554.LIZ;
        int i16 = c0q554.LIZIZ;
        C0Q56 c0q568 = c0q532.LIZIZ;
        C0CFS c0cfs = new C0CFS(i15, i16, c0q568.LIZ, c0q568.LIZIZ);
        List<C668730Q4u> list = c668710Q4s.LJII;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C668730Q4u c668730Q4u : list) {
            C0Q55 c0q555 = c0q532.LIZ;
            int i17 = c0q555.LIZ;
            if (i17 >= 0) {
                i17 = 0;
            }
            int i18 = c0q555.LIZIZ;
            if (i18 >= 0) {
                i18 = 0;
            }
            float fLJ3 = ((float) c668730Q4u.LJ()) / c668710Q4s.LJI.LIZJ();
            if (fLJ3 > 0.0f) {
                i17 += (int) (fLJ3 * c0q532.LIZIZ.LIZ);
            }
            float fLJFF = ((float) c668730Q4u.LJFF()) / c668710Q4s.LJI.LIZIZ();
            if (fLJFF > 0.0f) {
                i18 += (int) (fLJFF * c0q532.LIZIZ.LIZIZ);
            }
            float fLIZLLL4 = ((float) c668730Q4u.LIZLLL()) / c668710Q4s.LJI.LIZJ();
            if (fLIZLLL4 > 0.0f) {
                i = (int) (fLIZLLL4 * c0q532.LIZIZ.LIZ);
                if (i17 < 0) {
                    i += i17;
                    i17 = 0;
                }
            } else {
                i = 0;
            }
            float fLIZIZ3 = ((float) c668730Q4u.LIZIZ()) / c668710Q4s.LJI.LIZIZ();
            if (fLIZIZ3 > 0.0f) {
                i2 = (int) (fLIZIZ3 * c0q532.LIZIZ.LIZIZ);
                if (i18 < 0) {
                    i2 += i18;
                    i18 = 0;
                }
            } else {
                i2 = 0;
            }
            arrayList.add(new C664340Puv(c668730Q4u.LIZJ(), c668730Q4u.LJI(), i17, i18, i, i2));
        }
        C0Q5K c0q5k3 = c668710Q4s.LJIIIIZZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("call calculate, seatItemResultList = ");
        sb5.append(arrayList);
        c0q5k3.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb5), false);
        C667060PzJ c667060PzJ = new C667060PzJ(c668710Q4s.LIZ, c0q59, c0cfs, arrayList);
        boolean zBooleanValue = c668710Q4s.LJIIIZ.LIZIZ.getFirst().booleanValue();
        int iIntValue = c668710Q4s.LJIIIZ.LIZIZ.getSecond().intValue();
        int iIntValue2 = c668710Q4s.LJIIIZ.LIZIZ.getThird().intValue();
        if (zBooleanValue && iIntValue != 0 && iIntValue2 != 0) {
            float f = iIntValue;
            float f2 = iIntValue2;
            if (f / f2 != c668710Q4s.LJFF.LIZLLL() / c668710Q4s.LJFF.LIZJ()) {
                float fLIZJ4 = (f2 / f) / (c668710Q4s.LJFF.LIZJ() / c668710Q4s.LJFF.LIZLLL());
                C0Q5K c0q5k4 = c668710Q4s.LJIIIIZZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("call adjustForLivePlayerVideoSize, videoSize[");
                sb6.append(iIntValue);
                sb6.append(", ");
                sb6.append(iIntValue2);
                sb6.append("], configCanvasSize[");
                sb6.append(c668710Q4s.LJFF.LIZLLL());
                sb6.append(", ");
                sb6.append(c668710Q4s.LJFF.LIZJ());
                sb6.append("], radio = ");
                sb6.append(fLIZJ4);
                c0q5k4.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb6), false);
                C0Q5K c0q5k5 = c668710Q4s.LJIIIIZZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("modify before, result = ");
                sb7.append(c667060PzJ);
                c0q5k5.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb7), true);
                C0CFS c0cfs2 = c667060PzJ.LIZJ;
                c0cfs2.LIZIZ = (int) (c0cfs2.LIZIZ * fLIZJ4);
                c0cfs2.LIZLLL = (int) (c0cfs2.LIZLLL * fLIZJ4);
                C0Q59 c0q592 = c667060PzJ.LIZIZ;
                c0q592.LIZIZ = (int) (c0q592.LIZIZ * fLIZJ4);
                c0q592.LIZLLL = (int) (c0q592.LIZLLL * fLIZJ4);
                for (C664340Puv c664340Puv : c667060PzJ.LIZLLL) {
                    c664340Puv.LIZLLL = (int) (c664340Puv.LIZLLL * fLIZJ4);
                    c664340Puv.LJFF = (int) (c664340Puv.LJFF * fLIZJ4);
                }
                C0Q5K c0q5k6 = c668710Q4s.LJIIIIZZ;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("modify after, result = ");
                sb8.append(c667060PzJ);
                c0q5k6.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb8), true);
            }
        }
        if (c668710Q4s.LJIIIZ.LIZJ) {
            int i19 = c667060PzJ.LIZJ.LIZLLL;
            int i20 = c668710Q4s.LJ(c668710Q4s.LIZJ(pair2), c668710Q4s.LJ).LIZIZ.LIZIZ;
            float f3 = i20 / i19;
            C0Q5K c0q5k7 = c668710Q4s.LJIIIIZZ;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("adjustForScaleFitHeightFull, currentContentHeight=");
            sb9.append(i19);
            sb9.append(", targetContentHeight=");
            sb9.append(i20);
            sb9.append(", radio=");
            sb9.append(f3);
            c0q5k7.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb9), true);
            C0Q5K c0q5k8 = c668710Q4s.LJIIIIZZ;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("modify before, result = ");
            sb10.append(c667060PzJ);
            c0q5k8.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb10), true);
            c667060PzJ.LIZJ.LIZLLL = i20;
            for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.withIndex(c667060PzJ.LIZLLL))) {
                int index = indexedValue.getIndex();
                C664340Puv c664340Puv2 = (C664340Puv) indexedValue.getValue();
                float f4 = c664340Puv2.LJ;
                float f5 = c664340Puv2.LJFF;
                float f6 = c664340Puv2.LIZJ;
                float f7 = c664340Puv2.LIZLLL;
                if (index != 0) {
                    int i21 = (int) (f4 * f3);
                    int i22 = (int) (f5 * f3);
                    int i23 = (int) (f6 - (i21 - f4));
                    int i24 = (int) (f7 * f3);
                    c664340Puv2.LJ = i21;
                    c664340Puv2.LJFF = i22;
                    c664340Puv2.LIZJ = i23;
                    c664340Puv2.LIZLLL = i24;
                    C0Q5K c0q5k9 = c668710Q4s.LJIIIIZZ;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("modify region#");
                    sb11.append(index);
                    sb11.append(", before [");
                    sb11.append(f6);
                    sb11.append(", ");
                    sb11.append(f7);
                    sb11.append(", ");
                    sb11.append(f4);
                    sb11.append(", ");
                    sb11.append(f5);
                    sb11.append("], after [");
                    sb11.append(i23);
                    sb11.append(", ");
                    sb11.append(i24);
                    sb11.append(", ");
                    sb11.append(i21);
                    sb11.append(", ");
                    sb11.append(i22);
                    sb11.append(']');
                    c0q5k9.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb11), true);
                }
            }
            C0Q5K c0q5k10 = c668710Q4s.LJIIIIZZ;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("modify after, result = ");
            sb12.append(c667060PzJ);
            c0q5k10.LIZ("DefaultLayoutConfigCalculatorV2", StringBuilderCache.release(sb12), true);
        }
        List<String> list2 = C665940PxV.LIZ;
        int iLIZ = C665940PxV.LIZ(layoutConfigModel.LJIILLIIL()) * 2;
        List<C664340Puv> list3 = c667060PzJ.LIZLLL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (C664340Puv c664340Puv3 : list3) {
            c664340Puv3.LJ -= iLIZ;
            c664340Puv3.LJFF -= iLIZ;
            arrayList2.add(Unit.INSTANCE);
        }
        return c667060PzJ;
    }

    public static void LJFF(int i, final C0Q5E listener, C0CD0 c0cd0, final ClientUIInfo clientUIInfo, Long l, final Pair livePlayerVideoSize, final Triple adjustWHAndReason, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(adjustWHAndReason, "adjustWHAndReason");
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Boolean value = C0C5I.LIZ.getValue();
        C670840QCx c670840QCx = LIZ;
        List<Integer> uiFeatureList = null;
        if (c670840QCx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("newLayoutConfigManager");
            c670840QCx = null;
        }
        Intrinsics.checkNotNull(value);
        boolean zBooleanValue = value.booleanValue();
        if (clientUIInfo != null) {
            uiFeatureList = clientUIInfo.getUiFeatureList();
        }
        c670840QCx.LIZ(new C668760Q4x(2, i, 0, z, false, c0cd0, zBooleanValue, uiFeatureList, l, 180), new InterfaceC670790QCs() { // from class: X.0Q4v
            @Override // X.InterfaceC670790QCs
            public final void LIZIZ(C668750Q4w request) {
                Intrinsics.checkNotNullParameter(request, "request");
                listener.onFailed();
            }

            @Override // X.InterfaceC670790QCs
            public final void LIZ(C668750Q4w localRequest, C0Q5C localResponse) {
                List<Integer> uiFeatureList2;
                Intrinsics.checkNotNullParameter(localRequest, "localRequest");
                Intrinsics.checkNotNullParameter(localResponse, "localResponse");
                LinkWindowLayoutConfig linkWindowLayoutConfigLIZ = C668660Q4n.LIZ(localResponse.LIZ);
                C670840QCx c670840QCx2 = C668690Q4q.LIZ;
                linkWindowLayoutConfigLIZ.LJIILL = C668690Q4q.LIZIZ(localResponse.LIZ, adjustWHAndReason, livePlayerVideoSize);
                ClientUIInfo clientUIInfo2 = clientUIInfo;
                if (clientUIInfo2 != null) {
                    uiFeatureList2 = clientUIInfo2.getUiFeatureList();
                } else {
                    uiFeatureList2 = null;
                }
                linkWindowLayoutConfigLIZ.LJIILLIIL = uiFeatureList2;
                listener.LIZ(linkWindowLayoutConfigLIZ);
            }
        });
    }
}
