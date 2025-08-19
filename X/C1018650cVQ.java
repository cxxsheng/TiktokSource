package X;

import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.pdp.action.JSBroadcastType;
import com.bytedance.locallife.pdp.headimage.view.HeadImageView;
import com.bytedance.locallife.pdp.headimage.view.TextTabView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018650cVQ extends BaseDitoView<C1018730cVY> {
    public View A;
    public C1018590cVK B;
    public boolean C;
    public final AObjectS161S0100000_23 D;
    public boolean E;
    public final HandlerC1018690cVU F;
    public int G;
    public final Set<Integer> H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2815J;
    public final InterfaceC1916910zsE v;
    public int w;
    public HeadImageView x;
    public TextTabView y;
    public FrameLayout z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIZ() {
        super.LJJIZ();
        LJJJJJL();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJZI(1, "dialog_top_event").removeObserver(this.D);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        C1018700cVV c1018700cVVLIZJ;
        C2181008Zp c2181008ZpLJI;
        List<C2193208bn> listLIZ;
        super.LJJIL();
        LJJJJJL();
        getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, this.D);
        if (!this.C) {
            this.C = true;
            C1018730cVY model = getModel();
            if (model != null && (c1018700cVVLIZJ = model.LIZJ()) != null && (c2181008ZpLJI = c1018700cVVLIZJ.LIZ().LJI()) != null && (listLIZ = c2181008ZpLJI.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    String strLIZIZ = ((C2193208bn) it.next()).LIZIZ();
                    if (strLIZIZ != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("tab_name", strLIZIZ);
                        LJJJJL(this, "project_detail_pic_tab_show", linkedHashMap);
                    }
                }
            }
        }
    }

    public final void LJJJJJL() {
        int iHashCode;
        final C1018700cVV c1018700cVVLIZJ;
        C1018700cVV c1018700cVVLIZJ2;
        C1018700cVV c1018700cVVLIZJ3;
        C1018730cVY model = getModel();
        int i = 0;
        if (model != null && (c1018700cVVLIZJ3 = model.LIZJ()) != null && c1018700cVVLIZJ3.hashCode() == this.w) {
            return;
        }
        C1018730cVY model2 = getModel();
        if (model2 != null && (c1018700cVVLIZJ2 = model2.LIZJ()) != null) {
            iHashCode = c1018700cVVLIZJ2.hashCode();
        } else {
            iHashCode = 0;
        }
        this.w = iHashCode;
        C1018730cVY model3 = getModel();
        if (model3 != null && (c1018700cVVLIZJ = model3.LIZJ()) != null) {
            List<C1018670cVS> listLIZLLL = c1018700cVVLIZJ.LIZ().LIZLLL();
            if (listLIZLLL != null) {
                for (Object obj : listLIZLLL) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C1018670cVS c1018670cVS = (C1018670cVS) obj;
                    HeadImageView headImageView = this.x;
                    if (headImageView != null) {
                        headImageView.c.put(Integer.valueOf(i), Integer.valueOf(C1018620cVN.LIZ(c1018670cVS, this.B)));
                    }
                    i = i2;
                }
            }
            HeadImageView headImageView2 = this.x;
            if (headImageView2 != null) {
                C1018660cVR imageVO = c1018700cVVLIZJ.LIZ();
                C1018590cVK c1018590cVK = this.B;
                C0B6A c0b6a = new C0B6A() { // from class: X.0cVZ
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // X.C0B6A
                    public final void LIZ(C1018670cVS itemInfo, int i3) throws JSONException {
                        String strLIZIZ;
                        C1HO0 c1ho0LIZIZ;
                        String str;
                        String asString;
                        String str2;
                        JsonElement jsonElement;
                        List<String> listLIZ;
                        String str3;
                        C2009607nH c2009607nHLIZ;
                        String strLIZIZ2;
                        String asString2;
                        Integer numValueOf;
                        Integer numValueOf2;
                        String str4;
                        JsonElement jsonElement2;
                        C449201iB c449201iBLIZLLL;
                        List<String> listLIZ2;
                        JsonElement jsonElement3;
                        JsonElement jsonElement4;
                        C1HO1 c1ho1LIZJ;
                        String str5;
                        Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
                        C1018650cVQ c1018650cVQ = this.LIZ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C1018700cVV c1018700cVV = c1018700cVVLIZJ;
                        linkedHashMap.put("pic_rank", String.valueOf(i3 + 1));
                        linkedHashMap.put("click_area", "else");
                        Map<String, Object> mapLJII = c1018700cVV.LIZ().LJII();
                        if (mapLJII != null) {
                            linkedHashMap.putAll(mapLJII);
                        }
                        Map<String, Object> mapLJ = itemInfo.LJ();
                        if (mapLJ != null) {
                            linkedHashMap.putAll(mapLJ);
                        }
                        C1018650cVQ.LJJJJL(c1018650cVQ, "project_detail_click_pic", linkedHashMap);
                        C1018760cVb c1018760cVbLIZ = itemInfo.LIZ();
                        if (c1018760cVbLIZ == null || (strLIZIZ = c1018760cVbLIZ.LIZIZ()) == null) {
                            return;
                        }
                        switch (strLIZIZ.hashCode()) {
                            case -1527017799:
                                if (strLIZIZ.equals("foodBigImage")) {
                                    DitoViewModel ditoViewModel = this.LIZ.getDitoViewModel();
                                    Pair[] pairArr = new Pair[1];
                                    C1018750cVa c1018750cVaLIZ = c1018700cVVLIZJ.LIZ().LIZ();
                                    if (c1018750cVaLIZ != null) {
                                        c1ho0LIZIZ = c1018750cVaLIZ.LIZIZ();
                                    } else {
                                        c1ho0LIZIZ = null;
                                    }
                                    pairArr[0] = TuplesKt.to("data", new C1018770cVc(c1ho0LIZIZ, i3, itemInfo));
                                    DitoActionModel ditoActionModel = new DitoActionModel("openFoodBigImagePage", MapsKt__MapsKt.mutableMapOf(pairArr), null);
                                    C1018730cVY model4 = this.LIZ.getModel();
                                    if (model4 != null) {
                                        str = model4.LIZIZ.LIZIZ;
                                    } else {
                                        str = null;
                                    }
                                    ditoViewModel.LJIJJLI(new C1911960zkF(ditoActionModel, str, this.LIZ.getModel(), (Map) null, 24));
                                    break;
                                }
                                break;
                            case -273334448:
                                if (strLIZIZ.equals("buyerShow")) {
                                    DitoViewModel ditoViewModel2 = this.LIZ.getDitoViewModel();
                                    Pair[] pairArr2 = new Pair[1];
                                    Integer numValueOf3 = Integer.valueOf(JSBroadcastType.OPEN_RATE.getType());
                                    JSONObject jSONObject = new JSONObject();
                                    JsonObject jsonObjectLIZ = itemInfo.LIZ().LIZ();
                                    if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("buyer_show_id")) != null) {
                                        asString = jsonElement.getAsString();
                                    } else {
                                        asString = null;
                                    }
                                    jSONObject.put("buyer_show_id", asString);
                                    pairArr2[0] = TuplesKt.to("data", new C0CZT(numValueOf3, jSONObject));
                                    DitoActionModel ditoActionModel2 = new DitoActionModel("jsBroadcast", MapsKt__MapsKt.mutableMapOf(pairArr2), null);
                                    C1018730cVY model5 = this.LIZ.getModel();
                                    if (model5 != null) {
                                        str2 = model5.LIZIZ.LIZIZ;
                                    } else {
                                        str2 = null;
                                    }
                                    ditoViewModel2.LJIJJLI(new C1911960zkF(ditoActionModel2, str2, this.LIZ.getModel(), (Map) null, 24));
                                    break;
                                }
                                break;
                            case 442813399:
                                if (strLIZIZ.equals("defaultAction")) {
                                    DitoViewModel ditoViewModel3 = this.LIZ.getDitoViewModel();
                                    Pair[] pairArr3 = new Pair[1];
                                    C1018750cVa c1018750cVaLIZ2 = c1018700cVVLIZJ.LIZ().LIZ();
                                    if (c1018750cVaLIZ2 != null && (c2009607nHLIZ = c1018750cVaLIZ2.LIZ()) != null) {
                                        listLIZ = c2009607nHLIZ.LIZ();
                                    } else {
                                        listLIZ = null;
                                    }
                                    pairArr3[0] = TuplesKt.to("data", new C0CZ0(listLIZ, CollectionsKt__CollectionsKt.emptyList(), i3));
                                    DitoActionModel ditoActionModel3 = new DitoActionModel("openImagePreview", MapsKt__MapsKt.mutableMapOf(pairArr3), null);
                                    C1018730cVY model6 = this.LIZ.getModel();
                                    if (model6 != null) {
                                        str3 = model6.LIZIZ.LIZIZ;
                                    } else {
                                        str3 = null;
                                    }
                                    ditoViewModel3.LJIJJLI(new C1911960zkF(ditoActionModel3, str3, this.LIZ.getModel(), (Map) null, 24));
                                    break;
                                }
                                break;
                            case 511964817:
                                if (strLIZIZ.equals("videoAction")) {
                                    DitoViewModel ditoViewModel4 = this.LIZ.getDitoViewModel();
                                    Pair[] pairArr4 = new Pair[1];
                                    C409080FuB c409080FuBLIZIZ = itemInfo.LIZIZ().LIZIZ();
                                    if (c409080FuBLIZIZ != null) {
                                        strLIZIZ2 = c409080FuBLIZIZ.LIZIZ();
                                    } else {
                                        strLIZIZ2 = null;
                                    }
                                    JsonObject jsonObjectLIZ2 = itemInfo.LIZ().LIZ();
                                    if (jsonObjectLIZ2 != null && (jsonElement4 = jsonObjectLIZ2.get("poiId")) != null) {
                                        asString2 = jsonElement4.getAsString();
                                    } else {
                                        asString2 = null;
                                    }
                                    JsonObject jsonObjectLIZ3 = itemInfo.LIZ().LIZ();
                                    if (jsonObjectLIZ3 != null && (jsonElement3 = jsonObjectLIZ3.get("anchorSayIndex")) != null) {
                                        numValueOf = Integer.valueOf(jsonElement3.getAsInt());
                                    } else {
                                        numValueOf = null;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    C1018700cVV c1018700cVV2 = c1018700cVVLIZJ;
                                    JSONArray jSONArray = new JSONArray();
                                    C1018750cVa c1018750cVaLIZ3 = c1018700cVV2.LIZ().LIZ();
                                    if (c1018750cVaLIZ3 != null && (c449201iBLIZLLL = c1018750cVaLIZ3.LIZLLL()) != null && (listLIZ2 = c449201iBLIZLLL.LIZ()) != null) {
                                        Iterator<T> it = listLIZ2.iterator();
                                        while (it.hasNext()) {
                                            jSONArray.put(it.next());
                                        }
                                    }
                                    jSONObject2.put("aweme_ids", jSONArray);
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("is_life_daren_item", ProfileManager.VERSION);
                                    jSONObject3.put("enter_from", "project_detail_page");
                                    jSONObject3.put("detail_daren_enter_method", "top_pic");
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                    JsonObject jsonObjectLIZ4 = itemInfo.LIZ().LIZ();
                                    if (jsonObjectLIZ4 != null && (jsonElement2 = jsonObjectLIZ4.get("anchorSayIndex")) != null) {
                                        numValueOf2 = Integer.valueOf(jsonElement2.getAsInt());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    pairArr4[0] = TuplesKt.to("data", new C16BL(strLIZIZ2, null, 0, null, asString2, numValueOf, 21, 12, 12, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, null, numValueOf2, null, null, null));
                                    DitoActionModel ditoActionModel4 = new DitoActionModel("openPoiFeed", MapsKt__MapsKt.mutableMapOf(pairArr4), null);
                                    C1018730cVY model7 = this.LIZ.getModel();
                                    if (model7 != null) {
                                        str4 = model7.LIZIZ.LIZIZ;
                                    } else {
                                        str4 = null;
                                    }
                                    ditoViewModel4.LJIJJLI(new C1911960zkF(ditoActionModel4, str4, this.LIZ.getModel(), (Map) null, 24));
                                    break;
                                }
                                break;
                            case 772733267:
                                if (strLIZIZ.equals("previewImageDetailPage")) {
                                    DitoViewModel ditoViewModel5 = this.LIZ.getDitoViewModel();
                                    Pair[] pairArr5 = new Pair[1];
                                    C1018750cVa c1018750cVaLIZ4 = c1018700cVVLIZJ.LIZ().LIZ();
                                    if (c1018750cVaLIZ4 != null) {
                                        c1ho1LIZJ = c1018750cVaLIZ4.LIZJ();
                                    } else {
                                        c1ho1LIZJ = null;
                                    }
                                    pairArr5[0] = TuplesKt.to("data", new C1018780cVd(c1ho1LIZJ, i3));
                                    DitoActionModel ditoActionModel5 = new DitoActionModel("openPreviewImageDetailPage", MapsKt__MapsKt.mutableMapOf(pairArr5), null);
                                    C1018730cVY model8 = this.LIZ.getModel();
                                    if (model8 != null) {
                                        str5 = model8.LIZIZ.LIZIZ;
                                    } else {
                                        str5 = null;
                                    }
                                    ditoViewModel5.LJIJJLI(new C1911960zkF(ditoActionModel5, str5, this.LIZ.getModel(), (Map) null, 24));
                                    break;
                                }
                                break;
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(imageVO, "imageVO");
                List<C1018670cVS> listLIZLLL2 = imageVO.LIZLLL();
                if (listLIZLLL2 != null) {
                    C1018630cVO c1018630cVO = headImageView2.b;
                    c1018630cVO.getClass();
                    c1018630cVO.a = listLIZLLL2;
                    c1018630cVO.b = c1018590cVK;
                    c1018630cVO.c = c0b6a;
                    c1018630cVO.notifyDataSetChanged();
                }
            }
            HeadImageView headImageView3 = this.x;
            if (headImageView3 != null) {
                headImageView3.setOnPageSelectListener(new InterfaceC1018810cVg() { // from class: X.0cVT
                    @Override // X.InterfaceC1018810cVg
                    public final void LIZ(int i3) throws JSONException {
                        TextTabView textTabView = this.LIZ.y;
                        if (textTabView != null) {
                            textTabView.setCurrentIndex(i3);
                        }
                        this.LIZ.LJJJJIZL(i3, "scroll");
                        C1018650cVQ c1018650cVQ = this.LIZ;
                        if (c1018650cVQ.E) {
                            c1018650cVQ.E = false;
                            HandlerC1018690cVU handlerC1018690cVU = c1018650cVQ.F;
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            messageObtain.obj = Integer.valueOf(i3);
                            handlerC1018690cVU.sendMessageDelayed(messageObtain, c1018700cVVLIZJ.LIZ().LJ());
                            return;
                        }
                        QmiHandler.removeCallbacksAndMessages2(c1018650cVQ.F, null);
                        this.LIZ.LJJJJJ(i3);
                    }
                });
            }
            C2181008Zp c2181008ZpLJI = c1018700cVVLIZJ.LIZ().LJI();
            if (c2181008ZpLJI != null) {
                TextTabView textTabView = this.y;
                if (textTabView != null) {
                    textTabView.setVO(c2181008ZpLJI);
                }
                TextTabView textTabView2 = this.y;
                if (textTabView2 != null) {
                    textTabView2.setOnTabSelectListener(new C08NU() { // from class: X.0cVW
                        @Override // X.C08NU
                        public final void LIZ(C2193208bn singleTabVO) {
                            Intrinsics.checkNotNullParameter(singleTabVO, "singleTabVO");
                            this.LIZ.LJJJJIZL(singleTabVO.LIZ(), "click");
                            HeadImageView headImageView4 = this.LIZ.x;
                            if (headImageView4 != null) {
                                headImageView4.a.setCurrentItem(singleTabVO.LIZ(), false);
                            }
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r6 = this;
            super.onCreate()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "inflater_manager"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof X.C1018880cVn
            r5 = 0
            if (r0 == 0) goto Lda
            X.0cVn r2 = (X.C1018880cVn) r2
            if (r2 == 0) goto Lda
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131567008(0x7f0d21a0, float:1.8759574E38)
            android.view.View r2 = r2.LIZ(r1, r0, r6)
            if (r2 == 0) goto Ldb
            r0 = 2131380151(0x7f0a47b7, float:1.8380583E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.locallife.pdp.headimage.view.HeadImageView r0 = (com.bytedance.locallife.pdp.headimage.view.HeadImageView) r0
        L33:
            r6.x = r0
            if (r2 == 0) goto Ld7
            r0 = 2131404948(0x7f0aa894, float:1.8430877E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.locallife.pdp.headimage.view.TextTabView r1 = (com.bytedance.locallife.pdp.headimage.view.TextTabView) r1
        L40:
            r6.y = r1
            if (r1 == 0) goto L51
            r0 = 10
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C1906080zal.LIZIZ(r0)
            r1.setRadius(r0)
        L51:
            if (r2 == 0) goto Ld5
            r0 = 2131371198(0x7f0a24be, float:1.8362424E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
        L5c:
            r6.z = r0
            if (r2 == 0) goto Ld3
            r0 = 2131380024(0x7f0a4738, float:1.8380325E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L67:
            r6.A = r0
            X.0cVK r0 = new X.0cVK
            r0.<init>()
            r6.B = r0
            r6.addView(r2)
            X.0cVK r1 = r6.B
            r2 = 0
            if (r1 == 0) goto L92
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto Ld1
            java.lang.Object r0 = r0.LIZJ()
            X.0cVV r0 = (X.C1018700cVV) r0
            if (r0 == 0) goto Ld1
            X.0cVR r0 = r0.LIZ()
            if (r0 == 0) goto Ld1
            int r0 = r0.LIZJ()
        L90:
            r1.LIZ = r0
        L92:
            X.0cVK r4 = r6.B
            if (r4 == 0) goto L9a
            X.0zsE r0 = r6.v
            r4.LIZIZ = r0
        L9a:
            r3 = 1
            if (r4 == 0) goto Lb8
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r6.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "view_screen_is_full"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto Lae
            r5 = r1
        Lae:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r0 = r0 ^ 1
            r4.LIZJ = r0
        Lb8:
            android.view.View r1 = r6.A
            if (r1 == 0) goto Lc9
            X.0cVK r0 = r6.B
            if (r0 == 0) goto Lc6
            boolean r0 = r0.LIZJ
            if (r0 != r3) goto Lc6
            r2 = 8
        Lc6:
            r1.setVisibility(r2)
        Lc9:
            X.0zmQ r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIZILJ()
            r0.LIZJ()
            return
        Ld1:
            r0 = 0
            goto L90
        Ld3:
            r0 = r5
            goto L67
        Ld5:
            r0 = r5
            goto L5c
        Ld7:
            r1 = r5
            goto L40
        Lda:
            r2 = r5
        Ldb:
            r0 = r5
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1018650cVQ.onCreate():void");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.car.HeadImageDitoView", "com_bytedance_locallife_pdp_headimage_card_HeadImageDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.03z8] */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.08ce] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(int r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1018650cVQ.LJJJJJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018650cVQ(Context context, InterfaceC1916910zsE interfaceC1916910zsE) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = interfaceC1916910zsE;
        this.D = new AObjectS161S0100000_23(this, 94);
        this.E = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0cVU
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Integer num;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        Object obj = msg.obj;
                        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                            this.r.LJJJJJ(num.intValue());
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HeadImageDitoView_<init>_pointDelayHandler");
        this.F = (HandlerC1018690cVU) transmitHandler;
        this.H = new LinkedHashSet();
        this.I = "";
        this.f2815J = true;
    }

    public final void LJJJJIZL(int i, String actionType) {
        C1018700cVV c1018700cVVLIZJ;
        C1018660cVR c1018660cVRLIZ;
        List<C1018670cVS> listLIZLLL;
        C1018670cVS c1018670cVS;
        Map<String, Object> mapLJ;
        C1018700cVV c1018700cVVLIZJ2;
        C1018660cVR c1018660cVRLIZ2;
        Map<String, Object> mapLJII;
        Unit unit;
        C1018700cVV c1018700cVVLIZJ3;
        C1018660cVR c1018660cVRLIZ3;
        List<C1018670cVS> listLIZLLL2;
        C1018670cVS c1018670cVS2;
        String strLIZJ;
        String strLIZJ2;
        Unit unit2;
        C1018700cVV c1018700cVVLIZJ4;
        C1018660cVR c1018660cVRLIZ4;
        List<C1018670cVS> listLIZLLL3;
        C1018670cVS c1018670cVS3;
        Map<String, Object> mapLJ2;
        C1018700cVV c1018700cVVLIZJ5;
        C1018660cVR c1018660cVRLIZ5;
        Map<String, Object> mapLJII2;
        C1018700cVV c1018700cVVLIZJ6;
        C1018660cVR c1018660cVRLIZ6;
        List<C1018670cVS> listLIZLLL4;
        C1018670cVS c1018670cVS4;
        C1018700cVV c1018700cVVLIZJ7;
        C1018660cVR c1018660cVRLIZ7;
        List<C1018670cVS> listLIZLLL5;
        C1018670cVS c1018670cVS5;
        Unit unit3;
        C1018700cVV c1018700cVVLIZJ8;
        C1018660cVR c1018660cVRLIZ8;
        List<C1018670cVS> listLIZLLL6;
        C1018670cVS c1018670cVS6;
        Map<String, Object> mapLJ3;
        C1018700cVV c1018700cVVLIZJ9;
        C1018660cVR c1018660cVRLIZ9;
        Map<String, Object> mapLJII3;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Unit unit4 = null;
        if (!this.H.contains(Integer.valueOf(i))) {
            this.H.add(Integer.valueOf(i));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screen_width", Integer.valueOf(C305480BrT.LIZJ()));
            linkedHashMap.put("screen_height", Integer.valueOf(C305480BrT.LIZIZ()));
            linkedHashMap.put("isHeightThanWidth", Integer.valueOf(C305480BrT.LIZJ() - C305480BrT.LIZIZ()));
            C1018730cVY model = getModel();
            if (model != null && (c1018700cVVLIZJ9 = model.LIZJ()) != null && (c1018660cVRLIZ9 = c1018700cVVLIZJ9.LIZ()) != null && (mapLJII3 = c1018660cVRLIZ9.LJII()) != null) {
                linkedHashMap.putAll(mapLJII3);
            }
            try {
                C1018730cVY model2 = getModel();
                if (model2 != null && (c1018700cVVLIZJ8 = model2.LIZJ()) != null && (c1018660cVRLIZ8 = c1018700cVVLIZJ8.LIZ()) != null && (listLIZLLL6 = c1018660cVRLIZ8.LIZLLL()) != null && (c1018670cVS6 = listLIZLLL6.get(i)) != null && (mapLJ3 = c1018670cVS6.LJ()) != null) {
                    linkedHashMap.putAll(mapLJ3);
                    unit3 = Unit.INSTANCE;
                } else {
                    unit3 = null;
                }
                Result.m1866constructorimpl(unit3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.headimage.car.HeadImageDitoView", "mobPicShow", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LJJJJL(this, "show_poi_pic_operation", linkedHashMap);
        }
        if (this.f2815J) {
            this.f2815J = false;
            return;
        }
        try {
            C1018730cVY model3 = getModel();
            if (model3 != null && (c1018700cVVLIZJ3 = model3.LIZJ()) != null && (c1018660cVRLIZ3 = c1018700cVVLIZJ3.LIZ()) != null && (listLIZLLL2 = c1018660cVRLIZ3.LIZLLL()) != null && (c1018670cVS2 = listLIZLLL2.get(i)) != null && c1018670cVS2.LIZLLL() != null) {
                C1018730cVY model4 = getModel();
                if (model4 != null && (c1018700cVVLIZJ7 = model4.LIZJ()) != null && (c1018660cVRLIZ7 = c1018700cVVLIZJ7.LIZ()) != null && (listLIZLLL5 = c1018660cVRLIZ7.LIZLLL()) != null && (c1018670cVS5 = listLIZLLL5.get(i)) != null) {
                    strLIZJ = c1018670cVS5.LIZJ();
                } else {
                    strLIZJ = null;
                }
                if (!Intrinsics.areEqual(strLIZJ, this.I)) {
                    C1018730cVY model5 = getModel();
                    if (model5 == null || (c1018700cVVLIZJ6 = model5.LIZJ()) == null || (c1018660cVRLIZ6 = c1018700cVVLIZJ6.LIZ()) == null || (listLIZLLL4 = c1018660cVRLIZ6.LIZLLL()) == null || (c1018670cVS4 = listLIZLLL4.get(i)) == null || (strLIZJ2 = c1018670cVS4.LIZJ()) == null) {
                        strLIZJ2 = "";
                    }
                    this.I = strLIZJ2;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("action_type", actionType);
                    C1018730cVY model6 = getModel();
                    if (model6 != null && (c1018700cVVLIZJ5 = model6.LIZJ()) != null && (c1018660cVRLIZ5 = c1018700cVVLIZJ5.LIZ()) != null && (mapLJII2 = c1018660cVRLIZ5.LJII()) != null) {
                        linkedHashMap2.putAll(mapLJII2);
                    }
                    try {
                        C1018730cVY model7 = getModel();
                        if (model7 != null && (c1018700cVVLIZJ4 = model7.LIZJ()) != null && (c1018660cVRLIZ4 = c1018700cVVLIZJ4.LIZ()) != null && (listLIZLLL3 = c1018660cVRLIZ4.LIZLLL()) != null && (c1018670cVS3 = listLIZLLL3.get(i)) != null && (mapLJ2 = c1018670cVS3.LJ()) != null) {
                            linkedHashMap2.putAll(mapLJ2);
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.m1866constructorimpl(unit2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.lo.pd.headimage.car.HeadImageDitoView", "mobPicShow", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    LJJJJL(this, "project_detail_pic_tab_operation", linkedHashMap2);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.lo.pd.headimage.car.HeadImageDitoView", "mobPicShow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        C1018730cVY model8 = getModel();
        if (model8 != null && (c1018700cVVLIZJ2 = model8.LIZJ()) != null && (c1018660cVRLIZ2 = c1018700cVVLIZJ2.LIZ()) != null && (mapLJII = c1018660cVRLIZ2.LJII()) != null) {
            linkedHashMap3.putAll(mapLJII);
        }
        try {
            C1018730cVY model9 = getModel();
            if (model9 != null && (c1018700cVVLIZJ = model9.LIZJ()) != null && (c1018660cVRLIZ = c1018700cVVLIZJ.LIZ()) != null && (listLIZLLL = c1018660cVRLIZ.LIZLLL()) != null && (c1018670cVS = listLIZLLL.get(i)) != null && (mapLJ = c1018670cVS.LJ()) != null) {
                linkedHashMap3.putAll(mapLJ);
                unit4 = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit4);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.lo.pd.headimage.car.HeadImageDitoView", "mobPicShow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th4));
        }
        LJJJJL(this, "project_detail_slide_pic", linkedHashMap3);
    }

    public static void LJJJJL(C1018650cVQ c1018650cVQ, String str, Map map) {
        String str2;
        c1018650cVQ.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "project_detail_page");
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            try {
                if (entry.getValue() instanceof Double) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Double");
                    str2 = (String) linkedHashMap.put(key, String.valueOf((int) ((Double) value).doubleValue()));
                } else {
                    str2 = (String) linkedHashMap.put(entry.getKey(), entry.getValue().toString());
                }
                Result.m1866constructorimpl(str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.headimage.car.HeadImageDitoView", "trae", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        for (Map.Entry<String, Object> entry2 : C1015650cQa.LJFF(c1018650cVQ, "c0.d0").entrySet()) {
            Object value2 = entry2.getValue();
            if (value2 != null) {
                try {
                    Result.m1866constructorimpl((String) linkedHashMap.put(entry2.getKey(), value2.toString()));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.lo.pd.headimage.car.HeadImageDitoView", "trae", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        InterfaceC1916910zsE interfaceC1916910zsE = c1018650cVQ.v;
        if (interfaceC1916910zsE != null) {
            new C16OB(interfaceC1916910zsE).LIZIZ(str, linkedHashMap);
        }
    }
}
