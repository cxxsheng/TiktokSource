package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.live.browser.jsbridge.base.GetLatestWRDSDataResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611630rvq extends AbstractC1411870mje<C1611650rvs, GetLatestWRDSDataResultModel> {
    public final DataCenter a;

    public C1611630rvq(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    public final String LJIIIIZZ(Object obj) throws JSONException {
        if (obj == null) {
            return null;
        }
        if (obj instanceof IInRoomBannerMessage) {
            JSONObject jSONObject = new JSONObject();
            IInRoomBannerMessage iInRoomBannerMessage = (IInRoomBannerMessage) obj;
            JsonObject extra = iInRoomBannerMessage.getExtra();
            if (extra != null) {
                jSONObject.put(MiPushMessage.KEY_EXTRA, extra.toString());
            }
            jSONObject.put("position", iInRoomBannerMessage.getPosition());
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return GsonProtectorUtils.toJson(GsonHelper.get(), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0rvr] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0rvr] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0rvr] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IMessageManager value;
        IWRDSMessageManager iWRDSMessageManager;
        String string;
        IWRDSSupportMessage iWRDSSupportMessage;
        IWRDSSupportMessage iWRDSSupportMessage2;
        WRDSManager value2;
        RoomDataSync roomDataSync;
        C1611650rvs params = (C1611650rvs) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(this.a, 0L);
            InterfaceC1702406ep<WRDSManager> interfaceC1702406epGa = roomDataContext.Ga();
            String wRDSSubKey = null;
            if (interfaceC1702406epGa != null && (value2 = interfaceC1702406epGa.getValue()) != null && (roomDataSync = value2.getRoomDataSync(strLIZ)) != null) {
                ?? r2 = new Object() { // from class: X.0rvr

                    @SerializedName("wrdsKey")
                    public String LIZ;

                    @SerializedName("wrdsSubKey")
                    public String LIZIZ;

                    @SerializedName("wrdsVersion")
                    public String LIZJ;

                    @SerializedName("wrdsData")
                    public String LIZLLL;

                    public final void LIZ(String str) {
                        this.LIZLLL = str;
                    }

                    public final void LIZIZ(String str) {
                        this.LIZ = str;
                    }

                    public final void LIZJ(String str) {
                        this.LIZIZ = str;
                    }

                    public final void LIZLLL(String str) {
                        this.LIZJ = str;
                    }
                };
                r2.LIZIZ(roomDataSync.getKey());
                r2.LIZLLL(String.valueOf(roomDataSync.getVersion()));
                r2.LIZ(LJIIIIZZ(roomDataSync.getDecodeValue()));
                GetLatestWRDSDataResultModel getLatestWRDSDataResultModel = new GetLatestWRDSDataResultModel();
                getLatestWRDSDataResultModel.LIZ(GetLatestWRDSDataResultModel.Code.Success);
                getLatestWRDSDataResultModel.LIZIZ(r2);
                finishWithResult(getLatestWRDSDataResultModel);
                return;
            }
            String strLIZIZ = params.LIZIZ();
            InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = roomDataContext.LJIIL();
            if (interfaceC1702406epLJIIL != null) {
                value = interfaceC1702406epLJIIL.getValue();
            } else {
                value = null;
            }
            if ((value instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) value) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Webcast");
                sb.append(strLIZ);
                IMessage newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage(StringBuilderCache.release(sb), strLIZIZ);
                if (newestWRDSMessage != null || (iWRDSMessageManager != null && (newestWRDSMessage = iWRDSMessageManager.getNewestWRDSMessage(String.valueOf(strLIZ), strLIZIZ)) != null)) {
                    ?? r3 = new Object() { // from class: X.0rvr

                        @SerializedName("wrdsKey")
                        public String LIZ;

                        @SerializedName("wrdsSubKey")
                        public String LIZIZ;

                        @SerializedName("wrdsVersion")
                        public String LIZJ;

                        @SerializedName("wrdsData")
                        public String LIZLLL;

                        public final void LIZ(String str) {
                            this.LIZLLL = str;
                        }

                        public final void LIZIZ(String str) {
                            this.LIZ = str;
                        }

                        public final void LIZJ(String str) {
                            this.LIZIZ = str;
                        }

                        public final void LIZLLL(String str) {
                            this.LIZJ = str;
                        }
                    };
                    r3.LIZIZ(newestWRDSMessage.getMessageMethod());
                    boolean z = newestWRDSMessage instanceof IWRDSSupportMessage;
                    if (z && (iWRDSSupportMessage2 = (IWRDSSupportMessage) newestWRDSMessage) != null) {
                        string = Long.valueOf(iWRDSSupportMessage2.getWRDSVersion()).toString();
                    } else {
                        string = null;
                    }
                    r3.LIZLLL(string);
                    if (z && (iWRDSSupportMessage = (IWRDSSupportMessage) newestWRDSMessage) != null) {
                        wRDSSubKey = iWRDSSupportMessage.getWRDSSubKey();
                    }
                    r3.LIZJ(wRDSSubKey);
                    r3.LIZ(LJIIIIZZ(newestWRDSMessage));
                    GetLatestWRDSDataResultModel getLatestWRDSDataResultModel2 = new GetLatestWRDSDataResultModel();
                    getLatestWRDSDataResultModel2.LIZ(GetLatestWRDSDataResultModel.Code.Success);
                    getLatestWRDSDataResultModel2.LIZIZ(r3);
                    finishWithResult(getLatestWRDSDataResultModel2);
                    return;
                }
            }
            ?? r22 = new Object() { // from class: X.0rvr

                @SerializedName("wrdsKey")
                public String LIZ;

                @SerializedName("wrdsSubKey")
                public String LIZIZ;

                @SerializedName("wrdsVersion")
                public String LIZJ;

                @SerializedName("wrdsData")
                public String LIZLLL;

                public final void LIZ(String str) {
                    this.LIZLLL = str;
                }

                public final void LIZIZ(String str) {
                    this.LIZ = str;
                }

                public final void LIZJ(String str) {
                    this.LIZIZ = str;
                }

                public final void LIZLLL(String str) {
                    this.LIZJ = str;
                }
            };
            r22.LIZIZ(strLIZ);
            r22.LIZLLL("0");
            r22.LIZJ(strLIZIZ);
            r22.LIZ("");
            GetLatestWRDSDataResultModel getLatestWRDSDataResultModel3 = new GetLatestWRDSDataResultModel();
            getLatestWRDSDataResultModel3.LIZ(GetLatestWRDSDataResultModel.Code.Success);
            getLatestWRDSDataResultModel3.LIZIZ(r22);
            finishWithResult(getLatestWRDSDataResultModel3);
            return;
        }
        GetLatestWRDSDataResultModel getLatestWRDSDataResultModel4 = new GetLatestWRDSDataResultModel();
        getLatestWRDSDataResultModel4.LIZ(GetLatestWRDSDataResultModel.Code.Failed);
        getLatestWRDSDataResultModel4.LIZJ("wrds key is empty");
        finishWithResult(getLatestWRDSDataResultModel4);
    }
}
