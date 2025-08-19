package X;

import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0s1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615240s1f extends ActivityBaseTimeMonitor {
    public final long LIZJ;
    public final int LIZLLL;
    public final JSONObject LJ;
    public String LJFF;
    public Long LJI;
    public boolean LJII;
    public String LJIIIIZZ;

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        ActivityBaseTimeMonitor.LJFF(jSONObject, "containerType", this.LJIIIIZZ);
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final String LIZIZ() {
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                return "ttlive_short_touch_unknown_stage_duration";
            }
            return "ttlive_short_touch_full_link_stage2_duration";
        }
        return "ttlive_short_touch_full_link_stage1_duration";
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZJ() {
        JSONObject jSONObject = new JSONObject();
        ActivityBaseTimeMonitor.LJFF(jSONObject, "roomId", Long.valueOf(this.LIZJ));
        ActivityBaseTimeMonitor.LJFF(jSONObject, "startStep", this.LJFF);
        return jSONObject;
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
        if (this.LJII) {
            return null;
        }
        this.LJII = true;
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            Long l = timeEventMap.get("ST_ICONMODEL_ONCREATE");
            Long l2 = timeEventMap.get("GET_ICON_VIEW");
            if (l != null && l2 != null) {
                long jLongValue = l2.longValue();
                long jLongValue2 = l.longValue();
                if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                    long j = jLongValue - jLongValue2;
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "get_iconview_cost_time", Long.valueOf(j));
                    Long lValueOf = Long.valueOf(j);
                    if (lValueOf != null) {
                        lValueOf.longValue();
                        Long l3 = timeEventMap.get("GET_ICON_VIEW");
                        Long l4 = timeEventMap.get("CREATE_HYBRID_VIEW_START");
                        if (l3 != null && l4 != null) {
                            long jLongValue3 = l4.longValue();
                            long jLongValue4 = l3.longValue();
                            if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                                long j2 = jLongValue3 - jLongValue4;
                                ActivityBaseTimeMonitor.LJFF(jSONObject, "start_create_hybrid_view_cost_time", Long.valueOf(j2));
                                Long lValueOf2 = Long.valueOf(j2);
                                if (lValueOf2 != null) {
                                    lValueOf2.longValue();
                                    Long l5 = timeEventMap.get("CREATE_HYBRID_VIEW_START");
                                    Long l6 = timeEventMap.get("CREATE_HYBRID_VIEW_END");
                                    if (l5 != null && l6 != null) {
                                        long jLongValue5 = l6.longValue();
                                        long jLongValue6 = l5.longValue();
                                        if (jLongValue6 > 0 && jLongValue5 > 0 && jLongValue5 >= jLongValue6) {
                                            long j3 = jLongValue5 - jLongValue6;
                                            ActivityBaseTimeMonitor.LJFF(jSONObject, "create_hybrid_view_cost_time", Long.valueOf(j3));
                                            Long lValueOf3 = Long.valueOf(j3);
                                            if (lValueOf3 != null) {
                                                lValueOf3.longValue();
                                                Long l7 = timeEventMap.get("CREATE_HYBRID_VIEW_END");
                                                Long l8 = timeEventMap.get("LOAD_URL_START");
                                                if (l7 != null && l8 != null) {
                                                    long jLongValue7 = l8.longValue();
                                                    long jLongValue8 = l7.longValue();
                                                    if (jLongValue8 > 0 && jLongValue7 > 0 && jLongValue7 >= jLongValue8) {
                                                        long j4 = jLongValue7 - jLongValue8;
                                                        ActivityBaseTimeMonitor.LJFF(jSONObject, "start_load_url_cost_time", Long.valueOf(j4));
                                                        Long lValueOf4 = Long.valueOf(j4);
                                                        if (lValueOf4 != null) {
                                                            lValueOf4.longValue();
                                                            Long l9 = timeEventMap.get("LOAD_URL_START");
                                                            Long l10 = timeEventMap.get("LOAD_URL_END");
                                                            if (l9 != null && l10 != null) {
                                                                long jLongValue9 = l10.longValue();
                                                                long jLongValue10 = l9.longValue();
                                                                if (jLongValue10 > 0 && jLongValue9 > 0 && jLongValue9 >= jLongValue10) {
                                                                    long j5 = jLongValue9 - jLongValue10;
                                                                    ActivityBaseTimeMonitor.LJFF(jSONObject, "load_url_cost_time", Long.valueOf(j5));
                                                                    Long lValueOf5 = Long.valueOf(j5);
                                                                    if (lValueOf5 != null) {
                                                                        lValueOf5.longValue();
                                                                        Long l11 = timeEventMap.get("LOAD_URL_END");
                                                                        Long l12 = timeEventMap.get("ON_PAGE_FINISHED");
                                                                        if (l11 != null && l12 != null) {
                                                                            long jLongValue11 = l12.longValue();
                                                                            long jLongValue12 = l11.longValue();
                                                                            if (jLongValue12 > 0 && jLongValue11 > 0 && jLongValue11 >= jLongValue12) {
                                                                                long j6 = jLongValue11 - jLongValue12;
                                                                                ActivityBaseTimeMonitor.LJFF(jSONObject, "onPageFinish_cost_time", Long.valueOf(j6));
                                                                                Long lValueOf6 = Long.valueOf(j6);
                                                                                if (lValueOf6 != null) {
                                                                                    lValueOf6.longValue();
                                                                                    Long l13 = timeEventMap.get("ST_ICONMODEL_ONCREATE");
                                                                                    Long l14 = timeEventMap.get("ON_PAGE_FINISHED");
                                                                                    if (l13 != null && l14 != null) {
                                                                                        long jLongValue13 = l14.longValue();
                                                                                        long jLongValue14 = l13.longValue();
                                                                                        if (jLongValue14 > 0 && jLongValue13 > 0 && jLongValue13 >= jLongValue14) {
                                                                                            long j7 = jLongValue13 - jLongValue14;
                                                                                            ActivityBaseTimeMonitor.LJFF(jSONObject, "stage2_cost_time", Long.valueOf(j7));
                                                                                            Long lValueOf7 = Long.valueOf(j7);
                                                                                            if (lValueOf7 != null) {
                                                                                                lValueOf7.longValue();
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
            return null;
        }
        JSONObject jSONObject2 = this.LJ;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702306eoLJJIJ3 = interfaceC1613830rzOLIZJ.LJJIJ()) != null) {
            value = interfaceC1702306eoLJJIJ3.getValue();
        } else {
            value = null;
        }
        Long l15 = timeEventMap.get("ST_WIDGET_ONCREATE");
        if (value != null && l15 != null) {
            long jLongValue15 = l15.longValue();
            long jLongValue16 = value.longValue();
            if (jLongValue16 > 0 && jLongValue15 > 0 && jLongValue15 >= jLongValue16) {
                long j8 = jLongValue15 - jLongValue16;
                ActivityBaseTimeMonitor.LJFF(jSONObject2, "widget_oncreate_cost_time", Long.valueOf(j8));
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
                Long lValueOf8 = Long.valueOf(j8);
                if (lValueOf8 != null) {
                    lValueOf8.longValue();
                    Long l16 = timeEventMap.get("ST_WIDGET_ONCREATE");
                    Long l17 = timeEventMap.get("FETCH_ST_DATA_START");
                    if (l16 != null && l17 != null) {
                        long jLongValue17 = l17.longValue();
                        long jLongValue18 = l16.longValue();
                        if (jLongValue18 > 0 && jLongValue17 > 0 && jLongValue17 >= jLongValue18) {
                            long j9 = jLongValue17 - jLongValue18;
                            ActivityBaseTimeMonitor.LJFF(jSONObject2, "start_request_cost_time", Long.valueOf(j9));
                            if (this.LJFF == null) {
                                this.LJFF = "onCreate";
                                this.LJI = timeEventMap.get("ST_WIDGET_ONCREATE");
                            }
                            Long lValueOf9 = Long.valueOf(j9);
                            if (lValueOf9 != null) {
                                lValueOf9.longValue();
                                Long l18 = timeEventMap.get("FETCH_ST_DATA_START");
                                Long l19 = timeEventMap.get("FETCH_ST_DATA_END");
                                if (l18 != null && l19 != null) {
                                    long jLongValue19 = l19.longValue();
                                    long jLongValue20 = l18.longValue();
                                    if (jLongValue20 > 0 && jLongValue19 > 0 && jLongValue19 >= jLongValue20) {
                                        long j10 = jLongValue19 - jLongValue20;
                                        ActivityBaseTimeMonitor.LJFF(jSONObject2, "request_cost_time", Long.valueOf(j10));
                                        Long lValueOf10 = Long.valueOf(j10);
                                        if (lValueOf10 != null) {
                                            lValueOf10.longValue();
                                            Long l20 = timeEventMap.get("FETCH_ST_DATA_END");
                                            Long l21 = timeEventMap.get("STI_FRAMEWORK_LOAD");
                                            if (l20 != null && l21 != null) {
                                                long jLongValue21 = l21.longValue();
                                                long jLongValue22 = l20.longValue();
                                                if (jLongValue22 > 0 && jLongValue21 > 0 && jLongValue21 >= jLongValue22) {
                                                    long j11 = jLongValue21 - jLongValue22;
                                                    ActivityBaseTimeMonitor.LJFF(jSONObject2, "sti_load_cost_time", Long.valueOf(j11));
                                                    Long lValueOf11 = Long.valueOf(j11);
                                                    if (lValueOf11 != null) {
                                                        lValueOf11.longValue();
                                                        InterfaceC1613830rzO interfaceC1613830rzOLIZJ3 = C1689206ch.LIZJ(0L, null);
                                                        if (interfaceC1613830rzOLIZJ3 != null && (interfaceC1702306eoLJJIJ = interfaceC1613830rzOLIZJ3.LJJIJ()) != null) {
                                                            value2 = interfaceC1702306eoLJJIJ.getValue();
                                                        } else {
                                                            value2 = null;
                                                        }
                                                        Long l22 = timeEventMap.get("STI_FRAMEWORK_LOAD");
                                                        if (value2 != null && l22 != null) {
                                                            long jLongValue23 = l22.longValue();
                                                            long jLongValue24 = value2.longValue();
                                                            if (jLongValue24 > 0 && jLongValue23 > 0 && jLongValue23 >= jLongValue24) {
                                                                long j12 = jLongValue23 - jLongValue24;
                                                                ActivityBaseTimeMonitor.LJFF(jSONObject2, "stage1_cost_time_from_start_live", Long.valueOf(j12));
                                                                Long lValueOf12 = Long.valueOf(j12);
                                                                if (lValueOf12 != null) {
                                                                    lValueOf12.longValue();
                                                                    Long l23 = this.LJI;
                                                                    Long l24 = timeEventMap.get("STI_FRAMEWORK_LOAD");
                                                                    if (l23 != null && l24 != null) {
                                                                        long jLongValue25 = l24.longValue();
                                                                        long jLongValue26 = l23.longValue();
                                                                        if (jLongValue26 > 0 && jLongValue25 > 0 && jLongValue25 >= jLongValue26) {
                                                                            long j13 = jLongValue25 - jLongValue26;
                                                                            ActivityBaseTimeMonitor.LJFF(jSONObject2, "stage1_cost_time", Long.valueOf(j13));
                                                                            Long lValueOf13 = Long.valueOf(j13);
                                                                            if (lValueOf13 != null) {
                                                                                lValueOf13.longValue();
                                                                                return jSONObject2;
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

    public C1615240s1f(long j, int i) {
        InterfaceC1702306eo<Long> interfaceC1702306eoLJJIJ;
        this.LIZJ = j;
        this.LIZLLL = i;
        JSONObject jSONObject = new JSONObject();
        this.LJ = jSONObject;
        if (i == 1) {
            Map<String, C01O4> map = C0UX4.LIZ;
            Map mapLIZJ = C0UX4.LIZJ(Long.valueOf(j), "short_touch");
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
}
