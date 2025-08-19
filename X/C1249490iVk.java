package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.log.codec_v2.TagBody;
import com.bytedance.timon.log.codec_v2.TagPacket;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249490iVk {
    public final byte LIZ;
    public final C1249500iVl LIZIZ;
    public final int LIZJ;
    public final InterfaceC1249600iVv LIZLLL;

    public final void LIZ(TagBody tagBody) throws JSONException {
        C1296300jjF c1296300jjFLIZJ;
        if (this.LIZ >= 3 && (c1296300jjFLIZJ = TagPacket.LIZJ(tagBody, true)) != null) {
            c1296300jjFLIZJ.LIZ.flip();
            C1249500iVl c1249500iVl = this.LIZIZ;
            if (c1249500iVl.LJI - c1249500iVl.LIZLLL <= c1296300jjFLIZJ.LIZ.limit()) {
                LIZIZ("overflow");
                Iterator it = TagPacket.LIZ().iterator();
                int length = 0;
                while (it.hasNext()) {
                    length += ((TagBody) it.next()).length();
                }
                C1249500iVl c1249500iVl2 = this.LIZIZ;
                if (c1249500iVl2.LJI - c1249500iVl2.LIZLLL < length) {
                    return;
                }
            }
            C1249500iVl c1249500iVl3 = this.LIZIZ;
            if (c1249500iVl3.LJI - c1249500iVl3.LIZLLL <= c1296300jjFLIZJ.LIZ.limit()) {
                C1249260iVN c1249260iVN = this.LIZIZ.LJIIIIZZ;
                if (c1249260iVN != null) {
                    LinkedList linkedListLIZ = TagPacket.LIZ();
                    linkedListLIZ.add(tagBody);
                    LIZJ(new C1249540iVp(null, null, linkedListLIZ, 23), c1249260iVN, "overflow");
                    return;
                }
                return;
            }
            C1249500iVl c1249500iVl4 = this.LIZIZ;
            byte[] bArrArray = c1296300jjFLIZJ.LIZ.array();
            Intrinsics.checkExpressionValueIsNotNull(bArrArray, "buffer.array()");
            int iLimit = c1296300jjFLIZJ.LIZ.limit();
            ByteBuffer byteBuffer = c1249500iVl4.LIZJ;
            if (byteBuffer == null) {
                return;
            }
            byteBuffer.position(c1249500iVl4.LJII + c1249500iVl4.LIZLLL);
            byteBuffer.put(bArrArray, 0, iLimit);
            int i = c1249500iVl4.LIZLLL + iLimit;
            c1249500iVl4.LIZLLL = i;
            byteBuffer.putInt(8, i);
        }
    }

    public final void LIZIZ(String str) throws JSONException {
        C1249260iVN c1249260iVNLIZJ = this.LIZIZ.LIZJ();
        if (c1249260iVNLIZJ == null) {
            this.LIZIZ.LIZIZ(this.LIZ);
            return;
        }
        byte b = c1249260iVNLIZJ.LIZLLL;
        byte b2 = this.LIZ;
        if (b != b2) {
            this.LIZIZ.LIZIZ(b2);
            return;
        }
        int i = c1249260iVNLIZJ.LJI;
        C1249500iVl c1249500iVl = this.LIZIZ;
        int i2 = c1249500iVl.LJI;
        if (i > i2) {
            i = i2;
        }
        try {
            C1296300jjF c1296300jjF = TagPacket.LIZ;
            List listLIZIZ = TagPacket.LIZIZ(i, c1249500iVl, this.LIZJ);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (!((C1249540iVp) obj).LIZLLL.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LIZJ((C1249540iVp) it.next(), c1249260iVNLIZJ, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.log.codec_v2.LogTrackerV4", "r", "java/lang/Exception", ProfileManager.VERSION);
            C1245400iP9.LIZ(O.C("internalReportError:", e.getMessage()));
        }
        this.LIZIZ.LIZIZ(this.LIZ);
    }

    public final void LIZJ(C1249540iVp c1249540iVp, C1249260iVN c1249260iVN, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str2 = this.LIZLLL.format(c1249540iVp);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        jSONObject.put(UserBox.TYPE, StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null));
        jSONObject.put("data", str2);
        jSONObject.put("data_type", this.LIZLLL.name());
        jSONObject.put("data_length", str2.length());
        jSONObject.put("data_version", Byte.valueOf(c1249260iVN.LIZLLL));
        jSONObject.put("batch_upload_size", this.LIZJ);
        jSONObject.put("log_size", c1249540iVp.LIZLLL.size());
        jSONObject.put("trigger_scene", str);
        jSONObject.put("compressed_size", c1249540iVp.LIZLLL.size());
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION_CODE, c1249260iVN.LJ);
        jSONObject.put("timon_sdk_version", c1249260iVN.LIZ);
        boolean z = TMEnv.LIZ;
        jSONObject.put("process_name", C1246500iQv.LIZ());
        TMDataCollector.INSTANCE.reportAppLog("timon_action_log", jSONObject, false, null);
    }

    public C1249490iVk(byte b, C1249500iVl c1249500iVl, int i, InterfaceC1249600iVv interfaceC1249600iVv) {
        this.LIZ = b;
        this.LIZIZ = c1249500iVl;
        this.LIZJ = i;
        this.LIZLLL = interfaceC1249600iVv;
    }
}
