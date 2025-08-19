package X;

import android.graphics.Rect;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858370Xf6 extends AbstractC858420XfB {
    public static final /* synthetic */ int g = 0;
    public String e;
    public final long f;

    @Override // X.AbstractC858420XfB
    public final long LIZ() {
        return this.f;
    }

    @Override // X.AbstractC858420XfB
    public final boolean LJ() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC858420XfB
    public final JSONObject LJFF() throws JSONException {
        JSONObject jSONObjectLJFF = super.LJFF();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_time", this.f);
        String str = this.e;
        if (str != null) {
            jSONObject.put("origin_text", str);
        }
        jSONObjectLJFF.put("text", jSONObject);
        return jSONObjectLJFF;
    }

    @Override // X.AbstractC858420XfB
    public final void LIZJ(WindowCallbackC1907240zcd windowCallbackC1907240zcd) {
        boolean z;
        View viewFindFocus = windowCallbackC1907240zcd.c.findFocus();
        int length = 0;
        if (viewFindFocus instanceof EditText) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前的输入键盘是否展开:");
            View view = windowCallbackC1907240zcd.c;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, new Rect());
            View rootView = view.getRootView();
            Intrinsics.checkExpressionValueIsNotNull(rootView, "rootView.rootView");
            if (r1 - r2.bottom > rootView.getHeight() * 0.15d) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            LLog.LIZIZ("TextChangeAction", StringBuilderCache.release(sb), new Object[0]);
            EditText editText = (EditText) viewFindFocus;
            editText.setText(this.e);
            String str = this.e;
            if (str != null) {
                length = str.length();
            }
            editText.setSelection(length);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("expect an EditText, but got ");
        sb2.append(viewFindFocus);
        LLog.LIZJ("TextChangeAction", StringBuilderCache.release(sb2), new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C858370Xf6(long j, String str, int i) {
        super(TargetViewInfo.n, str, i);
        TargetViewInfo.CREATOR.getClass();
        this.f = j;
    }
}
