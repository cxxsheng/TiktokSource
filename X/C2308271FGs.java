package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.mammon.audiosdk.structures.SAMICoreServerEvent;
import com.mammon.audiosdk.structures.SAMICoreTtsResult;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1FGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308271FGs implements SAMICoreCallBackListener {
    public volatile SAMICore LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public InterfaceC2308291FGu LIZJ;

    public final void LIZIZ() {
        int iSAMICoreSetProperty;
        SAMICore sAMICore = this.LIZ;
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        ToolsLogUtil.d(streamTTS, "sdk stopProcess");
        if (sAMICore != null && sAMICore.getHandle() == 0) {
            ToolsLogUtil.e(streamTTS, "real stopProcess but handle is 0");
            return;
        }
        ToolsLogUtil.d(streamTTS, "real stopProcess start");
        if (sAMICore != null) {
            iSAMICoreSetProperty = sAMICore.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyID_Stream_Play_TTS_Online_Force_Finish, null);
        } else {
            iSAMICoreSetProperty = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real stopProcess end,ret:");
        sb.append(iSAMICoreSetProperty);
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
    }

    public final void LIZ() {
        Long lValueOf;
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroySamiHandler hasInit:");
        sb.append(this.LIZIZ.get());
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        boolean z = true;
        if (!this.LIZIZ.compareAndSet(true, false)) {
            ToolsLogUtil.d(streamTTS, "release pre");
            return;
        }
        SAMICore sAMICore = this.LIZ;
        if (sAMICore == null || sAMICore.getHandle() != 0) {
            z = false;
        }
        if (!z) {
            ToolsLogUtil.d(streamTTS, "real destroySamiHandlerInner start");
            SAMICore sAMICore2 = this.LIZ;
            if (sAMICore2 != null) {
                sAMICore2.SAMICoreDestroyHandle();
            }
            SAMICore sAMICore3 = this.LIZ;
            if (sAMICore3 != null) {
                sAMICore3.setListener(null);
            }
            this.LIZ = null;
            ToolsLogUtil.d(streamTTS, "real destroySamiHandlerInner end");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("real destroySamiHandlerInner err, handle = ");
            SAMICore sAMICore4 = this.LIZ;
            if (sAMICore4 != null) {
                lValueOf = Long.valueOf(sAMICore4.getHandle());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb2));
        }
        InterfaceC2308291FGu interfaceC2308291FGu = this.LIZJ;
        if (interfaceC2308291FGu != null) {
            interfaceC2308291FGu.onDestroy();
        }
        this.LIZJ = null;
    }

    @Override // com.mammon.audiosdk.SAMICoreCallBackListener
    public final void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
        Integer numValueOf;
        SAMICoreDataType sAMICoreDataType;
        String string;
        int i;
        SAMICoreDataType sAMICoreDataType2;
        String str;
        JSONArray jSONArrayOptJSONArray;
        Integer numValueOf2;
        Object[] objArr;
        SAMICoreDataType sAMICoreDataType3;
        SAMICoreDataType sAMICoreDataType4;
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageReceived-->type:");
        SAMICoreDataType sAMICoreDataType5 = null;
        if (sAMICoreCallBackEventType != null) {
            numValueOf = Integer.valueOf(sAMICoreCallBackEventType.getValue());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" dataType:");
        if (sAMICoreBlock != null) {
            sAMICoreDataType = sAMICoreBlock.dataType;
        } else {
            sAMICoreDataType = null;
        }
        sb.append(sAMICoreDataType);
        sb.append(" data:");
        if (sAMICoreBlock != null) {
            string = sAMICoreBlock.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        if (sAMICoreCallBackEventType == null) {
            i = -1;
        } else {
            i = C2308281FGt.LIZIZ[sAMICoreCallBackEventType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onMessageReceived: type = ");
                            sb2.append(sAMICoreCallBackEventType);
                            sb2.append(", dataType = ");
                            if (sAMICoreBlock != null) {
                                sAMICoreDataType5 = sAMICoreBlock.dataType;
                            }
                            sb2.append(sAMICoreDataType5);
                            ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb2));
                            return;
                        }
                        if (sAMICoreBlock != null) {
                            sAMICoreDataType4 = sAMICoreBlock.dataType;
                        } else {
                            sAMICoreDataType4 = null;
                        }
                        if (sAMICoreDataType4 == SAMICoreDataType.SAMICoreDataType_WebSocket_Connection_Event) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("TTS_WebSocketStateChanged, data type not support: ");
                        if (sAMICoreBlock != null) {
                            sAMICoreDataType5 = sAMICoreBlock.dataType;
                        }
                        sb3.append(sAMICoreDataType5);
                        ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb3));
                        return;
                    }
                    if (sAMICoreBlock != null) {
                        sAMICoreDataType3 = sAMICoreBlock.dataType;
                    } else {
                        sAMICoreDataType3 = null;
                    }
                    if (sAMICoreDataType3 != SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("TTS_Failed, data type not support: ");
                        if (sAMICoreBlock != null) {
                            sAMICoreDataType5 = sAMICoreBlock.dataType;
                        }
                        sb4.append(sAMICoreDataType5);
                        ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb4));
                        return;
                    }
                    Object obj = sAMICoreBlock.audioData[0];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.mammon.audiosdk.structures.SAMICoreServerEvent");
                    SAMICoreServerEvent sAMICoreServerEvent = (SAMICoreServerEvent) obj;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("TTS_Failed, ret: ");
                    sb5.append(Integer.valueOf(sAMICoreServerEvent.statusCode));
                    sb5.append('-');
                    sb5.append(sAMICoreServerEvent.statusText);
                    ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb5));
                    InterfaceC2308291FGu interfaceC2308291FGu = this.LIZJ;
                    if (interfaceC2308291FGu == null) {
                        return;
                    }
                    int i2 = sAMICoreServerEvent.statusCode;
                    String statusText = sAMICoreServerEvent.statusText;
                    Intrinsics.checkNotNullExpressionValue(statusText, "statusText");
                    String taskId = sAMICoreServerEvent.taskId;
                    Intrinsics.checkNotNullExpressionValue(taskId, "taskId");
                    interfaceC2308291FGu.LJLL(i2, statusText, taskId);
                    return;
                }
                if (sAMICoreBlock == null) {
                    return;
                }
                if (sAMICoreBlock.dataType != SAMICoreDataType.SAMICoreDataType_WebSocket_Server_Event) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("TTS_Finished, data type not support: ");
                    sb6.append(sAMICoreBlock.dataType);
                    ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb6));
                    return;
                }
                SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
                SAMICore sAMICore = this.LIZ;
                if (sAMICore != null && (numValueOf2 = Integer.valueOf(sAMICore.SAMICoreGetPropertyById(SAMICorePropertyId.SAMICorePropertyID_Play_TTS_Performance, sAMICoreProperty))) != null && numValueOf2.intValue() == 0 && (objArr = sAMICoreProperty.dataObjectArray) != null) {
                    Object obj2 = objArr[0];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    str = (String) obj2;
                    InterfaceC2308291FGu interfaceC2308291FGu2 = this.LIZJ;
                    if (interfaceC2308291FGu2 != null) {
                        interfaceC2308291FGu2.LIZLLL(str);
                    }
                } else {
                    str = "";
                }
                Object obj3 = sAMICoreBlock.audioData[0];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.mammon.audiosdk.structures.SAMICoreServerEvent");
                SAMICoreServerEvent sAMICoreServerEvent2 = (SAMICoreServerEvent) obj3;
                if (sAMICoreServerEvent2.statusCode == 20000000 && (jSONArrayOptJSONArray = new JSONObject(sAMICoreServerEvent2.textMsg).optJSONArray("files")) != null && jSONArrayOptJSONArray.length() > 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("TTS_Finished, ret: ");
                    sb7.append(jSONArrayOptJSONArray.get(0));
                    sb7.append(" content:");
                    sb7.append(sAMICoreServerEvent2.textMsg);
                    ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb7));
                    InterfaceC2308291FGu interfaceC2308291FGu3 = this.LIZJ;
                    if (interfaceC2308291FGu3 != null) {
                        interfaceC2308291FGu3.LIZ(jSONArrayOptJSONArray.get(0).toString(), sAMICoreServerEvent2.taskId);
                    }
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("TTS_Finished, audioStuckReportData: ");
                sb8.append(str);
                ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb8));
                return;
            }
            if (sAMICoreBlock != null && (sAMICoreDataType2 = sAMICoreBlock.dataType) != null) {
                int i3 = C2308281FGt.LIZ[sAMICoreDataType2.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        return;
                    }
                } else {
                    Object obj4 = sAMICoreBlock.audioData[0];
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.mammon.audiosdk.structures.SAMICoreTtsResult");
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("fetch firet audio len ");
                    sb9.append(((SAMICoreTtsResult) obj4).data.length);
                    ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb9));
                    InterfaceC2308291FGu interfaceC2308291FGu4 = this.LIZJ;
                    if (interfaceC2308291FGu4 == null) {
                        return;
                    }
                    interfaceC2308291FGu4.LIZIZ();
                    return;
                }
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("TTS_GetResulted, data type not support: ");
            if (sAMICoreBlock != null) {
                sAMICoreDataType5 = sAMICoreBlock.dataType;
            }
            sb10.append(sAMICoreDataType5);
            ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb10));
            return;
        }
        if (sAMICoreBlock == null) {
            return;
        }
        Object obj5 = sAMICoreBlock.audioData[0];
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.mammon.audiosdk.structures.SAMICoreServerEvent");
        SAMICoreServerEvent sAMICoreServerEvent3 = (SAMICoreServerEvent) obj5;
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("TTS_Started:");
        sb11.append(sAMICoreServerEvent3.statusCode);
        ToolsLogUtil.e(streamTTS, StringBuilderCache.release(sb11));
        int i4 = sAMICoreServerEvent3.statusCode;
        if (i4 == 20000000) {
            InterfaceC2308291FGu interfaceC2308291FGu5 = this.LIZJ;
            if (interfaceC2308291FGu5 == null) {
                return;
            }
            interfaceC2308291FGu5.LIZJ();
            return;
        }
        InterfaceC2308291FGu interfaceC2308291FGu6 = this.LIZJ;
        if (interfaceC2308291FGu6 == null) {
            return;
        }
        String statusText2 = sAMICoreServerEvent3.statusText;
        Intrinsics.checkNotNullExpressionValue(statusText2, "statusText");
        String taskId2 = sAMICoreServerEvent3.taskId;
        Intrinsics.checkNotNullExpressionValue(taskId2, "taskId");
        interfaceC2308291FGu6.LJLL(i4, statusText2, taskId2);
    }
}
