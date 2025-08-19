package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747900vTd {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final void LIZ(Integer num, String chatType, FloatingViewState floatingViewState) throws JSONException {
        long j;
        String str;
        int value;
        FloatingViewState.State state;
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        if (this.LIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt mob errorCode");
        sb.append(num);
        sb.append(" startInitTime");
        sb.append(this.LIZIZ);
        sb.append(" endInitTime");
        sb.append(this.LIZJ);
        sb.append(" anmiReadyShowTime");
        sb.append(this.LIZLLL);
        sb.append(' ');
        sb.append(this.LIZLLL - this.LIZIZ);
        sb.append(" hasMob");
        sb.append(this.LIZ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        long j2 = -1;
        if (num != null && num.intValue() == 0) {
            j = this.LIZLLL - this.LIZIZ;
        } else {
            j = -1;
        }
        jSONObject.put("enter_conversation_init_can_show", j);
        if (num != null && num.intValue() == 0) {
            j2 = this.LIZLLL - this.LIZJ;
        }
        jSONObject.put("anim_ready", j2);
        jSONObject.put("chat_type", chatType);
        jSONObject.put("status", num);
        if (floatingViewState == null || (str = floatingViewState.LIZJ) == null) {
            str = "";
        }
        jSONObject.put("msg", str);
        if (floatingViewState != null && (state = floatingViewState.LIZ) != null) {
            value = state.getValue();
        } else {
            value = -100;
        }
        jSONObject.put("final_state", value);
        jSONObject.put("backgroud", PlatformAbility.LIZIZ.getApplication().isAppBackground());
        C1866710yZG.LJI("pet_elf_widget_cost", jSONObject);
        this.LIZ = true;
    }
}
