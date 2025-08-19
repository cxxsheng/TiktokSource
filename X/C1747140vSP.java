package X;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.HashMap;

/* renamed from: X.0vSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1747140vSP extends ClickableSpan {
    public final Context a;
    public final int b;
    public final int c;
    public String d;
    public String e;
    public String f;
    public SystemContent.Key g;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        String str;
        if (this.c == 100121 && !TextUtils.isEmpty(this.d)) {
            HashMap map = new HashMap();
            map.put("conversation_id", this.d);
            C1866710yZG.LJFF("group_name_quick_click", map);
            C1754270vdu.LJFF().LJJIIZ(this.a, this.d);
        } else if (this.c == 100122 && !TextUtils.isEmpty(this.d)) {
            C1754270vdu.LJFF().LJJIII((FragmentActivity) C1740710vI2.LJ(), this.d);
            C1854550yFe.LJLJJL("admin");
        } else if (this.c == 100123 && !TextUtils.isEmpty(this.d)) {
            C1838840xqJ.LIZIZ.LJFF().LIZIZ(this.a, this.d, "live_fans_group", "setting");
            C1854550yFe.LJLJJL("announce");
        } else if (this.c == 100127 && !TextUtils.isEmpty(this.d)) {
            C1838840xqJ.LIZIZ.LJFF().LJJ(this.a, this.d, "notice", "chat");
        } else if (this.c == 100131 && !TextUtils.isEmpty(this.d)) {
            C1838840xqJ.LIZIZ.LJFF().LJIILIIL(this.a, this.d);
        } else {
            String str2 = this.e;
            if (str2 != null) {
                C1726060uuP.LIZJ(str2, "common_link_schema", "smart_router");
            } else if (!TextUtils.isEmpty(this.f)) {
                new C1854550yFe().LJIILIIL(this.f, "chat", "click_name");
                C1748700vUv.LIZ.LJII(this.f, this.d, "", false, "notice", null, "chat");
            }
        }
        SystemContent.Key key = this.g;
        if (key != null && (str = this.d) != null && key.getExtra() != null && key.getExtra().get("event_name") != null) {
            String str3 = key.getExtra().get("event_name");
            if (!TextUtils.isEmpty(str3)) {
                C1854550yFe.LLIFFJFJJ(str3, str, "click");
            }
        }
    }

    public C1747140vSP(Context context, int i, int i2) {
        this.a = context;
        this.b = i;
        this.c = i2;
    }
}
