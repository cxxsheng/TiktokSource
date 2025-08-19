package X;

import Y.AConsumerS124S0100000_37;
import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S0301000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901110zSk {
    public static final C1901110zSk LIZ = new C1901110zSk();

    public static List LIZ(int i, List list, boolean z) {
        List mutableList;
        AVMusic aVMusic;
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        List mutableList2 = null;
        if (aVMusic2 == null) {
            if (C676810QZw.LIZ(list)) {
                return null;
            }
            List listLIZJ = LIZJ(i, list, z);
            if (listLIZJ != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
            } else {
                mutableList = null;
            }
            Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
            MusicRecommendControl.MusicSource musicSource = MusicRecommendControl.MusicSource.AI;
            if (mutableList != null) {
                aVMusic = (AVMusic) mutableList.get(0);
            } else {
                aVMusic = null;
            }
            MusicRecommendControl.LIZLLL(musicSource, aVMusic, null);
            return mutableList;
        }
        C1900810zSG.LJIIIIZZ(aVMusic2);
        if (C676810QZw.LIZ(list)) {
            mutableList2 = new ArrayList();
        } else {
            Intrinsics.checkNotNull(list);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                AVMusic aVMusic3 = (AVMusic) it.next();
                if (aVMusic3.getId() == aVMusic2.getId()) {
                    list.remove(aVMusic3);
                    break;
                }
            }
            List listLIZJ2 = LIZJ(i, list, z);
            if (listLIZJ2 != null) {
                mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ2);
            }
        }
        Intrinsics.checkNotNull(mutableList2);
        mutableList2.add(0, aVMusic2);
        return mutableList2;
    }

    public static List LIZJ(int i, List list, boolean z) {
        int i2;
        int minSeg;
        int maxSeg;
        if (!C676810QZw.LIZ(list)) {
            Intrinsics.checkNotNull(list);
            if (list.size() > 20) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    i2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    AVMusic aVMusic = (AVMusic) it.next();
                    if (z) {
                        if (aVMusic.getStickPointMusicAlg() == null) {
                            minSeg = 0;
                        } else {
                            minSeg = aVMusic.getStickPointMusicAlg().getMinSeg();
                        }
                        if (aVMusic.getStickPointMusicAlg() == null) {
                            maxSeg = 0;
                        } else {
                            maxSeg = aVMusic.getStickPointMusicAlg().getMaxSeg();
                            if (maxSeg <= 0) {
                            }
                            if (minSeg > i && i <= maxSeg) {
                                arrayList.add(aVMusic);
                            }
                        }
                        if (minSeg <= 0) {
                            arrayList.add(aVMusic);
                        } else if (minSeg > i) {
                        }
                    } else {
                        arrayList.add(aVMusic);
                    }
                }
                if (arrayList.size() <= 20) {
                    return arrayList;
                }
                ArrayList arrayList2 = new ArrayList(20);
                do {
                    arrayList2.add(arrayList.get(i2));
                    i2++;
                } while (i2 < 20);
                return arrayList2;
            }
        }
        return list;
    }

    public static void LIZIZ(final Context context, final int i, List videosInfo, final InterfaceC1901150zSo interfaceC1901150zSo, final int i2, final boolean z) {
        Intrinsics.checkNotNullParameter(videosInfo, "videosInfo");
        C1901160zSp c1901160zSp = C1901160zSp.LJI;
        c1901160zSp.LIZJ = System.currentTimeMillis();
        c1901160zSp.LIZLLL = 0L;
        if (context != null && !NetworkUtils.isNetworkAvailable(context)) {
            interfaceC1901150zSo.LIZIZ();
        } else {
            CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
            C1879590yu2.LJ(new IFoundationAVService.IFetchResourcesListener() { // from class: X.0zSm
                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onFailed(Exception exc) {
                    InterfaceC1901150zSo interfaceC1901150zSo2 = interfaceC1901150zSo;
                    if (interfaceC1901150zSo2 != null) {
                        interfaceC1901150zSo2.LIZIZ();
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onSuccess(String[] requirements) {
                    List<AVMusic> list;
                    String str;
                    String str2;
                    AVMusic aVMusic;
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    InterfaceC1901150zSo interfaceC1901150zSo2 = interfaceC1901150zSo;
                    if (interfaceC1901150zSo2 != null) {
                        interfaceC1901150zSo2.LJFF();
                    }
                    C1901160zSp c1901160zSp2 = C1901160zSp.LJI;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c1901160zSp2.LIZLLL = jCurrentTimeMillis;
                    c1901160zSp2.LJ = jCurrentTimeMillis - c1901160zSp2.LIZJ;
                    Context context2 = context;
                    int i3 = i;
                    InterfaceC1901150zSo interfaceC1901150zSo3 = interfaceC1901150zSo;
                    int i4 = i2;
                    boolean z2 = z;
                    if (z2 && context2 != null && !NetworkUtils.isNetworkAvailable(context2)) {
                        if (interfaceC1901150zSo3 != null) {
                            interfaceC1901150zSo3.LJII();
                            return;
                        }
                        return;
                    }
                    AVMusic aVMusic2 = null;
                    if (z2 && (list = c1901160zSp2.LIZ) != null && !list.isEmpty() && i4 == 0) {
                        if (C701690RXo.LJ().LIZ != null) {
                            AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
                            if (aVMusic3 != null) {
                                str = aVMusic3.mid;
                            } else {
                                str = null;
                            }
                            List<AVMusic> list2 = c1901160zSp2.LIZ;
                            if (list2 != null && (aVMusic = list2.get(0)) != null) {
                                str2 = aVMusic.mid;
                            } else {
                                str2 = null;
                            }
                            if (!Intrinsics.areEqual(str, str2)) {
                                c1901160zSp2.LIZ = C1901110zSk.LIZ(i3, c1901160zSp2.LIZ, true);
                                c1901160zSp2.LIZIZ = null;
                            }
                        }
                        if (interfaceC1901150zSo3 != null) {
                            interfaceC1901150zSo3.LIZJ(c1901160zSp2.LIZ);
                        }
                        if (c1901160zSp2.LIZIZ != null) {
                            if (interfaceC1901150zSo3 == null) {
                                return;
                            }
                            interfaceC1901150zSo3.LJI();
                            return;
                        } else {
                            List<AVMusic> list3 = c1901160zSp2.LIZ;
                            if (list3 != null) {
                                aVMusic2 = list3.get(0);
                            }
                            C1879590yu2.LIZJ(context2, aVMusic2, new C1901140zSn(interfaceC1901150zSo3, c1901160zSp2, false));
                            return;
                        }
                    }
                    C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
                    if (c1aohLJLJLLL == null) {
                        return;
                    }
                    c1aohLJLJLLL.LJJJJJL().LIZ(19, i4, null, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS49S0301000_37(i3, interfaceC1901150zSo3, c1901160zSp2, context2, 6), 41), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(interfaceC1901150zSo3, 452), 41));
                }
            });
        }
    }
}
