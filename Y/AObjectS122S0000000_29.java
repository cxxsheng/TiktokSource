package Y;

import X.InterfaceC1354200lEd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezdatanode.node.BaseDataNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.infoSticker.InfoStickerInstances;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.effectmanager.FetchModelType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes24.dex */
public class AObjectS122S0000000_29 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS122S0000000_29(int i) {
        this.$t = i;
    }

    public static final Object invoke$5(AObjectS122S0000000_29 aObjectS122S0000000_29, Object result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS122S0000000_29 aObjectS122S0000000_29, Object obj) {
        BaseDataNode it = (BaseDataNode) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LJJIIJZLJL();
    }

    public static final Object invoke$4(AObjectS122S0000000_29 aObjectS122S0000000_29, Object obj) {
        return ((InterfaceC1354200lEd) InfoStickerInstances.LIZJ.getValue()).LJ((String) obj);
    }

    public static final Object invoke$1(AObjectS122S0000000_29 aObjectS122S0000000_29, Object obj) {
        Memento p1 = (Memento) obj;
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (!PastMemoryThemeVideo.LIZ()) {
            return Boolean.TRUE;
        }
        return Boolean.valueOf(!(p1.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme));
    }

    public static final Object invoke$2(AObjectS122S0000000_29 aObjectS122S0000000_29, Object obj) {
        Memento p1 = (Memento) obj;
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (!PastMemoryThemeVideo.LIZ()) {
            return Boolean.TRUE;
        }
        return Boolean.valueOf(!(p1.getPlayerAweme() instanceof LocalThemeVideoMemoryAweme));
    }

    public static final Object invoke$3(AObjectS122S0000000_29 aObjectS122S0000000_29, Object obj) throws JSONException {
        try {
            ((JSONObject) obj).put("zipModel", FetchModelType.ORIGIN.getValue());
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.AVEnv$2", "lambda$onModelDownloadSuccess$1", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
