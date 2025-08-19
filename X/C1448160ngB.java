package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.browser.jsbridge.base.LiveGetExternalCameraInfoResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448160ngB extends AbstractC1414860moT<JsonObject, LiveGetExternalCameraInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0ngE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0ngC] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0ngD] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        C0PLR c0plrLJJJLIIL;
        int i;
        String str;
        String str2;
        String str3;
        C0PLW liveByteCastSinkService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        LiveGetExternalCameraInfoResultModel liveGetExternalCameraInfoResultModel = new LiveGetExternalCameraInfoResultModel();
        liveGetExternalCameraInfoResultModel.LIZ(LiveGetExternalCameraInfoResultModel.Code.Success);
        AnchorVideoResolutionManager.LIZ.getClass();
        ALogger.i("LiveGetExternalCameraInfoMethod", AnchorVideoResolutionManager.LJII);
        C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
        if (c0plk != null) {
            c0plrLJJJLIIL = c0plk.LJJJLIIL();
        } else {
            c0plrLJJJLIIL = null;
        }
        ?? r3 = new Object() { // from class: X.0ngC

            @SerializedName("resolutionMap")
            public C1448180ngD LIZ;

            @SerializedName("connectStatus")
            public Number LIZIZ;

            @SerializedName("cameraType")
            public String LIZJ;

            @SerializedName("cameraName")
            public String LIZLLL;

            @SerializedName("cameraSource")
            public String LJ;

            public final void LIZ(String str4) {
                this.LIZLLL = str4;
            }

            public final void LIZIZ(String str4) {
                this.LJ = str4;
            }

            public final void LIZJ(String str4) {
                this.LIZJ = str4;
            }

            public final void LIZLLL(Number number) {
                this.LIZIZ = number;
            }

            public final void LJ(C1448180ngD c1448180ngD) {
                this.LIZ = c1448180ngD;
            }
        };
        ?? r8 = new Object() { // from class: X.0ngD

            @SerializedName("defaultResolutionKey")
            public String LIZ;

            @SerializedName("recommendResolutionKey")
            public String LIZIZ;

            @SerializedName("resolutions")
            public List<C1448190ngE> LIZJ;

            public final void LIZ(String str4) {
                this.LIZ = str4;
            }

            public final void LIZIZ(String str4) {
                this.LIZIZ = str4;
            }

            public final void LIZJ(List<C1448190ngE> list) {
                this.LIZJ = list;
            }
        };
        r8.LIZ(AnchorVideoResolutionManager.LJ());
        r8.LIZIZ(AnchorVideoResolutionManager.LJII);
        List<C0ACJ> listLIZIZ = AnchorVideoResolutionManager.LIZIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        for (C0ACJ c0acj : listLIZIZ) {
            ?? r1 = new Object() { // from class: X.0ngE

                @SerializedName("text")
                public String LIZ;

                @SerializedName("key")
                public String LIZIZ;

                public final void LIZ(String str4) {
                    this.LIZIZ = str4;
                }

                public final void LIZIZ(String str4) {
                    this.LIZ = str4;
                }
            };
            r1.LIZIZ(c0acj.a);
            r1.LIZ(c0acj.b);
            arrayList.add(r1);
        }
        r8.LIZJ(arrayList);
        r3.LJ(r8);
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null && liveByteCastSinkService.isConnected()) {
            i = 1;
        } else {
            i = 0;
        }
        r3.LIZLLL(i);
        String str4 = "";
        if (c0plrLJJJLIIL == null || (str = c0plrLJJJLIIL.LJFF) == null) {
            str = "";
        }
        r3.LIZJ(str);
        if (c0plrLJJJLIIL == null || (str2 = c0plrLJJJLIIL.LJ) == null) {
            str2 = "";
        }
        r3.LIZ(str2);
        if (c0plrLJJJLIIL != null && (str3 = c0plrLJJJLIIL.LJI) != null) {
            str4 = str3;
        }
        r3.LIZIZ(str4);
        liveGetExternalCameraInfoResultModel.LIZIZ(r3);
        finishWithResult(liveGetExternalCameraInfoResultModel);
    }
}
