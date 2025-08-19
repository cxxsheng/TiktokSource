package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.vision.helper.VisionTraceHelper;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Zlp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913500Zlp extends AbstractC912730Zka implements InterfaceC910260Zgb, IVideoCallback, InterfaceC913700Zm9 {
    public static final /* synthetic */ int h = 0;
    public C913540Zlt d;
    public long f;
    public ImageFeatureReporter e = new ImageFeatureReporter();
    public final C913530Zls g = C911930ZjI.LIZ.getValue();

    @Override // X.AbstractC912730Zka
    public final String LJJI() {
        return "live_anchor_ocr";
    }

    @Override // X.InterfaceC912680ZkV
    public final ServiceType getServiceType() {
        return ServiceType.AI_CV;
    }

    @Override // X.AbstractC912730Zka
    public final int LJJ() {
        return this.g.LJII();
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJII() {
        try {
            this.f = 0L;
            if (!C912500ZkD.LIZ().isReady()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.anc125", "onActivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIII() {
        try {
            this.f = 0L;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.anc125", "onDeactivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJ() {
        try {
            C913540Zlt c913540Zlt = this.d;
            if (c913540Zlt != null) {
                c913540Zlt.LJI();
            }
            this.d = null;
            ImageFeatureReporter imageFeatureReporter = this.e;
            imageFeatureReporter.LJ = null;
            imageFeatureReporter.LIZLLL.clear();
            this.f = 0L;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.anc125", "onDestroyInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJZLJL() {
        if (!C912230Zjm.LIZ()) {
            return false;
        }
        try {
            if (this.d == null) {
                this.d = new C913540Zlt();
            }
            this.e = new ImageFeatureReporter();
            this.f = 0L;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.anc125", "onInitializeInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC910260Zgb
    public final void LIZJ(C910250Zga response) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(response, "response");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ocr");
        map.put("status", ProfileManager.VERSION);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_feature_report", map, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC910260Zgb
    public final void LJIIJJI(Throwable error) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(error, "error");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ocr");
        String str = "0";
        map.put("status", "0");
        String message = error.getMessage();
        if (message == null) {
            message = "unknown error";
        }
        map.put("error", message);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            str = currentUserIdStr;
        }
        map.put("anchor_id", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_feature_report", map, Room.class, C274780Aj3.class);
    }

    public static List LJJIIZ(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("texts");
        if (jSONArrayOptJSONArray == null) {
            return arrayList;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            String strOptString = jSONObject2.optString("text", "");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (jSONObject2.has("det_points_abs")) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "det_points_abs");
                int length2 = jSONArray.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                    final double dOptDouble = jSONObject3.optDouble("x", 0.0d);
                    final double dOptDouble2 = jSONObject3.optDouble("y", 0.0d);
                    arrayList2.add(new Object(dOptDouble, dOptDouble2) { // from class: X.01HZ

                        @SerializedName("x")
                        public double LIZ;

                        @SerializedName("y")
                        public double LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C01HZ) {
                                return CheckNpe.checkEqual(((C01HZ) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("Point:%s,%s", LIZ());
                        }

                        {
                            this.LIZ = dOptDouble;
                            this.LIZIZ = dOptDouble2;
                        }
                    });
                }
            }
            if (jSONObject2.has("det_points_relative")) {
                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "det_points_relative");
                int length3 = jSONArray2.length();
                for (int i3 = 0; i3 < length3; i3++) {
                    JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i3);
                    final double dOptDouble3 = jSONObject4.optDouble("x", 0.0d);
                    final double dOptDouble4 = jSONObject4.optDouble("y", 0.0d);
                    arrayList3.add(new Object(dOptDouble3, dOptDouble4) { // from class: X.01HZ

                        @SerializedName("x")
                        public double LIZ;

                        @SerializedName("y")
                        public double LIZIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C01HZ) {
                                return CheckNpe.checkEqual(((C01HZ) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("Point:%s,%s", LIZ());
                        }

                        {
                            this.LIZ = dOptDouble3;
                            this.LIZIZ = dOptDouble4;
                        }
                    });
                }
            }
            if (jSONObject2.has("word_detail_list")) {
                JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "word_detail_list");
                int length4 = jSONArray3.length();
                for (int i4 = 0; i4 < length4; i4++) {
                    JSONObject jSONObject5 = JSONArrayProtectorUtils.getJSONObject(jSONArray3, i4);
                    final String strOptString2 = jSONObject5.optString("word", "");
                    final int iOptInt = jSONObject5.optInt("word_id", -1);
                    final double dOptDouble5 = jSONObject5.optDouble("prob", 0.0d);
                    Intrinsics.checkNotNull(strOptString2);
                    arrayList4.add(new Object(strOptString2, iOptInt, dOptDouble5) { // from class: X.01yn

                        @SerializedName("word")
                        public String LIZ;

                        @SerializedName("word_id")
                        public int LIZIZ;

                        @SerializedName("prob")
                        public double LIZJ;

                        public final Object[] LIZ() {
                            return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C552201yn) {
                                return CheckNpe.checkEqual(((C552201yn) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("WordDetail:%s,%s,%s", LIZ());
                        }

                        {
                            Intrinsics.checkNotNullParameter(strOptString2, "word");
                            this.LIZ = strOptString2;
                            this.LIZIZ = iOptInt;
                            this.LIZJ = dOptDouble5;
                        }
                    });
                }
            }
            Intrinsics.checkNotNull(strOptString);
            arrayList.add(new Object(arrayList2, arrayList3, strOptString, arrayList4) { // from class: X.07wx

                @SerializedName("det_points_abs")
                public List<C01HZ> LIZ;

                @SerializedName("det_points_relative")
                public List<C01HZ> LIZIZ;

                @SerializedName("text")
                public String LIZJ;

                @SerializedName("word_detail_list")
                public List<C552201yn> LIZLLL;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C2069607wx) {
                        return CheckNpe.checkEqual(((C2069607wx) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("PatchOcrResult:%s,%s,%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList2, "detPointsAbs");
                    Intrinsics.checkNotNullParameter(arrayList3, "detPointsRelative");
                    Intrinsics.checkNotNullParameter(strOptString, "text");
                    Intrinsics.checkNotNullParameter(arrayList4, "wordDetailList");
                    this.LIZ = arrayList2;
                    this.LIZIZ = arrayList3;
                    this.LIZJ = strOptString;
                    this.LIZLLL = arrayList4;
                }
            });
        }
        return arrayList;
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJII(int i, Bitmap bitmap) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (C911930ZjI.LIZ.getValue().LJ()) {
            VisionTraceHelper.LIZLLL("ocr_detect", bitmap);
        }
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIIIIZZ(int i, Bitmap bitmap, C913570Zlw result) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String string;
        String currentUserIdStr;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ocr");
        C913580Zlx c913580Zlx = result.LIZJ;
        if (c913580Zlx == null || (string = Long.valueOf(c913580Zlx.LIZ + c913580Zlx.LIZIZ + c913580Zlx.LIZJ).toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("duration", string);
        map.put("status", ProfileManager.VERSION);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect_result", map, Room.class, C274780Aj3.class);
        JSONObject jSONObject = result.LIZ;
        if (jSONObject == null) {
            return;
        }
        String str2 = null;
        try {
            List<C2069607wx> listLJJIIZ = LJJIIZ(jSONObject);
            if (listLJJIIZ != null && !listLJJIIZ.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                AlgorithmPackageInfo algorithmPackageInfo = result.LIZIZ;
                if (algorithmPackageInfo != null) {
                    str = algorithmPackageInfo.LIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append('_');
                AlgorithmPackageInfo algorithmPackageInfo2 = result.LIZIZ;
                if (algorithmPackageInfo2 != null) {
                    str2 = algorithmPackageInfo2.LIZIZ;
                }
                sb.append(str2);
                String string2 = sb.toString();
                ImageFeatureReporter imageFeatureReporter = this.e;
                if (imageFeatureReporter != null) {
                    imageFeatureReporter.LIZJ(i, listLJJIIZ, string2, this);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.anc125", "odet1su", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i, Bitmap bitmap, C913570Zlw result, DetectTaskException error) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(error, "error");
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        HashMap map = new HashMap();
        String str = "0";
        map.put("status", "0");
        map.put(Scene.SCENE_SERVICE, "ocr");
        map.put("error", String.valueOf(error.getMessage()));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            str = currentUserIdStr;
        }
        map.put("anchor_id", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect_result", map, Room.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.live.ai.api.anchor.IVideoCallback
    public final void onVideoFrameReceived(ByteBuffer byteBuffer, int i, int i2, long j) throws IOException {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (byteBuffer == null || j - this.f < this.g.LJIILJJIL()) {
            return;
        }
        this.f = j;
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ocr");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (!C912500ZkD.LIZ().isReady()) {
            map.put("status", "0");
            map.put("failed_reason", "ai engine not ready");
            C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
            return;
        }
        if (this.g.LIZ()) {
            Pair<Boolean, Map<String, String>> pairLIZ = this.b.LIZ(this.g.LIZIZ());
            if (!pairLIZ.getFirst().booleanValue()) {
                String str = pairLIZ.getSecond().get("failed_reason");
                map.put("status", "0");
                map.put("failed_reason", String.valueOf(str));
                map.putAll(pairLIZ.getSecond());
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
        }
        byte[] bArrLIZ = VisionTraceHelper.LIZ(byteBuffer, i, i2, this.g.LJIIIZ(), this.g.LJIIIIZZ(), this.g.LJI());
        if (bArrLIZ == null) {
            return;
        }
        if (this.g.LJFF()) {
            Pair<Boolean, String> pairLJJIFFI = LJJIFFI(bArrLIZ);
            if (!pairLJJIFFI.getFirst().booleanValue()) {
                map.put("status", "0");
                map.put("failed_reason", "similar image");
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
            this.c = pairLJJIFFI.getSecond();
        }
        C913540Zlt c913540Zlt = this.d;
        if (c913540Zlt != null) {
            c913540Zlt.LIZLLL(bArrLIZ, this);
        }
        map.put("status", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, new Object[0]);
    }
}
