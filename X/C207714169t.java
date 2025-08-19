package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.169t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C207714169t extends ViewModel implements C16B1 {
    public final QUIModuleBusinessScene a;
    public JSONObject b;
    public JSONObject c;
    public Aweme d;
    public String e;
    public boolean f;
    public int g;
    public String h;
    public boolean i;

    @Override // X.C16B1
    public final Aweme getAweme() {
        return this.d;
    }

    @Override // X.C16B1
    public final JSONObject getLogExtra() {
        return this.c;
    }

    @Override // X.C16B1
    public final JSONObject m7() {
        return this.b;
    }

    @Override // X.C16B1
    public final String me() {
        return this.e;
    }

    public C207714169t() {
        this(QUIModuleBusinessScene.FEED);
    }

    @Override // X.C16B1
    public final boolean aM() {
        return C16B0.LIZ(this.b);
    }

    public final String Yk1() {
        String strOptString;
        JSONObject jSONObject = this.c;
        if (jSONObject == null || (strOptString = jSONObject.optString("life_anchor_type")) == null) {
            return "";
        }
        return strOptString;
    }

    @Override // X.C16B1
    public final void NL(boolean z) {
        this.f = z;
    }

    @Override // X.C16B1
    public final void al0(int i) {
        this.g = i;
    }

    @Override // X.C16B1
    public final void qi0(String str) {
        this.h = str;
    }

    public C207714169t(QUIModuleBusinessScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.e = "";
        this.g = 2;
    }

    public final AnchorIntentionAction Zk1(C16AX event) {
        String aid;
        String secUid;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C16AV) {
            C16AV c16av = (C16AV) event;
            String str = c16av.LIZJ;
            Aweme aweme = this.d;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                secUid = author.getSecUid();
            } else {
                secUid = null;
            }
            if (Intrinsics.areEqual(str, secUid) && c16av.LIZLLL == 1) {
                return AnchorIntentionAction.FocusOnAuthor;
            }
            return AnchorIntentionAction.Unknown;
        }
        Aweme aweme2 = this.d;
        if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.equals(event.LIZIZ)) {
            int i = event.LIZ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return AnchorIntentionAction.Unknown;
                    }
                    return AnchorIntentionAction.CollectItem;
                }
                return AnchorIntentionAction.CloseComment;
            }
            return AnchorIntentionAction.ShareItem;
        }
        return AnchorIntentionAction.Unknown;
    }

    public void al1(Aweme aweme, String str, JSONObject jSONObject) {
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String str2;
        this.b = jSONObject;
        this.d = aweme;
        if (str == null) {
            str = "";
        }
        this.e = str;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (str2 = commonAnchorBasicInfoStruct.tracerInfo) != null) {
            try {
                this.c = new JSONObject(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.anc91", "u", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("AnchorViewModel", "update view model", e);
            }
        }
    }
}
