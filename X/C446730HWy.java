package X;

import android.content.Context;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: X.0HWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446730HWy extends AbstractC446570HWi {
    public List<C446690HWu> d;
    public long e;
    public final C0HYZ f;

    @Override // X.AbstractC446570HWi
    public final void LIZIZ(Message message) throws JSONException {
        if (message != null && message.what == 2) {
            Object obj = message.obj;
            if (obj instanceof C446690HWu) {
                C446690HWu c446690HWu = (C446690HWu) obj;
                LIZ(c446690HWu, 2);
                c446690HWu.LJFF = ToolUtils.LJFF();
                LIZJ(c446690HWu);
                C0HYZ c0hyz = this.f;
                if (c0hyz != null) {
                    ((C447000HXz) c0hyz).LIZ(c446690HWu);
                }
            }
        }
    }

    public final void LIZJ(C446690HWu c446690HWu) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = c446690HWu;
        long jLJFF = ToolUtils.LJFF();
        long j = this.e;
        if (j <= 0) {
            this.e = TimeUnit.SECONDS.toMillis(new Random().nextInt(10)) + jLJFF;
        } else {
            this.e = j + TimeUnit.SECONDS.toMillis(((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(this.a).LLIZ());
        }
        this.c.sendMessageDelayed(messageObtain, this.e - jLJFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConservativeStrategy ");
        sb.append(c446690HWu.LIZLLL);
        sb.append(" next wakeup time = ");
        sb.append(DateFormat.getDateTimeInstance().format(new Date(this.e)));
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
    }

    public C446730HWy(Context context, String str, C447000HXz c447000HXz) {
        super(context, str);
        this.f = c447000HXz;
    }
}
