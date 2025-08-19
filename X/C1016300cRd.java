package X;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016300cRd {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC1016490cRw LIZ;
    public final NearbyPageType LIZIZ;
    public final NearbyHalfScreenStruct LIZJ;
    public final C1016250cRY LIZLLL;
    public final C1016190cRS LJ;
    public final C1016180cRR LJFF;
    public final C1016210cRU LJI;
    public final C1016200cRT LJII;

    public final void LIZ() {
        C995490bu4.LJFF("nearbyHalfScreenRedirect", this.LIZLLL);
        C995490bu4.LJFF("nearbyHalfScreenContainerFreezeHeight", this.LJ);
        C995490bu4.LJFF("nearbyHalfScreenChangeHeight", this.LJFF);
        C995490bu4.LJFF("nearbyHalfCloseContainer", this.LJI);
        C995490bu4.LIZIZ("nearbyHalfScreenChangeArrowColor", this.LJII);
    }

    public final void LIZIZ() {
        C995490bu4.LIZIZ("nearbyHalfScreenRedirect", this.LIZLLL);
        C995490bu4.LIZIZ("nearbyHalfScreenContainerFreezeHeight", this.LJ);
        C995490bu4.LIZIZ("nearbyHalfScreenChangeHeight", this.LJFF);
        C995490bu4.LIZIZ("nearbyHalfCloseContainer", this.LJI);
        C995490bu4.LIZIZ("nearbyHalfScreenChangeArrowColor", this.LJII);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cRY] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cRS] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0cRR] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cRU] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0cRT] */
    public C1016300cRd(InterfaceC1016490cRw listener, NearbyPageType pageType, NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = listener;
        this.LIZIZ = pageType;
        this.LIZJ = nearbyHalfScreenStruct;
        this.LIZLLL = new JsEventSubscriber() { // from class: X.0cRY
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                String id;
                String string2;
                String id2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent: redirectSubscriber  ");
                XReadableMap params = jsEvent.getParams();
                Integer style = null;
                if (params != null) {
                    string = params.getString("schema");
                } else {
                    string = null;
                }
                sb.append(string);
                StringBuilderCache.release(sb);
                String strLIZ = C1016050cRE.LIZ(jsEvent, this.a.LIZ.LIZLLL());
                String str = "";
                if (C1009520cGh.LIZ(strLIZ)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct2 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct2 != null) {
                            style = nearbyHalfScreenStruct2.getStyle();
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct3 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct3 != null && (id2 = nearbyHalfScreenStruct3.getId()) != null) {
                            str = id2;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, str, "redirect", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (string2 = params2.getString("schema")) != null && string2.length() != 0) {
                    this.a.LIZ.redirect(string2);
                    return;
                }
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.LIZIZ);
                if (nearbyHalfDialogMobHelperLIZ2 != null) {
                    NearbyHalfScreenStruct nearbyHalfScreenStruct4 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct4 != null) {
                        style = nearbyHalfScreenStruct4.getStyle();
                    }
                    int iLIZIZ2 = C547560LSt.LIZIZ(0, style);
                    NearbyHalfScreenStruct nearbyHalfScreenStruct5 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct5 != null && (id = nearbyHalfScreenStruct5.getId()) != null) {
                        str = id;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ2, 0, iLIZIZ2, str, "redirect", "empty_schema", null, 32);
                }
            }
        };
        this.LJ = new JsEventSubscriber() { // from class: X.0cRS
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                String id;
                String id2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent: fixedHeightSubscriber   ");
                XReadableMap params = jsEvent.getParams();
                Integer style = null;
                if (params != null) {
                    boolValueOf = Boolean.valueOf(XCollectionsKt.optBoolean(params, "freezed", false));
                } else {
                    boolValueOf = null;
                }
                sb.append(C547560LSt.LIZLLL(boolValueOf, false));
                StringBuilderCache.release(sb);
                String strLIZLLL = this.a.LIZ.LIZLLL();
                String strLIZ = C1016050cRE.LIZ(jsEvent, strLIZLLL);
                String str = "";
                if (C1009520cGh.LIZ(strLIZ)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct2 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct2 != null) {
                            style = nearbyHalfScreenStruct2.getStyle();
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct3 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct3 != null && (id2 = nearbyHalfScreenStruct3.getId()) != null) {
                            str = id2;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, str, "fixed_height", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    boolValueOf2 = Boolean.valueOf(XCollectionsKt.optBoolean(params2, "freezed", false));
                } else {
                    boolValueOf2 = null;
                }
                boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf2, false);
                C1009660cGv.LIZ(new C965880b8J(strLIZLLL, zLIZLLL));
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.LIZIZ);
                if (nearbyHalfDialogMobHelperLIZ2 != null) {
                    NearbyHalfScreenStruct nearbyHalfScreenStruct4 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct4 != null) {
                        style = nearbyHalfScreenStruct4.getStyle();
                    }
                    int iLIZIZ2 = C547560LSt.LIZIZ(0, style);
                    NearbyHalfScreenStruct nearbyHalfScreenStruct5 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct5 != null && (id = nearbyHalfScreenStruct5.getId()) != null) {
                        str = id;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ2, 1, iLIZIZ2, str, "fixed_height", null, C547560LSt.LIZ(Boolean.valueOf(zLIZLLL)), 16);
                }
            }
        };
        this.LJFF = new JsEventSubscriber() { // from class: X.0cRR
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Integer numValueOf;
                String id;
                Integer numValueOf2;
                String id2;
                String id3;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent: changeHeightSubscriber  ");
                XReadableMap params = jsEvent.getParams();
                Integer style = null;
                if (params != null) {
                    numValueOf = Integer.valueOf(XCollectionsKt.optInt(params, "action", 0));
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append('}');
                StringBuilderCache.release(sb);
                String strLIZLLL = this.a.LIZ.LIZLLL();
                String strLIZ = C1016050cRE.LIZ(jsEvent, strLIZLLL);
                String str = "";
                if (C1009520cGh.LIZ(strLIZ)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct2 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct2 != null) {
                            style = nearbyHalfScreenStruct2.getStyle();
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct3 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct3 != null && (id3 = nearbyHalfScreenStruct3.getId()) != null) {
                            str = id3;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, str, "change_height", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (numValueOf2 = Integer.valueOf(XCollectionsKt.optInt(params2, "action", 0))) == null || (numValueOf2.intValue() != 1 && numValueOf2.intValue() != 2)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ2 != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct4 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct4 != null) {
                            style = nearbyHalfScreenStruct4.getStyle();
                        }
                        int iLIZIZ2 = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct5 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct5 != null && (id = nearbyHalfScreenStruct5.getId()) != null) {
                            str = id;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ2, 0, iLIZIZ2, str, "change_height", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                C1009660cGv.LIZ(new C965870b8I(strLIZLLL, numValueOf2.intValue()));
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW3 = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ3 = C987810bhg.LIZ(this.a.LIZIZ);
                if (nearbyHalfDialogMobHelperLIZ3 != null) {
                    NearbyHalfScreenStruct nearbyHalfScreenStruct6 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct6 != null) {
                        style = nearbyHalfScreenStruct6.getStyle();
                    }
                    int iLIZIZ3 = C547560LSt.LIZIZ(0, style);
                    NearbyHalfScreenStruct nearbyHalfScreenStruct7 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct7 != null && (id2 = nearbyHalfScreenStruct7.getId()) != null) {
                        str = id2;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ3, 1, iLIZIZ3, str, "change_height", null, numValueOf2, 16);
                }
            }
        };
        this.LJI = new JsEventSubscriber() { // from class: X.0cRU
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Boolean boolValueOf;
                String strOptString;
                String id;
                String id2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String strLIZLLL = this.a.LIZ.LIZLLL();
                String strLIZ = C1016050cRE.LIZ(jsEvent, strLIZLLL);
                String str = "";
                Integer style = null;
                if (C1009520cGh.LIZ(strLIZ)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct2 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct2 != null) {
                            style = nearbyHalfScreenStruct2.getStyle();
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct3 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct3 == null || (id2 = nearbyHalfScreenStruct3.getId()) == null) {
                            id2 = "";
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, id2, "close_jsb", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    boolValueOf = Boolean.valueOf(XCollectionsKt.optBoolean(params, "show_entrance_anim", true));
                } else {
                    boolValueOf = null;
                }
                boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, true);
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    strOptString = XCollectionsKt.optString(params2, "close_type", "");
                } else {
                    strOptString = null;
                }
                C1009660cGv.LIZ(new C965860b8H(strLIZLLL, zLIZLLL, strOptString));
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.LIZIZ);
                if (nearbyHalfDialogMobHelperLIZ2 != null) {
                    NearbyHalfScreenStruct nearbyHalfScreenStruct4 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct4 != null) {
                        style = nearbyHalfScreenStruct4.getStyle();
                    }
                    int iLIZIZ2 = C547560LSt.LIZIZ(0, style);
                    NearbyHalfScreenStruct nearbyHalfScreenStruct5 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct5 != null && (id = nearbyHalfScreenStruct5.getId()) != null) {
                        str = id;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ2, 1, iLIZIZ2, str, "close_jsb", null, null, 48);
                }
            }
        };
        this.LJII = new JsEventSubscriber() { // from class: X.0cRT
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strOptString;
                String strOptString2;
                String id;
                String id2;
                String id3;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent: changeArrowColorSubscriber  ");
                XReadableMap params = jsEvent.getParams();
                Integer style = null;
                if (params != null) {
                    strOptString = XCollectionsKt.optString(params, "color", "");
                } else {
                    strOptString = null;
                }
                String str = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                sb.append(strOptString);
                StringBuilderCache.release(sb);
                String strLIZLLL = this.a.LIZ.LIZLLL();
                String strLIZ = C1016050cRE.LIZ(jsEvent, strLIZLLL);
                if (C1009520cGh.LIZ(strLIZ)) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct2 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct2 != null) {
                            style = nearbyHalfScreenStruct2.getStyle();
                        }
                        int iLIZIZ = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct3 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct3 != null && (id3 = nearbyHalfScreenStruct3.getId()) != null) {
                            str = id3;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, str, "change_arrow_color", strLIZ, null, 32);
                        return;
                    }
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null || (strOptString2 = XCollectionsKt.optString(params2, "color", "")) == null) {
                    strOptString2 = "";
                }
                if (strOptString2.length() == 0) {
                    C972830bJW<NearbyHalfDialogMobHelper> c972830bJW2 = NearbyHalfDialogMobHelper.LIZJ;
                    NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.a.LIZIZ);
                    if (nearbyHalfDialogMobHelperLIZ2 != null) {
                        NearbyHalfScreenStruct nearbyHalfScreenStruct4 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct4 != null) {
                            style = nearbyHalfScreenStruct4.getStyle();
                        }
                        int iLIZIZ2 = C547560LSt.LIZIZ(0, style);
                        NearbyHalfScreenStruct nearbyHalfScreenStruct5 = this.a.LIZJ;
                        if (nearbyHalfScreenStruct5 != null && (id2 = nearbyHalfScreenStruct5.getId()) != null) {
                            str = id2;
                        }
                        NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ2, 0, iLIZIZ2, str, "change_arrow_color", "invalidate_color", null, 32);
                        return;
                    }
                    return;
                }
                C1009660cGv.LIZ(new C965890b8K(strLIZLLL, strOptString2));
                C972830bJW<NearbyHalfDialogMobHelper> c972830bJW3 = NearbyHalfDialogMobHelper.LIZJ;
                NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ3 = C987810bhg.LIZ(this.a.LIZIZ);
                if (nearbyHalfDialogMobHelperLIZ3 != null) {
                    NearbyHalfScreenStruct nearbyHalfScreenStruct6 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct6 != null) {
                        style = nearbyHalfScreenStruct6.getStyle();
                    }
                    int iLIZIZ3 = C547560LSt.LIZIZ(0, style);
                    NearbyHalfScreenStruct nearbyHalfScreenStruct7 = this.a.LIZJ;
                    if (nearbyHalfScreenStruct7 != null && (id = nearbyHalfScreenStruct7.getId()) != null) {
                        str = id;
                    }
                    NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ3, 1, iLIZIZ3, str, "change_arrow_color", null, null, 48);
                }
            }
        };
    }
}
