package X;

import X.InterfaceC1194430h4w;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS207S0100000_22;
import Y.AUListenerS219S0200000_21;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0ZJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901840ZJj extends ViewModel {
    public static final /* synthetic */ int F = 0;
    public View A;
    public Function1<? super JSONObject, Unit> B;
    public Function1<? super JSONObject, Unit> D;
    public boolean a;
    public List<SearchAggregateCommodity> b;
    public Map<String, Boolean> c;
    public List<SearchAggregateCommodity> d;
    public List<SearchAggregateCommodity> e;
    public List<PushTimeLynxFeedOutData> f;
    public List<Object> g;
    public String j;
    public String k;
    public String l;
    public List<SearchAggregateCommodity> n;
    public Map<String, Boolean> o;
    public List<C0ZK5> p;
    public Integer q;
    public List<C0ZK5> r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public List<C0ZK5> f2664t;
    public C901910ZJq u;
    public String v;
    public String w;
    public View y;
    public View z;
    public int h = -1;
    public int i = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f2663m = LivePhotoEditExperiments.DEFAULT;
    public Boolean x = Boolean.FALSE;
    public final C0ZK6 C = new InterfaceC1194430h4w() { // from class: X.0ZK6
        @Override // X.InterfaceC1194430h4w
        public final void LIZ(JSONObject jSONObject) {
        }

        @Override // X.InterfaceC1194430h4w
        public final void onFailed() {
        }

        @Override // X.InterfaceC1194430h4w
        public final void onSuccess(JSONObject jSONObject) {
            Object objOpt;
            JSONObject jSONObject2;
            Object objOpt2;
            String strOptString;
            String strOptString2 = null;
            if (jSONObject != null) {
                objOpt = jSONObject.opt("result");
            } else {
                objOpt = null;
            }
            if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
                if (jSONObject2.optBoolean("cancel_insert", false)) {
                    C901840ZJj c901840ZJj = this.LIZ;
                    c901840ZJj.x = Boolean.FALSE;
                    c901840ZJj.hl1();
                    return;
                }
                if (jSONObject2.optBoolean("should_pull_item", false)) {
                    if (jSONObject != null) {
                        objOpt2 = jSONObject.opt("pty_alg_info");
                    } else {
                        objOpt2 = null;
                    }
                    if ((objOpt2 instanceof JSONObject) && objOpt2 != null) {
                        this.LIZ.l = jSONObject2.optString("position");
                        this.LIZ.h = jSONObject2.optInt("insert_index", -1);
                        C901840ZJj c901840ZJj2 = this.LIZ;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("trigger_source");
                        } else {
                            strOptString = null;
                        }
                        c901840ZJj2.j = strOptString;
                        C901840ZJj c901840ZJj3 = this.LIZ;
                        if (jSONObject != null) {
                            strOptString2 = jSONObject.optString("predict_uuid");
                        }
                        c901840ZJj3.k = strOptString2;
                        Function1<? super JSONObject, Unit> function1 = this.LIZ.B;
                        if (function1 != null) {
                            function1.invoke(objOpt2);
                        }
                    }
                }
            }
        }
    };
    public final C1182160gl9 E = new InterfaceC1194430h4w() { // from class: X.0gl9
        @Override // X.InterfaceC1194430h4w
        public final void LIZ(JSONObject jSONObject) {
        }

        @Override // X.InterfaceC1194430h4w
        public final void onFailed() {
        }

        @Override // X.InterfaceC1194430h4w
        public final void onSuccess(JSONObject jSONObject) {
            Integer numValueOf;
            Function1<? super JSONObject, Unit> function1;
            if (jSONObject != null && (numValueOf = Integer.valueOf(jSONObject.optInt("show_photo_search_entrance", 0))) != null && numValueOf.intValue() == 1 && (function1 = this.LIZ.D) != null) {
                function1.invoke(jSONObject);
            }
        }
    };

    static {
        new C0YT3();
    }

    public final void hl1() {
        List<SearchAggregateCommodity> list = this.e;
        if (list != null) {
            list.clear();
        }
        this.h = -1;
        this.l = null;
        this.j = "";
        this.y = null;
    }

    public final boolean cl1(String str) {
        Map<String, Boolean> map;
        if (str == null || (map = this.c) == null) {
            return false;
        }
        return Intrinsics.areEqual(((LinkedHashMap) map).get(str), Boolean.TRUE);
    }

    public static JSONArray el1(List list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(FormatExtensionKtKt.toJSONObject(it.next()));
            }
            return jSONArray;
        }
        return jSONArray;
    }

    public final int dl1(String curDocId) {
        List<SearchAggregateCommodity> listSubList;
        Intrinsics.checkNotNullParameter(curDocId, "curDocId");
        List<SearchAggregateCommodity> list = this.d;
        int i = 0;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(String.valueOf(((SearchAggregateCommodity) it.next()).getDocId()), curDocId)) {
                    if (i2 > 0) {
                        List<SearchAggregateCommodity> list2 = this.d;
                        if (list2 != null) {
                            listSubList = ((ArrayList) list2).subList(0, i2);
                        } else {
                            listSubList = null;
                        }
                        InsertStatus insertStatus = C901830ZJi.LIZ;
                        List<SearchAggregateCommodity> list3 = this.n;
                        if (listSubList != null && !listSubList.isEmpty() && list3 != null && !list3.isEmpty()) {
                            if (listSubList.size() > list3.size()) {
                                list3 = listSubList;
                                listSubList = list3;
                            }
                            Iterator<SearchAggregateCommodity> it2 = listSubList.iterator();
                            while (it2.hasNext()) {
                                if (list3.contains(it2.next())) {
                                    i++;
                                }
                            }
                        }
                        return i;
                    }
                } else {
                    i2++;
                }
            }
        }
        return 0;
    }

    public final void bl1(final SearchAggregateCommodity searchAggregateCommodity, final View itemView) {
        String string;
        Map<String, Boolean> map;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (searchAggregateCommodity != null && !(!C882280YcZ.LIZIZ(searchAggregateCommodity)) && (string = Long.valueOf(searchAggregateCommodity.getDocId()).toString()) != null && string.length() != 0) {
            Map<String, Boolean> map2 = this.o;
            if (map2 != null && ((LinkedHashMap) map2).get(Long.valueOf(searchAggregateCommodity.getDocId()).toString()) != null && (map = this.o) != null && Intrinsics.areEqual(((LinkedHashMap) map).get(Long.valueOf(searchAggregateCommodity.getDocId()).toString()), Boolean.TRUE)) {
                return;
            }
            final int i = C901830ZJi.LIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(itemView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZKE
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    String strLIZ;
                    if (itemView.getLeft() < i / 2) {
                        this.l = "left";
                    } else {
                        this.l = "right";
                    }
                    this.f2663m = itemView.getHeight();
                    C901840ZJj c901840ZJj = this;
                    View view = c901840ZJj.z;
                    String strLIZ2 = null;
                    if (view != null) {
                        strLIZ = C1183490gnI.LIZ(view);
                    } else {
                        strLIZ = null;
                    }
                    if (Intrinsics.areEqual(strLIZ, c901840ZJj.l)) {
                        c901840ZJj.y = c901840ZJj.z;
                    } else {
                        View view2 = c901840ZJj.A;
                        if (view2 != null) {
                            strLIZ2 = C1183490gnI.LIZ(view2);
                        }
                        if (Intrinsics.areEqual(strLIZ2, c901840ZJj.l)) {
                            c901840ZJj.y = c901840ZJj.A;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(itemView.getViewTreeObserver(), this);
                }
            });
            float f = -this.f2663m;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS219S0200000_21(itemView, this, 2));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setStartDelay(500L);
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(itemView, 363));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0YUY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    String string2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Map<String, Boolean> map3 = this.a.o;
                    if (TypeIntrinsics.isMutableMap(map3) && map3 != null) {
                        SearchAggregateCommodity searchAggregateCommodity2 = searchAggregateCommodity;
                        if (searchAggregateCommodity2 == null || (string2 = Long.valueOf(searchAggregateCommodity2.getDocId()).toString()) == null) {
                            string2 = "";
                        }
                        map3.put(string2, Boolean.TRUE);
                    }
                }
            });
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-this.f2663m, 0);
            valueAnimatorOfInt.setStartDelay(500L);
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new C1383480lzr());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS207S0100000_22(this, 22));
            valueAnimatorOfFloat.start();
            valueAnimatorOfFloat2.start();
            valueAnimatorOfInt.start();
        }
    }

    public final void Yk1(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Map<String, ? extends Object> mutableMap;
        List<C0ZK5> list;
        Long lValueOf;
        String gid;
        Map<String, Boolean> map;
        String gid2;
        String strValueOf;
        Commodity commodity;
        Commodity commodity2;
        Map<String, Object> mapLIZ;
        if (this.p == null) {
            this.p = new ArrayList();
        }
        Long lValueOf2 = null;
        C0ZK5 c0zk5 = new C0ZK5(null, null);
        if (searchAggregateCommodity != null && (mapLIZ = C882280YcZ.LIZ(searchAggregateCommodity)) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLIZ)) != null) {
            mutableMap.put("index", Integer.valueOf(i));
        } else {
            mutableMap = null;
        }
        c0zk5.LIZJ(mutableMap);
        c0zk5.LIZIZ(new LinkedHashMap());
        List<C0ZK5> list2 = this.p;
        if (list2 != null && !list2.isEmpty()) {
            List<C0ZK5> list3 = this.p;
            if (list3 != null) {
                Iterator it = ((ArrayList) list3).iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map<String, Object> mapLIZ2 = ((C0ZK5) it.next()).LIZ();
                    if (mapLIZ2 != null) {
                        Object obj = mapLIZ2.get("index");
                        if ((obj instanceof Integer) && i == ((Number) obj).intValue()) {
                            if (i2 == -1) {
                                break;
                            }
                        }
                    }
                    i2++;
                }
                list = this.p;
                if (TypeIntrinsics.isMutableList(list)) {
                    list.add(c0zk5);
                }
            }
        } else {
            list = this.p;
            if (TypeIntrinsics.isMutableList(list) && list != null) {
                list.add(c0zk5);
            }
        }
        if (C901830ZJi.LIZIZ(searchAggregateCommodity)) {
            if (searchAggregateCommodity != null && (commodity2 = searchAggregateCommodity.getCommodity()) != null) {
                gid = commodity2.getGid();
            } else {
                gid = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(gid) && (map = this.c) != null) {
                if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                    gid2 = commodity.getGid();
                } else {
                    gid2 = null;
                }
                if (Intrinsics.areEqual(((LinkedHashMap) map).get(gid2), Boolean.FALSE)) {
                    Map<String, Boolean> map2 = this.c;
                    if (TypeIntrinsics.isMutableMap(map2) && map2 != null) {
                        if (searchAggregateCommodity != null) {
                            Commodity commodity3 = searchAggregateCommodity.getCommodity();
                            if (commodity3 == null || (strValueOf = commodity3.getGid()) == null) {
                                lValueOf2 = Long.valueOf(searchAggregateCommodity.getDocId());
                                strValueOf = String.valueOf(lValueOf2);
                            }
                        } else {
                            strValueOf = String.valueOf(lValueOf2);
                        }
                        map2.put(strValueOf, Boolean.TRUE);
                        return;
                    }
                    return;
                }
            }
        }
        Map<String, Boolean> map3 = this.c;
        if (map3 != null) {
            if (searchAggregateCommodity != null) {
                lValueOf = Long.valueOf(searchAggregateCommodity.getDocId());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(((LinkedHashMap) map3).get(String.valueOf(lValueOf)), Boolean.FALSE)) {
                Map<String, Boolean> map4 = this.c;
                if (TypeIntrinsics.isMutableMap(map4) && map4 != null) {
                    if (searchAggregateCommodity != null) {
                        lValueOf2 = Long.valueOf(searchAggregateCommodity.getDocId());
                    }
                    map4.put(String.valueOf(lValueOf2), Boolean.TRUE);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void il1(java.util.List r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C901840ZJj.il1(java.util.List, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        if (r9 == (-1)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b2, code lost:
    
        r0 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r0 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
    
        r0 = ((java.util.ArrayList) r0).subList(0, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bc, code lost:
    
        if (r0 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00be, code lost:
    
        r10 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        if (r10.hasNext() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c8, code lost:
    
        r9 = (com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r10.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d2, code lost:
    
        if (X.C901830ZJi.LIZIZ(r9) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d4, code lost:
    
        r0 = r9.getCommodity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d8, code lost:
    
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00da, code lost:
    
        r0 = r0.getGid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e2, code lost:
    
        if (com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e4, code lost:
    
        r0 = r9.getCommodity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e8, code lost:
    
        if (r0 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
    
        r8 = r0.getGid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ee, code lost:
    
        r0 = r12.getCommodity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f2, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f4, code lost:
    
        r1 = r0.getGid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fd, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.equals$default(r8, r1, false, 2, null) == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ff, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("verifyInsertItem has ad card, isLockItem and gid = ");
        r0 = r9.getCommodity();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010c, code lost:
    
        if (r0 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010e, code lost:
    
        r2 = r0.getGid();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0112, code lost:
    
        r1.append(r2);
        r1.append(", just return");
        com.bytedance.common.utility.Logger.e("ECRealtimePush", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0120, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0122, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0124, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012a, code lost:
    
        r4 = r11.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012c, code lost:
    
        if (r4 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x012e, code lost:
    
        r2 = ((java.util.LinkedHashMap) r4).get(java.lang.String.valueOf(r12.getDocId()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0142, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, java.lang.Boolean.TRUE) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0144, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, java.lang.Boolean.FALSE) == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014d, code lost:
    
        r0 = r11.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014f, code lost:
    
        if (r0 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0151, code lost:
    
        r4 = ((java.util.ArrayList) r0).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015b, code lost:
    
        if (r4.hasNext() == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0177, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(java.lang.String.valueOf(((com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity) r4.next()).getDocId()), java.lang.String.valueOf(r12.getDocId())) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0179, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017a, code lost:
    
        r3.LIZ = java.lang.Boolean.TRUE;
        r3.LIZIZ = java.lang.Integer.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0184, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0185, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2068907wq jl1(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r12, int r13) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C901840ZJj.jl1(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):X.07wq");
    }

    public final void Zk1(SearchAggregateCommodity item, int i, Integer num) {
        int i2;
        List<SearchAggregateCommodity> list;
        int size;
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.n == null || this.o == null) {
            this.n = new ArrayList();
            this.o = new LinkedHashMap();
        }
        List<SearchAggregateCommodity> list2 = this.n;
        if (TypeIntrinsics.isMutableList(list2) && list2 != null) {
            list2.add(item);
        }
        Map<String, Boolean> map = this.o;
        if (TypeIntrinsics.isMutableMap(map) && map != null) {
            map.put(String.valueOf(item.getDocId()), Boolean.FALSE);
        }
        int size2 = -1;
        if (num != null && num.intValue() != -1) {
            List<SearchAggregateCommodity> list3 = this.d;
            if (list3 != null) {
                size = ((ArrayList) list3).size();
            } else {
                size = -1;
            }
            if (size <= num.intValue()) {
                return;
            }
            List<SearchAggregateCommodity> list4 = this.d;
            if (TypeIntrinsics.isMutableList(list4) && list4 != null) {
                list4.remove(num.intValue());
            }
        }
        List<SearchAggregateCommodity> list5 = this.d;
        if (list5 != null) {
            size2 = ((ArrayList) list5).size();
        }
        if (size2 > i && (i2 = i - this.i) >= 0 && (list = this.d) != null && i2 < ((ArrayList) list).size()) {
            List<SearchAggregateCommodity> list6 = this.d;
            if (TypeIntrinsics.isMutableList(list6) && list6 != null) {
                list6.add(i2, item);
            }
        }
    }

    public final void al1(Map<String, ? extends Object> map, Long l, String str, int i, boolean z) {
        Map<String, ? extends Object> mutableMap;
        List<C0ZK5> list;
        if (this.p == null) {
            this.p = new ArrayList();
        }
        C0ZK5 c0zk5 = new C0ZK5(null, null);
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.put("index", Integer.valueOf(i));
        } else {
            mutableMap = null;
        }
        c0zk5.LIZJ(mutableMap);
        c0zk5.LIZIZ(new LinkedHashMap());
        List<C0ZK5> list2 = this.p;
        if (list2 != null && !list2.isEmpty()) {
            List<C0ZK5> list3 = this.p;
            if (list3 != null) {
                Iterator<C0ZK5> it = list3.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map<String, Object> mapLIZ = it.next().LIZ();
                    if (mapLIZ != null) {
                        Object obj = mapLIZ.get("index");
                        if ((obj instanceof Integer) && i == ((Number) obj).intValue()) {
                            if (i2 == -1) {
                                break;
                            }
                        }
                    }
                    i2++;
                }
                list = this.p;
                if (TypeIntrinsics.isMutableList(list)) {
                    list.add(c0zk5);
                }
            }
        } else {
            list = this.p;
            if (TypeIntrinsics.isMutableList(list) && list != null) {
                list.add(c0zk5);
            }
        }
        if (z) {
            Map<String, Boolean> map2 = this.c;
            if (TypeIntrinsics.isMutableMap(map2) && map2 != null) {
                if (str == null) {
                    str = String.valueOf(l);
                }
                map2.put(str, Boolean.TRUE);
                return;
            }
            return;
        }
        Map<String, Boolean> map3 = this.c;
        if (map3 != null) {
            if (Intrinsics.areEqual(((LinkedHashMap) map3).get(String.valueOf(l)), Boolean.FALSE)) {
                Map<String, Boolean> map4 = this.c;
                if (TypeIntrinsics.isMutableMap(map4) && map4 != null) {
                    map4.put(String.valueOf(l), Boolean.TRUE);
                }
            }
        }
        Map<String, Boolean> map5 = this.c;
        if (TypeIntrinsics.isMutableMap(map5) && map5 != null) {
            map5.put(String.valueOf(l), Boolean.TRUE);
        }
    }

    public final void fl1(Long l, Map<String, ? extends Object> map, int i, String str, String str2, String str3, Integer num, String str4, String str5) {
        String str6;
        Map<String, ? extends Object> mutableMap;
        int size;
        int size2;
        int iIntValue;
        int size3;
        int iIntValue2;
        int size4;
        int size5;
        List listSubList;
        List listSubList2;
        JSONObject jSONObject;
        List listAsReversed;
        Integer resultType;
        Commodity commodity;
        String gid;
        SearchAggregateCommodity searchAggregateCommodity;
        Map<String, ? extends Object> mutableMap2;
        List<C0ZK5> list;
        Object obj;
        Object obj2;
        Map<String, Object> mapLIZ;
        if (!C0UVT.LIZIZ()) {
            return;
        }
        if (this.q == null || this.s == null) {
            InsertStatus insertStatus = C901830ZJi.LIZ;
            this.q = Integer.valueOf(C901830ZJi.LIZLLL(10, C0UVT.LIZ().get("realtime_push_impression_item_size")));
            this.s = Integer.valueOf(C901830ZJi.LIZLLL(10, C0UVT.LIZ().get("realtime_push_interact_item_size")));
        }
        C901910ZJq c901910ZJq = new C901910ZJq(null, null, null, null, null, null, null, null, null);
        c901910ZJq.LIZJ(l);
        c901910ZJq.LJII(str);
        InsertStatus insertStatus2 = C901830ZJi.LIZ;
        if (Intrinsics.areEqual(str, "double") && C901830ZJi.LIZ(i, 0) % 2 == 0) {
            str6 = "right";
        } else {
            str6 = "left";
        }
        c901910ZJq.LJFF(str6);
        c901910ZJq.LJ(Integer.valueOf(i));
        c901910ZJq.LIZ(str3);
        c901910ZJq.LIZLLL(num);
        c901910ZJq.LJIIIIZZ(Long.valueOf(System.currentTimeMillis()));
        c901910ZJq.LJI(str4);
        c901910ZJq.LIZIZ(str5);
        this.u = c901910ZJq;
        C0ZK5 c0zk5 = new C0ZK5(null, null);
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.put("index", Integer.valueOf(i));
        } else {
            mutableMap = null;
        }
        c0zk5.LIZJ(mutableMap);
        c0zk5.LIZIZ(new LinkedHashMap());
        if (this.r == null) {
            this.r = new ArrayList();
        }
        List<C0ZK5> list2 = this.r;
        if (TypeIntrinsics.isMutableList(list2) && list2 != null) {
            list2.add(c0zk5);
        }
        List<C0ZK5> list3 = this.p;
        int i2 = -1;
        if (list3 != null) {
            size = ((ArrayList) list3).size();
        } else {
            size = -1;
        }
        List<SearchAggregateCommodity> list4 = this.b;
        if (list4 != null) {
            size2 = ((ArrayList) list4).size();
        } else {
            size2 = -1;
        }
        if (size != -1 && size2 != -1 && size < size2) {
            while (size < size2) {
                List<SearchAggregateCommodity> list5 = this.b;
                if (list5 != null) {
                    searchAggregateCommodity = (SearchAggregateCommodity) ((ArrayList) list5).get(size);
                } else {
                    searchAggregateCommodity = null;
                }
                C0ZK5 c0zk52 = new C0ZK5(null, null);
                if (searchAggregateCommodity != null && (mapLIZ = C882280YcZ.LIZ(searchAggregateCommodity)) != null && (mutableMap2 = MapsKt__MapsKt.toMutableMap(mapLIZ)) != null) {
                    mutableMap2.put("index", Integer.valueOf(size));
                    if (!mutableMap2.containsKey("doc_id")) {
                        mutableMap2.put("doc_id", Long.valueOf(searchAggregateCommodity.getDocId()));
                    }
                } else {
                    mutableMap2 = null;
                }
                c0zk52.LIZJ(mutableMap2);
                c0zk52.LIZIZ(new LinkedHashMap());
                if (this.f2664t == null) {
                    this.f2664t = new ArrayList();
                }
                List<C0ZK5> list6 = this.f2664t;
                if (list6 != null && !((ArrayList) list6).isEmpty()) {
                    List<C0ZK5> list7 = this.f2664t;
                    if (list7 != null) {
                        Iterator it = ((ArrayList) list7).iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C0ZK5 c0zk53 = (C0ZK5) it.next();
                            Map<String, Object> mapLIZ2 = c0zk52.LIZ();
                            if (mapLIZ2 != null) {
                                obj = mapLIZ2.get("index");
                            } else {
                                obj = null;
                            }
                            Map<String, Object> mapLIZ3 = c0zk53.LIZ();
                            if (mapLIZ3 != null) {
                                obj2 = mapLIZ3.get("index");
                            } else {
                                obj2 = null;
                            }
                            if (Intrinsics.areEqual(obj, obj2)) {
                                if (i3 == -1) {
                                    break;
                                }
                            } else {
                                i3++;
                            }
                        }
                        list = this.f2664t;
                        if (!TypeIntrinsics.isMutableList(list)) {
                        }
                    }
                } else {
                    list = this.f2664t;
                    if (!TypeIntrinsics.isMutableList(list) && list != null) {
                        list.add(c0zk52);
                    }
                }
                size++;
            }
        }
        Integer num2 = this.q;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        List<C0ZK5> list8 = this.p;
        if (list8 != null) {
            size3 = ((ArrayList) list8).size();
        } else {
            size3 = 0;
        }
        int iMin = Math.min(iIntValue, size3);
        Integer num3 = this.s;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        List<C0ZK5> list9 = this.r;
        if (list9 != null) {
            size4 = ((ArrayList) list9).size();
        } else {
            size4 = 0;
        }
        int iMin2 = Math.min(iIntValue2, size4);
        List<SearchAggregateCommodity> list10 = this.b;
        if (list10 != null) {
            size5 = ((ArrayList) list10).size();
        } else {
            size5 = 0;
        }
        List<SearchAggregateCommodity> list11 = this.b;
        if (list11 != null && (listAsReversed = CollectionsKt__ReversedViewsKt.asReversed(list11)) != null) {
            int i4 = 0;
            for (Object obj3 : listAsReversed) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) obj3;
                if ((!C901830ZJi.LIZIZ(searchAggregateCommodity2) || (commodity = searchAggregateCommodity2.getCommodity()) == null || (gid = commodity.getGid()) == null || ((!StringUtilsKt.isNonNullOrEmpty(gid) || !cl1(gid)) && (gid.length() != 0 || !cl1(String.valueOf(searchAggregateCommodity2.getDocId()))))) && ((resultType = searchAggregateCommodity2.getResultType()) == null || resultType.intValue() != 99 || !cl1(String.valueOf(searchAggregateCommodity2.getDocId())))) {
                    Integer resultType2 = searchAggregateCommodity2.getResultType();
                    if (resultType2 != null) {
                        resultType2.intValue();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(1);
                        arrayList.add(2);
                        arrayList.add(3);
                        arrayList.add(6);
                        if (!arrayList.contains(resultType2) || !cl1(String.valueOf(searchAggregateCommodity2.getDocId()))) {
                        }
                    }
                    i4 = i5;
                }
                i2 = size5 - i4;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_keyword", this.v);
        jSONObject2.put("search_id", this.w);
        jSONObject2.put("trigger_source", str2);
        jSONObject2.put("cur_max_impr_index", i2);
        List<C0ZK5> list12 = this.p;
        if (list12 != null) {
            listSubList = ((ArrayList) list12).subList(0, iMin);
        } else {
            listSubList = null;
        }
        jSONObject2.put("impression_item_list", el1(listSubList));
        List<C0ZK5> list13 = this.r;
        if (list13 != null) {
            listSubList2 = ((ArrayList) list13).subList(0, iMin2);
        } else {
            listSubList2 = null;
        }
        jSONObject2.put("interact_item_list", el1(listSubList2));
        jSONObject2.put("candidate_item_list", el1(this.f2664t));
        C901910ZJq c901910ZJq2 = this.u;
        if (c901910ZJq2 != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(c901910ZJq2);
        } else {
            jSONObject = null;
        }
        jSONObject2.put("click_item_info", jSONObject);
        InsertStatus insertStatus3 = C901830ZJi.LIZ;
        final C0ZK6 c0zk6 = this.C;
        if (C0UVT.LIZIZ() && c0zk6 != null) {
            String str7 = PitayaHelper.LIZ;
            PitayaCoreFactory.getCore(PitayaHelper.LIZ).runTask("aweme_ecom_search_interact_rec", new PTYTaskData(jSONObject2), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.discover.commodity.pitaya.PitayaHelper$runTask$1
                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                    JSONObject params;
                    if (z) {
                        if (pTYTaskData != null) {
                            params = pTYTaskData.getParams();
                            if (params != null && JSONObjectProtectorUtils.getInt(params, "code") == 0) {
                                c0zk6.onSuccess(params);
                                return;
                            }
                        } else {
                            params = null;
                        }
                        InterfaceC1194430h4w interfaceC1194430h4w = c0zk6;
                        if (params != null) {
                            JSONObjectProtectorUtils.getString(params, "msg");
                        }
                        interfaceC1194430h4w.onFailed();
                        return;
                    }
                    InterfaceC1194430h4w interfaceC1194430h4w2 = c0zk6;
                    if (pTYError != null) {
                        pTYError.getSummary();
                    }
                    interfaceC1194430h4w2.onFailed();
                }
            });
        }
    }
}
