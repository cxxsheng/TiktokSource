package X;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;

/* renamed from: X.0vSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747150vSQ extends ClickableSpan {
    public final Context a;
    public final int b;
    public final int c = 0;
    public String d;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.b);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        if (this.c == 100121 && !TextUtils.isEmpty(null)) {
            HashMap map = new HashMap();
            map.put("conversation_id", null);
            C1866710yZG.LJFF("group_name_quick_click", map);
            C1754270vdu.LJFF().LJJIIZ(this.a, null);
            return;
        }
        if (this.c == 100122 && !TextUtils.isEmpty(null)) {
            C1754270vdu.LJFF().LJJIII((FragmentActivity) C1740710vI2.LJ(), null);
            C1854550yFe.LJLJJL("admin");
            return;
        }
        if (this.c == 100123 && !TextUtils.isEmpty(null)) {
            C1838840xqJ.LIZIZ.LJFF().LIZIZ(this.a, null, "live_fans_group", "setting");
            C1854550yFe.LJLJJL("announce");
            return;
        }
        if (this.c == 100127 && !TextUtils.isEmpty(null)) {
            C1838840xqJ.LIZIZ.LJFF().LJJ(this.a, null, "notice", "chat");
            return;
        }
        if (this.c == 100131 && !TextUtils.isEmpty(null)) {
            C1838840xqJ.LIZIZ.LJFF().LJIILIIL(this.a, null);
            return;
        }
        String str = this.d;
        if (str != null) {
            C1726060uuP.LIZJ(str, "common_link_schema", "smart_router");
        } else {
            if (TextUtils.isEmpty(null)) {
                return;
            }
            new C1854550yFe().LJIILIIL(null, "chat", "click_name");
            C1748700vUv.LIZ.LJII(null, null, "", false, null, null, "chat");
        }
    }

    public C1747150vSQ(Context context, int i) {
        this.a = context;
        this.b = i;
    }
}
