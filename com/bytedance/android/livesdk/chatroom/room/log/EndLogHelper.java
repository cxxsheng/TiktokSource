package com.bytedance.android.livesdk.chatroom.room.log;

import X.C1614140rzt;
import X.C928320a9j;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.utils.InjectedService;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.format.Spm;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndLogHelper {
    public static final EndLogHelper LIZ = new EndLogHelper();
    public static final boolean LIZIZ;

    static {
        boolean zBooleanValue;
        InjectedService.INSTANCE.getClass();
        Function0<Boolean> function0 = InjectedService.LIZ;
        if (function0 != null) {
            zBooleanValue = function0.invoke().booleanValue();
        } else {
            zBooleanValue = false;
        }
        LIZIZ = zBooleanValue;
    }

    @JvmStatic
    public static final void markEndRoomSync(Map<String, Object> map, int i) {
        if (map == null) {
            return;
        }
        map.put("endRoom", Integer.valueOf(i));
    }

    @JvmStatic
    public static final void markRoomErrorSync(Map<String, Object> map, int i) {
        if (map == null) {
            return;
        }
        map.put("roomError", Integer.valueOf(i));
    }

    @JvmStatic
    public static final void markEndMicAsync(int i, ITrackData iTrackData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("endMic", Integer.valueOf(i));
        LIZ(iTrackData, "endMicRoom", "room_end_mic", linkedHashMap);
    }

    @JvmStatic
    public static final void markRoomErrorAsync(int i, ITrackData iTrackData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("roomError", Integer.valueOf(i));
        LIZ(iTrackData, "roomError", "room_error", linkedHashMap);
    }

    @JvmStatic
    public static final void markEndRoomSyncForStopRoomInternal(Map<String, Object> map, int i, int i2) {
        if (map == null) {
        }
        switch (i2) {
            case 1:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 29);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 35);
                                            break;
                                        case 18:
                                            map.put("endRoom", 41);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 65);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 47);
                                break;
                            }
                        } else {
                            map.put("endRoom", 23);
                            break;
                        }
                    } else {
                        map.put("endRoom", 59);
                        break;
                    }
                } else {
                    map.put("endRoom", 53);
                    break;
                }
                break;
            case 2:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 30);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 36);
                                            break;
                                        case 18:
                                            map.put("endRoom", 42);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 66);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 48);
                                break;
                            }
                        } else {
                            map.put("endRoom", 24);
                            break;
                        }
                    } else {
                        map.put("endRoom", 60);
                        break;
                    }
                } else {
                    map.put("endRoom", 54);
                    break;
                }
                break;
            case 3:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 31);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 37);
                                            break;
                                        case 18:
                                            map.put("endRoom", 43);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 67);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 49);
                                break;
                            }
                        } else {
                            map.put("endRoom", 25);
                            break;
                        }
                    } else {
                        map.put("endRoom", 61);
                        break;
                    }
                } else {
                    map.put("endRoom", 55);
                    break;
                }
            case 4:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 32);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 38);
                                            break;
                                        case 18:
                                            map.put("endRoom", 44);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 68);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 50);
                                break;
                            }
                        } else {
                            map.put("endRoom", 26);
                            break;
                        }
                    } else {
                        map.put("endRoom", 62);
                        break;
                    }
                } else {
                    map.put("endRoom", 56);
                    break;
                }
                break;
            case 5:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 33);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 39);
                                            break;
                                        case 18:
                                            map.put("endRoom", 45);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 69);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 51);
                                break;
                            }
                        } else {
                            map.put("endRoom", 27);
                            break;
                        }
                    } else {
                        map.put("endRoom", 63);
                        break;
                    }
                } else {
                    map.put("endRoom", 57);
                    break;
                }
                break;
            case 6:
                if (i != 6) {
                    if (i != 9) {
                        if (i != 14) {
                            if (i != 21) {
                                if (i != 22) {
                                    switch (i) {
                                        case 16:
                                            map.put("endRoom", 34);
                                            break;
                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                            map.put("endRoom", 40);
                                            break;
                                        case 18:
                                            map.put("endRoom", 46);
                                            break;
                                    }
                                } else {
                                    map.put("endRoom", 70);
                                    break;
                                }
                            } else {
                                map.put("endRoom", 52);
                                break;
                            }
                        } else {
                            map.put("endRoom", 28);
                            break;
                        }
                    } else {
                        map.put("endRoom", 64);
                        break;
                    }
                } else {
                    map.put("endRoom", 58);
                    break;
                }
        }
    }

    @JvmStatic
    public static final void LIZ(ITrackData iTrackData, String eventName, String prefixTag, Map<String, Object> map) {
        String spm;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(prefixTag, "prefixTag");
        LIZ.getClass();
        if (!LIZIZ || iTrackData == null || iTrackData.isIgnored() || (spm = iTrackData.getSpm()) == null || Intrinsics.areEqual(spm, "")) {
            return;
        }
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ(spm);
        HashMap map2 = new HashMap();
        map2.putAll(map);
        spmLIZ.args(map2);
        spmLIZ.addArg("eventName", eventName);
        spmLIZ.addArg("name", iTrackData.getClass().getSimpleName());
        C928320a9j.LIZ(spmLIZ, prefixTag);
    }
}
