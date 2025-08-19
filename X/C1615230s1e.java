package X;

import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0s1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615230s1e extends ActivityBaseTimeMonitor {
    public final long LIZJ;
    public final String LIZLLL = "top_right_banner";
    public final JSONObject LJ;
    public String LJFF;
    public Long LJI;
    public String LJII;
    public final boolean LJIIIIZZ;

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        ActivityBaseTimeMonitor.LJFF(jSONObject, "containerType", this.LJII);
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final String LIZIZ() {
        String str = this.LIZLLL;
        if (Intrinsics.areEqual(str, "top_right_banner")) {
            return "ttlive_banner_top_full_link_duration";
        }
        if (Intrinsics.areEqual(str, "bottom_banner")) {
            return "ttlive_banner_bottom_full_link_duration";
        }
        return "ttlive_banner_type_unknown_duration";
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZJ() {
        JSONObject jSONObject = new JSONObject();
        ActivityBaseTimeMonitor.LJFF(jSONObject, "roomId", Long.valueOf(this.LIZJ));
        ActivityBaseTimeMonitor.LJFF(jSONObject, "startStep", this.LJFF);
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final void LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LJIIIIZZ) {
            super.LIZLLL(name);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LJ(Map<String, Long> timeEventMap) {
        Long value;
        Long value2;
        InterfaceC1702306eo<Long> interfaceC1702306eoLJJIJ;
        Long value3;
        InterfaceC1702306eo<Long> interfaceC1702306eoLJJIJ2;
        InterfaceC1702306eo<Long> interfaceC1702306eoLJJIJ3;
        Intrinsics.checkNotNullParameter(timeEventMap, "timeEventMap");
        JSONObject jSONObject = this.LJ;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702306eoLJJIJ3 = interfaceC1613830rzOLIZJ.LJJIJ()) != null) {
            value = interfaceC1702306eoLJJIJ3.getValue();
        } else {
            value = null;
        }
        Long l = timeEventMap.get("BANNER_WIDGET_ONLOAD");
        if (value != null && l != null) {
            long jLongValue = l.longValue();
            long jLongValue2 = value.longValue();
            if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "onLoad_cost_time", Long.valueOf(jLongValue - jLongValue2));
                if (this.LJFF == null) {
                    this.LJFF = "startRoom";
                    InterfaceC1613830rzO interfaceC1613830rzOLIZJ2 = C1689206ch.LIZJ(0L, null);
                    if (interfaceC1613830rzOLIZJ2 != null && (interfaceC1702306eoLJJIJ2 = interfaceC1613830rzOLIZJ2.LJJIJ()) != null) {
                        value3 = interfaceC1702306eoLJJIJ2.getValue();
                    } else {
                        value3 = null;
                    }
                    this.LJI = value3;
                }
            }
        }
        Long l2 = timeEventMap.get("BANNER_WIDGET_ONLOAD");
        Long l3 = timeEventMap.get("FETCH_BANNER_DATA_START");
        if (l2 != null && l3 != null) {
            long jLongValue3 = l3.longValue();
            long jLongValue4 = l2.longValue();
            if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                long j = jLongValue3 - jLongValue4;
                ActivityBaseTimeMonitor.LJFF(jSONObject, "start_request_cost_time", Long.valueOf(j));
                if (this.LJFF == null) {
                    this.LJFF = "onLoad";
                    this.LJI = timeEventMap.get("BANNER_WIDGET_ONLOAD");
                }
                Long lValueOf = Long.valueOf(j);
                if (lValueOf != null) {
                    lValueOf.longValue();
                    Long l4 = timeEventMap.get("FETCH_BANNER_DATA_START");
                    Long l5 = timeEventMap.get("FETCH_BANNER_DATA_END");
                    if (l4 != null && l5 != null) {
                        long jLongValue5 = l5.longValue();
                        long jLongValue6 = l4.longValue();
                        if (jLongValue6 > 0 && jLongValue5 > 0 && jLongValue5 >= jLongValue6) {
                            long j2 = jLongValue5 - jLongValue6;
                            ActivityBaseTimeMonitor.LJFF(jSONObject, "request_cost_time", Long.valueOf(j2));
                            Long lValueOf2 = Long.valueOf(j2);
                            if (lValueOf2 != null) {
                                lValueOf2.longValue();
                                Long l6 = timeEventMap.get("FETCH_BANNER_DATA_END");
                                Long l7 = timeEventMap.get("PROCESS_BANNER_DATA_START");
                                if (l6 != null && l7 != null) {
                                    long jLongValue7 = l7.longValue();
                                    long jLongValue8 = l6.longValue();
                                    if (jLongValue8 > 0 && jLongValue7 > 0 && jLongValue7 >= jLongValue8) {
                                        long j3 = jLongValue7 - jLongValue8;
                                        ActivityBaseTimeMonitor.LJFF(jSONObject, "start_process_cost_time", Long.valueOf(j3));
                                        Long lValueOf3 = Long.valueOf(j3);
                                        if (lValueOf3 != null) {
                                            lValueOf3.longValue();
                                            Long l8 = timeEventMap.get("PROCESS_BANNER_DATA_START");
                                            Long l9 = timeEventMap.get("PROCESS_BANNER_DATA_END");
                                            if (l8 != null && l9 != null) {
                                                long jLongValue9 = l9.longValue();
                                                long jLongValue10 = l8.longValue();
                                                if (jLongValue10 > 0 && jLongValue9 > 0 && jLongValue9 >= jLongValue10) {
                                                    long j4 = jLongValue9 - jLongValue10;
                                                    ActivityBaseTimeMonitor.LJFF(jSONObject, "activity_banner_process_cost_time", Long.valueOf(j4));
                                                    Long lValueOf4 = Long.valueOf(j4);
                                                    if (lValueOf4 != null) {
                                                        lValueOf4.longValue();
                                                        Long l10 = timeEventMap.get("CREATE_HYBRID_VIEW_START");
                                                        Long l11 = timeEventMap.get("CREATE_HYBRID_VIEW_END");
                                                        if (l10 != null && l11 != null) {
                                                            long jLongValue11 = l11.longValue();
                                                            long jLongValue12 = l10.longValue();
                                                            if (jLongValue12 > 0 && jLongValue11 > 0 && jLongValue11 >= jLongValue12) {
                                                                long j5 = jLongValue11 - jLongValue12;
                                                                ActivityBaseTimeMonitor.LJFF(jSONObject, "hybrid_create_cost_time", Long.valueOf(j5));
                                                                Long lValueOf5 = Long.valueOf(j5);
                                                                if (lValueOf5 != null) {
                                                                    lValueOf5.longValue();
                                                                    Long l12 = timeEventMap.get("CREATE_HYBRID_VIEW_END");
                                                                    Long l13 = timeEventMap.get("LOAD_URL_START");
                                                                    if (l12 != null && l13 != null) {
                                                                        long jLongValue13 = l13.longValue();
                                                                        long jLongValue14 = l12.longValue();
                                                                        if (jLongValue14 > 0 && jLongValue13 > 0 && jLongValue13 >= jLongValue14) {
                                                                            long j6 = jLongValue13 - jLongValue14;
                                                                            ActivityBaseTimeMonitor.LJFF(jSONObject, "start_load_url_cost_time", Long.valueOf(j6));
                                                                            Long lValueOf6 = Long.valueOf(j6);
                                                                            if (lValueOf6 != null) {
                                                                                lValueOf6.longValue();
                                                                                Long l14 = timeEventMap.get("LOAD_URL_START");
                                                                                Long l15 = timeEventMap.get("LOAD_URL_END");
                                                                                if (l14 != null && l15 != null) {
                                                                                    long jLongValue15 = l15.longValue();
                                                                                    long jLongValue16 = l14.longValue();
                                                                                    if (jLongValue16 > 0 && jLongValue15 > 0 && jLongValue15 >= jLongValue16) {
                                                                                        long j7 = jLongValue15 - jLongValue16;
                                                                                        ActivityBaseTimeMonitor.LJFF(jSONObject, "load_url_cost_time", Long.valueOf(j7));
                                                                                        Long lValueOf7 = Long.valueOf(j7);
                                                                                        if (lValueOf7 != null) {
                                                                                            lValueOf7.longValue();
                                                                                            Long l16 = timeEventMap.get("LOAD_URL_END");
                                                                                            Long l17 = timeEventMap.get("ON_PAGE_FINISHED");
                                                                                            if (l16 != null && l17 != null) {
                                                                                                long jLongValue17 = l17.longValue();
                                                                                                long jLongValue18 = l16.longValue();
                                                                                                if (jLongValue18 > 0 && jLongValue17 > 0 && jLongValue17 >= jLongValue18) {
                                                                                                    long j8 = jLongValue17 - jLongValue18;
                                                                                                    ActivityBaseTimeMonitor.LJFF(jSONObject, "onPageFinish_cost_time", Long.valueOf(j8));
                                                                                                    Long lValueOf8 = Long.valueOf(j8);
                                                                                                    if (lValueOf8 != null) {
                                                                                                        lValueOf8.longValue();
                                                                                                        InterfaceC1613830rzO interfaceC1613830rzOLIZJ3 = C1689206ch.LIZJ(0L, null);
                                                                                                        if (interfaceC1613830rzOLIZJ3 != null && (interfaceC1702306eoLJJIJ = interfaceC1613830rzOLIZJ3.LJJIJ()) != null) {
                                                                                                            value2 = interfaceC1702306eoLJJIJ.getValue();
                                                                                                        } else {
                                                                                                            value2 = null;
                                                                                                        }
                                                                                                        Long l18 = timeEventMap.get("ON_PAGE_FINISHED");
                                                                                                        if (value2 != null && l18 != null) {
                                                                                                            long jLongValue19 = l18.longValue();
                                                                                                            long jLongValue20 = value2.longValue();
                                                                                                            if (jLongValue20 > 0 && jLongValue19 > 0 && jLongValue19 >= jLongValue20) {
                                                                                                                long j9 = jLongValue19 - jLongValue20;
                                                                                                                ActivityBaseTimeMonitor.LJFF(jSONObject, "total_cost_time_from_start_live", Long.valueOf(j9));
                                                                                                                Long lValueOf9 = Long.valueOf(j9);
                                                                                                                if (lValueOf9 != null) {
                                                                                                                    lValueOf9.longValue();
                                                                                                                    Long l19 = this.LJI;
                                                                                                                    Long l20 = timeEventMap.get("ON_PAGE_FINISHED");
                                                                                                                    if (l19 != null && l20 != null) {
                                                                                                                        long jLongValue21 = l20.longValue();
                                                                                                                        long jLongValue22 = l19.longValue();
                                                                                                                        if (jLongValue22 > 0 && jLongValue21 > 0 && jLongValue21 >= jLongValue22) {
                                                                                                                            long j10 = jLongValue21 - jLongValue22;
                                                                                                                            ActivityBaseTimeMonitor.LJFF(jSONObject, "total_cost_time", Long.valueOf(j10));
                                                                                                                            Long lValueOf10 = Long.valueOf(j10);
                                                                                                                            if (lValueOf10 != null) {
                                                                                                                                lValueOf10.longValue();
                                                                                                                                return jSONObject;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public C1615230s1e(long j, boolean z) {
        InterfaceC1702306eo<Long> interfaceC1702306eoLJJIJ;
        this.LIZJ = j;
        JSONObject jSONObject = new JSONObject();
        this.LJ = jSONObject;
        this.LJIIIIZZ = z;
        Map<String, C01O4> map = C0UX4.LIZ;
        Map mapLIZJ = C0UX4.LIZJ(Long.valueOf(j), "top_right_banner");
        if (mapLIZJ != null) {
            Long l = (Long) mapLIZJ.get("OPEN_LIVE_JSB_START");
            Long l2 = (Long) mapLIZJ.get("OPEN_LIVE_JSB_END");
            if (l != null && l2 != null) {
                long jLongValue = l2.longValue();
                long jLongValue2 = l.longValue();
                if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "activity_jsb_process_cost_time", Long.valueOf(jLongValue - jLongValue2));
                    this.LJFF = "jsb";
                    this.LJI = (Long) mapLIZJ.get("OPEN_LIVE_JSB_START");
                }
            }
            Long l3 = (Long) mapLIZJ.get("OPEN_LIVE_SCHEMA_START");
            Long l4 = (Long) mapLIZJ.get("OPEN_LIVE_SCHEMA_END");
            if (l3 != null && l4 != null) {
                long jLongValue3 = l4.longValue();
                long jLongValue4 = l3.longValue();
                if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "activity_schema_process_cost_time", Long.valueOf(jLongValue3 - jLongValue4));
                    if (this.LJFF == null) {
                        this.LJFF = "schema";
                        this.LJI = (Long) mapLIZJ.get("OPEN_LIVE_SCHEMA_START");
                    }
                }
            }
            Long l5 = (Long) mapLIZJ.get("OPEN_LIVE_SCHEMA_END");
            Long value = null;
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null);
            if (interfaceC1613830rzOLIZJ != null && (interfaceC1702306eoLJJIJ = interfaceC1613830rzOLIZJ.LJJIJ()) != null) {
                value = interfaceC1702306eoLJJIJ.getValue();
            }
            if (l5 != null && value != null) {
                long jLongValue5 = value.longValue();
                long jLongValue6 = l5.longValue();
                if (jLongValue6 > 0 && jLongValue5 > 0 && jLongValue5 >= jLongValue6) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "activity_enter_room_cost_time", Long.valueOf(jLongValue5 - jLongValue6));
                }
            }
        }
    }
}
