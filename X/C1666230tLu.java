package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sticker.IInteractStickerService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.StickerAttrStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666230tLu extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0tMy
            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                String string = getContext().getString(R.string.__res_0x7f117a5f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
                String str;
                String str2;
                String str3;
                String str4;
                String poiId;
                PoiStruct poiStruct;
                PoiStruct poiStruct2;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                Integer numValueOf = null;
                if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN4.LIZJ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN3.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN2.LIZLLL;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str3);
                InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
                    str4 = c1665280tKN.LIZ;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                getInteractStickerParams();
                eventMapBuilderNewBuilder.appendParam("prop_id", (String) null);
                InteractStickerStruct data = getData();
                if (data != null && (poiStruct2 = data.getPoiStruct()) != null) {
                    poiId = poiStruct2.getPoiId();
                } else {
                    poiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
                InteractStickerStruct data2 = getData();
                if (data2 != null && (poiStruct = data2.getPoiStruct()) != null) {
                    numValueOf = Integer.valueOf(poiStruct.poiType);
                }
                eventMapBuilderNewBuilder.appendParam("poi_type", numValueOf);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_prop_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "mobBubbleClick", "()V", "0");
            }

            @Override // X.AbstractC1666920tN1
            public final void LIZIZ() {
                PoiStruct poiStruct;
                String poiId;
                String str;
                String str2;
                PoiStruct poiStruct2;
                String str3;
                String str4;
                String str5;
                Integer numValueOf;
                C1665280tKN c1665280tKN;
                PoiStruct poiStruct3;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                PoiStruct poiStruct4;
                PoiStruct poiStruct5;
                PoiStruct poiStruct6;
                String str6;
                String poiId2;
                PoiStruct poiStruct7;
                LIZJ();
                InteractStickerStruct data = getData();
                String str7 = null;
                if (data != null && (poiStruct = data.getPoiStruct()) != null && poiStruct.getPoiId() != null) {
                    InteractStickerParams interactStickerParams = getInteractStickerParams();
                    if (interactStickerParams != null && (str6 = interactStickerParams.LJI) != null && str6.length() != 0) {
                        IInteractStickerService iInteractStickerServiceLJII = InteractStickerServiceImpl.LJII();
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        InteractStickerStruct data2 = getData();
                        if (data2 != null && (poiStruct7 = data2.getPoiStruct()) != null) {
                            poiId2 = poiStruct7.getPoiId();
                        } else {
                            poiId2 = null;
                        }
                        iInteractStickerServiceLJII.LJ(context2, poiId2, getInteractStickerParams());
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//poi/detail");
                    C207643167a c207643167a = new C207643167a();
                    InteractStickerStruct data3 = getData();
                    if (data3 != null && (poiStruct6 = data3.getPoiStruct()) != null) {
                        poiId = poiStruct6.getPoiId();
                    } else {
                        poiId = null;
                    }
                    c207643167a.LJII = poiId;
                    InteractStickerStruct data4 = getData();
                    if (data4 != null && (poiStruct5 = data4.getPoiStruct()) != null) {
                        str = poiStruct5.poiName;
                    } else {
                        str = null;
                    }
                    c207643167a.LJIIJ = str;
                    InteractStickerStruct data5 = getData();
                    if (data5 != null && (poiStruct4 = data5.getPoiStruct()) != null) {
                        str2 = poiStruct4.typeCode;
                    } else {
                        str2 = null;
                    }
                    c207643167a.LJIIJJI = str2;
                    InteractStickerStruct data6 = getData();
                    if (data6 != null) {
                        poiStruct2 = data6.getPoiStruct();
                    } else {
                        poiStruct2 = null;
                    }
                    c207643167a.LJ(poiStruct2);
                    c207643167a.LJJIIZI = "click_poi_prop";
                    InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                    if (interactStickerParams2 != null && (c1665280tKN4 = interactStickerParams2.LJIJI) != null) {
                        str3 = c1665280tKN4.LIZ;
                    } else {
                        str3 = null;
                    }
                    c207643167a.LJIILIIL = str3;
                    c207643167a.LJJIJIIJI = "0";
                    c207643167a.LJJIIJZLJL = "click_poi_prop";
                    InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                    if (interactStickerParams3 != null && (c1665280tKN3 = interactStickerParams3.LJIJI) != null) {
                        str4 = c1665280tKN3.LIZJ;
                    } else {
                        str4 = null;
                    }
                    c207643167a.LJJIFFI = str4;
                    InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                    if (interactStickerParams4 != null && (c1665280tKN2 = interactStickerParams4.LJIJI) != null) {
                        str5 = c1665280tKN2.LIZIZ;
                    } else {
                        str5 = null;
                    }
                    c207643167a.LJJJJJL = str5;
                    InteractStickerStruct data7 = getData();
                    if (data7 != null && (poiStruct3 = data7.getPoiStruct()) != null) {
                        numValueOf = Integer.valueOf(poiStruct3.getPoiSubTitleType());
                    } else {
                        numValueOf = null;
                    }
                    c207643167a.LJJIJIIJIL = String.valueOf(numValueOf);
                    InteractStickerParams interactStickerParams5 = getInteractStickerParams();
                    if (interactStickerParams5 != null && (c1665280tKN = interactStickerParams5.LJIJI) != null) {
                        str7 = c1665280tKN.LIZLLL;
                    }
                    c207643167a.LJJJJJ = str7;
                    smartRouteBuildRoute.withParam("poi_bundle", c207643167a.LJI());
                    smartRouteBuildRoute.open();
                }
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
                String str;
                String str2;
                String str3;
                String str4;
                String poiStickerId;
                String poiId;
                Integer numValueOf;
                String str5;
                String str6;
                String str7;
                String str8;
                PoiStruct poiStruct;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                String poiStickerId2;
                C1665280tKN c1665280tKN4;
                PoiStruct poiStruct2;
                PoiStruct poiStruct3;
                C1665280tKN c1665280tKN5;
                C1665280tKN c1665280tKN6;
                C1665280tKN c1665280tKN7;
                C1665280tKN c1665280tKN8;
                String str9;
                String poiId2;
                PoiStruct poiStruct4;
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                String poiId3 = null;
                if (interactStickerParams != null && (str9 = interactStickerParams.LJI) != null && str9.length() != 0) {
                    IInteractStickerService iInteractStickerServiceLJII = InteractStickerServiceImpl.LJII();
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    InteractStickerStruct data = getData();
                    if (data != null && (poiStruct4 = data.getPoiStruct()) != null) {
                        poiId2 = poiStruct4.getPoiId();
                    } else {
                        poiId2 = null;
                    }
                    iInteractStickerServiceLJII.LJI(context2, poiId2, getInteractStickerParams());
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN8 = interactStickerParams2.LJIJI) != null) {
                    str = c1665280tKN8.LIZJ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN7 = interactStickerParams3.LJIJI) != null) {
                    str2 = c1665280tKN7.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str2);
                InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                if (interactStickerParams4 != null && (c1665280tKN6 = interactStickerParams4.LJIJI) != null) {
                    str3 = c1665280tKN6.LIZLLL;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str3);
                InteractStickerParams interactStickerParams5 = getInteractStickerParams();
                if (interactStickerParams5 != null && (c1665280tKN5 = interactStickerParams5.LJIJI) != null) {
                    str4 = c1665280tKN5.LIZ;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                StickerAttrStruct stickerAttrStructLIZJ = C1338670kpa.LIZJ(getData());
                String str10 = "";
                if (stickerAttrStructLIZJ == null || (poiStickerId = stickerAttrStructLIZJ.getPoiStickerId()) == null) {
                    poiStickerId = "";
                }
                eventMapBuilderNewBuilder.appendParam("prop_id", poiStickerId);
                InteractStickerStruct data2 = getData();
                if (data2 != null && (poiStruct3 = data2.getPoiStruct()) != null) {
                    poiId = poiStruct3.getPoiId();
                } else {
                    poiId = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
                InteractStickerStruct data3 = getData();
                if (data3 != null && (poiStruct2 = data3.getPoiStruct()) != null) {
                    numValueOf = Integer.valueOf(poiStruct2.poiType);
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("poi_type", numValueOf);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_prop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "mobClickSticker", "()V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                InteractStickerParams interactStickerParams6 = getInteractStickerParams();
                if (interactStickerParams6 != null && (c1665280tKN4 = interactStickerParams6.LJIJI) != null) {
                    str5 = c1665280tKN4.LIZ;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", str5);
                StickerAttrStruct stickerAttrStructLIZJ2 = C1338670kpa.LIZJ(getData());
                if (stickerAttrStructLIZJ2 != null && (poiStickerId2 = stickerAttrStructLIZJ2.getPoiStickerId()) != null) {
                    str10 = poiStickerId2;
                }
                eventMapBuilderNewBuilder2.appendParam("prop_id", str10);
                InteractStickerParams interactStickerParams7 = getInteractStickerParams();
                if (interactStickerParams7 != null && (c1665280tKN3 = interactStickerParams7.LJIJI) != null) {
                    str6 = c1665280tKN3.LIZJ;
                } else {
                    str6 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", str6);
                InteractStickerParams interactStickerParams8 = getInteractStickerParams();
                if (interactStickerParams8 != null && (c1665280tKN2 = interactStickerParams8.LJIJI) != null) {
                    str7 = c1665280tKN2.LIZLLL;
                } else {
                    str7 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("log_pb", str7);
                InteractStickerParams interactStickerParams9 = getInteractStickerParams();
                if (interactStickerParams9 != null && (c1665280tKN = interactStickerParams9.LJIJI) != null) {
                    str8 = c1665280tKN.LIZIZ;
                } else {
                    str8 = null;
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", str8);
                InteractStickerStruct data4 = getData();
                if (data4 != null && (poiStruct = data4.getPoiStruct()) != null) {
                    poiId3 = poiStruct.getPoiId();
                }
                eventMapBuilderNewBuilder2.appendParam("poi_id", poiId3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("poi_sticker_toast_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.poi.PoiInteractStickerView", "mobClickSticker", "()V", "0");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1666920tN1, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.p.PoiInteractStickerView", "com_ss_android_ugc_aweme_sticker_common_poi_PoiInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }
}
