package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.13LC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13LC extends C13LD {
    public final String LIZIZ;

    @Override // X.C13OU
    public final String key() {
        return this.LIZIZ;
    }

    public C13LC(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ = key;
    }

    @Override // X.C13OU
    public final String parseAndNormalize(String str) {
        String str2;
        boolean z;
        String str3;
        String string;
        JSONObject json;
        Object obj;
        String str4;
        MetaInfo metaInfoLIZ = LIZ(str);
        boolean z2 = false;
        String str5 = null;
        String str6 = "";
        if (!StringsKt__StringsJVMKt.startsWith$default(this.LIZIZ, "video_meta#", false, 2, null)) {
            str2 = "";
        } else {
            str2 = (String) StringsKt__StringsKt.split$default((CharSequence) this.LIZIZ, new String[]{"#"}, false, 0, 6, (Object) null).get(1);
        }
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str3 = str2;
        } else {
            str3 = null;
        }
        if (str3 != null) {
            Map<String, String> config = PlayerSettingCenter.getVideoMetaDefaultPortraitMap().getConfig();
            if (config != null) {
                str4 = config.get(str3);
            } else {
                str4 = null;
            }
            if (str4 != null) {
                str6 = str4;
            }
        }
        try {
            if (str2.length() > 0) {
                z2 = true;
            }
            if (z2) {
                str5 = str2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim2.pic.por.par.vid187", "paandnor1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str5 != null && (json = metaInfoLIZ.getJson()) != null && (obj = json.get(str5)) != null) {
            string = obj.toString();
            if (string == null) {
                string = str6;
            }
        } else {
            string = str6;
        }
        C20101313eC.LIZ("VideoMetaInfoParser", O.C("sourceId = ", str, " ,videoLabel = ", str2, ",defaultValue = ", str6, ",value = ", string));
        return string;
    }
}
