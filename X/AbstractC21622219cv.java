package X;

import Y.AConsumerS131S0100000_44;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.feed.detail.DetailAdUpdateSlotOpt;
import com.ss.android.ugc.aweme.ad.feed.detail.FeedDetailAdApi;
import com.ss.android.ugc.aweme.ad.feed.exp.OtherFeedDetailAdRequestCountExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdGapTimeConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21622219cv implements C0LN9 {
    public final FeedParam LIZIZ;
    public final Fragment LIZJ;
    public final IRetrofit LIZLLL;
    public final FeedDetailAdApi LJ;
    public WeakReference<C0LNZ> LJFF;
    public List<Aweme> LJI;
    public int LJII;
    public final List<Aweme> LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public final ArrayList<Integer> LJIIL;
    public final List<Aweme> LJIILIIL;
    public final List<Aweme> LJIILJJIL;
    public final ArrayList<Disposable> LJIILL;
    public C21622319cw LJIILLIIL;
    public int LJIIZILJ;

    public abstract String LJ();

    public int LJFF() {
        return 1;
    }

    public abstract int LJI();

    public abstract int LJII();

    public JSONObject LJIIIIZZ() {
        return null;
    }

    public abstract void LJIIJ(List<Aweme> list);

    public abstract boolean LJIIJJI();

    public boolean LJIIL() {
        return true;
    }

    public void LJIILJJIL(int i) {
    }

    @Override // X.C0LN9
    public void close() {
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(this.LJIILL);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!((Disposable) obj).isDisposed()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Disposable) it.next()).dispose();
        }
        WeakReference<C0LNZ> weakReference = this.LJFF;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.LJFF = null;
    }

    @Override // X.C0LN9
    public void LIZIZ(C0LNZ c0lnz) {
        if (!LJIIJJI()) {
            return;
        }
        this.LJFF = new WeakReference<>(c0lnz);
    }

    public static String LIZLLL(List list) throws JSONException {
        Long adId;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            JSONObject jSONObject = new JSONObject();
            String aid = aweme.getAid();
            if (aid != null) {
                jSONObject.put("id", aid);
            }
            jSONObject.put("id_type", 1);
            if (aweme.isAd()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    adId = awemeRawAdLIZIZ.getAdId();
                } else {
                    adId = null;
                }
                jSONObject.put("ad_id", adId);
            }
            arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        return arrayList.toString();
    }

    public final void LJIILIIL(List<Aweme> list) {
        List<Aweme> list2;
        WeakReference<C0LNZ> weakReference;
        C0LNZ c0lnz;
        int i;
        int iIndexOf;
        boolean z = false;
        if (list == null || list.isEmpty() || (list2 = this.LJI) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            if (!list.contains(aweme) && aweme.isAd() && i2 - 1 >= 0) {
                Aweme aweme2 = list2.get(i);
                if (list.contains(aweme2) && (iIndexOf = list.indexOf(aweme2) + 1) >= 0 && iIndexOf < list.size()) {
                    list.add(iIndexOf, aweme);
                    z = true;
                }
            }
            i2 = i3;
        }
        if (z && (weakReference = this.LJFF) != null && (c0lnz = weakReference.get()) != null) {
            c0lnz.LIZ(list);
        }
    }

    @Override // X.C0LN9
    public final void onPageSelected(int i) {
        int i2;
        Aweme aweme;
        List<Aweme> list;
        int iIndexOf;
        if (!LJIIJJI()) {
            return;
        }
        LJIILJJIL(i);
        if (this.LJII == 1 && LJIIJJI() && LJIIL() && (i2 = this.LJIIJ) != i) {
            this.LJIIJJI = i2;
            this.LJIIJ = i;
            List<Aweme> list2 = this.LJI;
            if (list2 == null) {
                return;
            }
            if (i >= 0 && i < list2.size()) {
                if (this.LJIILLIIL == null) {
                    C21622319cw c21622319cw = new C21622319cw(0);
                    c21622319cw.LJFF = new ALambdaS569S0200000_44(this, (AbstractC21622219cv) list2, (List<Aweme>) 12);
                    c21622319cw.LJ = this.LJI;
                    this.LJIILLIIL = c21622319cw;
                }
                C21622319cw c21622319cw2 = this.LJIILLIIL;
                if (c21622319cw2 != null && (aweme = list2.get(this.LJIIJ)) != null) {
                    List<C21622619cz> list3 = c21622319cw2.LIZIZ;
                    if (list3 != null && !list3.isEmpty()) {
                        if (!aweme.isAd() && c21622319cw2.LIZLLL == 0) {
                            c21622319cw2.LIZLLL = System.currentTimeMillis();
                        } else if (!aweme.isAd()) {
                            long jCurrentTimeMillis = (System.currentTimeMillis() - c21622319cw2.LIZLLL) / 1000;
                            Iterator<T> it = list3.iterator();
                            while (it.hasNext()) {
                                if (((C21622619cz) it.next()).LIZIZ() <= jCurrentTimeMillis) {
                                    c21622319cw2.LIZJ++;
                                }
                            }
                            c21622319cw2.LIZ(aweme);
                        } else if (aweme.isAd()) {
                            c21622319cw2.LIZLLL = 0L;
                            c21622319cw2.LIZJ = 0;
                        }
                    }
                    Lazy lazy = FeedDetailAdGapTimeConfig.LIZ;
                    int iIntValue = 60;
                    if ((((Number) lazy.getValue()).intValue() <= 0 || ((Number) lazy.getValue()).intValue() > 0) && (list = c21622319cw2.LJ) != null) {
                        if (aweme.isAd() && C21622319cw.LJI == 0) {
                            C21622319cw.LJI = System.currentTimeMillis();
                        } else if (C21622319cw.LJI > 0 && list.size() > (iIndexOf = list.indexOf(aweme) + 1) && list.get(iIndexOf).isAd()) {
                            int i3 = iIndexOf + 1;
                            if (list.size() > i3 && list.get(i3).isAd()) {
                                C21622319cw.LJI = System.currentTimeMillis();
                            } else {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - C21622319cw.LJI;
                                if (((Number) lazy.getValue()).intValue() > 0) {
                                    iIntValue = ((Number) lazy.getValue()).intValue();
                                }
                                if (jCurrentTimeMillis2 <= iIntValue * 1000 && i3 < list.size()) {
                                    Aweme awemeRemove = list.remove(iIndexOf);
                                    list.add(i3, awemeRemove);
                                    awemeRemove.awemePosition = i3;
                                    Function0<Unit> function0 = c21622319cw2.LJFF;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i4 = this.LJIIJJI;
            if (i4 != -1) {
                if ((i4 > this.LJIIJ && !FeedDetailAdSetting.LIZ().LIZLLL()) || i >= list2.size()) {
                    return;
                }
                int i5 = this.LJIIZILJ + 1;
                this.LJIIZILJ = i5;
                if (i5 < LJFF()) {
                    return;
                }
                if (this.LJIIZILJ == LJFF()) {
                    LJIILL(this, false, true, 1);
                } else {
                    LJIILL(this, false, false, 3);
                }
            }
        }
    }

    public AbstractC21622219cv(Fragment mFragment, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.LIZIZ = feedParam;
        this.LIZJ = mFragment;
        IRetrofit iRetrofitBuild = RetrofitFactoryExtKt.createRetrofitBuilder("https://ad.zijieapi.com").build();
        this.LIZLLL = iRetrofitBuild;
        Object objCreate = iRetrofitBuild.create(FeedDetailAdApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LJ = (FeedDetailAdApi) objCreate;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJ = -1;
        this.LJIIJJI = -1;
        this.LJIIL = new ArrayList<>();
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new ArrayList<>();
    }

    @Override // X.C0LN9
    public void LIZ(List<Aweme> list, boolean z) {
        if (LJIIJJI() && LJIIL() && list != null) {
            LJIIJ(list);
            if (this.LJII == 1) {
                ((ArrayList) this.LJIIIIZZ).clear();
                int size = list.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    Aweme aweme = list.get(i2);
                    if (!aweme.isAd() && (i = i + 1) >= LJII() && (i - LJII()) % LJI() == 0) {
                        ((ArrayList) this.LJIIIIZZ).add(aweme);
                    }
                }
                if (i > 0) {
                    Aweme aweme2 = list.get(i - 1);
                    if (!((ArrayList) this.LJIIIIZZ).contains(aweme2)) {
                        ((ArrayList) this.LJIIIIZZ).add(aweme2);
                    }
                }
                if (DetailAdUpdateSlotOpt.LIZ() != 2 && DetailAdUpdateSlotOpt.LIZ() != 3) {
                    this.LJI = list;
                    LJIILIIL(list);
                } else {
                    LJIILIIL(list);
                    this.LJI = list;
                }
            }
        }
    }

    public final int LIZJ(int i, boolean z, boolean z2) {
        List<Aweme> list = this.LJI;
        if (list != null && !((ArrayList) this.LJIIIIZZ).isEmpty() && i >= 0 && i < list.size()) {
            if (!z2) {
                if (((ArrayList) this.LJIIIIZZ).contains(list.get(i))) {
                    return ((ArrayList) this.LJIIIIZZ).indexOf(list.get(i)) + 1;
                }
            }
            if (z) {
                return ((ArrayList) this.LJIIIIZZ).size() - 1;
            }
            int i2 = i - 1;
            if (i2 <= list.indexOf(((ArrayList) this.LJIIIIZZ).get(0))) {
                return 0;
            }
            int size = ((ArrayList) this.LJIIIIZZ).size();
            int i3 = 0;
            while (i3 < size) {
                int iIndexOf = list.indexOf(((ArrayList) this.LJIIIIZZ).get(i3));
                int i4 = i3 + 1;
                if (i4 >= ((ArrayList) this.LJIIIIZZ).size()) {
                    return i3;
                }
                int iIndexOf2 = list.indexOf(((ArrayList) this.LJIIIIZZ).get(i4));
                if (iIndexOf + 1 <= i2 && i2 <= iIndexOf2) {
                    return i4;
                }
                i3 = i4;
            }
        }
        return -1;
    }

    public final int LJIIIZ(int i, List list, boolean z) {
        int size;
        int iIndexOf;
        int iIndexOf2;
        int i2;
        List<Aweme> list2 = this.LJI;
        if (list2 == null || (size = ((ArrayList) this.LJIIIIZZ).size()) <= 0 || i >= size || i < 0) {
            return -1;
        }
        if (i == 0) {
            iIndexOf = 0;
            iIndexOf2 = list2.indexOf(((ArrayList) this.LJIIIIZZ).get(0));
        } else {
            iIndexOf = list2.indexOf(((ArrayList) this.LJIIIIZZ).get(i - 1)) + 1;
            iIndexOf2 = list2.indexOf(((ArrayList) this.LJIIIIZZ).get(i));
        }
        if (z && iIndexOf < (i2 = this.LJIIJ)) {
            if (i2 > 0) {
                i2--;
            }
            iIndexOf = i2;
        }
        int i3 = i + 1;
        if (((C21622519cy) OtherFeedDetailAdRequestCountExp.LIZIZ.getValue()).LIZ() && iIndexOf2 - iIndexOf <= 3 && i3 < size) {
            iIndexOf2 = list2.indexOf(((ArrayList) this.LJIIIIZZ).get(i3));
            this.LJIIL.add(Integer.valueOf(i3));
        }
        if (iIndexOf > iIndexOf2) {
            return -1;
        }
        ArrayList arrayList = (ArrayList) list;
        arrayList.clear();
        if (iIndexOf <= iIndexOf2) {
            int i4 = iIndexOf;
            while (true) {
                arrayList.add(list2.get(i4));
                if (i4 == iIndexOf2) {
                    break;
                }
                i4++;
            }
        }
        return iIndexOf;
    }

    public static void LJIILL(final AbstractC21622219cv abstractC21622219cv, boolean z, boolean z2, int i) {
        final boolean z3 = z2;
        final boolean z4 = z;
        if ((i & 1) != 0) {
            z4 = false;
        }
        int i2 = 2;
        if ((i & 2) != 0) {
            z3 = false;
        }
        abstractC21622219cv.getClass();
        try {
            final int iLIZJ = abstractC21622219cv.LIZJ(abstractC21622219cv.LJIIJ, z4, z3);
            if (!abstractC21622219cv.LJIIL.contains(Integer.valueOf(iLIZJ))) {
                abstractC21622219cv.LJIIL.add(Integer.valueOf(iLIZJ));
                final int iLJIIIZ = abstractC21622219cv.LJIIIZ(iLIZJ, abstractC21622219cv.LJIILIIL, z3);
                if (iLJIIIZ >= 0) {
                    FeedDetailAdApi feedDetailAdApi = abstractC21622219cv.LJ;
                    String strLJ = abstractC21622219cv.LJ();
                    String str = abstractC21622219cv.LJIIIZ;
                    if (abstractC21622219cv.LJIIJJI > abstractC21622219cv.LJIIJ) {
                        i2 = 1;
                    }
                    abstractC21622219cv.LJIILL.add(feedDetailAdApi.getAds(strLJ, str, i2, LIZLLL(abstractC21622219cv.LJIILJJIL), LIZLLL(abstractC21622219cv.LJIILIIL), abstractC21622219cv.LJIIIIZZ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C14TQ, Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.detail.BaseFeedDetailAdHandler$requestAd$disposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x008c A[Catch: Exception -> 0x00c3, TryCatch #0 {Exception -> 0x00c3, blocks: (B:12:0x002a, B:14:0x003a, B:15:0x003f, B:17:0x0045, B:21:0x0059, B:24:0x0062, B:26:0x006c, B:36:0x0085, B:40:0x008c, B:42:0x0092, B:44:0x009c, B:46:0x00a6, B:48:0x00ac, B:49:0x00bb, B:29:0x0078, B:31:0x007c, B:33:0x0080), top: B:63:0x002a }] */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x00d2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C14TQ r18) {
                            /*
                                Method dump skipped, instructions count: 258
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detail.BaseFeedDetailAdHandler$requestAd$disposable$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    }, 13), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(abstractC21622219cv, 38), 13)));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.de.bas88", "read", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
