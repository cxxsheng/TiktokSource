package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.vision.helper.VisionTraceHelper;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.ai.impl.services.scheduling.manager.ServiceType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS92S0100100_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Zlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913490Zlo extends AbstractC912730Zka implements IVideoCallback, InterfaceC913470Zlm, InterfaceC913700Zm9 {
    public static final /* synthetic */ int h = 0;
    public C913550Zlu d;
    public ImageFeatureReporter e;
    public long f;
    public final C913520Zlr g = C785630Ul4.LIZ.getValue();

    @Override // X.AbstractC912730Zka
    public final String LJJI() {
        return "porn_live_demo";
    }

    @Override // X.InterfaceC912680ZkV
    public final ServiceType getServiceType() {
        return ServiceType.AI_CV;
    }

    @Override // X.AbstractC912730Zka
    public final int LJJ() {
        return this.g.LJIIIZ();
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIII() {
        try {
            this.f = 0L;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorPornDetectService", "onDeactivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJII() {
        InterfaceC912590ZkM featureManager;
        boolean zContains = false;
        try {
            this.f = 0L;
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                return false;
            }
            String str = (String) featureManager.getFeature("start_live_mode", "");
            List<String> listLJIILIIL = this.g.LJIILIIL();
            if (listLJIILIIL == null) {
                return false;
            }
            zContains = listLJIILIIL.contains(str);
            return zContains;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorPornDetectService", "onActivateInternal", "java/lang/Exception", ProfileManager.VERSION);
            return zContains;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJ() {
        try {
            C913550Zlu c913550Zlu = this.d;
            if (c913550Zlu != null) {
                c913550Zlu.LJI();
            }
            this.d = null;
            ImageFeatureReporter imageFeatureReporter = this.e;
            if (imageFeatureReporter != null) {
                imageFeatureReporter.LJ = null;
                imageFeatureReporter.LIZLLL.clear();
            }
            this.e = null;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorPornDetectService", "onDestroyInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractC912730Zka
    public final boolean LJJIIJZLJL() {
        try {
            if (this.d == null) {
                this.d = new C913550Zlu();
            }
            if (this.e == null) {
                ImageFeatureReporter imageFeatureReporter = new ImageFeatureReporter();
                this.e = imageFeatureReporter;
                Intrinsics.checkNotNull(imageFeatureReporter);
                imageFeatureReporter.LJ = this;
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.AnchorPornDetectService", "onInitializeInternal", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJJIIZ(int i, Bitmap bitmap) {
        C913450Zlk.LIZJ(bitmap);
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJII(int i, Bitmap bitmap) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (C785630Ul4.LIZ.getValue().LJI()) {
            VisionTraceHelper.LIZLLL("porn_detect", bitmap);
        }
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIJJ(int i, C910250Zga c910250Zga, String str) {
        C913450Zlk.LIZIZ(c910250Zga, str);
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIJJLI(int i, String str, Throwable th) {
        C913450Zlk.LIZ(th, str);
    }

    @Override // X.InterfaceC913470Zlm
    public final void LJIILLIIL(int i, String scene, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(scene, "scene");
        LJJIIZ(i, bitmap);
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIIIIZZ(int i, Bitmap bitmap, C913570Zlw result) {
        String str;
        String str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        ImageFeatureReporter imageFeatureReporter;
        String str3;
        String str4;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        String currentUserIdStr2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        int iOptInt = result.LIZ.optInt("classify_type", 1);
        String str5 = "0";
        long j = -1;
        if (iOptInt == 1) {
            JSONObject jSONObject = result.LIZ;
            AlgorithmPackageInfo algorithmPackageInfo = result.LIZIZ;
            C913580Zlx c913580Zlx = result.LIZJ;
            if (c913580Zlx != null) {
                j = c913580Zlx.LIZ + c913580Zlx.LIZIZ + c913580Zlx.LIZJ;
            }
            String string = JSONObjectProtectorUtils.getString(jSONObject, "score");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string);
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "class_id");
            if (doubleOrNull != null && string2 != null) {
                C913520Zlr value = C785630Ul4.LIZ.getValue();
                if (value.LIZIZ() == 0) {
                    HashMap map = new HashMap();
                    map.put(Scene.SCENE_SERVICE, "porn");
                    map.put("duration", String.valueOf(j));
                    map.put("score", doubleOrNull.toString());
                    map.put("status", ProfileManager.VERSION);
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) != null) {
                        str5 = currentUserIdStr2;
                    }
                    map.put("anchor_id", str5);
                    C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect_result", map, Room.class, C274780Aj3.class);
                } else if (value.LIZIZ() == 1 && (imageFeatureReporter = this.e) != null) {
                    imageFeatureReporter.LJ(i, bitmap, new ALambdaS92S0100100_2(j, doubleOrNull, 0), new ALambdaS92S0100100_2(j, doubleOrNull, 1));
                }
                if (value.LJ() && doubleOrNull.doubleValue() >= value.LJIJI()) {
                    StringBuilder sb = StringBuilderCache.get();
                    if (algorithmPackageInfo != null) {
                        str3 = algorithmPackageInfo.LIZ;
                    } else {
                        str3 = null;
                    }
                    sb.append(str3);
                    sb.append('_');
                    if (algorithmPackageInfo != null) {
                        str4 = algorithmPackageInfo.LIZIZ;
                    } else {
                        str4 = null;
                    }
                    sb.append(str4);
                    String packageId = StringBuilderCache.release(sb);
                    ImageFeatureReporter imageFeatureReporter2 = this.e;
                    if (imageFeatureReporter2 != null) {
                        double dDoubleValue = doubleOrNull.doubleValue();
                        Intrinsics.checkNotNullParameter(packageId, "packageId");
                        imageFeatureReporter2.LIZIZ("porn_live_demo", i, bitmap, Double.valueOf(dDoubleValue), MapsKt__MapsKt.emptyMap(), packageId, null);
                        return;
                    }
                    return;
                }
                C913450Zlk.LIZJ(bitmap);
                return;
            }
            C913450Zlk.LIZJ(bitmap);
            return;
        }
        if (iOptInt == 2) {
            JSONObject jSONObject2 = result.LIZ;
            AlgorithmPackageInfo algorithmPackageInfo2 = result.LIZIZ;
            C913580Zlx c913580Zlx2 = result.LIZJ;
            if (c913580Zlx2 != null) {
                j = c913580Zlx2.LIZ + c913580Zlx2.LIZIZ + c913580Zlx2.LIZJ;
            }
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "predictions");
            if (jSONArray != null) {
                C913520Zlr value2 = C785630Ul4.LIZ.getValue();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap map2 = new HashMap();
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                    String strOptString = jSONObject3.optString("class_id", "");
                    double dOptDouble = jSONObject3.optDouble("score", Double.NaN);
                    if (!TextUtils.isEmpty(strOptString) && !Double.isNaN(dOptDouble)) {
                        Intrinsics.checkNotNull(strOptString);
                        arrayList.add(strOptString);
                        arrayList2.add(Double.valueOf(dOptDouble));
                        if (value2.LJIILLIIL().containsKey(strOptString)) {
                            Double d = value2.LJIILLIIL().get(strOptString);
                            Intrinsics.checkNotNull(d);
                            if (dOptDouble >= d.doubleValue()) {
                                map2.put(strOptString, Double.valueOf(dOptDouble));
                            }
                        }
                    }
                }
                if (value2.LIZIZ() == 0) {
                    HashMap map3 = new HashMap();
                    map3.put(Scene.SCENE_SERVICE, "porn");
                    map3.put("duration", String.valueOf(j));
                    map3.put("score", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    map3.put("class", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    map3.put("status", ProfileManager.VERSION);
                    IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                        str5 = currentUserIdStr;
                    }
                    map3.put("anchor_id", str5);
                    C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect_result", map3, Room.class, C274780Aj3.class);
                }
                if (map2.isEmpty()) {
                    C913450Zlk.LIZJ(bitmap);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                if (algorithmPackageInfo2 != null) {
                    str = algorithmPackageInfo2.LIZ;
                } else {
                    str = null;
                }
                sb2.append(str);
                sb2.append('_');
                if (algorithmPackageInfo2 != null) {
                    str2 = algorithmPackageInfo2.LIZIZ;
                } else {
                    str2 = null;
                }
                sb2.append(str2);
                String packageId2 = sb2.toString();
                ImageFeatureReporter imageFeatureReporter3 = this.e;
                if (imageFeatureReporter3 != null) {
                    Intrinsics.checkNotNullParameter(packageId2, "packageId");
                    imageFeatureReporter3.LIZIZ("porn_live_demo", i, bitmap, Double.valueOf(0.0d), map2, packageId2, null);
                }
            }
        }
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i, Bitmap bitmap, C913570Zlw result, DetectTaskException error) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(error, "error");
        C913450Zlk.LIZJ(bitmap);
        HashMap map = new HashMap();
        String str = "0";
        map.put("status", "0");
        map.put(Scene.SCENE_SERVICE, "porn");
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
        if (byteBuffer == null || j - this.f < this.g.LJIJ()) {
            return;
        }
        this.f = j;
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "porn");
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
            Pair<Boolean, Map<String, String>> pairLIZ = this.b.LIZ(this.g.LIZJ());
            if (!pairLIZ.getFirst().booleanValue()) {
                String str = pairLIZ.getSecond().get("failed_reason");
                map.put("status", "0");
                map.put("failed_reason", String.valueOf(str));
                map.putAll(pairLIZ.getSecond());
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
        }
        byte[] bArrLIZ = VisionTraceHelper.LIZ(byteBuffer, i, i2, this.g.LJIIJJI(), this.g.LJIIJ(), this.g.LJIIIIZZ());
        if (bArrLIZ == null) {
            return;
        }
        if (this.g.LJII()) {
            Pair<Boolean, String> pairLJJIFFI = LJJIFFI(bArrLIZ);
            if (!pairLJJIFFI.getFirst().booleanValue()) {
                map.put("status", "0");
                map.put("failed_reason", "similar image");
                C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
                return;
            }
            this.c = pairLJJIFFI.getSecond();
        }
        C913550Zlu c913550Zlu = this.d;
        if (c913550Zlu != null) {
            c913550Zlu.LIZLLL(bArrLIZ, this);
        }
        map.put("status", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_vision_detect", map, Room.class, C274780Aj3.class);
    }
}
